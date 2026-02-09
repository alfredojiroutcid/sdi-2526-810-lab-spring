package com.uniovi.sdi.sdi2526810labspring.controllers;

import com.uniovi.sdi.sdi2526810labspring.entities.Mark;
import com.uniovi.sdi.sdi2526810labspring.services.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class MarksController {
    @Autowired
    private MarksService marksService;

    /**
     *
     * Podemos usar PostMaping y GetMapping para simplificar
     * el código, pero lo dejo así para mostrar la anotación de método.
     */

    @RequestMapping("/mark/list")
    public String getList() {
        return marksService.getMarks().toString();
    }

    @PostMapping("/mark/add")
    public String setMark(@ModelAttribute Mark mark) {
        marksService.addMark(mark);
        return "Mark Added";
    }

    @RequestMapping(value= "/mark/details/{id}",  method = RequestMethod.GET)
    public String getDetail(@PathVariable Long id) {
        return marksService.getMark(id).toString();
    }

    @RequestMapping("/mark/delete/{id}")
    public String deleteMark(@PathVariable Long id) {
        marksService.deleteMark(id);
        return "Mark deleted";
    }


    }
