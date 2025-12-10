package in.ashokit.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PlanData {

    private String planId;

    private String planName;

    private String description;

    private String validity;

}
