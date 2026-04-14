public class MotorNominas {

    public static void main(String[] args) {

        ServidorPublico [] servidorP = new ServidorPublico [4];

        servidorP[0] = new FuncionarioPlaza("GORY", "Yair", "Gonzalez", 4, 7000);
        servidorP[1] = new FuncionarioPlaza("GORGO", "Teresa", "Gonzalez", 9, 7900);
        servidorP[2] = new Honorarios("RGJID", "Sandra", "Perez", 1, 1, 400);
        servidorP[3] = new Honorarios("THHTD", "Mary", "Morou", 9, 6, 400);

        for (ServidorPublico servidor: servidorP){
            System.out.println("Recibo de los empleados: " + servidor.generarRecibo());
            System.out.println("Salario:" + servidor.calcularNominaMensual());
        }
    }
}
