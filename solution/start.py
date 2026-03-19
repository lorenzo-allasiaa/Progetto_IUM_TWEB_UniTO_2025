import sys
import subprocess as sp
from time import sleep
import webbrowser
import os


def run_process(proc, cwd):
    if sys.platform == 'win32':
        sp.Popen(['start', 'cmd', '/k', proc], shell=True, cwd=cwd)
    elif sys.platform in ('darwin', 'linux'):
        sp.Popen(["gnome-terminal", "--", "bash",
                 "-c", proc], shell=True, cwd=cwd)


os.chdir(os.path.dirname(os.path.abspath(__file__)))

run_process("gradlew.bat bootRun", "./PostgresServer")
run_process("npm run start", "./MongoServer")
run_process("npm run start", "./ExpressServer")

print("ATTENZIONE: Assicurati che tutti i server siano in running prima di aprire il browser")
if input("Vuoi aprire il browser? (Y/N) ").lower() == 'y':
    webbrowser.open("http://localhost:3000")
