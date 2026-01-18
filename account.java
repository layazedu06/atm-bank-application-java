package bank.application;

public class account {
    private String number;
    private double balance;
    private String CustomerName;
    private String CustomerEmail;
    private String CustomerPhone;

    public String getNumber() {
        return number;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public String getCustomerEmail() {
        return CustomerEmail;
    }

    public String getCustomerPhone() {
        return CustomerPhone;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        CustomerEmail = customerEmail;
    }

    public void setCustomerPhone(String customerPhone) {
        CustomerPhone = customerPhone;
    }

    public void depositFunds(double depositAmount){
        balance += depositAmount;
        System.out.println("Deposit of Rs" + depositAmount + "made. New balance is rs" + balance);
    }
    public void withdrawFunds(double withdrawFunds){
        if(balance - withdrawFunds < 0){
            System.out.println("Insufficient Funds! You only have $" + balance + "in Your account");
        }else {
            balance -= withdrawFunds;
            System.out.println("withdraw of Rs" + withdrawFunds+" processed. Remaining balance is Rs"+ balance);
        }
    }
}