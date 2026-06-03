package Clases;

abstract public class Mueble {
    private String code;
    private String material;
    private String descript;
    private double price;
    private String color; 
    private int cantdisponible; //unidades disponibles
    
    public Mueble(String code, String material, String descript, double price, String color, int cantdisponible) {
        this.code = code;
        this.material = material;
        this.descript = descript;
        this.price = price;
        this.color = color;
        this.cantdisponible = cantdisponible;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getDescript() {
        return descript;
    }

    public void setDescript(String descript) {
        this.descript = descript;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getCantdisponible() {
        return cantdisponible;
    }

    public void setCantdisponible(int cantdisponible) {
        this.cantdisponible = cantdisponible;
    }
    
    

    public boolean hayStock(int cantidad) {
        return cantdisponible >= cantidad;
    }

    public void reducirStock(int cantidad) {
        cantdisponible -= cantidad;
    }

}
