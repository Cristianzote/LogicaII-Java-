package Clase12;

public class Programador extends Empleado{
        private int lineasDeCodigoPorHora;
        private String lenguajeDominante;

        public Programador() {
        }
        
        public Programador(int LineasDeCodigoPorHora, String LenguajeDominante, String nombre, String cedula, int edad, boolean casado, double salario) {
            super(nombre, cedula, edad, casado, salario);
            this.lineasDeCodigoPorHora = LineasDeCodigoPorHora;
            this.lenguajeDominante = LenguajeDominante;
        }
        
        @Override
        public String ImprimirEmpleado(){
            String cad=super.ImprimirEmpleado()+"\nLineas de código por hora: "+lineasDeCodigoPorHora+
                    "\nLenguaje dominante: "+lenguajeDominante;
            return cad;
        }
    }
