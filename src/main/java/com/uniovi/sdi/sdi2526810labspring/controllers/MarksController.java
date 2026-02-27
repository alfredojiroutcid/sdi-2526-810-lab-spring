package com.uniovi.sdi.sdi2526810labspring.controllers;

import com.uniovi.sdi.sdi2526810labspring.entities.Mark;
import com.uniovi.sdi.sdi2526810labspring.entities.User;
import com.uniovi.sdi.sdi2526810labspring.services.MarksService;
import com.uniovi.sdi.sdi2526810labspring.services.UsersService;
import com.uniovi.sdi.sdi2526810labspring.validators.MarkValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;import java.security.Principal;
import java.util.LinkedList;

@Controller
public class MarksController {

    private final MarksService marksService;
    private final UsersService usersService;
    private final MarkValidator markValidator;

    public MarksController(MarksService marksService, UsersService usersService, MarkValidator markValidator) {
        this.marksService = marksService;
        this.usersService = usersService;
        this.markValidator = markValidator;
    }
    // Mo

    /**
     *
     * Podemos usar PostMaping y GetMapping para simplificar
     * el código, pero lo dejo así para mostrar la anotación de método.
     */

    @GetMapping("/mark/list")
    public String getList(Model model, Pageable pageable,
                          Principal principal,
                          @RequestParam(value = "searchText", required = false) String searchText) {

        String dni = principal.getName();
        User user = usersService.getUserByDni(dni);

        Page<Mark> marks;

        if (searchText != null && !searchText.isEmpty()) {
            marks = marksService.searchMarksByDescriptionAndNameForUser(pageable, searchText, user);
        } else {
            marks = marksService.getMarksForUser(pageable, user);
        }

        model.addAttribute("marksList", marks.getContent());
        model.addAttribute("page", marks);

        return "mark/list";
    }

    @PostMapping("/mark/add")
    public String setMark(@ModelAttribute Mark mark, BindingResult result, Model model) {
        markValidator.validate(mark, result);
        if(result.hasErrors()) {
            return "mark/add";
        }
        marksService.addMark(mark);
        return "redirect:/mark/list";
    }

    @GetMapping("/mark/details/{id}")
    public String getDetail(Model model, @PathVariable Long id) {
        model.addAttribute("mark", marksService.getMark(id));
        return "mark/details";
    }

    @RequestMapping("/mark/delete/{id}")
    public String deleteMark(@PathVariable Long id) {
        marksService.deleteMark(id);
        return "redirect:/mark/list";
    }

    @GetMapping(value = "/mark/add")
    public String getMark(Model model) {
        model.addAttribute("mark", new Mark());
        return "mark/add";
    }

    @GetMapping(value = "/mark/edit/{id}")
    public String getEdit(Model model, @PathVariable Long id) {
        model.addAttribute("mark", marksService.getMark(id));
        model.addAttribute("usersList", usersService.getUsers());
        return "mark/edit";
    }

    @PostMapping(value="/mark/edit/{id}")
    public String setEdit(@ModelAttribute Mark mark, BindingResult result, Model model, @PathVariable Long id){
        markValidator.validate(mark, result);
        if(result.hasErrors()) {
            return "mark/add";
        }
        Mark originalMark = marksService.getMark(id);
        originalMark.setScore(mark.getScore());
        originalMark.setDescription(mark.getDescription());
        marksService.addMark(originalMark);
        return "redirect:/mark/details/"+id;
    }

    @GetMapping("/mark/list/update")
    public String updateList(Model model, Pageable pageable, Principal principal) {
        String dni = principal.getName(); // DNI es el name de la autenticación
        User user = usersService.getUserByDni(dni);
        Page<Mark> marks = marksService.getMarksForUser(pageable, user);
        model.addAttribute("marksList", marks.getContent() );
        return "mark/list :: marksTable";
    }

    @GetMapping("/mark/{id}/resend")
    public String setResendTrue(@PathVariable Long id) {
        marksService.setMarkResend(true, id);
        return "redirect:/mark/list";
    }
    @GetMapping("/mark/{id}/noresend")
    public String setResendFalse(@PathVariable Long id) {
        marksService.setMarkResend(false, id);
        return "redirect:/mark/list";
    }


}
