package org.example.javaspring_webcrud.controller;

import org.example.javaspring_webcrud.models.User;
import org.example.javaspring_webcrud.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class MyController {
    @Autowired //vor avtomat es ashxati
    private UserRepository userRepository;

    @GetMapping("/")
    public String index(Model model) {
        List<User> myList = userRepository.findAll(); //inch ka chka table i mej lcru listi mej
        model.addAttribute("users", myList);

        return "views/bootstrap";
    }


    @GetMapping("/useradd") //amenashaty karanq 255 tyal uxarkenq, isk posty ansahmanapak
    public String userInsert() {
        return "views/regForm";
    }

    @PostMapping("/useradd") //posty grum enq erb serveri vra enq popoxutyun anum
    public String insert(@RequestParam String name, @RequestParam String surname, @RequestParam int age, @RequestParam String img) {
        User user = new User(name, surname, age, img);
        userRepository.save(user); //avelacrec tvyalneri baza (save arec eli)
        return "views/regForm";
    }

    @GetMapping("edit")
    public String edit() {
        return "views/edit";
    }

    @PostMapping("/edit")
    public String update(@RequestParam int id, @RequestParam String name, @RequestParam String surname, @RequestParam int age, @RequestParam String img, Model model) {
        User user = new User(id, name, surname, age, img);
        userRepository.save(user);
        List<User> newList = userRepository.findAll();
        model.addAttribute("users", newList);
        return "views/bootstrap";
    }

    @RequestMapping("/editor/{id}") //metody menak ashxatum a en depqum erb clienty iran kanchum a
    public String edit(@PathVariable("id") int id, Model model) {
        model.addAttribute("user", userRepository.findById(id));
        return "views/edit";
    }

    @PostMapping("/{id}/del")
    public String delete(@PathVariable("id") int id) {
        userRepository.deleteById(id);
        return "views/bootstrap";
    }

    @GetMapping("/search")
    public String searchForm() {
        return "views/search";
    }

    @GetMapping("/search/user")
    public String searchByID(@RequestParam int id, Model model) {
        Optional<User> user = userRepository.findById(id); // container a, kara stana kam 1 arjeq kam 0, naxatesvac a miayn id ov voronelu hamar (kam deleteById)
        if (user.isPresent()) {
            model.addAttribute("user", user.get());
            return "views/searchResult";
        }
        return "views/searchResult";
    }

    @GetMapping("/search/user/byName")
    public String searchByName(@RequestParam String name, Model model) {
        List<User> users = userRepository.findByName(name);
        model.addAttribute("users", users);
        return "views/searchResult";
    }

    @PostMapping("/{id}/searchdel")
    public String searchDelete(@PathVariable("id") int id, @RequestParam String name, Model model) {
        userRepository.deleteById(id);
        List<User> list=userRepository.findByName(name);
        model.addAttribute("users",list);
        return "redirect:/search/user/byName?name="+name;
    }

    @GetMapping("/bootstrap")
    public String bootstrap(){
        return "views/bootstrap";
    }


}
