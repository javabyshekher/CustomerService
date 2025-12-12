package in.ashokit.api;

import in.ashokit.entity.CustomerEntity;
import in.ashokit.feign.FriendFeignClient;
import in.ashokit.feign.PlanFeignClient;
import in.ashokit.model.CustomerProfile;
import in.ashokit.model.LoginRequest;
import in.ashokit.model.PlanData;
import in.ashokit.service.CustomerService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CustomerRestController {

//	private static final String PLAN_URL = "http://localhost:8081/api/v1/plans/{id}";
//	private static final String FRIEND_URL = "http://localhost:8082/api/v1/friend-contacts/{phoneNumber}";

    @Autowired
    CustomerService service;

    @Autowired
    PlanFeignClient pfc;

    @Autowired
    FriendFeignClient ffc;

    @PostMapping(value = "/customer/registration")
    public boolean addCustomer(@RequestBody CustomerEntity customer) {
        return service.registerCustomer(customer);
    }

    @PostMapping(value = "/customer/login")
    public boolean loginCustomer(@RequestBody LoginRequest loginRequest) {
        return service.loginCustomer(loginRequest);
    }

    @GetMapping("/customer/profile/{phoneNumber}")
    public ResponseEntity<CustomerProfile> showProfile(@PathVariable Long phoneNumber) {

        /*RestTemplate restTemplate = new RestTemplate();
        CustomerEntity customerEntity = service.readCustomer(phoneNumber);

        CustomerProfile customerProfile = new CustomerProfile();

        BeanUtils.copyProperties(customerEntity, customerProfile);

		// calling plan microservice
		ResponseEntity<PlanData> re = restTemplate.getForEntity(PLAN_URL, PlanData.class,
				customerEntity.getPlanId());

		PlanData planData = re.getBody();
		BeanUtils.copyProperties(planData, customerProfile);

		// calling friend microservice

		ParameterizedTypeReference<List<Object[]>> typeRef = new ParameterizedTypeReference<List<Object[]>>() {};

		ResponseEntity<List<Object[]>> re2 = restTemplate.exchange(FRIEND_URL, HttpMethod.GET, null, typeRef, phoneNumber);
		List<Object[]> friendsContactNumbers = re2.getBody();
		customerProfile.setFriendsContactNumbers(friendsContactNumbers);

        return ResponseEntity.ok(customerProfile);*/

        CustomerEntity customerEntity = service.readCustomer(phoneNumber);
        CustomerProfile customerProfile = new CustomerProfile();
        BeanUtils.copyProperties(customerEntity, customerProfile);

        // calling PlanService using FeignClient
        PlanData planData = fetchPlanData(customerProfile.getPlanId());
        BeanUtils.copyProperties(planData, customerProfile);

        // calling FriendService using FeignClient
        List<Object[]> friendsContacts = ffc.fetchFriends(phoneNumber);
        customerProfile.setFriendsContactNumbers(friendsContacts);

        return ResponseEntity.ok(customerProfile);
    }

    public PlanData fetchPlanData(String planId) {
        return pfc.fetchPlanData(planId);
    }

}










