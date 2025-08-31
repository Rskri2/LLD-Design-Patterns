package Pattern.Template;

public class SendToFriend extends SendMoney{
    @Override
    public void validate() {
        System.out.println("Validating");
    }

    @Override
    public void debitAmount() {
        System.out.println("Debit the amount");
    }

    @Override
    public void chargeFees() {
        System.out.println("2% fees charged");
    }
    @Override
    public void creditAmount() {
        System.out.println("Amount credited");
    }
}
