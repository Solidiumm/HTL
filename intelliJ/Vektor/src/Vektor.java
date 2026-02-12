public class Vektor {

    private int[] menge;
    private int dimension;
    private int count;

    public Vektor(int dimension) {
        menge = new int[dimension];
        this.dimension = dimension;
        this.count = 0;
    }

    public int getDimension() {
        return dimension;
    }

    public int[] getMenge() {
        return menge;
    }

    public void vektorFuellen(int zahl){
        if (this.count < this.dimension){
            menge[count] = zahl;
            count++;
        } else {
            System.out.println("Kein platz mehr in Vektor");
        }

    }

    public int vektorMultiplizieren(Vektor v ){
        int skalar = 0;
        int[] menge2 = v.getMenge();
        if (v.getDimension() == this.dimension){
            for (int i = 0; i < menge.length; i++){
                skalar += menge[i] * menge2[i];
            }
        } else {
            System.out.println("Untershieldliche Dimension, geht nicht");
        }
        return skalar;
    }

    public int[] vektorAddieren(Vektor v){

        int[] addierteVektor= new int[this.dimension];
        int[] menge2 = v.getMenge();
        if (v.getDimension() == this.dimension){
            for (int i = 0; i < menge.length; i++){
                addierteVektor[i] = menge[i] + menge2[i];
            }
        }else {
            System.out.println("Untershieldliche Dimension, geht nicht");
        }
        return addierteVektor;
    }
}

