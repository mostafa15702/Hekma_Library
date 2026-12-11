package HekmaLaibrary;

public abstract class LibraryItem {
    private int catalogueId ;
    private String title ;
    private String typeName ;
    private double dailyLate ;
    private int borrowerId=0 ;

    public LibraryItem(int catalogueId, String title, String typeName, double dailyLate ) {
        if (catalogueId <= 0){
            throw new IllegalArgumentException("Invalid Id");
        }
        if (title == null ){
            throw new IllegalArgumentException("invalid title");
        }
        this.catalogueId = catalogueId;
        this.title = title;
        this.typeName = typeName;
        this.dailyLate = dailyLate;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLate() {
        return dailyLate;
    }

    public int getBorrowerId() {
        return borrowerId;
    }
    public boolean isAvailable (){
        if ( borrowerId ==0 ) {
            return true ;
        }
        else {
            return false;
        }
    }
    public boolean borrowBy ( int memberId ) {
        if (borrowerId == 0) {
            if (memberId > 0) {
                borrowerId = memberId;
                return true;
            } else {
                return false;
            }
        }
        else {
            return false;
        }

    }
    public boolean returnBy (int memberId) {
        if (borrowerId!=0){
            if (memberId == borrowerId) {
                borrowerId = 0;
                return true;
            } else {
                return false;
            }
        }
        else {
            return false;
        }
    }
    public double calculateLateFee (int daysLate){
        if(daysLate >= 0) {
            return daysLate * dailyLate;
        }
        else {
            return 0;
        }
    }
    public String getSummary (){
        String status = isAvailable() ? "Available" : "Borrowed by Member " + getBorrowerId();
        return title + catalogueId + typeName + status + getBorrowerId() ;
    }
    public abstract String getExtraDetail ();

















}

