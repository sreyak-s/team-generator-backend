package sreyaktomfoolery.teamgenerator;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class TeamController {

    @PostMapping("/generate")
    public Map<String, List<String>> generate(@RequestBody List<String> players) {

        RandomTeam obj = new RandomTeam(players);
        return obj.createTeam();
    }
}
