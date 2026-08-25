package zadaca1;

public class CombinationLock {
    private String combination;
    private boolean isOpen;

    public CombinationLock(String combination){
        this.combination = combination;
        this.isOpen = false;
    }

    public void openCombo(String combination) {
        if (combination.equals(this.combination)){
            this.isOpen = true;
            System.out.println("Lock has been opened.");
        } else {
            System.out.println("Lock has not been opened.");
        }
    }

    public void changeCombo(String currentCombination, String candidateCombination) {
        if (currentCombination.equals(this.combination) && isValid(candidateCombination)){
            this.combination = candidateCombination;
            System.out.println("The combination has successfully been changed.");
            this.isOpen = false;
        } else {
            System.out.println("Wrong combination.");
        }
    }

    private boolean isValid(String combination){
        return combination.chars().allMatch(Character::isDigit) && combination.length() == 3;
    }

    public boolean isOpen(){
        return isOpen;
    }

    public static void main(String[] args){
        CombinationLock validLock = new CombinationLock("012");
        System.out.println(validLock.isOpen());
        validLock.openCombo("013");
        validLock.openCombo("012");
        validLock.changeCombo("012", "111");
        validLock.openCombo("012");
        validLock.openCombo("111");

    }
}
