import re
import pandas as pd
import numpy as np


def normalized_movie_name(name: str):
    """
    Normalizza il nome di un film rimuovendo caratteri speciali ed eventuali sequenze di spazi di lunghezza maggiore di uno.
    """
    if name:
        name = name.replace('&', 'and')
        name = re.sub(r'\W', ' ', name)
        name = re.sub(r'\s+', ' ', name)
        name = name.lower()
    return name


def analyze_rating_formats(df: pd.DataFrame, rating_column: str, patterns: dict[str, str]):
    """
    Analizza i formati delle votazioni in una colonna di un dataframe e li classifica in base ai pattern forniti.
    """
    rating_counts = df[rating_column].value_counts(dropna=False).reset_index()
    rating_counts.columns = ['rating_value', 'count']

    def classify_rating(rating):
        if pd.isna(rating):
            return 'missing'

        rating = str(rating).strip()

        for fmt, pattern in patterns.items():
            if re.search(pattern, rating, flags=re.IGNORECASE):
                return fmt

        return 'other'

    rating_counts['format_type'] = rating_counts['rating_value'].apply(
        classify_rating)
    report = rating_counts.sort_values(
        by=['format_type', 'count'], ascending=[True, False])
    return report[['format_type', 'rating_value', 'count']]


def print_other_ratings(df: pd.DataFrame, rating_column: str, patterns: dict[str, str]):
    """
    Stampa le votazioni la cui struttura non corrisponde ad alcun pattern.
    """
    full_report = analyze_rating_formats(df, rating_column, patterns)

    other_ratings = full_report[full_report['format_type'] == 'other']
    other_ratings = other_ratings.sort_values('count', ascending=False)

    if not other_ratings.empty:
        print("Formati non riconosciuti ('other'):")
        print("=====================================")
        for _, row in other_ratings.iterrows():
            print(f"Valore: '{row['rating_value']}'")
            print(f"Ricorrenze: {row['count']}")
            print("-------------------------")

        print(f"\nTotale formati non riconosciuti: {len(other_ratings)}")
        print(f"Lista: {other_ratings['rating_value'].tolist()}")
    else:
        print("Nessun formato non riconosciuto trovato!")


def sanitize_ratings(df: pd.DataFrame, *, new_name: str, rating_column: str, format_patterns: dict[str, str], review_type_column: str | None = None, base_denominator: float | None = None):
    """
    Sanitizza e converte le votazioni nella colonna di un dataframe in un formato numerico in base 100.
    """
    letters = {
        'A+': 100, 'A': 95, 'A-': 90,
        'B+': 85, 'B': 80, 'B-': 75,
        'C+': 70, 'C': 65, 'C-': 60,
        'D+': 55, 'D': 50, 'D-': 45,
        'F': 0
    }

    numeric_pattern = re.compile(
        format_patterns['numeric'], flags=re.IGNORECASE)
    alphabetic_pattern = re.compile(
        format_patterns['alphabetic'], flags=re.IGNORECASE)

    def convert_rating(row):
        rating = row[rating_column]
        review_type = row[review_type_column] if review_type_column else None

        if pd.isna(rating):
            match review_type:
                case 'Fresh': return 100.0
                case 'Rotten': return 0.0
                case _: return np.nan

        rating_str = str(rating).strip()

        try:
            numeric_match = numeric_pattern.match(rating_str)
            if numeric_match:
                groups = numeric_match.groupdict()
                value = float(groups['value'])
                of = float(groups['of']) if groups['of'] else None

                if of:
                    return (value / of) * 100 if of != 0 else 0
                else:
                    if base_denominator is not None:
                        return (value / base_denominator) * 100
                    return min(value, 100)

            alphabetic_match = alphabetic_pattern.match(rating_str)
            if alphabetic_match:
                cleaned = re.sub(r'\s+', '', rating_str).upper()
                return letters.get(cleaned, np.nan)

        except Exception as e:
            print(f"Errore conversione {rating_str}: {str(e)}")
            return np.nan

        return np.nan

    df[new_name] = df.apply(convert_rating, axis=1)
    return df


def sanitize_category(name: str) -> str:
    """
    Sanitizza il nome di una categoria di Oscar
    """
    if name:
        name = name.upper()  # Ignora le minuscole
        name = re.sub(r'\(.*?\)', '', name)  # Rimuove ciò che è tra parentesi, comprese le parentesi
        name = re.sub(r'[^A-Z0-9\s]', '', name)  # Rimuove i simboli speciali
        name = re.sub(r'\s+', ' ', name)  # Sostituisce sequenze di spazi con un singolo spazio
        name = name.strip()  # Rimuove eventuali spazi all'inizio e alla fine
    return name

def add_count_on_bars(ax):
    """
    Aggiunge un label alle barre di un grafico contenente il loro valore 
    """
    for p in ax.patches:
        ax.annotate(f'{int(p.get_height())}',(p.get_x() + p.get_width() / 2, p.get_height()),
                    ha='center', va='bottom', fontsize=9, color='black', xytext=(0,5),
                    textcoords='offset points')

def add_count_on_bars_float(ax):
    """
    Aggiunge un label alle barre di un grafico contenente il loro valore 
    """
    for p in ax.patches:
        value = f'{p.get_height():.2f}'

        ax.annotate(value,
                    (p.get_x() + p.get_width() / 2, p.get_height()),
                    ha='center', va='bottom',
                    fontsize=9, color='black',
                    xytext=(0,5), textcoords='offset points')