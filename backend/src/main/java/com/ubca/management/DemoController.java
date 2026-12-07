package com.ubca.management;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo")
public class DemoController {

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {
        return Map.of(
            "association", Map.of(
                "nameEnglish", "Utkal Baptist Church Association",
                "nameOdia", "ଉତ୍କଳ ବାପ୍ଟିଷ୍ଟ ଚର୍ଚ୍ଚ ଆସୋସିଏସନ",
                "location", "Odisha, India"
            ),
            "metrics", List.of(
                Map.of("label", "Active churches", "value", 8, "tone", "green"),
                Map.of("label", "Sub-branches", "value", 14, "tone", "gold"),
                Map.of("label", "Samilani committees", "value", 32, "tone", "blue"),
                Map.of("label", "Leadership appointments", "value", 47, "tone", "rose")
            ),
            "churches", List.of(
                Map.of("nameEnglish", "Cuttack Baptist Church", "nameOdia", "କଟକ ବାପ୍ଟିଷ୍ଟ ଚର୍ଚ୍ଚ", "status", "Active", "subBranches", 3, "pastors", 2),
                Map.of("nameEnglish", "Bhubaneswar Central Church", "nameOdia", "ଭୁବନେଶ୍ୱର ସେଣ୍ଟ୍ରାଲ ଚର୍ଚ୍ଚ", "status", "Active", "subBranches", 2, "pastors", 1),
                Map.of("nameEnglish", "Berhampur Baptist Church", "nameOdia", "ବରହମପୁର ବାପ୍ଟିଷ୍ଟ ଚର୍ଚ୍ଚ", "status", "Active", "subBranches", 4, "pastors", 1),
                Map.of("nameEnglish", "Balasore Grace Church", "nameOdia", "ବାଲେଶ୍ୱର ଗ୍ରେସ୍ ଚର୍ଚ୍ଚ", "status", "Active", "subBranches", 2, "pastors", 1),
                Map.of("nameEnglish", "Sambalpur Baptist Church", "nameOdia", "ସମ୍ବଲପୁର ବାପ୍ଟିଷ୍ଟ ଚର୍ଚ୍ଚ", "status", "Active", "subBranches", 3, "pastors", 1)
            ),
            "committees", List.of(
                Map.of("type", "Mandali Samilani", "instances", 8, "members", 48, "openPositions", 3),
                Map.of("type", "Youth Samilani", "instances", 8, "members", 64, "openPositions", 5),
                Map.of("type", "Sundayschool Samilani", "instances", 8, "members", 56, "openPositions", 2),
                Map.of("type", "Mahila Samilani", "instances", 8, "members", 72, "openPositions", 4)
            ),
            "appointments", List.of(
                Map.of("name", "Samuel Mohanty", "role", "Mandali President", "church", "Cuttack Baptist Church", "status", "Active"),
                Map.of("name", "Elisha Das", "role", "Youth Secretary", "church", "Bhubaneswar Central Church", "status", "Active"),
                Map.of("name", "Miriam Behera", "role", "Mahila Cashier", "church", "Berhampur Baptist Church", "status", "Active"),
                Map.of("name", "Joshua Nayak", "role", "Church Secretary", "church", "Balasore Grace Church", "status", "Active"),
                Map.of("name", "Ruth Pradhan", "role", "Sundayschool Secretary", "church", "Sambalpur Baptist Church", "status", "Active")
            ),
            "announcements", List.of(
                Map.of("title", "Association planning meeting", "titleOdia", "ସଂଘ ପରିକଳ୍ପନା ବୈଠକ", "audience", "All churches", "published", "2026-12-01", "status", "Published"),
                Map.of("title", "Youth fellowship orientation", "titleOdia", "ୟୁବ ସହଭାଗୀତା ଅଭିମୁଖୀକରଣ", "audience", "Youth Samilani", "published", "2026-11-28", "status", "Published"),
                Map.of("title", "Pastor and deacon assembly", "titleOdia", "ପାସ୍ତର ଓ ଡିକନ ସଭା", "audience", "Church leadership", "published", "2026-11-24", "status", "Published")
            ),
            "events", List.of(
                Map.of("title", "Christmas planning meeting", "titleOdia", "କ୍ରିସ୍ମସ ପରିକଳ୍ପନା ବୈଠକ", "date", "2026-12-12", "venue", "Cuttack Baptist Church", "status", "Published"),
                Map.of("title", "Odia worship workshop", "titleOdia", "ଓଡ଼ିଆ ପୂଜା କାର୍ଯ୍ୟଶାଳା", "date", "2026-12-18", "venue", "Bhubaneswar Central Church", "status", "Published"),
                Map.of("title", "Youth convention", "titleOdia", "ୟୁବ କନଭେନସନ", "date", "2027-01-08", "venue", "Berhampur Baptist Church", "status", "Draft")
            )
        );
    }
}
