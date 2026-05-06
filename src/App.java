import Models.Person;
import controllers.PersonController;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas={
            new Person("Juan", 20, new int[]{10,15,20}),//15
            new Person("Maria", 18, new int[]{15,15,20}),//16.66
            new Person("Pedro", 25, new int[]{20,15,20}),//18.33
            new Person("Ana", 22, new int[]{20,20,20}),//20
            new Person("Jorgue", 15, new int[]{10,10,20}),//13
        };
        for (Person person : personas) {
            System.out.println(person);
            
        }
        PersonController pController=new PersonController();
        pController.sortPeopleByAge(personas);
        System.out.println("Orden por edad");
        for (Person person : personas) {
            System.out.println(person);
            
        }
        pController.sortPeopleByName(personas);
        System.out.println("Orde por nombre");
        for (Person personita : personas) {
            System.out.println(personita);
        }
        pController.sortPeopleByAverage(personas);
        System.out.println("Orde por promedio de notas");
        for (Person personi : personas) {
            System.out.println(personi);
        }
        

        

    }
}
