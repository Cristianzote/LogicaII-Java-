package Clases;

public class Silla extends Mueble{
    private String mattapiz; //material del tapiz 
    private String tapizcolor; // color del material
    private double densidadesp; //desidad espuma
    
    public Silla(String code, String material, String descript, double price, String color, int avaibleU,
            String mattapiz, String tapizcolor, double densidadesp) {
        super(code, material, descript, price, color, avaibleU);
        this.mattapiz = mattapiz;
        this.tapizcolor = tapizcolor;
        this.densidadesp = densidadesp;
    }

    public String getMattapiz() {
        return mattapiz;
    }

    public void setMattapiz(String mattapiz) {
        this.mattapiz = mattapiz;
    }

    public String getTapizcolor() {
        return tapizcolor;
    }

    public void setTapizcolor(String tapizcolor) {
        this.tapizcolor = tapizcolor;
    }

    public double getDensidadesp() {
        return densidadesp;
    }

    public void setDensidadesp(double densidadesp) {
        this.densidadesp = densidadesp;
    }
    
    
}
