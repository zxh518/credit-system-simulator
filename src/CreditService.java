public class CreditService {


    public void perform(User user, Action action){
        if (user.getBalance() - action.getCost() >=0){
            user.setBalance(user.getBalance() - action.getCost());
            System.out.println(user.getName()+ " has completed: " + action.getDescription() + " successfully. New balance: " + user.getBalance());
        }

        else {
            System.out.println("Insufficient funds to complete: "+ action.getDescription() + ". Action has cost - "+action.getCost()+" whereas " + user.getName() + " has balance: " + user.getBalance());
        }
    }
}
