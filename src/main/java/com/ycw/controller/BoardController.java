package com.ycw.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ycw.entity.Board;
import com.ycw.service.BoardService;

import lombok.RequiredArgsConstructor;


@Controller
@RequestMapping("/notice")
@RequiredArgsConstructor

public class BoardController {
	private final BoardService boardService;
	private List<Board> articleList;
	private Board board;
	
	@GetMapping({ "/list", "/" })
	public String getArticleList(Model model) {
		articleList = boardService.listArticles();
		model.addAttribute("dataList", articleList);
		return "list";
	}

	@GetMapping("/add")
	public String writeArticle() {
		return "write";
	}

	@PostMapping(value = "/addarticle")
	public String addArticle(@RequestParam(value = "i_title") String title, @RequestParam(value = "i_content") String content) {
		Board board = new Board();  //객체 생성
		board.setTitle(title);
		board.setContent(content);
		board.setWriteId("bit");

		boardService.addArticle(board);

		return "redirect:list";
	}

	@GetMapping("/view")
	public ModelAndView viewArticle(@RequestParam(value = "no") String articleNo) {
		board = boardService.viewArticle(Integer.parseInt(articleNo));
		ModelAndView mv = new ModelAndView();
		mv.setViewName("view");
		mv.addObject("article", board);
		return mv;
	}

	@PostMapping("/edit")
	public String editArticle(@RequestParam String articleNo, @RequestParam String title,
			@RequestParam String content, RedirectAttributes redirectAttr) {
		board.setId(Integer.parseInt(articleNo));
		board.setTitle(title);
		board.setContent(content);
		boardService.editArticle(board);
		redirectAttr.addAttribute("no", articleNo);
		return "redirect:view";
	}

	@PostMapping("/remove")
	public String removeArticle(@RequestParam int articleNo) {
	    boardService.removeArticleById(articleNo);
	    return "redirect:list";
	}
}
