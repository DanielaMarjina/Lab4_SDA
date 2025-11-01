package ro.usv.sda.lab4;

import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

public class Firma {
    List<IAngajat> ang = new ArrayList<>();

    public static void main(String[] args) {
        Firma firma = new Firma();
        Scanner sc = null;

        try {
            if (args.length > 0) {
                sc = new Scanner(new File(args[0]));
            } else {
                sc = new Scanner(System.in);
            }

            firma.citesteAngajati(sc);

            int luna = 1;
            while (sc.hasNextLine()) {
                int cum = firma.citestePontaj(sc);
                if (cum >= 0 && cum <= 3) {
                    switch (cum) {
                        case 0:
                            System.out.println("Luna: " + luna + " - se afiseaza in ordinea crescatoare a ID-urilor");
                            break;
                        case 1:
                            System.out.println("Luna: " + luna + " - se afiseaza in ordinea lexicografica a numelor si prenumelor");
                            break;
                        case 2:
                            System.out.println("Luna: " + luna + " - se afiseaza angajatii pe categorii (inginer, sofer) iar in " +
                                    "interiorul categoriilor in ordinea lexicografica a numelor si prenumelor");
                            break;
                        case 3:
                            System.out.println("Luna: " + luna + " - se afiseaza angajatii in ordinea descrescatoare a salariilor lor");
                            break;
                        default:
                            System.out.println("Valoarea lui 'cum' trebuie sa fie intre 0 si 3.");
                    }
                    firma.afiseazaSalarii(cum);
                    System.out.println();
                    luna++;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Fisierul nu a fost gasit: " + e.getMessage());
        } finally {
            if (sc != null) sc.close();
        }
    }

    public void adaugaAngajat(IAngajat angajat) {
        if (angajat != null)
            ang.add(angajat);
    }

    public double getTotalSalarii() {
        double total = 0;
        for (IAngajat a : ang) {
            total += a.getSalariu();
        }
        return total;
    }

    public void afiseazaSalarii(int cum) {
        List<IAngajat> copie = new ArrayList<>(ang);

        switch (cum) {
            case 0:
                copie.sort(Comparator.comparingInt(IAngajat::getId));
                break;
            case 1:
                copie.sort((a, b) -> {
                    String numeA = ((Persoana) a).getNume();
                    String prenumeA = ((Persoana) a).getPrenume();
                    String numeB = ((Persoana) b).getNume();
                    String prenumeB = ((Persoana) b).getPrenume();
                    int cmp = numeA.compareToIgnoreCase(numeB);
                    if (cmp == 0) cmp = prenumeA.compareToIgnoreCase(prenumeB);
                    return cmp;
                });
                break;
            case 2:
                copie.sort((a, b) -> {
                    String catA = a instanceof Inginer ? "Inginer" : "Sofer";
                    String catB = b instanceof Inginer ? "Inginer" : "Sofer";
                    int cmp = catA.compareTo(catB);
                    if (cmp == 0) {
                        String numeA = ((Persoana) a).getNume();
                        String prenumeA = ((Persoana) a).getPrenume();
                        String numeB = ((Persoana) b).getNume();
                        String prenumeB = ((Persoana) b).getPrenume();
                        cmp = numeA.compareToIgnoreCase(numeB);
                        if (cmp == 0) cmp = prenumeA.compareToIgnoreCase(prenumeB);
                    }
                    return cmp;
                });
                break;
            case 3:
                copie.sort(Comparator.comparingDouble(IAngajat::getSalariu).reversed());
                break;
            default:
                return;
        }

        for (IAngajat a : copie) {
            if (a instanceof Sofer) {
                Sofer s = (Sofer) a;
                System.out.println("Sofer " + s.getNume() + " " + s.getPrenume() +
                        " (id=" + s.getId() + ") a lucrat " + s.getNrOreLucrate() +
                        " ore, a parcurs " + s.getKm_parcursi() + " km salariu=" + s.getSalariu());
            } else if (a instanceof Inginer) {
                Inginer i = (Inginer) a;
                System.out.println("Inginer " + i.getNume() + " " + i.getPrenume() +
                        " (id=" + i.getId() + ") a lucrat " + i.getNrOreLucrate() +
                        " ore salariu=" + i.getSalariu());
            }
        }
        System.out.println("Total salarii: " + getTotalSalarii());
    }

    public void citesteAngajati(Scanner sc) {
        while (sc.hasNextLine()) {
            String linie = sc.nextLine().trim();
            if (linie.isEmpty()) break;
            try {
                String[] parts = linie.split("\\s*,\\s*");
                if (parts.length < 4) {
                    System.out.println("Linie invalida: " + linie);
                    continue;
                }
                String categorie = parts[0];
                int id;
                try {
                    id = Integer.parseInt(parts[1]);
                } catch (NumberFormatException e) {
                    System.out.println("java.lang.NumberFormatException: For input string: \"" + parts[1] + "\"");
                    continue;
                }
                if (getAngajatDupaId(id) != null) {
                    System.out.println("Eroare la linia: \"" + linie + "\". In firma exista deja un angajat cu id=" + id);
                    continue;
                }
                String nume = parts[2];
                StringBuilder prenumeBuilder = new StringBuilder();
                for (int i = 3; i < parts.length; i++) prenumeBuilder.append(parts[i]).append(" ");
                String prenume = prenumeBuilder.toString().trim();
                if (categorie.equalsIgnoreCase("Inginer"))
                    adaugaAngajat(new Inginer(nume, prenume, id));
                else if (categorie.equalsIgnoreCase("Sofer"))
                    adaugaAngajat(new Sofer(nume, prenume, id));
                else
                    System.out.println("Categorie invalida: " + categorie);
            } catch (Exception e) {
                System.out.println("Eroare la procesarea liniei: " + linie);
            }
        }
        System.out.println("In firma s-au angajat " + ang.size() + " persoane\n");
    }

    public IAngajat getAngajatDupaId(int id) {
        for (IAngajat a : ang) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    public int citestePontaj(Scanner sc) {
        for (IAngajat angajat : ang) {
            angajat.setNrOreLucrate(0);
            if (angajat instanceof Sofer)
                ((Sofer) angajat).setKm_parcursi(0);
        }

        int cum = -1;

        while (sc.hasNextLine()) {
            String linie = sc.nextLine().trim();
            if (linie.isEmpty()) continue;

            String[] parts = linie.split("\\s*,\\s*");

            if (parts.length == 1) {
                try {
                    int possibleCum = Integer.parseInt(parts[0]);
                    if (possibleCum >= 0 && possibleCum <= 3) {
                        cum = possibleCum;
                        break;
                    } else {
                        IAngajat angajat = getAngajatDupaId(possibleCum);
                        if (angajat != null) {
                            angajat.setNrOreLucrate(0);
                            if (angajat instanceof Sofer)
                                ((Sofer) angajat).setKm_parcursi(0);
                        } else {
                            System.out.println("Eroare la linia: \"" + linie + "\". Nu exista angajat cu id=" + possibleCum + "\n");
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("java.lang.NumberFormatException: For input string: \"" + linie + "\"");
                }
                continue;
            }

            try {
                int id = Integer.parseInt(parts[0]);
                IAngajat angajat = getAngajatDupaId(id);
                if (angajat == null) {
                    System.out.println("Eroare la linia: \"" + linie + "\". Nu exista angajat cu id=" + id + "\n");
                    continue;
                }

                int ore = 0;
                if (parts.length >= 2) ore = Integer.parseInt(parts[1]);
                angajat.setNrOreLucrate(ore);

                int km = 0;
                if (parts.length >= 3 && angajat instanceof Sofer) {
                    km = Integer.parseInt(parts[2]);
                    ((Sofer) angajat).setKm_parcursi(km);
                }

            } catch (NumberFormatException e) {
                System.out.println("java.lang.NumberFormatException: For input string: \"" + linie + "\"");
            }
        }
        return cum;
    }

}
