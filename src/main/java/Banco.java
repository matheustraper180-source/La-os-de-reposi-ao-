import java.util.Scanner;

public class Banco {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int opcao = 0;

         do {
             System.out.println("     Menu     ");
             System.out.println("1 Ver saldo");
             System.out.println("2 Fazer Deposito ");
             System.out.println("3 Fazer Pix");
             System.out.println("4 Sair ");

             System.out.println("Escolha uma opcao");
             opcao = sc.nextInt();

             if (opcao == 1) {
                 System.out.println(" saldo é r$ 1000,00");}
             else if (opcao == 2) {
                 System.out.println("Deposito Realizado");}
             else if (opcao == 3){
                 System.out.println("Pix realizado");}
             else if (opcao == 4){
                 System.out.println("Programa Finalizado");}
             else{
                 System.out.println("opcao invalida");}


         }while (opcao != 4);


    }

}
