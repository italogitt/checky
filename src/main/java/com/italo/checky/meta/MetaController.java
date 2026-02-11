package com.italo.checky.meta;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/metas")
@RestController
public class MetaController {

    private final MetaService metaService;

    public MetaController(MetaService metaService) {
        this.metaService = metaService;
    }


    @PostMapping("/criar")
    public Meta criarMeta(@RequestBody Meta meta){
        return metaService.criarMeta(meta);
    }

    @GetMapping("/listar")
    public List<Meta> listarMetas(){
        return metaService.listarMetas();
    }

    @DeleteMapping("/deletar/{id}")
    public void deletarMeta(@PathVariable Long id){
        metaService.deletarMeta(id);
    }
}
