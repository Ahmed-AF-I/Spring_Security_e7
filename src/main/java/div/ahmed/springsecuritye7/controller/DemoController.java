package div.ahmed.springsecuritye7.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/demo")
    @PreAuthorize("hasAuthority('read')")
    public String demo1() {
        return "Hello World from demo 1";
    }

    @GetMapping("/demo2")
    @PreAuthorize("hasAnyAuthority('write', 'read')")
    public String demo2() {
        return "Hello World from demo2";
    }

    @GetMapping("/demo3/{smith}")
    @PreAuthorize("#something == authentication.name")
    public String demo3(
            @PathVariable("smith") String something
    ) {
        return "Hello World from demo3" + something;
    }

    @GetMapping("/demo4/{name}")
    @PreAuthorize("@demo4ConditionEvaluator.condition(#name)")
    public String demo4(
            @PathVariable String name
    ){
        return "Hello World from demo4 " + name ;
    }
}
