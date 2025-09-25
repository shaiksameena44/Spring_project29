package com.cg.SpringMVCProject29_2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
	@RequestMapping("/")
	public String home(Model model)
	{
		model.addAttribute("msg", "Welcome to Spring Mvc");
		return "home";
	}

}
