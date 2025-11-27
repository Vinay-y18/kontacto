package com.kontacto.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.kontacto.entities.User;
import com.kontacto.forms.UserForm;
import com.kontacto.helper.Message;
import com.kontacto.helper.MessageType;
import com.kontacto.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;





@Controller
public class PageController {
    @Autowired
    private UserService userService;

    @RequestMapping("/home")
    public String home(org.springframework.ui.Model model){
        System.out.println("Home page handler");
        //sending data to view
        model.addAttribute("name", "Substring Technologies");
        model.addAttribute("youtubeChannel", "Learn code");
        model.addAttribute("link", "https://www.youtube.com/");

        return "home";
    }

    //about route

    @RequestMapping("/about")
    public String aboutPage() {
        System.out.println("About page loading");
        return "about";
    }
    


    //services

     @RequestMapping("/services")
    public String servicesPage() {
        System.out.println("services page loading");
        return "services";
    }

    //contact page
    @GetMapping("/contact")
    public String contact() {
        return new String("contact");
    }

    //
    @GetMapping("/login")
    public String login() {
        return new String("login");
    }
    
    @GetMapping("/register")
    public String register(Model model) {
        UserForm userForm= new UserForm();
        //we can put default data also
        // userForm.setName("Vinay");
        // userForm.setAbout("this is about: write something");
        model.addAttribute("userForm", userForm);
        return new String("register");
    }
    
    //processing register
    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session) {
        System.out.println("ptocessing registration");
        // fetch form data
        System.out.println(userForm);

        //validation form data
        if(rBindingResult.hasErrors()) {
            return "register";
        }
        //send to model
        //save to database
        

        //userservice
            //UserForm--->User
        // User user=User.builder()
        // .name(userForm.getName())
        // .email(userForm.getEmail())
        // .password(userForm.getPassword())
        // .about(userForm.getAbout())
        // .phoneNumber(userForm.getPhoneNumber())
        // .profilePic("https://www.bing.com/ck/a?!&&p=146d0808d7ca40892b7466fa2ef76e8ccaf26cfb93ba9d80228591c6be73222aJmltdHM9MTc1Nzg5NDQwMA&ptn=3&ver=2&hsh=4&fclid=1078f088-892a-64bd-03ce-e4558848654f&u=a1L2ltYWdlcy9zZWFyY2g_cT1kZWZhdWx0JTIwcHJvZmlsZSUyMHBpY3R1cmUmRk9STT1JUUZSQkEmaWQ9MEE3NEI0ODAwNDYyRjE0Q0E4ODVEMEVBQzVFQ0JBN0M0MjRDNDhCRg")
        // .build();

        User user= new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setProfilePic("https://www.bing.com/ck/a?!&&p=146d0808d7ca40892b7466fa2ef76e8ccaf26cfb93ba9d80228591c6be73222aJmltdHM9MTc1Nzg5NDQwMA&ptn=3&ver=2&hsh=4&fclid=1078f088-892a-64bd-03ce-e4558848654f&u=a1L2ltYWdlcy9zZWFyY2g_cT1kZWZhdWx0JTIwcHJvZmlsZSUyMHBpY3R1cmUmRk9STT1JUUZSQkEmaWQ9MEE3NEI0ODAwNDYyRjE0Q0E4ODVEMEVBQzVFQ0JBN0M0MjRDNDhCRg");


       User savedUser= userService.saveUser(user);
       System.out.println("user saved");
        //message= "Registration successful"

        //add the message
       Message message= Message.builder().content("Registration successful!!").type(MessageType.green).build();

        session.setAttribute("message", message);
        //redirect 
        return "redirect:/register";
    }

    
}
