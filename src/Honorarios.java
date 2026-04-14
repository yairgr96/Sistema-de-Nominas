public class Honorarios extends ServidorPublico{

    private int auditoriasCompletadas;
    private double tarifaPorAuditoria;

    public Honorarios(String rfc, String nombre, String apellido, int anioIngreso, int auditoriasCompletadas, double tarifaPorAuditoria){
        super(rfc, nombre, apellido, anioIngreso);

        this.auditoriasCompletadas = auditoriasCompletadas;
        this.tarifaPorAuditoria = tarifaPorAuditoria;
    }
    // Salario minimo garantizado
    private static final double sueldoMinimo = 9500;


    @Override
    public double calcularNominaMensual() {
        double sueldo = tarifaPorAuditoria * auditoriasCompletadas;

        if (sueldo != 0){
            return sueldoMinimo + sueldo;
        }
        return sueldoMinimo;
    }
}
