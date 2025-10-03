public class Zoo {  private static final int NBR_CAGES = 25; 
    private Animal[] animals;
    private int compteur; 
    private String nom;

    public Zoo(String nom) {
        this.nom = nom;
        this.animals = new Animal[NBR_CAGES];
        this.compteur = 0;
    }

    public boolean addAnimal(Animal a) {
        if (isFull()) return false;
        if (searchAnimal(a.getNom()) != -1) return false;
        animals[compteur] = a;
        compteur++;
        return true;
    }

    public void displayAnimals() {
        if (compteur == 0) {
            System.out.println("Le zoo est vide.");
        } else {
            for (int i = 0; i < compteur; i++) {
                System.out.println(animals[i]);
            }
        }
    }

    public int searchAnimal(String nom) {
        for (int i = 0; i < compteur; i++) {
            if (animals[i].getNom().equalsIgnoreCase(nom)) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(String nom) {
        int index = searchAnimal(nom);
        if (index == -1) return false;

        for (int i = index; i < compteur - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[compteur - 1] = null;
        compteur--;
        return true;
    }
    public boolean isFull() {
        return compteur >= NBR_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.compteur >= z2.compteur) {
            return z1;
        } else {
            return z2;
        }
    }

    public int getCompteur() {
        return compteur;
    }

    public String getNom() {
        return nom;
    }


}
