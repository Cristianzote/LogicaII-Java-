package Clases;

public class Mesa extends Mueble{
    private String topform; //forma de laa tapa
    private double dimal; //altura
    private double diman; //ancho
    private String topmaterial; //Material de la tapa
    
    public Mesa(String code, String material, String descript, double price, String color, int avaibleU,
            String topform, double dimal, double diman, String topmaterial) {
        super(code, material, descript, price, color, avaibleU);
        this.topform = topform;
        this.dimal = dimal;
        this.diman = diman;
        this.topmaterial = topmaterial;
    }

    public String getTopform() {
        return topform;
    }

    public void setTopform(String topform) {
        this.topform = topform;
    }

    public double getDimal() {
        return dimal;
    }

    public void setDimal(double dimal) {
        this.dimal = dimal;
    }

    public double getDiman() {
        return diman;
    }

    public void setDiman(double diman) {
        this.diman = diman;
    }

    public String getTopmaterial() {
        return topmaterial;
    }

    public void setTopmaterial(String topmaterial) {
        this.topmaterial = topmaterial;
    }
    
    
}
