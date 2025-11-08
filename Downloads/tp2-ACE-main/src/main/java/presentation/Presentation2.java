package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Presentation layer using annotation-based configuration.
 * This class demonstrates Spring's annotation-driven dependency injection
 * with profile-based bean activation.
 */
@Configuration
@ComponentScan(basePackages = {"dao", "metier", "presentation"})
public class Presentation2 {
    
    /**
     * Main method demonstrating annotation-based Spring configuration.
     * Activates the "development" profile for testing purposes.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Annotation-Based Configuration Demo ===");
        
        // Create Spring application context with annotation configuration
        AnnotationConfigApplicationContext applicationContext = 
            new AnnotationConfigApplicationContext();
        
        // Activate development profile for this execution
        applicationContext.getEnvironment().setActiveProfiles("development");
        
        // Register this configuration class
        applicationContext.register(Presentation2.class);
        
        // Refresh context to load all beans
        applicationContext.refresh();

        try {
            // Retrieve business service bean
            IMetier businessService = applicationContext.getBean(IMetier.class);

            // Execute business calculation
            double result = businessService.calcul();
            
            System.out.println("=== Calculation Result ===");
            System.out.println("Result: " + result);
            System.out.println("=================================");
            
        } finally {
            // Properly close the application context
            applicationContext.close();
        }
    }
}