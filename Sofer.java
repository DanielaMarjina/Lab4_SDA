package ro.usv.sda.lab4;

public class Sofer extends Persoana implements IAngajat {
    private int id;
    private int NrOreLucrate;
    private double salariu_sofer;
    public static double coeficient_salarial_sofer=1;
    private int km_parcursi;

    public Sofer(String nume, String prenume, int id) {
        super(nume, prenume);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Sofer " + super.toString()+
                " (id=" + id + ") a lucrat "+ NrOreLucrate + " ore, a parcurs "+
                km_parcursi+ " km - salariu = "+ getSalariu() + " lei.";
    }

    public void setNrOreLucrate(int nrOreLucrate)
    {
        if (nrOreLucrate > 300) {
            NrOreLucrate = 300;
        } else {
            NrOreLucrate = nrOreLucrate;
        }
    }

    public int getNrOreLucrate() {
        return NrOreLucrate;
    }

    public int getKm_parcursi() {
        return km_parcursi;
    }

    public double getSalariu()
    {
        salariu_sofer=salariuOrarMinim*coeficient_salarial_sofer*NrOreLucrate+km_parcursi*0.1;
        return salariu_sofer;
    }

    public void setKm_parcursi(int km_parcursi) {
        if (km_parcursi > 5000) {
            this.km_parcursi = 5000;
        } else {
            this.km_parcursi = km_parcursi;
        }
    }
}
