package com.example.demo.homeController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.MaterialFormDto;
import com.example.demo.ent.MaterialEnt;
import com.example.demo.repo.MaterialsJpaRepo;

@Controller
public class HomeController {
	
	private final MaterialsJpaRepo repo;
	public HomeController(MaterialsJpaRepo repo) {this.repo = repo;}
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@PostMapping("/material")												//MaterialNoteボタンへtextをリクエストしどこかへポストするメソッド
	public String submit(@ModelAttribute MaterialFormDto form) {			//@ModelAttributeってなんだっけ？
		
		String text = form.getText() == null ? "" : form.getText().trim(); 	//.getText() これはどういう機能？　.trim()これはどういう機能？　ここの条件式はどういう意味？　拡張イフというやつ？
		if(text.isBlank()) {												//textがnullならtureという条件であってるか？
			
			return "redirect:/";
			
		}
	
	MaterialEnt ent = new MaterialEnt();									//何故newが必用？
	ent.setText(text);
	repo.save(ent);
	System.out.println("受け取った：" + ent.getText());
	
	return "redirect:/";

	}
}
