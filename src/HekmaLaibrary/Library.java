package HekmaLaibrary;

public class Library {
    private LibraryItem [] items = new LibraryItem[10];
    private Member [] members = new Member[10];
    private int itemCount = 0;
    private int memberCount = 0;

    public boolean addItem(LibraryItem item ){
        if (item == null || itemCount >= items.length ) {
            return false;
        }
        else {
            items[itemCount]=item ;
            itemCount ++ ;
            return true;
        }
    }
    public boolean registerMember(Member member){
        if (member==null || memberCount >= members.length ) {
            return false ;
        }
        else {
            members[memberCount]=member ;
            memberCount ++ ;
            return true;
        }
    }
    public LibraryItem findItem (int catalogueId) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == catalogueId) {
                return items[i];
            }
        }
         return null;
    }
    public Member findMember (int membershipId) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == membershipId) {
                return members[i];
            }
        }
         return null;
    }
    public boolean borrowItem(int catalogueId , int membershipId) {
        LibraryItem item = findItem(catalogueId);
        Member member = findMember(membershipId);
        if (item != null && member != null) {
            if (item.isAvailable() && member.canBorrow()) {
                if (item.borrowBy(membershipId)) {
                    member.addBorrowed();
                    return true;
                }
            }
        } else {
            return false;
        }
        return false ;
    }
        public boolean returnItem(int catalogueId , int membershipId){
            LibraryItem item = findItem(catalogueId);
            Member member = findMember(membershipId);
            if (item != null && member != null) {
                if (item.returnBy(membershipId)) {
                    member.removeBorrowed();
                    return true;
                }
            } else {
                return false;
            }
            return false ;
    }
    public void displayItems () {
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }
    public void displayMembers () {
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }


    }




