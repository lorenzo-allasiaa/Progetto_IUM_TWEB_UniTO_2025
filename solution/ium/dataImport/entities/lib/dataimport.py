import os
import sys

import numpy as np
import pandas as pd
import psycopg2 as pg2
import pymongo as mdb

from dotenv import load_dotenv
from os import getenv
from psycopg2.errors import Error as Pg2Error
from psycopg2.extras import execute_values


def get_csv_path(name: str) -> str:
    """
    Tries to read the .csv file with the specified name from the `data` folder.
    If the file cannot be found, asks the user for the path.
    :param name: The name of the file (without .csv extension)
    :return: The path to the .csv file, which can then be loaded into a dataframe.
    """
    if not os.path.exists(csv_path := f"../data/{name}.csv") and \
        not os.path.exists(csv_path := f"./data/{name}.csv"):
        csv_path = input(f"Path di '{name}.csv': ")

    return csv_path


def init_postgres_connection(dbname="movie"):
    """
    Initializes the Postgres database connection.
    :param dbname: The name of the database to connect to (default is 'postgres').
    :return: The connection object.
    """
    assert load_dotenv("../.env") or load_dotenv("./.env")

    connection = pg2.connect(
        dbname=dbname,
        host="localhost",
        port=5432,
        user=getenv("POSTGRES_USERNAME"),
        password=getenv("POSTGRES_PASSWORD")
    )

    return connection


def exec_query(connection, query: str):
    """
    Execute the query in the Postgres database.
    :param connection: The connection object to the database.
    :param query: The SQL query.
    """
    cursor = None
    try:
        cursor = connection.cursor()
        cursor.execute(query)
        connection.commit()
    except Pg2Error as e:
        print(e, file=sys.stderr)
        connection.rollback()
        raise IOError()
    finally:
        if cursor:
            cursor.close()


def populate_table(connection, table_name: str, fields: list[str], df: pd.DataFrame):
    """
    Populates the database table from the specified dataframe.
    :param connection: The connection object.
    :param table_name: The name of the table.
    :param fields: The fields to insert into the table (order matters).
    :param df: The pandas dataframe from which to get the data.
    """
    query = f"INSERT INTO {table_name} ({str.join(',', fields)}) VALUES %s;"
    data = (tuple(x) for x in df.fillna(np.nan).replace([np.nan], [None])[fields].values)

    cursor = None
    try:
        cursor = connection.cursor()
        execute_values(cursor, query, data, page_size=10000)
        connection.commit()
    except Pg2Error as e:
        print(e, file=sys.stderr)
        connection.rollback()
        raise IOError()
    finally:
        if cursor:
            cursor.close()


def remove_duplicates(df: pd.DataFrame):
    """
    Removes duplicates from a pandas dataframe.
    :param df: The pandas dataframe.
    """
    print("Le righe duplicate sono: ", num_dp := df.duplicated().sum())

    if num_dp:
        df.drop_duplicates(inplace=True)
        print("Righe duplicate rimosse")


def print_null_columns(df: pd.DataFrame):
    """
    Prints the null columns name of a pandas dataframe.
    :param df: The pandas dataframe.
    """
    null_cols = df.columns[df.isnull().any()].tolist()
    if null_cols:
        print("Le colonne con valori null sono:", end=' ')
        print(*null_cols, sep=', ')
    else:
        print("Non ci sono colonne con valori nulli")


def is_candidate_key(df: pd.DataFrame, fields: list[str]) -> bool:
    """
    Checks whether the specified fields in the pandas dataframe are a candidate key.
    :param df: The pandas dataframe.
    :param fields: The fields to check.
    """
    if df[fields].isnull().any().any():
        return False

    return not df.duplicated(subset=fields).any()


def print_shape(df: pd.DataFrame):
    """
    Prints the shape of a dataframe.
    :param df: The pandas dataframe
    """
    shape = df.shape
    print(f"Ci sono {shape[0]} record, specificati in {shape[1]} colonne")


def get_mongodb():
    """
    Connects to the MongoDB movie database and returns it.
    """
    client = mdb.MongoClient("mongodb://localhost:27017/")
    return client["movie"]