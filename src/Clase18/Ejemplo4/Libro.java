package Clase18.Ejemplo4;

public class Libro {
    private String titulo;
    private long isbn;
    private String autor;
    private int añoPublicacion;
    
    private Pagina[] paginas;
    private int numeroPaginas;

    public Libro(String titulo, long isbn, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        
        this.paginas=new Pagina[50];
        for(int i=0;i<50;i++){
            this.paginas[i]=new Pagina("", 0);
        }
        this.numeroPaginas=0;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public long getIsbn() {
        return isbn;
    }

    public void setIsbn(long isbn) {
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int añoPublicacion) {
        this.añoPublicacion = añoPublicacion;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
    
    public void añadirPagina(Pagina pagina){
        if(this.numeroPaginas<50){
            this.paginas[this.numeroPaginas]=pagina;
            this.numeroPaginas++;
        }
    }
    
    public Pagina getPagina(int numeroPagina){
        for(int i=0;i<this.numeroPaginas;i++){
            if(this.paginas[i].getNumero()==numeroPagina){
                return this.paginas[i];
            }
        }
        return null;
    }
}
