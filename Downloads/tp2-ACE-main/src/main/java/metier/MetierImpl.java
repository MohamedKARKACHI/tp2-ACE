package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * Business logic implementation that performs calculations based on data access.
 * This service uses dependency injection to access data through the DAO layer.
 */
@Service("businessService")
@Component
public class MetierImpl implements IMetier {

    private static final double CALCULATION_MULTIPLIER = 2.0;
    
    private IDao dataAccessObject;

    /**
     * Constructor-based dependency injection.
     * 
     * @param dataAccessObject the DAO implementation to use
     */
    @Autowired
    public MetierImpl(@Qualifier("developmentDao") IDao dataAccessObject) {
        this.dataAccessObject = dataAccessObject;
        System.out.println("Business service initialized with DAO: " + dataAccessObject.getClass().getSimpleName());
    }

    /**
     * Setter for dependency injection (alternative to constructor injection).
     * 
     * @param dataAccessObject the DAO implementation to set
     */
    public void setDao(IDao dataAccessObject) {
        this.dataAccessObject = dataAccessObject;
    }

    @Override
    public double calcul() {
        double baseValue = dataAccessObject.getValue();
        double result = baseValue * CALCULATION_MULTIPLIER;
        System.out.println("Business calculation: " + baseValue + " * " + CALCULATION_MULTIPLIER + " = " + result);
        return result;
    }
    
    @Override
    public double calculWithMultiplier(double multiplier) {
        double baseValue = dataAccessObject.getValue();
        return baseValue * multiplier;
    }
}