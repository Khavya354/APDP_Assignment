/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package GUI;

import Code.Sales_code;
import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author khaviya
 */
public class regional_salesTest {
    
    public regional_salesTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of ProductList method, of class regional_sales.
     */
    @Test
    public void testProductList() {
        System.out.println("ProductList");
        Regional_Sales instance = new Regional_Sales();
        ArrayList<Sales_code> expResult = null;
        ArrayList<Sales_code> result = instance.ProductList();
        assertEquals(expResult, result);
    }

    /**
     * Test of show_product method, of class regional_sales.
     */
    @Test
    public void testShow_product() {
        System.out.println("show_product");
        Regional_Sales instance = new Regional_Sales();
        instance.show_product();
    }

    /**
     * Test of main method, of class regional_sales.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Regional_Sales.main(args);
    }
    
}
