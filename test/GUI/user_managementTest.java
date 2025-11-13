/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package GUI;

import Code.user_code;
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
public class user_managementTest {
    
    public user_managementTest() {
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
     * Test of usertList method, of class user_management.
     */
    @Test
    public void testUsertList() {
        System.out.println("usertList");
        User_Management instance = new User_Management();
        ArrayList<user_code> expResult = null;
        ArrayList<user_code> result = instance.usertList();
        assertEquals(expResult, result);
    }

    /**
     * Test of show_user method, of class user_management.
     */
    @Test
    public void testShow_user() {
        System.out.println("show_user");
        User_Management instance = new User_Management();
        instance.show_user();
    }

    /**
     * Test of main method, of class user_management.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        User_Management.main(args);
    }
    
}
