import GettersSetters.ContaBancaria;
import Metodos.Personagem;
import Visibilidade.FestaVIP;
import GettersSetters.Pessoa;
public class App {
    static void main(String[] args) {

    ContaBancaria cb = new ContaBancaria();
    cb.setTitular("João");
System.out.println("-----------------");
    cb.getSaldo();
System.out.println("-----------------");
    cb.depositar(500);
System.out.println("-----------------");
    cb.depositar(150);
System.out.println("-----------------");
    cb.sacar(200);
System.out.println("-----------------");
    cb.sacar(1999);







    }
}
