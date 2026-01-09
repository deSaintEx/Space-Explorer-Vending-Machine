package com.techelevator;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class MoneyChanger {

    int quarters;
    int dimes;
    int nickels;
    int pennies;

    public MoneyChanger() {}

    // takes in the remaining credits and converts it to change in coins, returning a coin map with
    // each type of coin and their amounts
    public Map<String, Integer> makeChange(BigDecimal remainingCredits) {
        Map<String, Integer> coinMap = new HashMap<>();
        int pennies = remainingCredits.multiply(BigDecimal.valueOf(100)).intValue();

        int quarters = pennies / 25;
        pennies %= 25;
        coinMap.put("quarters", quarters);

        int dimes = pennies / 10;
        pennies %= 10;
        coinMap.put("dimes", dimes);

        int nickels = pennies / 5;
        pennies %= 5;
        coinMap.put("nickels", nickels);

        return coinMap;
    }

}
