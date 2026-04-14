public abstract class ServidorPublico {

    private String rfc;
    private String nombre;
    private String apellido;
    private int anioIngreso;

    public ServidorPublico (String rfc, String nombre, String apellido, int anioIngreso){
        this.rfc = rfc;
        this.nombre = nombre;
        this.apellido = apellido;
        this.anioIngreso = anioIngreso;
    }
    public ServidorPublico(){}

    public String generarRecibo(){

        return "RFC: " + this.getRfc() + " Nombre: " + this.getNombre() + " Salario: " + this.calcularNominaMensual() ;
    }

    public abstract double calcularNominaMensual();

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getAnioIngreso() {
        return anioIngreso;
    }

    public void setAnioIngreso(int anioIngreso) {
        this.anioIngreso = anioIngreso;
    }
}
