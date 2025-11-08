package metier;

/**
 * Business logic interface defining core calculation operations.
 * This interface abstracts the business logic layer from implementation details.
 */
public interface IMetier {
    /**
     * Performs the main business calculation.
     * 
     * @return the calculated result as a double
     */
    double calcul();
    
    /**
     * Performs a calculation with a custom multiplier.
     * 
     * @param multiplier the value to multiply with
     * @return the calculated result
     */
    default double calculWithMultiplier(double multiplier) {
        return calcul() * multiplier;
    }
}
