public class TestAccount {
    public static void main(String[] args) {
        Account a1 = new Account("A001", "Alice");          // balance starts at 0
        Account a2 = new Account("A002", "Bob", 300);       // starts with 300

        System.out.println("Initial:");
        System.out.println(a1); // Account id=A001,name=Alice,balance=0
        System.out.println(a2); // Account id=A002,name=Bob,balance=300

        System.out.println("\nCredit 200 to Alice:");
        a1.credit(200);
        System.out.println(a1); // balance=200

        System.out.println("\nDebit 50 from Alice:");
        a1.debit(50);
        System.out.println(a1); // balance=150

        System.out.println("\nTry to debit 500 from Alice (exceeds):");
        a1.debit(500); // prints warning
        System.out.println(a1); // unchanged

        System.out.println("\nTransfer 100 from Bob to Alice:");
        a2.transferTo(a1, 100);
        System.out.println(a1); // 150 + 100 = 250
        System.out.println(a2); // 300 - 100 = 200

        System.out.println("\nTry to transfer 999 from Bob to Alice (exceeds):");
        a2.transferTo(a1, 999); // prints warning
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\nDone.");
    }
}