import java.util.Random;


public class Student
{
    private String vorname;
    private String nachname;
    private String accountName;
    
    public Student() {
        setVorname("Lisa");
        setNachname("Maier");
        resetAccountName();
    }
    
    public Student(String vorname, String nachname) {
        setVorname(vorname);
        setNachname(nachname);
        resetAccountName();
    }
    
    
    public String getVorname() {
        return this.vorname;
    }
    
    public void setVorname(String vorname) {
     if (vorname != null && !vorname.isBlank() && vorname.length() >= 2 ) {
         this.vorname = vorname;
     } else {
         System.out.println("FEHLER : Ungültiger Vorname");
     }
    }
    
    public String getNachname() {
        return this.nachname;
    }
    
    public void setNachname(String nachname) {
     if (nachname != null && !nachname.isBlank() && nachname.length() >= 2) {
         this.nachname = nachname;
     } else {
         System.out.println("FEHLER : Ungültiger Nachname");
     }
    }
    
    public String getAccountName() {
        return this.accountName;
    }
    
    /**
     * 3 Buchstaben des Nachnamens, dann 2 Buchstaben des Vornames, 3 Zufallzaheln
     */
    public String generateAccountName() {
        String accountName = "";
        if (nachname.length() >= 3) {
            accountName += this.nachname.substring(0, 3);
        } else {
            accountName += this.nachname.substring(0, 2) + "x";
        }
        accountName = accountName.concat(this.vorname.substring(0, 2));
        Random rdm = new Random();
        int r = rdm.nextInt(100,900);
        String convertNumberToInt = String.valueOf(r);
        accountName = accountName.concat(convertNumberToInt);
        return accountName.toUpperCase();
    }
    
    public String resetAccountName() {
        return this.accountName = generateAccountName();
    }
    
    public String generateEmailAdress() {
        return this.accountName.toLowerCase() + "@spengergasse.at";
    }
    
    public String toString() {
        String str ="";
        str = this.vorname + " " + this.nachname;
        return str;
    }
    
    public void print() {
        System.out.println(this);
    }
}