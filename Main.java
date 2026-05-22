import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {      

    ContaBancaria conta1 = new ContaBancaria();
    ContaBancaria conta2 = new ContaBancaria();
    ContaBancaria conta3 = new ContaBancaria();   

        conta1.setTitular("Luis");
        conta2.setTitular("Rodolfo");
        conta3.setTitular("Juliana");    

    conta1.setLimiteSaque(500);
    conta2.setLimiteSaque(300);
    conta3.setLimiteSaque(1000);  

    conta1.depositar(1000);
    conta2.depositar(500);
    conta3.depositar(2000);
        

    conta1.sacar(200);    
    conta2.sacar(700);     
    conta3.sacar(1500);    
    conta1.sacar(-10);     
      
    ArrayList<ContaBancaria> contas = new ArrayList<>();

        contas.add(conta1);
    contas.add(conta2);
    contas.add(conta3);
   
     System.out.println("Dados da sua conta: ");

        for (ContaBancaria conta : contas) {
            conta.exibirDados();
        }
    }
}




