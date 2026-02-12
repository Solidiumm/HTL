public class Main {
    public static void main(String[] args) {
        Labor l1= new Labor();
        Computer c1= new Computer();
        Computer c2= new Computer();
        Computer c3= new Computer();
        l1.hinzufuegen(c1);
        l1.hinzufuegen(c2);
        l1.einfuegen(1,c3);
        System.out.println(l1);

    }


}
