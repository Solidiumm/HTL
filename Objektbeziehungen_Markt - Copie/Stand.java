public class Stand
{
   private String name;
   private boolean essen;
   
   public Stand() {
       setName("Maria's Kunsthandwerk");
       setEssen(false);
   }
   
   public Stand(String name, boolean essen) {
       setName(name);
       setEssen(essen);
   }
   
   public String getName() {
       return this.name;
   }
   
   public void setName(String name) {
       if (name !=null && !name.isBlank()) {
           this.name = name;
       }
   }
   
   public boolean hasEssen() {
       return this.essen;
   }
   
   public void setEssen(boolean essen) {
       this.essen = essen;
   }
   
   public String toString() {
       String str = "";
       String standTyp = essen ? "Essenstand" : "Marktstand";
       str += this.name + " " + "(" + standTyp + ")";
       return str;
   }
   
   public void printStand() {
       System.out.println(this);
   }
}