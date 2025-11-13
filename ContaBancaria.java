package GettersSetters;
import java.util.Scanner;

public class ContaBancaria {
    private String titular = "Guilherme";
    private double saldo = 0;


    //Titular
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
        System.out.printf("Titular da conta: %s\n",titular);
    }

    //Saldo
    public double getSaldo(){
        System.out.printf("Saldo atual: %.2f R$\n", saldo);
        return saldo;
    }

    //Métodos
    public double depositar(double valor){
        System.out.printf("%s quis depositar %.2fR$\n",titular,valor );
        if(valor<=0){
            System.out.println("Impossível depositar!");
            System.out.printf("Saldo atual: %.2f R$\n", saldo);

        }else{
            System.out.println("Depositado com sucesso!");
            saldo = saldo+valor;
            System.out.printf("Saldo atual: %.2f R$\n", saldo);
        }


        return saldo;
    }

    public double sacar(double valor){
        System.out.printf("%s quis sacar %.2fR$\n",titular, valor );
        if(valor<=0){
            System.out.println("Impossível sacar!");
            System.out.printf("Saldo atual: %.2f R$\n", saldo);

        }else if(saldo<valor){
            System.out.println("Impossível sacar!");
            System.out.printf("Saldo atual: %.2f R$\n", saldo);

        }else {
            System.out.print("Sacado com sucesso!");
            saldo = saldo - valor;
            System.out.printf("\nSaldo atual: %.2f R$\n", saldo);

        }

        return saldo;
    }
}
