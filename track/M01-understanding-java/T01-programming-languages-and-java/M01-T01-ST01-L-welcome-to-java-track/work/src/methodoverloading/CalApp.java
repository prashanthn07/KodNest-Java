package methodoverloading;

public class CalApp {
    public static void main(String[] args) {
        Addition ad = new Addition();
        System.out.println(ad.add(10, 10));
        System.out.println(ad.add(10.2, 5.5, 7.7));

    }
    
}
