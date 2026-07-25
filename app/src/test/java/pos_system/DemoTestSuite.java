package pos_system;

import org.junit.jupiter.api.Test;

import pos_system.models.Taxation;
import pos_system.models.OrderManager;
import pos_system.models.OrderItem;
import pos_system.models.OrderItem.Option;

import java.util.ArrayList;
import java.util.List;

import pos_system.util.Util;
import pos_system.database.Product;
import pos_system.database.ProductDatabase;

import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

import org.junit.jupiter.api.BeforeAll;

// Sortieren Sie Ihre Tests sinnvoll in Klassen ein, die sich mit ähnlichen Tests beschäftigen. Denken Sie an
// Kohäsion aus SWT. Gradle erkennt alle Klassen automatisch. Wenn Sie eine neue Klasse mit Tests erstellen,
// müssen Sie nichts weiter machen, außer die Tests laufen zu lassen.
class DemoTestSuite {
    
    @BeforeAll
    static void setupDatabase() {
        // Die Produkt-Datenbank ist für einige Tests wichtig. Setzen Sie entweder diese über init() oder, wenn
        // gefordert, mocken Sie die Datenbank.
        ProductDatabase.init();
    }
    
    // Dies ist ein Test. Erinnern Sie sich daran, wie wir Tests in der Vorlesung und Übung definiert haben.
    // Auch hier gilt das Single-Responsibility-Principle. Ein JUnit @Test sollte genau einen Tests
    // "auf Papier" abdecken und nicht mehr.
    /*
    @Test
    void succeedingExampleTest2() {
        // Machen Sie sich mit der API der Software in der JavaDoc vertraut.
        Product product = ProductDatabase.getProductById(0);
        
        // Sie können assert oder die JUnit assert-Familie (assertEquals, ...) verwenden.
        assert product.getId() == 0;
    }
    
    @Test
    void failingExampleTest2() {
        Product product = ProductDatabase.getProductById(1);
        assertEquals(product.getName(), "Reis");
    }
    */
    
    @Test
    void t1() {
        Product product = ProductDatabase.getProductById(1);
        Taxation tax = new Taxation();
        assertEquals(tax.getTax(product, true), 0.07);
    }
    
    @Test
    void t2() {
        Product product = ProductDatabase.getProductById(1);
        Taxation tax = new Taxation();
        assertEquals(tax.getTax(product, false), 0.19);
    }
    
    @Test
    void t3() {
        Product product = ProductDatabase.getProductById(10);
        Taxation tax = new Taxation();
        assertEquals(tax.getTax(product, true), 0.19);
    }
    
    @Test
    void t4() {
        Product product = ProductDatabase.getProductById(35);
        Taxation tax = new Taxation();
        assertEquals(tax.getTax(product, true), 0.07);
    }
    
    @Test
    void t5() {
        Product product = ProductDatabase.getProductById(35);
        Taxation tax = new Taxation();
        assertEquals(tax.getTax(product, false), 0.19);
    }
    
    @Test
    void t11() {
        Util util = new Util();
        double rprice = util.roundPrice(1.222);
        assertEquals(rprice, 1.22);   
    }
    
    @Test
    void t12() {
        Util util = new Util();
        double rprice = util.roundPrice(0);
        assertEquals(rprice, 0);   
    }
    
    @Test
    void t13() {
        Util util = new Util();
        double rprice = util.roundPrice(-0.227);
        assertEquals(rprice, -0.23);   
    }
    
    
    @Test
    void t21() {
        String allergen = ProductDatabase.getAllergenById(3);
        assertEquals(allergen, "Eier");
    }
    
    @Test
    void t22() {
        String allergen = ProductDatabase.getAllergenById(-1);
        assertEquals(allergen, null);
    }

    @Test
    void t31() {
        OrderManager orderManager = new OrderManager();
        try { 
            orderManager.newOrder();
            OrderItem item = new OrderItem(null, null, null);
            orderManager.addOrderItem(item);
            orderManager.setSelectedOrderItem(item);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        assertEquals(orderManager.getSelectedOrderItem(), null);
    }

    @Test
    void t32() {
        Product product = ProductDatabase.getProductById(1);
        Option option = new Option(ProductDatabase.getFoodOptionById(6), 1.00);
        List<OrderItem.Option> optionlist = new ArrayList<>();
        optionlist.add(option);
        OrderItem item = new OrderItem(product, null, optionlist);
        List<OrderItem.Option> list1 = item.getAvailableFoodOptions();
        List<OrderItem.Option> list2 = item.getFoodOptions();
        
        boolean b = false;
        for(int i = 0; i < list2.size(); i++) {
            if(list1.contains(list2.get(i))) {
                b = true;
                break;
            }
        }

        assertEquals(b, true);
    }

}
