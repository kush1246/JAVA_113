package unit1;

public class bank {
    private int balance=10000;
    public void withdrawl(int amount){
        if(amount>balance){
            throw new insufficientbalanceexception("cannot withdraw amount greater than balance");
        }
        else{
            balance=balance-amount;
            System.out.println("withdrawl succesful,remaining balance="+balance);
        }
            }
}
