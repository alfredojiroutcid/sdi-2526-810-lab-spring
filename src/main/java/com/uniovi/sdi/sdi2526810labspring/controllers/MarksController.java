package com.uniovi.sdi.sdi2526810labspring.controllers;

import com.uniovi.sdi.sdi2526810labspring.entities.Mark;
import org.springframework.web.bind.annotation.*;

@RestController
public class MarksController {
    /**
     *
     * Podemos usar PostMaping y GetMapping para simplificar
     * el código, pero lo dejo así para mostrar la anotación de método.
     */

    @RequestMapping("/mark/list")
    public String getList() {
        return "Getting List";
    }

    @PostMapping("/mark/add")
    public String setMark(@ModelAttribute Mark mark) {
        return "Added: " + mark.getDescription()
                + " with score: " + mark.getScore()
                + " id: " + mark.getId();
    }

    @RequestMapping(value= "/mark/details/{id}",  method = RequestMethod.GET)
    public String getDetail(@PathVariable Long id) {
        return "Getting Details => " + id;
    }
}
