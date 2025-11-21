import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite 2 valores");
        try {
            int numero1 = scan.nextInt();
            int numero2 = scan.nextInt();

             if (numero1 < numero2) {
                throw new ValorMaiorException("O primeiro valor deve ser maior que o segundo valor.");
            }
            int resultado = numero1 - numero2;
            
            for (int i = 0; i < resultado; i++) {
                System.out.println(i);
            } 

        } catch (InputMismatchException e){
            System.out.println("O valor precisa ser um número inteiro");
        } catch (ValorMaiorException e){
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Valores contados corretamente.");
            scan.close();
        }
    }
}
