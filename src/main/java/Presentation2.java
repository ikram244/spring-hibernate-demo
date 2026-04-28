import dao.IDao;
import entities.Category;   // ✅ ajouté
import entities.Product;
import metier.CategoryDaoImpl;
import metier.ProductDaoImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<Category> categoryDao = (IDao<Category>) context.getBean("categoryDao");
        IDao<Product> productDao = (IDao<Product>) context.getBean("productDao");


        Category cat = new Category();
        cat.setName("Électronique");
        categoryDao.create(cat);

        Product p = new Product();
        p.setName("iPhone 15");
        p.setPrice(9999.0);
        p.setCategory(cat);
        productDao.create(p);

        System.out.println("Produit créé : " + p.getName()
                + " | Catégorie : " + p.getCategory().getName());
    }
}