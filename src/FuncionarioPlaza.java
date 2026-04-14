public class FuncionarioPlaza extends  ServidorPublico{

    private double salarioBase;

    FuncionarioPlaza(String rfc, String nombre, String apellido, int anioIngreso, double salarioBase){
        super(rfc, nombre, apellido, anioIngreso);

        this.salarioBase = salarioBase;
    }

    @Override
    public double calcularNominaMensual() {

        if (getAnioIngreso() < 2){

            return salarioBase;

        } else if (getAnioIngreso() >= 3) {
            //Calcular 7% del salario base
            double aumentoAntiguedad = 0.7;
            double primaAntiguedad =  salarioBase * aumentoAntiguedad;
            return primaAntiguedad + salarioBase;

        } else if (getAnioIngreso() >= 4 || getAnioIngreso() >= 8) {
            //Calcular 11% del salario base
            double aumentoAntiguedad = 0.11;
            double primaAntiguedad =  salarioBase * aumentoAntiguedad;
            return primaAntiguedad + salarioBase;

        } else if (getAnioIngreso() >= 9) {
            //Calcular 17% del salario base
            double aumentoAntiguedad = 0.17;
            double primaAntiguedad =  salarioBase * aumentoAntiguedad;
            return primaAntiguedad + salarioBase;
        }
        return 0;
    }
}
