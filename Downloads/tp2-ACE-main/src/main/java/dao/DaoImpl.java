package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

/**
 * Production implementation of the Data Access Object.
 * This implementation is activated only when the "production" profile is active.
 */
@Repository("productionDao")
@Profile("production")
@Component
public class DaoImpl implements IDao {
    
    private static final double PRODUCTION_VALUE = 100.0;
    
    @Override
    public double getValue() {
        System.out.println("[PRODUCTION] Retrieving production data value");
        return PRODUCTION_VALUE;
    }
    
    @Override
    public double getValueById(String identifier) {
        System.out.println("[PRODUCTION] Fetching value for identifier: " + identifier);
        return PRODUCTION_VALUE;
    }
}