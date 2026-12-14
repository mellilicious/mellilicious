package at.ac.fhcampuswien.finance;

/**
 * Aufgabe 1, 2, 5 und 6: Abstrakte Basisklasse fuer alle Bankkonten.
 *
 * - "abstract": Von BankAccount selbst duerfen keine Instanzen erzeugt werden
 *   (new BankAccount() fuehrt zu einem Compilerfehler). Nur Subklassen wie
 *   SavingsAccount oder CheckingAccount koennen instanziert werden.
 * - "implements Comparable<BankAccount>": Konten koennen nach Kontostand
 *   sortiert werden (Aufgabe 6), z.B. mit Collections.sort(...).
 */
public abstract class BankAccount implements Comparable<BankAccount> {

    /** Aktueller Kontostand. private -> Subklassen greifen nur ueber Methoden zu (Kapselung). */
    private double balance;

    /**
     * Aufgabe 5: Ueberweisungsverhalten (Strategy Pattern).
     * protected -> Zugriff fuer die Klasse selbst, das Package und alle Subklassen.
     * Die Subklassen setzen im Konstruktor das passende Verhalten.
     */
    protected TransferBehaviour transferBehaviour;

    /**
     * Default-Konstruktor: Kontostand wird mit 0 initialisiert.
     *
     * Diskussion: Warum braucht es einen Default-Konstruktor?
     * Jeder Konstruktor einer Subklasse ruft (implizit oder explizit) zuerst
     * einen Konstruktor der Superklasse auf. Steht dort kein expliziter
     * super(...)-Aufruf, fuegt der Compiler automatisch super() ein. Gaebe es
     * dann nur BankAccount(double), wuerde das nicht kompilieren. So kann z.B.
     * SavingsAccount(double rate) ohne Ersteinlage erzeugt werden. Ausserdem
     * erwarten viele Frameworks (z.B. JPA, Serialisierung, Jackson) einen
     * parameterlosen Konstruktor.
     */
    public BankAccount() {
        this.balance = 0;
    }

    /**
     * Konstruktor mit Ersteinlage.
     *
     * @param initialDeposit Betrag, der als Anfangskontostand gesetzt wird
     */
    public BankAccount(double initialDeposit) {
        this.balance = initialDeposit;
    }

    /**
     * 2a: Zahlt einen Betrag auf das Konto ein (Kontostand wird erhoeht).
     *
     * @param amount einzuzahlender Betrag
     */
    public void deposit(double amount) {
        balance += amount;
    }

    /**
     * 2b: Hebt einen Betrag vom Konto ab (Kontostand wird verringert).
     *
     * @param amount abzuhebender Betrag
     */
    public void withdraw(double amount) {
        balance -= amount;
    }

    /**
     * 2c: Liefert den aktuellen Kontostand.
     * "final" -> darf in Subklassen nicht ueberschrieben werden.
     *
     * @return Kontostand
     */
    public final double getBalance() {
        return balance;
    }

    /**
     * 2d: Gebuehrenberechnung. "abstract" -> hat hier keinen Rumpf und MUSS
     * von jeder (nicht abstrakten) Subklasse implementiert werden ("Vereinbarung").
     */
    public abstract void calculateFees();

    /**
     * Aufgabe 5: Fuehrt eine Ueberweisung von diesem Konto auf "other" durch.
     * Die eigentliche Logik steckt im jeweiligen TransferBehaviour-Objekt
     * (RegularTransfer oder TransferNotSupported).
     * "final" -> darf in Subklassen nicht ueberschrieben werden.
     *
     * @param amount Ueberweisungsbetrag
     * @param other  Empfaengerkonto
     */
    public final void performTransfer(double amount, BankAccount other) {
        transferBehaviour.transfer(amount, this, other);
    }

    /**
     * Aufgabe 6: Vergleich zweier Konten anhand des Kontostands.
     * Rueckgabe: negativ  -> dieses Konto hat weniger Geld,
     *            0        -> gleich viel,
     *            positiv  -> dieses Konto hat mehr Geld.
     * Double.compare vermeidet Fehler, die beim Subtrahieren/Casten entstehen wuerden.
     */
    @Override
    public int compareTo(BankAccount other) {
        return Double.compare(this.balance, other.balance);
    }

    /**
     * 2e: Ausgabe im Format "Klassenname : Kontostand", z.B. "SavingsAccount : 2000.0".
     * getClass() liefert zur Laufzeit die tatsaechliche Klasse (z.B. SavingsAccount),
     * getSimpleName() gibt den Namen ohne Package zurueck.
     */
    @Override
    public String toString() {
        return getClass().getSimpleName() + " : " + balance;
    }
}
