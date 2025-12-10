package in.ashokit.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "FRIENDSERVICE")
public interface FriendFeignClient {
    @GetMapping(value="/api/v1/friend-contacts/{phoneNumber}")
    List<Object[]> fetchFriends(@PathVariable Long phoneNumber);
}
