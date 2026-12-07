package com.example.wordbook.controller;

import com.example.wordbook.dto.WordForm;
import com.example.wordbook.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    @GetMapping({"/", "/words"})
    public String list(@RequestParam(name = "keyword", defaultValue = "") String keyword, Model model) {
        model.addAttribute("words", wordService.search(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("total", wordService.total());
        model.addAttribute("memorizedCount", wordService.memorizedCount());
        return "words/list";
    }

    @GetMapping("/words/new")
    public String newForm() {
        return "words/new";
    }

    @PostMapping("/words")
    public String create(WordForm form, RedirectAttributes rttr) {
        wordService.create(form);
        rttr.addFlashAttribute("msg", "저장했습니다. / သိမ်းပြီးပါပြီ ✅");
        return "redirect:/words";
    }

    @GetMapping("/words/{id}")
    public String show(@PathVariable("id") Long id, Model model) {
        model.addAttribute("word", wordService.find(id));
        return "words/show";
    }

    @GetMapping("/words/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("word", wordService.find(id));
        return "words/edit";
    }

    @PostMapping("/words/{id}/edit")
    public String update(@PathVariable("id") Long id, WordForm form, RedirectAttributes rttr) {
        wordService.update(id, form);
        rttr.addFlashAttribute("msg", "수정했습니다. / ပြင်ပြီးပါပြီ ✏️");
        return "redirect:/words/" + id;
    }

    @PostMapping("/words/{id}/delete")
    public String delete(@PathVariable("id") Long id, RedirectAttributes rttr) {
        wordService.delete(id);
        rttr.addFlashAttribute("msg", "삭제했습니다. / ဖျက်ပြီးပါပြီ 🗑️");
        return "redirect:/words";
    }

    @PostMapping("/words/{id}/memorize")
    public String toggleMemorized(@PathVariable("id") Long id) {
        wordService.toggleMemorized(id);
        return "redirect:/words";
    }

    @PostMapping("/words/{id}/comments")
    public String addComment(@PathVariable("id") Long id,
                             @RequestParam("content") String content) {
        wordService.addComment(id, content);
        return "redirect:/words/" + id;
    }

    @PostMapping("/words/{id}/comments/{commentId}/delete")
    public String deleteComment(@PathVariable("id") Long id,
                                @PathVariable("commentId") Long commentId) {
        wordService.deleteComment(commentId);
        return "redirect:/words/" + id;
    }
}