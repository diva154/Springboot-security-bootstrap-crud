package habsida.spring.boot_security.demo.controller;


import habsida.spring.boot_security.demo.model.User;
import habsida.spring.boot_security.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public String adminPage(Model model, @AuthenticationPrincipal User currentUser) {
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("newUser", new User());
        model.addAttribute("allRoles", userService.getAllRoles());
        return "admin";
    }

    @PostMapping("/save")
    public String saveUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
        @RequestParam(value = "roleIds", required = false) List<Long> roleIds,
        @AuthenticationPrincipal User currentUser,
            Model model) {

        // 1.Require password only when creating a new user
        if (user.getId() == null && (user.getPassword() == null || user.getPassword().isBlank())) {
            bindingResult.rejectValue("password", "NotBlank", "Password is required");
        }
        // 2. Check for duplicate email (for both create and edit)
        if (user.getEmail() != null && !user.getEmail().isBlank()) {
            userService.findByEmail(user.getEmail().trim()).ifPresent(existingUser -> {
                if (user.getId() == null || !existingUser.getId().equals(user.getId())) {
                    bindingResult.rejectValue("email", "Duplicate.user.email", "A user with this email already exists");
                }
            });
        }
        // 3. Require at least one role to be selected
        if (roleIds == null || roleIds.isEmpty()) {
            bindingResult.rejectValue("roles", "NotEmpty", "Please select at least one role");
        }
        if (bindingResult.hasErrors()) {
            // Restore selected roles on the model attribute so checkboxes stay checked
            user.setRoles(userService.getRolesByIds(roleIds));
            model.addAttribute("allRoles", userService.getAllRoles());
            model.addAttribute("currentUser", currentUser); // MOVED HERE (shared by both branches)
            model.addAttribute("users", userService.getAllUsers());

            if (user.getId() == null) {
                // Re-render admin.html with the "New User" tab open and user inputs preserved
                model.addAttribute("newUser", user);
                model.addAttribute(BindingResult.MODEL_KEY_PREFIX + "newUser", bindingResult);
                model.addAttribute("activeTab", "new");}
                else {
                    model.addAttribute("newUser", new User());
                    model.addAttribute("editUser", user);
                    model.addAttribute(BindingResult.MODEL_KEY_PREFIX + "editUser", bindingResult);
                    model.addAttribute("editUserId", user.getId());
                }
                return "admin";
        }
        if (user.getId() == null) {
            userService.saveUser(user, roleIds);
        } else {
            userService.updateUser(user, roleIds);
        }
        return "redirect:/admin";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/admin";

    }
}


