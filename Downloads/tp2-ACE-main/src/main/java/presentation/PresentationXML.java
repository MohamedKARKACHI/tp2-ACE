package presentation;

import metier.IMetier;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Presentation layer using XML-based Spring configuration.
 * This class demonstrates traditional XML-based dependency injection
 * and bean configuration management.
 */
public class PresentationXML {
    
    /**
     * Main method demonstrating XML-based Spring configuration.
     * Loads bean definitions from applicationContext.xml file.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== XML-Based Configuration Demo ===");
        
        ClassPathXmlApplicationContext applicationContext = null;
        
        try {
            // Load Spring application context from XML configuration file
            applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
            
            System.out.println("Spring context loaded successfully from XML configuration");
            
            // Retrieve business service bean using bean name
            IMetier businessService = applicationContext.getBean("metier", IMetier.class);
            
            // Execute business calculation
            double calculationResult = businessService.calcul();
            
            System.out.println("=== XML Configuration Result ===");
            System.out.println("Calculation Result: " + calculationResult);
            System.out.println("==================================");
            
        } catch (Exception e) {
            System.err.println("Error loading XML configuration: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Ensure proper resource cleanup
            if (applicationContext != null) {
                applicationContext.close();
            }
        }
    }
}