public class Admin {
    private String name;

    //Constructor
    Admin(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setUserTier(User user, Tier tier){
        user.setTier(tier);
        user.setBalance(tier.getCredits());
    }

    public void resetUserBalance(User user){
        user.setBalance(user.getTier().getCredits());
    }


}
