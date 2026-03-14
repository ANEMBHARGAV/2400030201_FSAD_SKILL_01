package hibernatecrudskill2;

public class MainApp {

public static void main(String[] args) {

ProductDAO dao = new ProductDAO();

dao.insertProduct();
dao.getProduct(1);
dao.updateProduct(1);
dao.deleteProduct(2);

}

}