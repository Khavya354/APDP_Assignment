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
public class product_peformanceTest {
    
    public product_peformanceTest() {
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
     * Test of ProductList method, of class product_peformance.
     */
    @Test
    public void testProductList() {
        System.out.println("ProductList");
        Product_Peformance instance = new Product_Peformance();
        ArrayList<Sales_code> expResult = null;
        ArrayList<Sales_code> result = instance.ProductList();
        assertEquals(expResult, result);
    }

    /**
     * Test of show_product method, of class product_peformance.
     */
    @Test
    public void testShow_product() {
        System.out.println("show_product");
        Product_Peformance instance = new Product_Peformance();
        instance.show_product();
    }

    /**
     * Test of sum method, of class product_peformance.
     */
    @Test
    public void testSum() {
        System.out.println("sum");
        Product_Peformance instance = new Product_Peformance();
        instance.sum();
    }

    /**
     * Test of main method, of class product_peformance.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Product_Peformance.main(args);
    }
    
}
