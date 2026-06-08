package hr.algebra.iis.users.iisprojectgoran.controller.mvc;

import hr.algebra.iis.users.iisprojectgoran.dto.GraphQlPageResultDto;
import hr.algebra.iis.users.iisprojectgoran.service.GraphQlPageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class GraphQlMvcController {

    private final GraphQlPageService graphQlPageService;

    @GetMapping("/graphql-ui")
    public String graphqlUi(Model model) {
        model.addAttribute("query", graphQlPageService.defaultQuery());
        model.addAttribute("examples", graphQlPageService.exampleQueries());
        model.addAttribute("result", null);
        return "graphql";
    }

    @PostMapping("/graphql-ui")
    public String runQuery(@RequestParam String query, Model model) {
        GraphQlPageResultDto result = graphQlPageService.execute(query);
        model.addAttribute("query", result.getQuery());
        model.addAttribute("examples", graphQlPageService.exampleQueries());
        model.addAttribute("result", result);
        return "graphql";
    }
}
