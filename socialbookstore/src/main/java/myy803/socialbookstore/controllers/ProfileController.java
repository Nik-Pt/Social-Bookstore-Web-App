package myy803.socialbookstore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.services.ProfileService;
import myy803.socialbookstore.services.UserService;


@Controller
public class ProfileController {
	
	@Autowired
    UserService userService;
	
	@Autowired
	ProfileService profileService;
	
	@Autowired 
	BookCategoryMapper bookCategoryMapper;

	@RequestMapping("/user/profile")
    public String retrieveProfile(Model model){
		String username = profileService.getCurrentUsername();
		System.err.println("Logged use: " + username);
		
        model.addAttribute("profile", profileService.getUserProfile(username));
        model.addAttribute("categories", profileService.getAllBookCategories());
        
        return "user/profile";
    }
	
	@RequestMapping("/user/save_profile")
    public String saveProfile(@ModelAttribute("profile") UserProfileDto userProfileDto) {
        profileService.saveUserProfile(userProfileDto);
       
        return "user/dashboard";
    }
}
