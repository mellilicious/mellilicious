package at.ac.fhcampuswien;

import at.ac.fhcampuswien.finance.BankAccount;
import at.ac.fhcampuswien.finance.CheckingAccount;
import at.ac.fhcampuswien.finance.SavingsAccount;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Aufgabe 7: App-Klasse, die alle Konten verwaltet und die main-Methode enthaelt.
 */
public class Georgina {

    /*
     * Liste aller verwalteten Konten. Deklariert ueber das Interface List,
     * erzeugt als ArrayList -> die konkrete Implementierung liesse sich leicht tauschen.
     * Durch Polymorphie koennen beliebige Subklassen von BankAccount gespeichert werden.
     *
     * Diskussion: Ist ArrayList eine gute Wahl?
     * Ja, fuer diesen Anwendungsfall: schneller Zugriff per Index, Anhaengen am Ende
     * ist (amortisiert) O(1) und Collections.sort arbeitet effizient auf Arrays.
     * Nachteile: contains() (Duplikatpruefung) ist O(n), Einfuegen/Loeschen in der
     * Mitte ist O(n). Bei sehr vielen Konten und haeufigen Duplikatpruefungen waere
     * z.B. ein HashSet (schnelles contains) oder ein TreeSet/PriorityQueue
     * (immer sortiert) zu ueberlegen. Eine LinkedList bringt hier keinen Vorteil.
     */
    private List<BankAccount> accountList = new ArrayList<BankAccount>();

    /**
     * 7a: Fuegt ein Konto hinzu, sofern es nicht bereits verwaltet wird.
     * contains() verwendet equals(); da equals in BankAccount nicht ueberschrieben
     * ist, wird auf Objektidentitaet (gleiche Referenz) geprueft.
     *
     * @param account hinzuzufuegendes Konto
     */
    public void addAccount(BankAccount account) {
        if (accountList.contains(account)) {
            System.out.println("Account already managed by Georgina.");
            return;
        }
        accountList.add(account);
    }

    /**
     * 7b: Gibt alle Konten nach Kontostand sortiert aus.
     *
     * @param ascending true = aufsteigend, false = absteigend
     */
    public void printAccounts(boolean ascending) {
        if (ascending) {
            // nutzt compareTo aus BankAccount (natuerliche Ordnung, Aufgabe 6)
            Collections.sort(accountList);
        } else {
            // reverseOrder() dreht die natuerliche Ordnung um -> absteigend
            Collections.sort(accountList, Collections.reverseOrder());
        }

        for (BankAccount account : accountList) {
            System.out.println(account); // ruft implizit toString() auf
        }
    }

    /**
     * 7c: Simuliert die Kontoentwicklung eines Sparkontos ueber mehrere Jahre
     * mit Zinseszins. Jedes 5. Jahr (5, 10, 15, ...) ist ein Krisenjahr, in dem
     * nur der halbe Zinssatz gilt. Der echte Kontostand wird NICHT veraendert,
     * es wird nur mit einer lokalen Kopie gerechnet.
     *
     * @param account zu simulierendes Konto
     * @param years   Anzahl der Jahre
     */
    public void simulateFinancialProspect(BankAccount account, int years) {
        // Nur Sparkonten haben einen Zinssatz
        if (!(account instanceof SavingsAccount)) {
            System.out.println("Financial prospects require a Savings Account.");
            return;
        }

        // Downcast ist nach der instanceof-Pruefung sicher
        SavingsAccount savings = (SavingsAccount) account;
        double rate = savings.getInterestRate();
        double balance = savings.getBalance();

        for (int year = 1; year <= years; year++) {
            if (year % 5 == 0) {
                balance += balance * rate / 2; // Krisenjahr: halbe Zinsen
            } else {
                balance += balance * rate;     // normales Jahr: volle Zinsen
            }
        }

        System.out.println("Your balance after " + years + " years is expected to be " + balance);
    }

    /**
     * Testet die Implementierung: Objekte erzeugen, Methoden aufrufen.
     */
    public static void main(String[] args) {
        Georgina georgina = new Georgina();

        // Sparkonto mit 5 % Zinsen, Ersteinlage per deposit
        SavingsAccount savings = new SavingsAccount(0.05);
        savings.deposit(2000);
        System.out.println(savings);                 // SavingsAccount : 2000.0

        // Zwei Gehaltskonten
        CheckingAccount checking1 = new CheckingAccount(1000);
        CheckingAccount checking2 = new CheckingAccount(500);

        // Konten registrieren (das zweite addAccount(savings) liefert die Fehlermeldung)
        georgina.addAccount(savings);
        georgina.addAccount(checking1);
        georgina.addAccount(checking2);
        georgina.addAccount(savings);                // Account already managed by Georgina.

        // Ueberweisungen
        checking1.performTransfer(200, checking2);   // ok: 800 / 700
        checking1.performTransfer(5000, checking2);  // Insufficient funds. Transaction aborted.
        checking1.performTransfer(10, checking1);    // Please provide a valid account payee.
        savings.performTransfer(100, checking1);     // Transfer not supported for Bank Account Type: SavingsAccount.

        // Gebuehren: checking1 hat 1 Transaktion (withdraw), dann noch 6 -> 7 > 5
        for (int i = 0; i < 6; i++) {
            checking1.deposit(10);
        }
        checking1.calculateFees();                   // (7 - 5) * 1.5 = 3.0 Gebuehr
        savings.calculateFees();                     // Hinweis: keine Gebuehren

        // Zinsen gutschreiben
        savings.calculateInterest();                 // 2000 * 1.05 = 2100

        // Sortierte Ausgabe
        System.out.println("--- ascending ---");
        georgina.printAccounts(true);
        System.out.println("--- descending ---");
        georgina.printAccounts(false);

        // Finanzielle Zukunft
        georgina.simulateFinancialProspect(savings, 10);
        georgina.simulateFinancialProspect(checking1, 10); // Financial prospects require a Savings Account.
    }
}
