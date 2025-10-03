public class Animal{
     private String nom;
    private String famille;
    private int age;

    public Animal(String nom, String famille, int age) {
        this.nom = nom;
        this.famille = famille;
        this.age = age;
    }

    public String getNom() {
        return nom;
    }

    public String getFamille() {
        return famille;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nom=" + nom  +
                ", famille='" + famille  +
                ", age=" + age +
                '}';
    }


}
