public class Zoomaneg { public static void main(String[] args) {
        Zoo zoo1 = new Zoo("Zoo de Tunis");
        Zoo zoo2 = new Zoo("Zoo de Sfax");

        Animal a1 = new Animal("lion", "fgg", 5);
        Animal a2 = new Animal("tigre", "stg", 4);
        Animal a3 = new Animal("elephant", "gthd", 10);

        System.out.println(zoo1.addAnimal(a1)); 
        System.out.println(zoo1.addAnimal(a2));
        System.out.println(zoo1.addAnimal(a1)); 

      
        zoo1.displayAnimals();
        System.out.println("Recherche Lion : " + zoo1.searchAnimal("lion")); 
        System.out.println("Recherche Panda : " + zoo1.searchAnimal("Panda")); 

  
        System.out.println("Suppression du Tigre : " + zoo1.removeAnimal("Tigre"));
        zoo1.displayAnimals();

        for (int i = 0; i < 30; i++) {
            zoo2.addAnimal(new Animal("Animal" + i, "Famille" + i, i));
        }
        System.out.println("Nombre d'animaux dans zoo2 : " + zoo2.getCompteur());


        Zoo plusGros = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Le zoo le plus rempli est : " + plusGros.getNom());
    }

}
