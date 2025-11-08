package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

/**
 * Development implementation of the Data Access Object.
 * This implementation provides mock data for development and testing purposes.
 */
@Repository("developmentDao")
@Profile("development")
@Component
public class DaoImpl2 implements IDao {
    
    private static final double DEVELOPMENT_VALUE = 150.0;
    
    @Override
    public double getValue() {
        System.out.println("[DEVELOPMENT] Retrieving development mock data");
        return DEVELOPMENT_VALUE;
    }
    
    @Override
    public double getValueById(String identifier) {
        System.out.println("[DEVELOPMENT] Fetching mock value for: " + identifier);
        return DEVELOPMENT_VALUE;
    }
}