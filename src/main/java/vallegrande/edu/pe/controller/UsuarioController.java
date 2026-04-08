package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioController {

    private final List<Usuario> lista = new ArrayList<>();

    public void agregar(String nombre, String correo, String telefono) {
        lista.add(new Usuario(nombre, correo, telefono));
    }

    public List<Usuario> listar() {
        return lista;
    }

    public void eliminar(int index) {
        lista.remove(index);
    }

    public void editar(int index, String nombre, String correo, String telefono) {
        Usuario usuario = lista.get(index);
        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        usuario.setTelefono(telefono);
    }
}
