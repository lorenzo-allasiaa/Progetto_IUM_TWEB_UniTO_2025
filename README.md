# ium-tweb

## Requisiti

Per poter eseguire tutto il codice sono necessari i seguenti software:
+ `Node.JS` con versione minima 22
+ `Java` con versione minima 17
+ `Python` con versione minima 3.13
+ `PostgreSQL`
+ `MongoDB`

Prima di eseguire il codice è necessario installare i pacchetti necessari con *pip*, *gradle* e *npm*, impostare le variabili d'ambiente, pulire i dati e inserirli nei database: a tal proposito, viene fornito il file `setup.py` che, se eseguito con Python, procederà ad effettuare in autonomia tali operazioni.

## Esecuzione

Dopo aver eseguito il file di setup, è possibile eseguire il file `start.py` per lanciare i vari server e aprire il browser sulla [Pagina Principale](http://localhost:3000) della web app.

## Documentazione Swagger

Per accedere alla documentazione Swagger è possibile visitare gli url:
+ [`http://localhost:3000/api-docs`](http://localhost:3000/api-docs) per *ExpressServer*;
+ [`http://localhost:3001/api-docs`](http://localhost:3001/api-docs) per *MongoServer*;
+ [`http://localhost:8080/swagger-ui/index.html`](http://localhost:8080/swagger-ui/index.html) per *PostgresServer*.