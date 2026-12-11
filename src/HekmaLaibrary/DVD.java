package HekmaLaibrary;

public class DVD extends LibraryItem {
    private int duration ;

    public DVD(int catalogueId, String title, int duration) {
        super(catalogueId, title, "DVD", 1.00);
        if (duration > 0) {
           throw new IllegalArgumentException("invalid dvd");
        }
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }
    @Override
    public  String getExtraDetail (){
        return String.valueOf(getDuration());
    }
}
