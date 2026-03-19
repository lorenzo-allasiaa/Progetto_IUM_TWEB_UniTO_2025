import os
import subprocess

print("Setup del progetto")
print("Segui le istruzioni e leggi i prompt attentamente prima di dare conferma")
print()

pg_username = input('Username database Postgres: ')
pg_password = input('Password database Postgres: ')

os.chdir(os.path.dirname(os.path.abspath(__file__)))

with open('./ExpressServer/.env', 'w') as env:
    env.writelines(['PORT=3000'])

with open('./MongoServer/.env', 'w') as env:
    env.writelines(['PORT=3001'])

with open('./PostgresServer/.env', 'w') as env:
    print(*[f'DB_USERNAME={pg_username}',
          f'DB_PASSWORD={pg_password}'], sep='\n', file=env)

with open('./IUM/dataanalysis/.env', 'w') as env:
    print(*[f'POSTGRES_USERNAME={pg_username}',
          f'POSTGRES_PASSWORD={pg_password}'], sep='\n', file=env)

with open('./IUM/dataimport/.env', 'w') as env:
    print(*[f'POSTGRES_USERNAME={pg_username}',
          f'POSTGRES_PASSWORD={pg_password}'], sep='\n', file=env)

print()
print("ATTENZIONE: I pacchetti verranno installati sul Python predefinito di sistema, non su un environment.")
print("Per installare i pacchetti manualmente, è disponibile il file 'requirements.txt' nella cartella IUM")
if input('Vuoi installare i requisiti in automatico con pip install? (Y/N) ').lower() == 'y':
    subprocess.run(['python', '-m', 'pip', 'install', '-r', './IUM/requirements.txt'])

print()
print("ATTENZIONE: Lo script python rimuoverà un eventuale db Postgres chiamato 'movie' e un eventuale db Mongo chiamato 'movie' prima di procedere con l'importazione.")
print("L'esecuzione dello script potrebbe durare fino a una decina di minuti")
if input('Vuoi lanciare lo script per la pulizia dei dati e il caricamento sui database? (Y/N) ').lower() == 'y':
    subprocess.run(['python', './IUM/dataimport/imp.py'])

print()
if input('Vuoi installare i pacchetti npm per i server NodeJS? (Y/N) ').lower() == 'y':
    subprocess.run(['npm', 'i'], cwd='./ExpressServer', shell=True)
    subprocess.run(['npm', 'i'], cwd='./MongoServer', shell=True)


print("Il progetto è pronto per essere eseguito")
