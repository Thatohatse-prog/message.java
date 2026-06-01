/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author nthat
 */
public class QuickChatIT {
    
    public QuickChatIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public     }

    /**
     * Test of main method, of class QuickChat.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        QuickChat.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessages method, of class QuickChat.
     */
    @Test
    public void testSendMessages() {
        System.out.println("sendMessages");
        Scanner input = null;
        int limit = 0;
        QuickChat.sendMessages(input, limit);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessagess method, of class QuickChat.
     */
    @Test
    public void testReturnTotalMessagess() {
        System.out.println("returnTotalMessagess");
        int expResult = 0;
        int result = QuickChat.returnTotalMessagess();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
void tearDown() {
    }
    
}
