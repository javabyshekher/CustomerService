package in.ashokit.feign;

import in.ashokit.model.PlanData;
import org.springframework.stereotype.Component;

@Component
public class MyPlanFeignClient implements PlanFeignClient {
    @Override
    public PlanData fetchPlanData(String planId) {
        return new PlanData("","","","");
    }
}
