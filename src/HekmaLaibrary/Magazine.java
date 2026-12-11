package HekmaLaibrary;

public class Magazine extends LibraryItem {
    private int  issueNumber ;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", 0.25);
        if (issueNumber >0) {
            throw new IllegalArgumentException("invalid isue");
        }
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
    @Override
    public  String getExtraDetail (){
        return String.valueOf(getIssueNumber()) ;
    }
}
