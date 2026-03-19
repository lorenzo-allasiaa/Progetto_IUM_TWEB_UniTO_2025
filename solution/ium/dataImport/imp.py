import entities.lib.dataimport as di
import pymongo as mdb
import sys
import os
from enum import StrEnum
import subprocess
from psycopg2.extensions import ISOLATION_LEVEL_AUTOCOMMIT
from dotenv import load_dotenv
import asyncio

def create_postgres_db():
  """
  Crea il database PostgreSQL 'movie' per l'applicazione, rimuovendo l'evntuale database 'movie'
  già esistente.
  """
  connection = di.init_postgres_connection("postgres")
  connection.set_isolation_level(ISOLATION_LEVEL_AUTOCOMMIT)

  di.exec_query(connection, 
      """
      SELECT pg_terminate_backend(pid) 
      FROM pg_stat_activity 
      WHERE datname = 'movie';
      """
  )
  di.exec_query(connection, "DROP DATABASE IF EXISTS movie;")
  di.exec_query(connection, "CREATE DATABASE movie;")

  connection.close()


def create_mongo_db():
  """
  Elimina l'eventuale db 'movie' da mongo DB
  """
  client = mdb.MongoClient("mongodb://localhost:27017/")
  client.drop_database("movies")
  client.close()


class Entity(StrEnum):
  MOVIES = 'movies'
  ACTORS = 'actors'
  COUNTRIES = 'countries'
  CREWS = 'crews'
  GENRES = 'genres'
  LANGUAGES = 'languages'
  POSTERS = 'posters'
  RELEASES = 'releases'
  OSCARS = 'oscars'
  REVIEWS = 'reviews'
  STUDIOS = 'studios'
  THEMES = 'themes'

def run_notebook(entity: Entity):
  """
  Esegue il Jupiter Notebook relatico all'entità specificata.
  """
  subprocess.run(['python', '-m', 'jupyter', 'nbconvert', '--to', 'notebook', '--inplace', '--execute', f'./entities/{entity}.ipynb'], stdout=subprocess.DEVNULL, stderr=subprocess.STDOUT)
  print(f"Dati importati: {entity}.csv")


def add_indices():
  """
  Aggiunge gli indici alle tabelle per velocizzare le query.
  """
  connection = di.init_postgres_connection()
  
  di.exec_query(connection, "CREATE EXTENSION IF NOT EXISTS pg_trgm;")
  connection.commit()

  di.exec_query(connection, "CREATE INDEX ON actors USING gin(name gin_trgm_ops);")
  print("Indice su actors(name) ottimizzato per il pattern matching creato")

  di.exec_query(connection, "CREATE INDEX ON crews USING gin(name gin_trgm_ops);")
  print("Indice su crews(name) ottimizzato per il pattern matching creato")

  di.exec_query(connection, "CREATE INDEX ON movies USING gin(name gin_trgm_ops);")
  print("Indice su movies(name) ottimizzato per il pattern matching creato")

  di.exec_query(connection, "CREATE INDEX ON studios USING gin(name gin_trgm_ops);")
  print("Indice su studios(name) ottimizzato per il pattern matching creato")

  di.exec_query(connection, 
    """
    CREATE MATERIALIZED VIEW mv_actor_movie_counts AS
    SELECT name, COUNT(DISTINCT movie_id) AS num_movies
    FROM actors
    GROUP BY name;
    """
  )
  print("Materialized view su actor(name, COUNT(DISTINCT movie_id)) creata")

  connection.close()

def import_data():
  """
  Pulisce e importa i dati nei database.
  """
  asyncio.set_event_loop_policy(asyncio.WindowsSelectorEventLoopPolicy())
  os.chdir(os.path.dirname(os.path.abspath(__file__)))

  print("ATTENZIONE: Per facilitare l'esecuzione dei Jupiter Notebook, crea una cartella 'data' all'interno di dataimport e inserisci al suo interno tutti i file .csv relativi ai due dataset (principale e secondario)")
  input("Premi invio per continuare")

  create_postgres_db()
  create_mongo_db()

  for entity in Entity:
    run_notebook(entity)

  if input("Vuoi aggiungere gli indici alle tabelle di Postgres per velocizzare le query? (Y/N) ").lower() == 'y':
    add_indices()


if __name__ == '__main__':
  import_data()