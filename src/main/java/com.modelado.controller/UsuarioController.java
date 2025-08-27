package com.modelado.controller;
import org.springframework.web.bind.annotation.*;
import com.modelado.dao.UsuarioDao;
import com.modelado.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioDao usuarioDao;

    @GetMapping
    public List<Usuario> Listar(){
        return usuarioDao.findAll();

    }

    @PostMapping
    public void insertar(@RequestBody Usuario usuario){
        usuarioDao.save(usuario);
    }

    @PutMapping
    public void modificar(@RequestBody Usuario usuario){

        usuarioDao.save(usuario);
    }

    @DeleteMapping(value = "/{id}")
    public void eliminar(@PathVariable("id")Long id){
        usuarioDao.deleteById(id);
    }

}
