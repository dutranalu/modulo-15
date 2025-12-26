public class Main {

    public static void main(String[] args) {

        // Cliente que compra carro elétrico
        FabricaDeCarros fabricaEletrica = new FabricaDeCarrosEletricos();
        Cliente clienteEletrico = new Cliente(
                fabricaEletrica,
                "Alice",
                28,
                "Vermelho"
        );
        clienteEletrico.montarCarro();

        System.out.println("-----------------------");

        // Cliente que compra carro a gasolina
        FabricaDeCarros fabricaGasolina = new FabricaDeCarrosGasolina();
        Cliente clienteGasolina = new Cliente(
                fabricaGasolina,
                "Bob",
                35,
                "Azul"
        );
        clienteGasolina.montarCarro();
    }
}
