package com.web.p1;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class Mycontroller {
	@GetMapping("/login/check")
	public String loginCheck(HttpSession se, @RequestParam("mid") String mid, @RequestParam("pw") String pw) 
	{
		var arr= new ArrayList<Member>(); //Member들의 배열이다라는 의미
		//위 라인에서var적지 말라고 하면 뭐라고 적어야 할까요 ArrayList<Member>라고 적어야 한다.
		arr.add(new Member("고흐","g")); //첫번째 반복문에서는 a는 고흐고객님
		arr.add(new Member("james","j")); //여기가 진짜 고객님
		arr.add(new Member("dooli","d"));
		arr.add(new Member("iu","i"));
		//로그인 화면에서jamesm j라고 적었다 가정
		boolean ourMember=false;
		for(var a: arr) {//a의 타입으 ㄴMember.
		//for-each반복문에서는 세미콜른 2개 대신 콜른 1개 등장
			//a는 1명 ,arr은 여러명 배열
			//자바에서 String도 객체이며, 객체 내용을 비교에는 메소드 호출해야 합니다.
			if(a.mid.equals(mid) && a.pw.equals(pw)) { ourMember= true;   break;  }
			} 
		if( ourMember) { se.setAttribute("mid", mid);  return "redirect:/menu"; } //고객이 배열에 존재하면 세션에 아이디 저장
		//redirect:가 등장해면 화면 내보내지 말고 다른 메소드 수행, 다른 메소드는 콜론뒤의 링크@GetMapping("/menu")메소드 실행
		else { se.setAttribute("msg", mid + "는미등록아이디이거나혹은패스워드가일치하지않습니다.\n"+ "확인후로그인부탁드립니다.");
		return "redirect:/popup"; } 
		}
	@GetMapping("/popup")
	public String popup(HttpSession se, Model mo) {
			mo.addAttribute("msg", se.getAttribute("msg"));
			se.removeAttribute("msg");
			return "popup";
	}
	@GetMapping("/menu")
	public String munu(HttpSession se, Model mo) {
		mo.addAttribute("mid", se.getAttribute("mid"));
		return "menu";
	}
	@GetMapping("/coffee")
	public String coffee(HttpSession se, Model mo) {
		mo.addAttribute("mid", se.getAttribute("mid"));
		return "coffee";
	}
	@GetMapping("/logout")
	public String logout(HttpSession se, Model mo) {
		mo.addAttribute("mid", se.getAttribute("mid"));
		se.invalidate();
		return "logout";
	}
	@GetMapping("/timetable")
	public String timetable() {
		return "timetable";
	}
	@GetMapping("/showyou")
	public String showyou() {
		return "showyou";
	}
	@PostMapping("/showyou/end")
	public String end(Model mo, @RequestParam("gender") String gender, @RequestParam("age") String age, @RequestParam(name = "place", required=false) String[]place, @RequestParam("good") String good, @RequestParam("score") String score ,@RequestParam("bb") String bb,@RequestParam("comment") String comment) {
		var arr = new ArrayList<String>();
		if(place!=null) {
			for(var a:place) {
				arr.add(a);
			}
		}
		else {
			arr.add("희망하는 장소가 없습니다.");
		}
		
		mo.addAttribute("comment", comment);
		mo.addAttribute("arr",arr);
		mo.addAttribute("age", age);
		mo.addAttribute("gender",gender);
		mo.addAttribute("good", good);
		mo.addAttribute("score",score);
		mo.addAttribute("bb",bb);
		return "end";
	}
}
