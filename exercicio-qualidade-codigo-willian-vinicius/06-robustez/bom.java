import java.util.Scanner;

public class bom {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            int numero = sc.nextInt();
            System.out.println(numero);
        }catch(Exception e){
            System.out.println("Entrada inválida");
        }

    }

}