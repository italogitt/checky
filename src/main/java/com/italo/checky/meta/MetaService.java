package com.italo.checky.meta;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.time.LocalDate;
import java.util.List;

@Service
public class MetaService {

    private final MetaRepository metaRepository;

    public MetaService(MetaRepository metaRepository) {
        this.metaRepository = metaRepository;
    }

    public Meta criarMeta(Meta meta){
        if (meta.getDescricao() == null || meta.getDescricao().isBlank()){
            throw new RuntimeException("Descrição não pode ser vazia");
        }

        if (meta.getData() == null || meta.getData().isBefore(LocalDate.now())) {
            throw new RuntimeException("Data inválida");
        }

        meta.setStatus(false);

        return metaRepository.save(meta);
    }



    public List<Meta> listarMetas(){
        List<Meta> metasEncontradas = metaRepository.findAll();

        if (metasEncontradas.isEmpty()) {
            throw new RuntimeException("Nenhuma meta encontrada");
        }

        return metasEncontradas;
    }



    public void deletarMeta(Long id){

        if (id == null){
            throw new RuntimeException("ID inválido para deleção");
        }

        if (!metaRepository.existsById(id)){
            throw new RuntimeException("Meta não encontrada");
        }

        metaRepository.deleteById(id);

    }

}
