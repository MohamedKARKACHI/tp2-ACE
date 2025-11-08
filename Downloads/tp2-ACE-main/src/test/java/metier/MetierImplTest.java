package metier;

import dao.IDao;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Unit tests for the MetierImpl business service implementation.
 * Tests verify the correctness of business calculations with various scenarios.
 */
public class MetierImplTest {

    private MetierImpl businessService;
    private IDao mockDataAccessObject;
    private static final double TEST_VALUE = 10.0;
    private static final double EXPECTED_RESULT = 20.0;
    private static final double DELTA = 0.001;

    /**
     * Setup method executed before each test.
     * Initializes test objects and dependencies.
     */
    @Before
    public void setUp() {
        // Create a mock implementation of IDao for testing
        mockDataAccessObject = new IDao() {
            @Override
            public double getValue() {
                return TEST_VALUE;
            }
            
            @Override
            public double getValueById(String identifier) {
                return TEST_VALUE;
            }
        };

        // Create business service instance and inject mock dependency
        businessService = new MetierImpl(mockDataAccessObject);
    }

    /**
     * Test the standard calculation method.
     * Verifies that the calculation multiplies the DAO value by 2.
     */
    @Test
    public void testCalcul() {
        // Execute the calculation
        double actualResult = businessService.calcul();
        
        // Verify the result matches expected value
        Assert.assertEquals("Calculation result should be " + EXPECTED_RESULT, 
                          EXPECTED_RESULT, actualResult, DELTA);
    }
    
    /**
     * Test calculation with custom multiplier.
     * Verifies the calculWithMultiplier method works correctly.
     */
    @Test
    public void testCalculWithMultiplier() {
        double customMultiplier = 3.5;
        double expectedCustomResult = TEST_VALUE * customMultiplier;
        
        double actualResult = businessService.calculWithMultiplier(customMultiplier);
        
        Assert.assertEquals("Custom multiplier calculation failed", 
                          expectedCustomResult, actualResult, DELTA);
    }
}

