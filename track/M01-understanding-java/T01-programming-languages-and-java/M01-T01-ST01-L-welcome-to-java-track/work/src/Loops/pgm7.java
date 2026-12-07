package Loops;
public class pgm7 {
    public static void main(String[] args) {
        int i = 1;
        do {
            if(i == 6) {
                i++;//7
                continue;
            }

            System.out.println(i);
            i++;
        } while (i <= 10);
    }
}
