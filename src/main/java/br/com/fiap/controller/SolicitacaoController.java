package br.com.fiap.controller;

import br.com.fiap.model.dto.SolicitacaoDTO;
import br.com.fiap.model.entity.Solicitacao;
import br.com.fiap.model.repository.SolicitacaoRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@RestController
@RequestMapping("/solicitacao")
public class SolicitacaoController {

    @Autowired
    private SolicitacaoRepository repository;

    @GetMapping("/")
    public String home() {
        return "redirect:/solicitacao";
    }

    @GetMapping("/novo")
    public ModelAndView novo() {
        ModelAndView mv = new ModelAndView("formulario");
        mv.addObject("solicitacao", new Solicitacao());
        mv.addObject("acao", "/solicitacao");
        return mv;
    }

    @PostMapping
    public ModelAndView cadastrar(@Valid SolicitacaoDTO dto, BindingResult result) {
        if (result.hasErrors()) {
            return new ModelAndView("redirect:/solicitacao");
        }
        Solicitacao s = new Solicitacao(dto);
        repository.save(s);
        return new ModelAndView("redirect:/solicitacao");
    }

    @GetMapping
    public ModelAndView consultar() {
        List<Solicitacao> solicitacoes = repository.findAll();
        ModelAndView mv = new ModelAndView("solicitacao");
        mv.addObject("solicitacoes", solicitacoes);
        return mv;
    }

    @GetMapping("/editar/{codigo}")
    public ModelAndView editar(@PathVariable Long codigo) {
        Solicitacao s = repository.findByCodigo(codigo);
        ModelAndView mv = new ModelAndView("formulario");
        mv.addObject("solicitacao", s);
        mv.addObject("acao", "/solicitacao/atualizar/" + codigo);
        return mv;
    }

    @PostMapping("/atualizar/{codigo}")
    public ModelAndView atualizar(@PathVariable Long codigo,
                                  @Valid SolicitacaoDTO dto,
                                  BindingResult result) {

        if (result.hasErrors()) {
            return new ModelAndView("redirect:/solicitacao");
        }

        Solicitacao existente = repository.findByCodigo(codigo);
        if (existente == null) {
            return new ModelAndView("redirect:/solicitacao");
        }

        existente.setTitulo(dto.titulo());
        existente.setDescricao(dto.descricao());
        existente.setPrazo(dto.prazo());
        existente.setAutor(dto.autor());
        existente.setSetor(dto.setor());
        existente.setResponsavel(dto.responsavel());
        existente.setStatus(dto.status());
        existente.setPrioridade(dto.prioridade());

        repository.save(existente);
        return new ModelAndView("redirect:/solicitacao");
    }

    @GetMapping("/excluir/{codigo}")
    public ModelAndView excluir(@PathVariable Long codigo) {
        repository.deleteById(codigo);
        return new ModelAndView("redirect:/solicitacao");
    }

    // ----------------- REST API -----------------

    @GetMapping("/api")
    public List<Solicitacao> listarApi() {
        return repository.findAll();
    }

    @GetMapping("/api/{codigo}")
    public Solicitacao buscarPorId(@PathVariable Long codigo) {
        return repository.findByCodigo(codigo);
    }

    @PostMapping("/api")
    public Solicitacao criarApi(@RequestBody @Valid SolicitacaoDTO dto) {
        return repository.save(new Solicitacao(dto));
    }

    @PutMapping("/api/{codigo}")
    public Solicitacao atualizarApi(@PathVariable Long codigo,
                                    @RequestBody @Valid SolicitacaoDTO dto) {

        Solicitacao existente = repository.findByCodigo(codigo);
        if (existente == null) return null;

        existente.setTitulo(dto.titulo());
        existente.setDescricao(dto.descricao());
        existente.setPrazo(dto.prazo());
        existente.setAutor(dto.autor());
        existente.setSetor(dto.setor());
        existente.setResponsavel(dto.responsavel());
        existente.setStatus(dto.status());
        existente.setPrioridade(dto.prioridade());

        return repository.save(existente);
    }

    @DeleteMapping("/api/{codigo}")
    public void excluirApi(@PathVariable Long codigo) {
        repository.deleteById(codigo);
    }
}
