package principal;

import modelo.ProductoDAO;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        dao.eliminarProducto(1);

        dao.consultarProductos();
    }
}