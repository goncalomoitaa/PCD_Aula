package Semana4.V3;

public class Cozinheiro extends Thread {

    private Banquete banquete;
    private String nome;

    public Cozinheiro(Banquete banquete, String nome) {
        this.banquete = banquete;
        this.nome = nome;
    }

    public void run() {
        for(int i = 0; i < 100; i++) {
            try {
                Javali javali = new Javali(getName(), i);
                System.out.println(getName() + " produziu " + javali);
                banquete.put(javali);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

}
