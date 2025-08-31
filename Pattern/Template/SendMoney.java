package Pattern.Template;

public abstract class SendMoney {
    abstract void validate();
    abstract void debitAmount();
    abstract void chargeFees();
    abstract void creditAmount();
    final public void transferMoney(){
        validate();
        debitAmount();
        chargeFees();
        creditAmount();
    }

}
