public class Main {
    public static void main (String[] args){
        Admin admin1 = new Admin("admin1");
        User user1 = new User("user1", Tier.FREE.getCredits(), Tier.FREE);
        User user2 = new User("user2", Tier.PRO.getCredits(), Tier.PRO);
        User user3 = new User("user3", Tier.BUSINESS.getCredits(), Tier.BUSINESS);

        CreditService service = new CreditService();

        service.perform(user1, Action.GENERATE_VIDEO);
        service.perform(user1, Action.GENERATE_IMAGE);
        service.perform(user1, Action.GENERATE_VIDEO);
        service.perform(user1, Action.GENERATE_VIDEO);
        service.perform(user1, Action.GENERATE_VIDEO);
        service.perform(user1, Action.GENERATE_VIDEO);


        admin1.resetUserBalance(user1);

        service.perform(user1, Action.GENERATE_VIDEO);

        admin1.setUserTier(user3, Tier.PRO);
        
        service.perform(user3, Action.GENERATE_CAPTION);
        service.perform(user2, Action.ADD_OCCASION);

    }

}
