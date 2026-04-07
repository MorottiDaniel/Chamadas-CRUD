package com.mt.chamados.Controller;

import com.mt.chamados.Entity.ChamadosEntity;
import com.mt.chamados.Service.ChamadosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "chamados")
public class ChamadosController {
    @Autowired
    private ChamadosService chamadosService;

    @PostMapping
    public ResponseEntity<ChamadosEntity> criarChamado(@RequestBody ChamadosEntity entity){
        ChamadosEntity entity1 = chamadosService.criarChamado(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}")
                .buildAndExpand(entity1.getId()).toUri();
        return ResponseEntity.created(uri).body(entity1);
    }

    @GetMapping
    public ResponseEntity<List<ChamadosEntity>> findAll(){
        List<ChamadosEntity> entities = chamadosService.findAll();
        return ResponseEntity.ok().body(entities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadosEntity> buscarPorId(@PathVariable Long id){
        try {
            ChamadosEntity entity = chamadosService.buscarPorId(id);
            return ResponseEntity.ok().body(entity);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChamadosEntity> putChamado(@RequestBody ChamadosEntity entity, @PathVariable Long id){
        try {
            ChamadosEntity chamadosEntity = chamadosService.PutChamado(entity, id);
            return ResponseEntity.ok().body(chamadosEntity);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        chamadosService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
