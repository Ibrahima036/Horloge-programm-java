public class Main {

   public static void main(String[] args) {
    Horloge horloge = new Horloge(10, 50, 11);

    for(int i = 0; i < 60; i++ ) {
        horloge.AffichierInfo();
        horloge.tictac();
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
        }
    }
       
    }
    

}
