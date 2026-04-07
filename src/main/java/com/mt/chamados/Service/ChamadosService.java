package com.mt.chamados.Service;

import com.mt.chamados.Entity.ChamadosEntity;
import com.mt.chamados.Repository.ChamadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadosService {

    @Autowired
    private ChamadosRepository chamadosRepository;

    public ChamadosEntity criarChamado(ChamadosEntity entity){
        entity.setDataAbertura(LocalDateTime.now());
        return chamadosRepository.save(entity);
    }

    public List<ChamadosEntity> findAll(){
        return chamadosRepository.findAll();
    }

    public ChamadosEntity buscarPorId(Long id){
        return chamadosRepository.findById(id).get();
    }

    public ChamadosEntity PutChamado(ChamadosEntity entity, Long id){
        ChamadosEntity chamadosEntity = chamadosRepository.findById(id).get();
        chamadosEntity.setTitulo(entity.getTitulo());
        chamadosEntity.setDescricao(entity.getDescricao());
        chamadosEntity.setDataAbertura(entity.getDataAbertura());
        chamadosEntity.setPrioridade(entity.getPrioridade());
        return chamadosRepository.save(chamadosEntity);
    }

    public void delete(Long id){
        chamadosRepository.deleteById(id);
    }

}
