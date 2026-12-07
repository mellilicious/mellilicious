#!/usr/bin/env python3
"""Operating Systems Exercise 3 - Section 1: File handles and file descriptors."""
import os
import time
from datetime import datetime

# Absoluter Pfad des Script-Ordners -> funktioniert auch unter cron (Section 2)
BASE_DIR = os.path.dirname(os.path.abspath(__file__))


def actual_timestamp():
    return datetime.now().strftime("%Y-%m-%d %H:%M:%S")


def write_to_file(filename):
    path = os.path.join(BASE_DIR, filename)
    # OPEN: einmal vor der Schleife, Modus "w" = write (Datei wird geleert/truncated)
    with open(path, "w") as f:
        print(f"[open ] {filename} mode=w fd={f.fileno()}")
        for i in range(0, 26):                       # 0 bis 25 inklusive
            line = f"Write Line: {i} {actual_timestamp()}"
            print(line)
            f.write(line + "\n")
            f.flush()                                # Python-Puffer -> Kernel
            time.sleep(1)
    # CLOSE: automatisch beim Verlassen des with-Blocks
    print(f"[close] {filename}")


def append_to_file(filename):
    path = os.path.join(BASE_DIR, filename)
    # OPEN: Modus "a" = append (Inhalt bleibt, neue Zeilen ans Ende)
    with open(path, "a") as f:
        print(f"[open ] {filename} mode=a fd={f.fileno()}")
        for i in range(0, 26):
            line = f"Append Line: {i} {actual_timestamp()}"
            print(line)
            f.write(line + "\n")
            f.flush()
            time.sleep(1)
    print(f"[close] {filename}")


def read_from_file(filename):
    path = os.path.join(BASE_DIR, filename)
    # OPEN: Modus "r" = read only
    with open(path, "r") as f:
        print(f"[open ] {filename} mode=r fd={f.fileno()}")
        for line in f:                               # Zeile für Zeile, in Reihenfolge
            print(line.rstrip("\n"))
            time.sleep(1)
    print(f"[close] {filename}")


if __name__ == "__main__":
    print(f"PID: {os.getpid()}", flush=True)
    write_to_file("file1.txt")
    append_to_file("file2.txt")
    read_from_file("file1.txt")
    read_from_file("file2.txt")
