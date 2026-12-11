package HekmaLaibrary;

public abstract class Member {
    private int membershipId ;
    private String name ;
    private String type ;
    private int borrowingLimit ;
    private int borrowedCount = 0 ;

    public Member(int membershipId, String name, String type, int borrowingLimit) {
        if (membershipId <=0){
            throw new IllegalArgumentException("invalid id");
        }
        if (name == null){
            throw new IllegalArgumentException("invalid name");
        }
        this.membershipId = membershipId;
        this.name = name;
        this.type = type;
        this.borrowingLimit = borrowingLimit;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }
    public boolean canBorrow(){
        if (borrowedCount < borrowingLimit ){
            return true ;
        }
        else {
            return false ;
        }
    }
    public void addBorrowed(){
        if (canBorrow()) {
            borrowedCount++;
        }
    }
    public void removeBorrowed(){
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }
    public String getSummary(){
        return membershipId +" "+ name +" "+ type +" "+ borrowedCount +" "+ borrowingLimit +" "+ getExtraDetail() ;
    }
    public abstract String getExtraDetail();

}
