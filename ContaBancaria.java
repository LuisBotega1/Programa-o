

public class ContaBancaria {

  
    private String titular;
    private double saldo;
    private double limiteSaque;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {

        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Nome inválido");
        } else {
            this.titular = titular;
        }
    }

    public double getSaldo() {
        return saldo;
    }

   

    public double getLimiteSaque() {
        return limiteSaque;
    }

    public void setLimiteSaque(double limiteSaque) {

        if (limiteSaque <= 0) {
            System.out.println("Limite inválido");
        } else {
            this.limiteSaque = limiteSaque;
        }
    }

  

    public void depositar(double valor) {

        if (valor <= 0) {
            System.out.println("Valor de depósito inválido");
        } else {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso");
        }
    }

  

    public void sacar(double valor) {

        if (valor <= 0) {
            System.out.println("Valor inválido");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente");
        } else if (valor > limiteSaque) {
            System.out.println("Limite de saque ultrapassado");
        } else {
            saldo -= valor;
            System.out.println("Saque realizado ");
        }
    }



    public void exibirDados() {

        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Limite de saque: R$ " + limiteSaque);
       
    }
}