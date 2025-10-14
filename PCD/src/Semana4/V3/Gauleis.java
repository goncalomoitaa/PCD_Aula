package Semana4.V3;

public class Gauleis extends Thread {

    private final Banquete banquete;
    private String nome;

    public Gauleis(Banquete banquete, String nome) {
        this.banquete = banquete;
        this.nome = nome;
    }

    public void run() {
        for(int i = 0; i < 100; i ++) {
            try {
                Javali javali = banquete.get();
                System.out.println(getName() + " comeu " + javali);
            } catch (InterruptedException e) {
                break;
            }

        }
    }
}
