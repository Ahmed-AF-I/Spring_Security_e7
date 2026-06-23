package div.ahmed.springsecuritye7.security.method;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component(value = "demo4ConditionEvaluator")
public class Demo4ConditionEvaluator {

    public boolean condition(String name){
        String currentPrincipalName = Objects
                .requireNonNull(
                        SecurityContextHolder
                        .getContext()
                        .getAuthentication())
                .getName();

        return name != null && name.equals(currentPrincipalName);
    }
}
