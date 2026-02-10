package com.italo.checky.meta;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_meta")
public class Meta {

    public Meta(){}


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }


    @Column(name = "descricao")
    private String descricao;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }


    @Column(name = "data")
    private LocalDate data;

    public LocalDate getData(){
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }


    @Column(name = "status")
    private boolean status;

    public boolean isConcluida() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
