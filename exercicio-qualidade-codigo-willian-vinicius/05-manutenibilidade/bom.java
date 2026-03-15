public class bom {

    public static double calcularAumento(double salario, double percentual){
        return salario + (salario * percentual);
    }

    public static void main(String[] args) {
        double novoSalario = calcularAumento(1000,0.1);
        System.out.println(novoSalario);
    }

}