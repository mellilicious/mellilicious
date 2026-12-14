package at.ac.fhcampuswien.finance;

/**
 * Aufgabe 4: Gehaltskonto. Erbt von BankAccount, zaehlt Transaktionen und
 * verrechnet am Monatsende Gebuehren fuer Transaktionen ueber dem Freikontingent.
 */
public class CheckingAccount extends BankAccount {

    /*
     * Konstanten: "static" -> gehoeren der Klasse, nicht dem einzelnen Objekt;
     *             "final"  -> Wert ist unveraenderlich.
     *
     * Diskussion: Warum macht es weniger Sinn, die Konstanten den Objekten zuzuordnen?
     * Der Wert ist fuer alle Gehaltskonten gleich und aendert sich nie. Waere die
     * Konstante nicht static, haette jedes Objekt eine eigene (identische) Kopie
     * -> unnoetiger Speicherverbrauch und keine "eine Quelle der Wahrheit".
     * Ausserdem kann man static-Konstanten ohne Objekt verwenden
     * (CheckingAccount.TRANSACTION_COST).
     */

    /** Anzahl der im Monat inkludierten (kostenlosen) Transaktionen. */
    private static final int TRANSACTION_CREDITS = 5;

    /** Kosten je Transaktion ueber dem Freikontingent. */
    private static final double TRANSACTION_COST = 1.5;

    /** Anzahl der in diesem Monat bereits getaetigten Transaktionen. */
    private int transactions;

    /**
     * Konstruktor mit Anfangsbestand.
     *
     * @param initialBalance Anfangsbestand des Gehaltskontos
     */
    public CheckingAccount(double initialBalance) {
        super(initialBalance);  // Superklassen-Konstruktor setzt den Kontostand
        this.transactions = 0;  // noch keine Transaktionen
        // Aufgabe 5: Gehaltskonten unterstuetzen normale Ueberweisungen
        this.transferBehaviour = new RegularTransfer();
    }

    /**
     * 4a: Einzahlung wie in BankAccount, zusaetzlich wird die Transaktion gezaehlt.
     * super.deposit(...) ruft die Implementierung der Superklasse auf.
     */
    @Override
    public void deposit(double amount) {
        super.deposit(amount);
        transactions++;
    }

    /**
     * 4b: Abhebung wie in BankAccount, zusaetzlich wird die Transaktion gezaehlt.
     */
    @Override
    public void withdraw(double amount) {
        super.withdraw(amount);
        transactions++;
    }

    /**
     * 4c: Gebuehrenberechnung am Monatsende (z.B. durch einen Cron-Job aufgerufen).
     * Fuer jede Transaktion ueber TRANSACTION_CREDITS werden TRANSACTION_COST verrechnet.
     * Die Gebuehr wird abgebucht, danach wird der Transaktionszaehler auf 0 gesetzt.
     */
    @Override
    public void calculateFees() {
        if (transactions > TRANSACTION_CREDITS) {
            double fees = (transactions - TRANSACTION_CREDITS) * TRANSACTION_COST;
            // super.withdraw statt withdraw: die Gebuehrenabbuchung selbst soll
            // keine weitere (kostenpflichtige) Transaktion zaehlen.
            super.withdraw(fees);
        }
        transactions = 0; // neuer Monat beginnt
    }
}
