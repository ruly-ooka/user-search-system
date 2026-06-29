package jp.ruly.training.ooka.user_search.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.ruly.training.ooka.user_search.model.User;
import jp.ruly.training.ooka.user_search.service.UserService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;

	@GetMapping("/search")
	public String searchUser(@RequestParam("userId") long id, Model model) {
		User user = userService.getById(id);
		model.addAttribute("user", user);
		return "user-detail";
	}
}