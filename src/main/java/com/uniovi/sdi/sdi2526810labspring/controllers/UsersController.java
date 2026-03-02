package com.uniovi.sdi.sdi2526810labspring.controllers;

import com.uniovi.sdi.sdi2526810labspring.entities.Mark;
import com.uniovi.sdi.sdi2526810labspring.entities.User;
import com.uniovi.sdi.sdi2526810labspring.repositories.MarksRepository;
import com.uniovi.sdi.sdi2526810labspring.services.MarksService;
import com.uniovi.sdi.sdi2526810labspring.services.RolesService;
import com.uniovi.sdi.sdi2526810labspring.services.SecurityService;
import com.uniovi.sdi.sdi2526810labspring.services.UsersService;
import com.uniovi.sdi.sdi2526810labspring.validators.SignUpFormValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsersController {
    private final UsersService usersService;
    private final SecurityService securityService;
    private final SignUpFormValidator signUpFormValidator;
    private final RolesService rolesService;
    private final MarksRepository marksRepository;
    private final MarksService marksService;

    public UsersController(UsersService usersService, SecurityService securityService, SignUpFormValidator signUpFormValidator, RolesService rolesService, MarksRepository marksRepository, MarksService marksService) {
        this.usersService = usersService;
        this.securityService = securityService;
        this.signUpFormValidator = signUpFormValidator;
        this.rolesService = rolesService;
        this.marksRepository = marksRepository;
        this.marksService = marksService;
    }
    @GetMapping("/user/list")
    public String getListado(Model model,
                             @RequestParam(value = "searchText", required = false) String searchText) {
        model.addAttribute("rolesList", rolesService.getRoles());
        if(searchText!=null){
            model.addAttribute("usersList", usersService.getUsersByNameOrLastName(searchText));
        }else{
            model.addAttribute("usersList", usersService.getUsers());
        }

        return "user/list";
    }
    @GetMapping(value = "/user/add")
    public String getUser(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("rolesList", rolesService.getRoles());

        return "user/add";
    }
    @PostMapping(value = "/user/add")
    public String setUser( @ModelAttribute User user,BindingResult result, Model model) {
        signUpFormValidator.validate(user, result);
        if(result.hasErrors()) {
            return "user/add";
        }
        usersService.addUser(user);
        return "redirect:/user/list";
    }
    @GetMapping("/user/details/{id}")
    public String getDetail(Model model, @PathVariable Long id) {
        model.addAttribute("user", usersService.getUser(id));
        return "user/details";
    }
    @GetMapping("/user/edit/{id}")
    public String edit(Model model, @PathVariable Long id) {
        model.addAttribute("user", usersService.getUser(id));
        return "user/edit";
    }

    @PostMapping("/user/edit/{id}")
    public String editUser(@PathVariable Long id, User user) {

        User originalUser = usersService.getUser(id);
        originalUser.setDni(user.getDni());
        originalUser.setName(user.getName());
        originalUser.setLastName(user.getLastName());
        usersService.updateUser(originalUser);
        return "redirect:/user/details/" + id;
    }

    @GetMapping("/user/list/update")
    public String updateUsers(Model model) {
        model.addAttribute("usersList", usersService.getUsers());
        return "user/list :: usersTable";
    }

    @GetMapping("/user/delete/{id}")
    public String delete(@PathVariable Long id) {
        usersService.deleteUser(id);
        return "redirect:/user/list";
    }


    @GetMapping("/signup")
    public String signup(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }
    @PostMapping("/signup")
    public String signup(@Validated User user, BindingResult result) {
        signUpFormValidator.validate(user, result);
        if (result.hasErrors()) {
            return "signup";
        }
        user.setRole(rolesService.getRoles()[0]);
        usersService.addUser(user);
        securityService.autoLogin(user.getDni(), user.getPasswordConfirm());
        return "redirect:home";
    }

    @GetMapping( "/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(Pageable pageable, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String dni = auth.getName();
        User activeUser = usersService.getUserByDni(dni);
        Page<Mark> marks=marksService.getMarksForUser(pageable,activeUser);
        model.addAttribute("marksList", marks.getContent());
        model.addAttribute("page", marks);

        return "home";
    }
}
