package dao;

/**
 * Data Access Object interface for retrieving numeric values.
 * This interface provides abstraction for data retrieval operations.
 */
public interface IDao {
    /**
     * Retrieves a numeric value from the data source.
     * 
     * @return a double value representing the retrieved data
     */
    double getValue();
    
    /**
     * Retrieves a value with a specific identifier.
     * 
     * @param identifier the unique identifier for the value
     * @return the value associated with the identifier
     */
    default double getValueById(String identifier) {
        return getValue();
    }
}
