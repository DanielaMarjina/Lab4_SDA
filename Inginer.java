package ro.usv.sda.lab4;

public class Inginer extends Persoana implements IAngajat {
    private int id;
    private int NrOreLucrate;
    private double salariu_inginer;
    public static double coeficient_salarial_inginer=1.5;

    public Inginer(String nume, String prenume, int id) {
        super(nume, prenume);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setNrOreLucrate(int nrOreLucrate)
    {
        if (nrOreLucrate > 250) {
            NrOreLucrate = 250;
        } else {
            NrOreLucrate = nrOreLucrate;
        }
    }

    public int getNrOreLucrate() {
        return NrOreLucrate;
    }

    public double getSalariu()
    {
        salariu_inginer = salariuOrarMinim*coeficient_salarial_inginer*NrOreLucrate;
        return salariu_inginer;
    }

    @Override
    public String toString() {
        return "Inginer " + super.toString()+
                " (id=" + id + ") a lucrat "+ NrOreLucrate +
                " ore - salariu = "+ getSalariu() + " lei.";
    }



}
