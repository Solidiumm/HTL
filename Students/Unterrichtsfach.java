
/**
 * Description of one class.
 * @author (Habib)
 * @version (10.09.2025)
 */
public class Unterrichtsfach
{
    // Parameter
    private String name;
    private String teacher;
    private int numberHoursPerWeek;
    private boolean freeClass; // boolean : true oder false

    // Methode
    
    public Unterrichtsfach(){
        setName("Mathematik");
        setTeacher("Xavier X");
        setNumberHoursPerWeek(10);
        setFreeClass(true);
    }
    
    public Unterrichtsfach(String name, String teacher, int numberHoursPerWeek, boolean freeClass){
        setName(name);
        setTeacher(teacher);
        setNumberHoursPerWeek(numberHoursPerWeek);
        setFreeClass(freeClass);
    }

    // set a course subject name
    public void setName(String name) {
        if (name != null) {
            this.name= name;
        } else {
            System.out.println("Error");
        }
        

    }

    // set a teacher name  
    public void setTeacher(String teacher) {
        this.teacher =  teacher;

    }

    // set a number of hours per week for the course subject  
    public void setNumberHoursPerWeek(int numberHoursPerWeek) {
        this.numberHoursPerWeek = numberHoursPerWeek;
    }

    // tells us if the cours is a free course or not
    public void setFreeClass(boolean freeClass) {
        this.freeClass = freeClass;
    }

    public String getName() {
        return name;
    }

    public String getTeacher() {
        return teacher;
    }

    public int getNumberHoursPerWeek() {
        return numberHoursPerWeek;
    }
    
    public boolean isFreeClass() {
        return freeClass;
    }
    
    public void print() {
        if (this.freeClass){
            System.out.println("Name : " + this.name + ", Teacher : " + this.teacher + ", Number of hours per week : " + this.numberHoursPerWeek + ", Free course"  );
        }
    }

}