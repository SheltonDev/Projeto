package com.AppRH.AppRH.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.AppRH.AppRH.model.Candidato;
import com.AppRH.AppRH.model.Vaga;
import com.AppRH.AppRH.repository.CandidadoRepository;
import com.AppRH.AppRH.repository.VagaRepository;

@Controller 
public class VagaController {

    @Autowired 
    private VagaRepository vr;
    
    @Autowired 
    private CandidadoRepository cr;

    // Cadastra vaga
    @RequestMapping(value = "/cadastrarVaga", method = RequestMethod.GET)
    public String form() {
        return "vaga/formVaga";
    }

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String index() {
    return "vaga/index";
}
    
    @RequestMapping(value = "/cadastrarVaga", method = RequestMethod.POST)
    public String form(@Validated Vaga vaga, BindingResult result, RedirectAttributes attributes) {

        if (result.hasErrors()) {
            attributes.addFlashAttribute("mensagem", "verifique os campos");
            return "redirect:/cadastrarVaga";
        }
        vr.save(vaga);
        attributes.addFlashAttribute("mensagem", "vaga cadastrada com sucesso!");
        return "redirect:/cadastrarVaga";
    }


    // Lista Vagas
    @RequestMapping("/vagas")
    public ModelAndView listaVagas() {
        ModelAndView mv = new ModelAndView("vaga/listaVaga.html");
        Iterable<Vaga> vagas = vr.findAll();
        mv.addObject("vagas", vagas);
        return mv;
    }

    // Lista detalhes da Vaga, a vaga e os candidatos daquela vaga
    @RequestMapping(value = "/{codigo}", method = RequestMethod.GET)
    public ModelAndView detalhesVaga(@PathVariable("codigo") long codigo) {
        Vaga vaga = vr.findByCodigo(codigo);
        ModelAndView mv = new ModelAndView("vaga/detalhesVaga");
        mv.addObject("vaga", vaga);

        Iterable<Candidato> candidatos = cr.findByVaga(vaga);
        mv.addObject("candidato", candidatos);

        return mv;
    }

    // Deleta Vaga
    @RequestMapping("/deletarVaga")
    public String deletarVaga(long codigo) {
        Vaga vaga = vr.findByCodigo(codigo);
        vr.delete(vaga);
        return "redirect:/vagas";

    }

    // Adiciona candidato a vaga
    @RequestMapping(value = "/{codigo}", method = RequestMethod.POST)
    public String detalhesVagasPost(@PathVariable("codigo") long codigo, @Validated Candidato candidato,
            BindingResult result, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            attributes.addFlashAttribute("mensagem", "Verifique os campos");
            return "redirect:/{codigo}";
        }

        // Bi duplicado
        if (cr.findByBi(candidato.getBi()) != null) {
            attributes.addFlashAttribute("mensagem_erro", "Bi duplicado");
            return "redirect:/{codigo}";
        }

        Vaga vaga = vr.findByCodigo(codigo);
        candidato.setVaga(vaga);
        cr.save(candidato);
        attributes.addFlashAttribute("mensagem", "Candidato adicionado com sucesso!");
        return "redirect:/{codigo}";

    }
    // Deletar o Candidato pelo Bi
        @RequestMapping ("/deletarCandidato")
        public String deletarCandidato(String bi) {
            Candidato candidato = cr.findByBi(bi);
            Vaga vaga = candidato.getVaga();
            String codigo = "" + vaga.getCodigo();
            cr.delete(candidato);
            return "redirect:/" +codigo;

        }

        // Metodos que atualizam vaga
        // formulário edição de vaga
        @RequestMapping(value="/editarVaga", method = RequestMethod.GET)
        public ModelAndView editarVaga(long codigo) {
            Vaga vaga = vr.findByCodigo(codigo);
            ModelAndView mv = new ModelAndView("vaga/update-vaga");
            mv.addObject("vaga", vaga);
            return mv;
        }

        //Update Vaga
        @RequestMapping(value = "/editarVagaPost", method = RequestMethod.POST)
        public String updateVaga(@Validated Vaga vaga, BindingResult result, RedirectAttributes attributes){
            vr.save(vaga);
            attributes.addFlashAttribute("sucess", "vaga alterada com sucesso");
            long codigoLong = vaga.getCodigo();
            String codigo = "" +codigoLong;
            return "redirect:/"+ codigo;
        }

        //Listar candidatos
        @RequestMapping("/listarCandidatos")
        public ModelAndView listarCandidatos() {
        ModelAndView mv = new ModelAndView("vaga/listaCandidato.html");
        Iterable<Candidato> candidatos = cr.findAll();
        mv.addObject("candidatos", candidatos);
        return mv;
        }

    
}
