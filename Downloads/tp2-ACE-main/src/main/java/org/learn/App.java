package org.learn;

import metier.IMetier;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Main application entry point for the Dependency Injection Framework.
 * This class demonstrates the usage of Spring IoC container with XML configuration.
 */
public class App {
    
    /**
     * Main method that initializes the Spring context and executes business logic.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Enterprise Dependency Injection Framework");
        System.out.println("Version 2.1.0");
        System.out.println("========================================");
        
        ClassPathXmlApplicationContext applicationContext = null;
        
        try {
            // Initialize Spring Application Context from XML configuration
            applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
            
            // Retrieve business service bean from the container
            IMetier businessService = applicationContext.getBean("metier", IMetier.class);
            
            // Execute business calculation
            double calculationResult = businessService.calcul();
            
            System.out.println("========================================");
            System.out.println("Final Calculation Result: " + calculationResult);
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.err.println("Error during application execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Ensure proper resource cleanup
            if (applicationContext != null) {
                applicationContext.close();
            }
        }
    }
}
