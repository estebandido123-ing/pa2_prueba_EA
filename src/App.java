import com.edu.Pedido;
import com.edu.PedidoServices;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");


        Pedido p1 = new Pedido("Esteban Chachalo", "Coquita", 2.50, "EAchachalo");

        PedidoServices services =  new PedidoServices();

        services.registrar(p1);

        

    }
}
