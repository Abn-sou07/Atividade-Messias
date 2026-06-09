
public class Conta {

    public static void main(String[] args) {

        Conta conta = new Conta();

        conta.setNumero(123);
        conta.setTitular("Abner");

        conta.depositar(500);
        conta.sacar(100);

        System.out.println("Número: " + conta.numero);
        System.out.println("Titular: " + conta.titular);
        System.out.println("Saldo: " + conta.saldo);
    }
}