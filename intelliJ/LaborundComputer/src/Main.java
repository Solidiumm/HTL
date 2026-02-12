public class Main {
    public static void main(String[] args) {
        Computer comp = new Computer();
        Computer comp1 = new Computer();
        Labor l = new Labor();

        System.out.println(l);
        l.hinzufuegen(comp);
        System.out.println(l);
        l.hinzufuegen(comp1);
        System.out.println(l);
        l.einfuegen(1,comp1);
        System.out.println(l);


    }


}
