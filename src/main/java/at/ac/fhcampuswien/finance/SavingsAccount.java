package at.ac.fhcampuswien.finance;

/**
 * Aufgabe 3: Sparkonto. Erbt von BankAccount, hat einen jaehrlichen Zinssatz,
 * verursacht keine Gebuehren und unterstuetzt keine Ueberweisungen.
 */
public class SavingsAccount extends BankAccount {

    /** Jaehrlicher Zinssatz als Dezimalzahl, z.B. 0.05 fuer 5 %. */
    private double interestRate;

    /**
     * Einziger Konstruktor: setzt den Zinssatz und das Ueberweisungsverhalten.
     *
     * Diskussion: Welche Codezeilen werden bei "new SavingsAccount(0.05)" in welcher
     * Reihenfolge ausgefuehrt?
     *  1. Speicher fuer das Objekt wird reserviert, alle Felder bekommen Defaultwerte
     *     (balance = 0.0, transferBehaviour = null, interestRate = 0.0).
     *  2. Der Konstruktor von SavingsAccount wird aufgerufen. Seine erste Anweisung ist
     *     (implizit) super() -> BankAccount() laeuft (davor noch Object()).
     *  3. Im BankAccount-Konstruktor: balance = 0.
     *  4. Zurueck in SavingsAccount: interestRate = rate;
     *  5. transferBehaviour = new TransferNotSupported();
     *  6. Die Referenz auf das fertige Objekt wird zurueckgegeben.
     *
     * @param rate jaehrlicher Zinssatz (z.B. 0.05 = 5 %)
     */
    public SavingsAccount(double rate) {
        super(); // ruft den Default-Konstruktor von BankAccount auf (wuerde auch implizit passieren)
        this.interestRate = rate;
        // Aufgabe 5: Sparkonten unterstuetzen keine Ueberweisungen
        this.transferBehaviour = new TransferNotSupported();
    }

    /**
     * 3a: Erfuellt die "Vereinbarung" der abstrakten Methode aus BankAccount.
     * Bei Sparkonten fallen keine Gebuehren an -> nur ein Hinweis auf der Konsole.
     */
    @Override
    public void calculateFees() {
        System.out.println("No fees for " + getClass().getSimpleName() + ".");
    }

    /**
     * 3b: Berechnet die Jahreszinsen und schreibt sie dem Konto gut.
     * Da balance in BankAccount private ist, wird ueber deposit() gutgeschrieben.
     */
    public void calculateInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
    }

    /** 3c: Getter fuer den Zinssatz. */
    public double getInterestRate() {
        return interestRate;
    }

    /** 3c: Setter fuer den Zinssatz. */
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}
