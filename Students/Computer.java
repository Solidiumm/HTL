
public class Computer {
    public String model;
    public double taktfrequenz;
    public int speicher;
    public boolean notebook;
    public boolean hdd;
    
    public Computer() {
        setModel("Acer");
        setTaktfrequenz(1.9);
        setSpeicher(500);
        setNotebook(true);
        setHdd(true);
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String newModel) {
        if (newModel != null && !newModel.equals("")) {
            
        }
        this.model = newModel;
    }
    
    public double getTaktfrequenz() {
        return taktfrequenz;
    }
    
    public void setTaktfrequenz(double newTaktfrequenz) {
        this.taktfrequenz = newTaktfrequenz;
    }
    
    public int getSpeicher() {
        return speicher;
    }
    
    public void setSpeicher(int newSpeicher) {
        this.speicher = newSpeicher;
    }
    
    public boolean getNotebook() {
        return notebook;
    }
    
    public void setNotebook(boolean newNotebook) {
        this.notebook = newNotebook;
    }
    
    public boolean getHdd() {
        return hdd;
    }
    
    public void setHdd(boolean newHdd) {
        this.hdd = newHdd;
    }
    
    
    public void printComputer(){
        if(notebook && hdd){
            System.out.println("Model : " + model + ", Speicher : " + speicher + "GB, Taktfrequenz : " + taktfrequenz + "Ghz, Notebook, " + "Fesplatte : HDD");
        }else if(notebook && !hdd){
            System.out.println("Model : " + model + ", Speicher : " + speicher + "GB, Taktfrequenz : " + taktfrequenz + "Ghz, Notebook, " + "Fesplatte : SSD");
        }else if(!notebook && hdd){
            System.out.println("Model : " + model + ", Speicher : " + speicher + "GB, Taktfrequenz : " + taktfrequenz + "Ghz, Nicht ein Notebook, " + "Fesplatte : HDD");
        }else{
            System.out.println("Model : " + model + ", Speicher : " + speicher + "GB, Taktfrequenz : " + taktfrequenz + "Ghz, Nicht ein Notebook, " + "Fesplatte : SSD");
        }
    }
}