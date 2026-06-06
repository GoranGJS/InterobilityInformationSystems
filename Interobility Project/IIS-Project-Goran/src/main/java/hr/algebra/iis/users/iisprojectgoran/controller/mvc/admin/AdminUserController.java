package hr.algebra.iis.users.iisprojectgoran.controller.mvc.admin;

import hr.algebra.iis.users.iisprojectgoran.dto.UserDto;
import hr.algebra.iis.users.iisprojectgoran.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private static final String USERS_VIEW = "admin/users";
    private static final String USERS_REDIRECT = "redirect:/admin/users";

    private final UserService userService;

    @GetMapping
    public String listUsers(Model model) {
        addCommonModelAttributes(model, new UserDto("", "", "", ""), null);
        return USERS_VIEW;
    }

    @GetMapping("/edit/{name}")
    public String editUserForm(@PathVariable String name, Model model) {
        return userService.findByName(name)
                .map(userDto -> {
                    addCommonModelAttributes(model, userDto, name);
                    return USERS_VIEW;
                })
                .orElse(USERS_REDIRECT);
    }

    @PostMapping
    public String createUser(@ModelAttribute("userDto") UserDto userDto) {
        userService.saveNewUser(userDto);
        return USERS_REDIRECT;
    }

    @PostMapping("/edit/{name}")
    public String updateUser(@PathVariable String name, @ModelAttribute("userDto") UserDto userDto) {
        userService.update(name, userDto);
        return USERS_REDIRECT;
    }

    @PostMapping("/delete/{name}")
    public String deleteUser(@PathVariable String name, RedirectAttributes redirectAttributes) {
        try {
            userService.deleteByName(name);
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("userError", ex.getMessage());
        }
        return USERS_REDIRECT;
    }

    private void addCommonModelAttributes(Model model, UserDto userDto, String editingUserName) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("userDto", userDto);
        model.addAttribute("editingUserName", editingUserName);
    }
}
