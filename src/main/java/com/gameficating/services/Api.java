package com.gameficating.services;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gameficating.model.Class;
import com.gameficating.repository.ClassRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/api")
public class Api
{
    private final ClassRepository classRepository;

    public Api(ClassRepository classRepository) 
    {
        this.classRepository = classRepository;
    }

    @GetMapping("/list_classes")
    String listClasses
    (
        Model model, 
        @RequestParam(required = false) String titulo,
        HttpServletRequest req
    ) 
    {
        var classes = classRepository.findAll();

        if (titulo != null && !titulo.trim().isEmpty()) 
        {
            classes = classes.stream().filter(t -> t.getName().toLowerCase().contains(titulo.toLowerCase())).toList();
        }

        model.addAttribute("classes", classes);

        model.addAttribute("titulo", titulo);

        return "list_classes";
    }

    @GetMapping("/new_class")
    String newClass(Model model) 
    {
        model.addAttribute("class", new Class());
        
        return "new_class";
    }

    @PostMapping("/save_class")
    String saveClass
    (
        @Valid @ModelAttribute("class") Class clas, 
        BindingResult br, 
        Model model,
        RedirectAttributes ra
    ) 
    {
        if (br.hasErrors()) 
        {
            model.addAttribute("class", clas);
            model.addAttribute("erros", "Erro ao salvar class, preencha os campos corretamente.");
            
            return "new_class";
        }

        ra.addFlashAttribute("sucesso", "Class salva com sucesso!");

        classRepository.save(clas);

        return "redirect:/api/list_class";
    }

    @PostMapping("class/{id}/delete")
    String deleteClass(@PathVariable Long id) 
    {
        classRepository.deleteById(id);

        return "redirect:/api/list_class";
    }

    @GetMapping("class/{id}/edit")
    String editaClass(@PathVariable Long id, Model model) 
    {
        var clas = classRepository.findById(id);

        if (clas.isEmpty()) 
        {
            return "redirect:/api/class/{classId}/edit";
        }

        model.addAttribute("class", clas.get());

        return "new_class";
    }
}