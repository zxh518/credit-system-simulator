public class User {
    private String name;
    private int balance;
    private Tier tier;

    //Contructor
    User(String name, int balance, Tier tier){
        this.name = name;
        this.balance = balance;
        this.tier = tier;
    }

    public String getName(){
        return name;
    }

    public int getBalance(){
        return balance;
    }

    public Tier getTier(){
        return tier;
    }
    
    @Override
    public String toString() {
        return ("Name: " + name + ", Tier: "+ tier + ", Balance: "+ balance);
    }

    public void setBalance(int newBalance){
        balance = newBalance;
    }

    public void setTier(Tier tierX){
        tier = tierX;
    }
}
