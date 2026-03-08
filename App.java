abstract class Hewan {

    private String nama;
    private int nyawa;

    public Hewan(String nama) {
        this.nama = nama;
        this.nyawa = 100;
    }

    public String getNama() { return nama; }
    public int getNyawa()   { return nyawa; }

    public void setNyawa(int nyawa) {
        if (nyawa >= 0) {
            this.nyawa = nyawa;
        } else {
            System.out.println("Nyawa tidak boleh negatif!");
        }
    }

    public abstract void bersuara();

    public void info() {
        System.out.println(nama + " | Nyawa: " + nyawa);
    }
}

class Singa extends Hewan {

    public Singa(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(getNama() + ": ROARRR! 🦁");
    }
}

class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(getNama() + ": Meooow! 🐱");
    }
}

class Bebek extends Hewan {

    public Bebek(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(getNama() + ": Kwek kwek! 🦆");
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("=== ENCAPSULATION ===");
        Singa simba = new Singa("Simba");
        simba.setNyawa(80);
        simba.setNyawa(-5);
        System.out.println("Nyawa Simba: " + simba.getNyawa());

        System.out.println("\n=== ABSTRACTION & INHERITANCE ===");
        Kucing mimi = new Kucing("Mimi");
        Bebek dodi  = new Bebek("Dodi");
        simba.info();
        mimi.info();
        dodi.info();

        System.out.println("\n=== POLYMORPHISM ===");
        Hewan h1 = new Singa("Mufasa");
        Hewan h2 = new Kucing("Kitty");
        Hewan h3 = new Bebek("Donald");

        h1.bersuara();
        h2.bersuara();
        h3.bersuara();
    }
}