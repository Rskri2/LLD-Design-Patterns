package Pattern.Observer;

public class MobileNotification implements Observer{
    int stockCount;
    String email;
    public MobileNotification(String email){
        this.email = email;
    }
    @Override
    public void update(int stockCount) {
        this.stockCount = stockCount;
        sendEmail();
    }
    private void sendEmail(){
        System.out.println("Email sent to"+email);
    }
}
