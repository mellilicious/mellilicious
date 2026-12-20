---
title: "Wahr-oder-Falsch-Fragebogen"
subtitle: "125 Aussagen zu allen Kapiteln – mit Lösungen und Erklärungen"
---

> Kreuze bei jeder Aussage **W** (wahr) oder **F** (falsch) an. Die Lösungen mit Erklärung stehen ab Seite „Lösungen“. Eine interaktive Version zum Durchklicken ist `07_Wahr_Falsch_Quiz.html`.

## Grundlagen

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 1 | Java-Quellcode wird von `javac` in Bytecode (.class) übersetzt. | ☐ | ☐ |
| 2 | Die JVM benötigt keinen Bytecode, sie führt `.java`-Dateien direkt als Maschinencode aus. | ☐ | ☐ |
| 3 | Der JIT-Compiler übersetzt häufig ausgeführten Bytecode in nativen Maschinencode. | ☐ | ☐ |
| 4 | Java ist eine dynamisch typisierte Sprache. | ☐ | ☐ |
| 5 | Eine `public` Klasse muss in einer Datei mit demselben Namen stehen. | ☐ | ☐ |
| 6 | Ein Bezeichner (Variablenname) darf mit einer Ziffer beginnen. | ☐ | ☐ |
| 7 | Java ist case-sensitive: `counter` und `Counter` sind verschiedene Namen. | ☐ | ☐ |
| 8 | Ein `int` belegt 32 Bit. | ☐ | ☐ |
| 9 | `String` ist ein primitiver Datentyp. | ☐ | ☐ |
| 10 | Der Ausdruck `7 / 2` ergibt in Java `3.5`. | ☐ | ☐ |
| 11 | Der Ausdruck `4 + 2 / 3 - 1` ergibt `3`. | ☐ | ☐ |
| 12 | Die Zuweisung eines `int`-Wertes an eine `byte`-Variable erfordert einen expliziten Cast. | ☐ | ☐ |
| 13 | `final int X = 5; X = 6;` kompiliert ohne Fehler. | ☐ | ☐ |
| 14 | Strings sollte man mit `equals()` statt mit `==` vergleichen. | ☐ | ☐ |
| 15 | Fehlt in einem `switch` das `break`, werden die folgenden `case`-Blöcke ebenfalls ausgeführt. | ☐ | ☐ |
| 16 | In einem `case` darf eine Bedingung wie `case x > 5:` stehen. | ☐ | ☐ |
| 17 | `"" + 1 + 2` ergibt den String `"12"`. | ☐ | ☐ |

## Schleifen & Methoden

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 18 | Eine `while`-Schleife wird mindestens einmal durchlaufen. | ☐ | ☐ |
| 19 | `continue` beendet die Schleife sofort. | ☐ | ☐ |
| 20 | `break` in einer inneren Schleife beendet auch die äußere Schleife. | ☐ | ☐ |
| 21 | Die Schleife `for (int i = 1; i != 50; i += 2)` terminiert. | ☐ | ☐ |
| 22 | Der Rückgabetyp gehört zur Signatur einer Methode. | ☐ | ☐ |
| 23 | Java übergibt Argumente immer per Wert (pass-by-value). | ☐ | ☐ |
| 24 | Ändert eine Methode ein Element eines übergebenen Arrays, sieht der Aufrufer die Änderung. | ☐ | ☐ |
| 25 | Eine Methode kann mehrere `return`-Anweisungen haben. | ☐ | ☐ |
| 26 | Eine lokale Variable ist auch in anderen Methoden derselben Klasse sichtbar. | ☐ | ☐ |

## Arrays

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 27 | Die Länge eines Arrays kann nach der Erzeugung verändert werden. | ☐ | ☐ |
| 28 | Der letzte gültige Index eines Arrays der Länge n ist n. | ☐ | ☐ |
| 29 | `new int[5]` erzeugt ein Array mit fünf Nullen. | ☐ | ☐ |
| 30 | Die Länge eines Arrays erhält man mit `arr.length()`. | ☐ | ☐ |
| 31 | `System.out.println(arr)` gibt die Elemente eines Arrays aus. | ☐ | ☐ |
| 32 | Ein zweidimensionales Array ist ein Array von Arrays. | ☐ | ☐ |

## OOP Grundlagen

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 33 | Eine Klasse ist ein Bauplan, ein Objekt eine Instanz davon. | ☐ | ☐ |
| 34 | Ein Konstruktor hat denselben Namen wie die Klasse und keinen Rückgabetyp. | ☐ | ☐ |
| 35 | Definiert man einen Konstruktor mit Parametern, gibt es weiterhin den parameterlosen Default-Konstruktor. | ☐ | ☐ |
| 36 | Mit `this(...)` ruft man einen anderen Konstruktor derselben Klasse auf. | ☐ | ☐ |
| 37 | In einer `static`-Methode kann man `this` verwenden. | ☐ | ☐ |
| 38 | Eine `static`-Variable wird von allen Objekten einer Klasse geteilt. | ☐ | ☐ |
| 39 | Eine statische Methode kann direkt auf Instanzvariablen zugreifen. | ☐ | ☐ |
| 40 | `==` prüft bei Referenzvariablen, ob beide auf dasselbe Objekt zeigen. | ☐ | ☐ |
| 41 | Die Standardimplementierung von `equals()` aus `Object` vergleicht die Inhalte der Felder. | ☐ | ☐ |
| 42 | Wer `equals()` überschreibt, sollte auch `hashCode()` überschreiben. | ☐ | ☐ |
| 43 | Ein Methodenaufruf auf einer `null`-Referenz führt zu einer `NullPointerException`. | ☐ | ☐ |
| 44 | `clone()` erstellt standardmäßig eine tiefe Kopie (deep copy). | ☐ | ☐ |
| 45 | Instanzvariablen ohne Zuweisung haben Standardwerte (0, false, null). | ☐ | ☐ |
| 46 | Kapselung bedeutet, Instanzvariablen `private` zu machen und den Zugriff über Methoden zu steuern. | ☐ | ☐ |

## Modifier

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 47 | `private` Member sind nur innerhalb der eigenen Klasse sichtbar. | ☐ | ☐ |
| 48 | `protected` Member sind in allen Klassen desselben Packages sichtbar. | ☐ | ☐ |
| 49 | Eine Methode ohne Zugriffsmodifier ist in einer Subklasse aus einem anderen Package sichtbar. | ☐ | ☐ |
| 50 | `at.fh.app` und `at.fh.app.graph` gelten in Java als dasselbe Package. | ☐ | ☐ |
| 51 | `final` vor einer Methode macht sie für andere Klassen unsichtbar. | ☐ | ☐ |
| 52 | Eine `final`-Klasse kann nicht erweitert werden. | ☐ | ☐ |
| 53 | Eine Top-Level-Klasse darf `private` deklariert werden. | ☐ | ☐ |

## Vererbung & Polymorphie

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 54 | Java unterstützt Mehrfachvererbung bei Klassen. | ☐ | ☐ |
| 55 | Eine Klasse kann mehrere Subklassen haben. | ☐ | ☐ |
| 56 | Konstruktoren werden an Subklassen vererbt. | ☐ | ☐ |
| 57 | `super(...)` muss die erste Anweisung im Konstruktor sein. | ☐ | ☐ |
| 58 | `this(...)` und `super(...)` können im selben Konstruktor stehen. | ☐ | ☐ |
| 59 | Eine überschreibende Methode darf eine restriktivere Sichtbarkeit haben (z. B. `public` → `protected`). | ☐ | ☐ |
| 60 | `final`-Methoden können nicht überschrieben werden. | ☐ | ☐ |
| 61 | Statische Methoden können überschrieben werden. | ☐ | ☐ |
| 62 | Beim Überschreiben darf der Rückgabetyp ein Subtyp sein. | ☐ | ☐ |
| 63 | Überladene Methoden unterscheiden sich in ihrer Parameterliste. | ☐ | ☐ |
| 64 | Bei überschriebenen Methoden entscheidet der Referenztyp, welche Implementierung läuft. | ☐ | ☐ |
| 65 | Welche Methoden man aufrufen darf, prüft der Compiler anhand des Referenztyps. | ☐ | ☐ |
| 66 | Instanzvariablen verhalten sich polymorph wie Methoden. | ☐ | ☐ |
| 67 | Jede Klasse erbt direkt oder indirekt von `Object`. | ☐ | ☐ |
| 68 | Die Annotation `@Override` ist beim Überschreiben Pflicht. | ☐ | ☐ |
| 69 | `Animal a = new Cat();` ist gültig, wenn `Cat` von `Animal` erbt. | ☐ | ☐ |
| 70 | `Cat c = new Animal();` ist gültig, wenn `Cat` von `Animal` erbt. | ☐ | ☐ |
| 71 | Static Binding wird bei `private`, `static` und `final` Methoden verwendet. | ☐ | ☐ |

## Abstrakte Klassen & Interfaces

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 72 | Von einer abstrakten Klasse kann man mit `new` Objekte erzeugen. | ☐ | ☐ |
| 73 | Eine abstrakte Klasse darf konkrete (ausprogrammierte) Methoden enthalten. | ☐ | ☐ |
| 74 | Eine abstrakte Methode hat keinen Methodenrumpf und endet mit `;`. | ☐ | ☐ |
| 75 | Eine Klasse mit einer abstrakten Methode muss selbst abstrakt sein. | ☐ | ☐ |
| 76 | Eine Klasse kann mehrere Interfaces implementieren. | ☐ | ☐ |
| 77 | Ein Interface kann mehrere Interfaces erweitern. | ☐ | ☐ |
| 78 | Ein Interface implementiert ein anderes Interface mit `implements`. | ☐ | ☐ |
| 79 | Variablen in Interfaces sind implizit `public static final`. | ☐ | ☐ |
| 80 | Interfaces können seit Java 8 `default`-Methoden mit Implementierung enthalten. | ☐ | ☐ |
| 81 | Eine Methode in einem Interface kann `final` deklariert werden. | ☐ | ☐ |
| 82 | Ein Interface kann einen Konstruktor besitzen. | ☐ | ☐ |
| 83 | Das Diamond-Problem kann bei Java-Klassen nicht auftreten. | ☐ | ☐ |
| 84 | Ein Marker-Interface wie `Serializable` enthält keine Methoden. | ☐ | ☐ |
| 85 | Eine Variable vom Interface-Typ kann Objekte aller implementierenden Klassen referenzieren. | ☐ | ☐ |
| 86 | Eine abstrakte Klasse muss mindestens eine abstrakte Methode besitzen. | ☐ | ☐ |

## Generics & Sonstiges

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 87 | Bei einer generischen Methode steht der Typparameter `<T>` vor dem Rückgabetyp. | ☐ | ☐ |
| 88 | Bei `<T extends Comparable<T>>` darf `T` auch eine Klasse sein, die `Comparable` nur implementiert. | ☐ | ☐ |
| 89 | Autoboxing wandelt `int` automatisch in `Integer` um. | ☐ | ☐ |
| 90 | Ein Lambda-Ausdruck kann für jedes Interface verwendet werden, auch wenn es mehrere abstrakte Methoden hat. | ☐ | ☐ |
| 91 | Eine anonyme Klasse wird gleichzeitig deklariert und instanziiert. | ☐ | ☐ |
| 92 | Eine nicht-statische innere Klasse braucht ein Objekt der äußeren Klasse. | ☐ | ☐ |
| 93 | Ein `static`-Block wird bei jeder Objekterzeugung ausgeführt. | ☐ | ☐ |

## Collections

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 94 | Eine `List` erlaubt doppelte Elemente. | ☐ | ☐ |
| 95 | Ein `Set` erlaubt doppelte Elemente. | ☐ | ☐ |
| 96 | `Map` ist ein Subinterface von `Collection`. | ☐ | ☐ |
| 97 | In einer `Map` dürfen Werte mehrfach vorkommen, Schlüssel aber nicht. | ☐ | ☐ |
| 98 | `HashSet` behält die Einfügereihenfolge bei. | ☐ | ☐ |
| 99 | `TreeSet` hält seine Elemente sortiert. | ☐ | ☐ |
| 100 | Collections können primitive `int`-Werte ohne Wrapper speichern. | ☐ | ☐ |
| 101 | `Comparable` definiert die Methode `compareTo`, `Comparator` die Methode `compare`. | ☐ | ☐ |
| 102 | `Collections.sort(list)` funktioniert nur, wenn die Elemente `Comparable` implementieren. | ☐ | ☐ |
| 103 | `ArrayList` ist ein Interface. | ☐ | ☐ |
| 104 | `map.get(key)` liefert `null`, wenn der Schlüssel nicht existiert. | ☐ | ☐ |

## Exceptions & Dateien

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 105 | `IOException` ist eine unchecked Exception. | ☐ | ☐ |
| 106 | `NullPointerException` ist eine `RuntimeException`. | ☐ | ☐ |
| 107 | Alle Exceptions erben von `Throwable`. | ☐ | ☐ |
| 108 | Ein `finally`-Block wird nur ausgeführt, wenn keine Exception auftritt. | ☐ | ☐ |
| 109 | Bei try-with-resources werden die Ressourcen automatisch geschlossen. | ☐ | ☐ |
| 110 | Eigene checked Exceptions erstellt man, indem man `Exception` erweitert. | ☐ | ☐ |
| 111 | `10 / 0` mit `int`-Werten wirft eine `ArithmeticException`. | ☐ | ☐ |
| 112 | Damit ein Objekt serialisiert werden kann, muss seine Klasse `Serializable` implementieren. | ☐ | ☐ |

## Git

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 113 | Git ist ein zentrales Versionskontrollsystem, das ohne Server nicht arbeiten kann. | ☐ | ☐ |
| 114 | Ein Commit speichert einen Snapshot und verweist auf seinen Vorgänger (Parent). | ☐ | ☐ |
| 115 | `git push` lädt Änderungen vom Remote-Repository herunter. | ☐ | ☐ |
| 116 | Die drei Zustände in Git sind modified, staged und committed. | ☐ | ☐ |
| 117 | Ein Branch ist eine vollständige Kopie aller Projektdateien. | ☐ | ☐ |
| 118 | `HEAD` zeigt auf den aktuell ausgecheckten Branch. | ☐ | ☐ |
| 119 | Bei einem Three-way Merge entsteht ein Merge-Commit mit zwei Parents. | ☐ | ☐ |
| 120 | In `.gitignore` stehen Dateien, die Git nicht versionieren soll. | ☐ | ☐ |

## JavaFX

| Nr. | Aussage | W | F |
|:--:|:------------------------------------------------------------------|:--:|:--:|
| 121 | Jede JavaFX-Anwendung hat mindestens eine Stage. | ☐ | ☐ |
| 122 | Der Scene Graph ist eine Baumstruktur aus Nodes. | ☐ | ☐ |
| 123 | In FXML-Dateien wird die Programmlogik (Event-Verarbeitung) implementiert. | ☐ | ☐ |
| 124 | Die Startklasse einer JavaFX-App erweitert `Application` und überschreibt `start(Stage)`. | ☐ | ☐ |
| 125 | `VBox` ordnet Elemente horizontal nebeneinander an. | ☐ | ☐ |

<div class="pb"></div>

# Lösungen

## Grundlagen

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 1 | **wahr** | Der Compiler `javac` erzeugt plattformunabhängigen Bytecode, den die JVM ausführt. |
| 2 | **falsch** | Die JVM führt **Bytecode** aus (interpretiert bzw. JIT-kompiliert). `.java` muss vorher mit `javac` übersetzt werden. |
| 3 | **wahr** | Just-in-Time: Häufig genutzter Code wird zur Laufzeit in schnellen Maschinencode übersetzt. |
| 4 | **falsch** | Java ist **statisch** typisiert: Jeder Variablentyp steht zur Kompilierzeit fest (dynamisch wären z. B. Python, JavaScript). |
| 5 | **wahr** | `public class HelloWorld` muss in `HelloWorld.java` liegen. |
| 6 | **falsch** | Bezeichner bestehen aus Buchstaben, Ziffern, `_`/`$`, dürfen aber **nicht mit einer Ziffer beginnen** und keine Schlüsselwörter sein. |
| 7 | **wahr** | Groß-/Kleinschreibung wird unterschieden. |
| 8 | **wahr** | byte 8, short 16, int 32, long 64 Bit. |
| 9 | **falsch** | `String` ist eine **Klasse**, also ein Referenztyp. Primitiv sind byte, short, int, long, float, double, char, boolean. |
| 10 | **falsch** | Beide Operanden sind `int` → **Ganzzahldivision**: Ergebnis `3`. Für 3.5: `7 / 2.0`. |
| 11 | **wahr** | Punkt vor Strich und Ganzzahldivision: `2 / 3 = 0`, also `4 + 0 - 1 = 3`. |
| 12 | **wahr** | Von groß nach klein kann Information verloren gehen → `(byte) x`. Von klein nach groß geht es implizit. |
| 13 | **falsch** | Eine `final`-Variable kann nur **einmal** zugewiesen werden. |
| 14 | **wahr** | `==` vergleicht Referenzen, `equals()` den Inhalt. |
| 15 | **wahr** | Das nennt man **Fall-through**. |
| 16 | **falsch** | `case` erwartet einen **konstanten Einzelwert**, keine Vergleiche. |
| 17 | **wahr** | Auswertung von links: `"" + 1` → `"1"`, dann `"1" + 2` → `"12"`. |

## Schleifen & Methoden

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 18 | **falsch** | `while` prüft die Bedingung **vorher** (0..n Durchläufe). Mindestens einmal läuft nur `do-while`. |
| 19 | **falsch** | `continue` überspringt nur den **Rest des aktuellen Durchlaufs**. Beenden tut `break`. |
| 20 | **falsch** | `break` und `continue` betreffen nur die **innerste** Schleife. |
| 21 | **falsch** | i ist immer ungerade (1, 3, 5, …) und wird nie 50 → Endlosschleife. |
| 22 | **falsch** | Die Signatur besteht aus **Name + Parameterliste**. Zwei Methoden, die sich nur im Rückgabetyp unterscheiden, sind nicht erlaubt. |
| 23 | **wahr** | Es wird stets eine Kopie übergeben. Bei Objekten ist das eine Kopie der **Referenz**. |
| 24 | **wahr** | Die kopierte Referenz zeigt auf **dasselbe** Array im Heap. |
| 25 | **wahr** | Z. B. eine im `if`- und eine im `else`-Zweig; `return` beendet die Methode sofort. |
| 26 | **falsch** | Lokale Variablen gelten nur in ihrem Block bzw. ihrer Methode (**Scope**). |

## Arrays

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 27 | **falsch** | Arrays haben eine **feste Länge**. Für variable Größen nimmt man `ArrayList`. |
| 28 | **falsch** | Indizes laufen von **0 bis n − 1**. `arr[n]` → `ArrayIndexOutOfBoundsException`. |
| 29 | **wahr** | Array-Elemente bekommen Standardwerte: 0, false, null … |
| 30 | **falsch** | Bei Arrays ist es das Attribut `arr.length` (ohne Klammern). `length()` ist die Methode von `String`. |
| 31 | **falsch** | Ausgegeben wird nur Typ@Hashcode (z. B. `[I@76ed5528`). Für die Inhalte: `Arrays.toString(arr)`. |
| 32 | **wahr** | `int[][] m`: jedes Element `m[i]` ist selbst ein `int[]`. |

## OOP Grundlagen

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 33 | **wahr** | Die Klasse beschreibt Zustand (Instanzvariablen) und Verhalten (Methoden), das Objekt hat konkrete Werte. |
| 34 | **wahr** | Auch nicht `void`. |
| 35 | **falsch** | Der Default-Konstruktor wird **nur** erzeugt, wenn gar kein Konstruktor existiert. `new Cat()` wäre dann ein Fehler. |
| 36 | **wahr** | Muss die erste Anweisung im Konstruktor sein. |
| 37 | **falsch** | Eine statische Methode gehört zur Klasse und hat kein aktuelles Objekt. |
| 38 | **wahr** | Es gibt genau **eine** Kopie pro Klasse, z. B. für einen Objektzähler. |
| 39 | **falsch** | Ohne Objekt weiß sie nicht, *wessen* Instanzvariable gemeint ist. |
| 40 | **wahr** | Inhaltliche Gleichheit prüft `equals()`. |
| 41 | **falsch** | Standardmäßig vergleicht `equals()` nur die **Referenzen** (wie `==`). Für Inhaltsvergleich muss man es überschreiben. |
| 42 | **wahr** | Gleiche Objekte müssen gleiche Hashcodes haben, sonst funktionieren HashSet/HashMap nicht richtig. |
| 43 | **wahr** | Es gibt kein Objekt, auf dem die Methode laufen könnte. |
| 44 | **falsch** | Standard ist eine **flache Kopie**: referenzierte Objekte werden geteilt, nicht kopiert. |
| 45 | **wahr** | Im Gegensatz zu lokalen Variablen. |
| 46 | **wahr** | Getter/Setter können z. B. ungültige Werte abweisen. |

## Modifier

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 47 | **wahr** | Nicht einmal Subklassen sehen sie. |
| 48 | **wahr** | `protected` = Package **plus** Subklassen in anderen Packages. |
| 49 | **falsch** | Ohne Modifier = **package-private**: nur im selben Package sichtbar, Vererbung hilft nicht. |
| 50 | **falsch** | Unterpackages sind eigenständige Packages ohne besondere Zugriffsrechte. |
| 51 | **falsch** | `final` verhindert nur das **Überschreiben**, mit Sichtbarkeit hat es nichts zu tun. |
| 52 | **wahr** | Beispiel: `String`. |
| 53 | **falsch** | Top-Level-Klassen nur `public` oder package-private; innere Klassen dürfen `private` sein. |

## Vererbung & Polymorphie

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 54 | **falsch** | Eine Klasse hat genau **eine** direkte Superklasse (Vermeidung des Diamond-Problems). |
| 55 | **wahr** | Beschränkt ist nur die Anzahl der Superklassen. |
| 56 | **falsch** | Konstruktoren werden **nicht** vererbt, sondern mit `super(...)` aufgerufen. |
| 57 | **wahr** | Der Superklassen-Teil des Objekts wird zuerst aufgebaut. |
| 58 | **falsch** | Beide müssten die erste Anweisung sein, das ist unmöglich. |
| 59 | **falsch** | Die Sichtbarkeit darf nur gleich bleiben oder **weiter** werden. |
| 60 | **wahr** | Dafür ist `final` bei Methoden da. |
| 61 | **falsch** | Sie werden nur **versteckt** (Method Hiding); die Auswahl erfolgt zur Kompilierzeit. |
| 62 | **wahr** | **Kovarianter Rückgabetyp**. |
| 63 | **wahr** | Anzahl, Typen oder Reihenfolge der Parameter. |
| 64 | **falsch** | Es entscheidet der **Objekttyp** zur Laufzeit (dynamic binding). |
| 65 | **wahr** | `Car c = new Taxi(); c.setOnDuty(true);` → Fehler, `Car` kennt die Methode nicht. |
| 66 | **falsch** | Felder werden über den **Referenztyp** aufgelöst (Field Hiding). |
| 67 | **wahr** | Ohne `extends` gilt implizit `extends Object`. |
| 68 | **falsch** | Sie ist optional, aber **empfohlen**: Der Compiler meldet dann Fehler, wenn man versehentlich überlädt. |
| 69 | **wahr** | Ein Subklassen-Objekt darf in eine Superklassen-Variable (IS-A). |
| 70 | **falsch** | Nicht jedes Animal ist eine Cat. Die Richtung ist nur Subtyp → Obertyp. |
| 71 | **wahr** | Diese können nicht überschrieben werden, daher steht der Aufruf zur Kompilierzeit fest. |

## Abstrakte Klassen & Interfaces

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 72 | **falsch** | Abstrakte Klassen sind nicht instanziierbar. |
| 73 | **wahr** | Man kann abstrakte und konkrete Methoden mischen. |
| 74 | **wahr** | `public abstract void jump();` |
| 75 | **wahr** | Sonst könnte man ein Objekt mit einer Methode ohne Code erzeugen. |
| 76 | **wahr** | `class Dwarf extends NPC implements Trader, Comparable<Dwarf>`. |
| 77 | **wahr** | `interface C extends A, B`. |
| 78 | **falsch** | Interfaces **erweitern** Interfaces mit `extends`. |
| 79 | **wahr** | Interfaces enthalten nur Konstanten, keinen Objektzustand. |
| 80 | **wahr** | So kann man Interfaces erweitern, ohne bestehende Klassen zu brechen. |
| 81 | **falsch** | Interface-Methoden sollen implementiert werden; `final` ist dort verboten. |
| 82 | **falsch** | Interfaces werden nie instanziiert. |
| 83 | **wahr** | Klassen haben nur eine Superklasse. Bei kollidierenden `default`-Methoden muss die Klasse überschreiben. |
| 84 | **wahr** | Es gibt der Klasse nur einen zusätzlichen Typ (Tagging). |
| 85 | **wahr** | `Trader t = new Shop();` und `t = new Dwarf("Gimli");` gehen beide. |
| 86 | **falsch** | Man kann eine Klasse auch nur `abstract` machen, um Instanziierung zu verhindern. |

## Generics & Sonstiges

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 87 | **wahr** | `public static <T> T first(T[] a)`. |
| 88 | **wahr** | Bei Typparametern steht `extends` für „erweitert **oder implementiert**“. |
| 89 | **wahr** | Unboxing ist der umgekehrte Weg. |
| 90 | **falsch** | Nur für **funktionale Interfaces** mit genau einer abstrakten Methode. |
| 91 | **wahr** | Z. B. `new EventHandler<ActionEvent>() { ... }`. |
| 92 | **wahr** | Erzeugung mit `outer.new Inner()`; Zugriff auf alle Felder des äußeren Objekts. |
| 93 | **falsch** | Er läuft **einmal**, wenn die Klasse geladen wird. |

## Collections

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 94 | **wahr** | Reihenfolge zählt, Duplikate sind erlaubt. |
| 95 | **falsch** | Ein Set garantiert Eindeutigkeit. |
| 96 | **falsch** | `Map` bildet eine eigene Hierarchie (Schlüssel → Wert). |
| 97 | **wahr** | `put` mit vorhandenem Schlüssel überschreibt den alten Wert. |
| 98 | **falsch** | Dafür gibt es `LinkedHashSet`; `TreeSet` sortiert. |
| 99 | **wahr** | Natürliche Ordnung oder Comparator. |
| 100 | **falsch** | Nur Objekte → `List<Integer>`; Autoboxing erledigt die Umwandlung. |
| 101 | **wahr** | `compareTo(T o)` in der Klasse selbst, `compare(T a, T b)` in einer separaten Vergleichsklasse. |
| 102 | **wahr** | Sonst gibt es keine natürliche Ordnung → Compilerfehler. |
| 103 | **falsch** | `ArrayList` ist eine Klasse, die das Interface `List` implementiert. |
| 104 | **wahr** | Wie im Wörterbuch-Beispiel: `numbers.get("Three")` → `null`. |

## Exceptions & Dateien

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 105 | **falsch** | `IOException` ist **checked**: fangen oder mit `throws` deklarieren. |
| 106 | **wahr** | Daher unchecked. |
| 107 | **wahr** | `Throwable` → `Error` und `Exception` → `RuntimeException` … |
| 108 | **falsch** | `finally` läuft **immer**, mit oder ohne Exception, sogar nach `return`. |
| 109 | **wahr** | Auch wenn eine Exception auftritt. |
| 110 | **wahr** | `class MyException extends Exception`. |
| 111 | **wahr** | Mit `double` käme dagegen `Infinity` heraus. |
| 112 | **wahr** | Marker-Interface aus `java.io`. |

## Git

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 113 | **falsch** | Git ist **verteilt**: komplette Historie lokal, fast alles geht offline. |
| 114 | **wahr** | Dazu kommt ein SHA-1-Hash für die Integrität. |
| 115 | **falsch** | `push` lädt **hoch**, `pull` lädt **herunter**. |
| 116 | **wahr** | Ändern → `git add` (staged) → `git commit` (committed). |
| 117 | **falsch** | Ein Branch ist nur ein beweglicher **Zeiger** auf einen Commit. |
| 118 | **wahr** | So weiß Git, wo der nächste Commit angehängt wird. |
| 119 | **wahr** | Beim Fast-forward wird dagegen nur der Zeiger verschoben. |
| 120 | **wahr** | Z. B. `target/`, IDE-Dateien, Logs, Secrets. |

## JavaFX

| Nr. | Lösung | Erklärung |
|:--:|:-----:|:-------------------------------------------------------------|
| 121 | **wahr** | Die primäre Stage wird an `start(Stage)` übergeben. |
| 122 | **wahr** | Layout-Panes enthalten weitere Nodes als Kinder. |
| 123 | **falsch** | FXML beschreibt die **Oberfläche**; die Logik steht im **Controller**. |
| 124 | **wahr** | `main` ruft `launch()` auf. |
| 125 | **falsch** | `VBox` = vertikal, `HBox` = horizontal. |
