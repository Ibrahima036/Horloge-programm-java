public class Horloge {
  private int heure;
  private int minute;
  private int seconde;

  public Horloge(int heure, int minute, int seconde){
    this.heure = heure;
    this.minute = minute;
    this.seconde = seconde;
  }

  public void tictac() {
    seconde++;

    if(seconde == 60) {
      seconde = 0;
      minute++;
    }

    if(minute == 60) {
      minute = 0;
      heure++;
    }

    if(heure == 24) {
      heure = 0;
    }
  }

  public void AffichierInfo() {
    System.out.printf("%02d:%02d:%02d\n", this.heure, this.minute, this.seconde);
  }
}
