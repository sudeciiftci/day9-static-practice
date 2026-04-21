class Bank{
    private String name;
    static int totalAccounts = 0;

    public Bank(String name){
        this.name = name;
        totalAccounts++;
    }

    static void showTotalAccounts(){
        System.out.println("Total accounts: " + totalAccounts);
    }
}

public class staticV2 {
    public static void main(String[] args) {
        Bank bank = new Bank("Bank1");
        Bank bank2 = new Bank("Bank2");
        Bank bank3 = new Bank("Bank3");

        Bank.showTotalAccounts();
    }
}
