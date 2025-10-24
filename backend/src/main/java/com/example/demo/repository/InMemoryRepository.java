package com.example.demo.repository;

import com.example.demo.model.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryRepository implements TodoRepository{
    private final List<Todo> todos = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<Todo> findAll(){
        return new ArrayList<>(todos);
    }

    @Override
    public void deleteById(Long id){
        todos.removeIf(todo -> todo.getId().equals(id));
        // esta funcion es un poco similar a un stream, es un filtro
        // rapido y corto para validar y ejecutar codigo al cumplirse
        // aqui eliminamos si el id del todo es igual al id de entrada
    }
//
//    @Override
//    public Optional<Todo> findById(Long id){
//        if(id == null){
//            return Optional.empty();
//        } // aqui hago una validación importante ya que estoy
//        // recibiendo datos externos que no puedo validar internamente por ejemplo con un setter,
//        // ya que una validacion interna de setter solo aplicaria si necesito guardar ese id en algun lugar
//        // entonces esta validación me sirve mucho más para el manejo externo.
//        for(Todo todo : todos){
//            if(todo.getId().equals(id)){
//                return  Optional.of(todo);
//                // como estoy utilizando un método que
//                // es con optional yo necesito manipular la salida
//                // o el retorno de este metodo opcional ya que me daria error si no lo hago
//            }
//        }
//     return Optional.empty();
//        // asi que si estoy utilizando un metodo opcional
//        // tengo que manejar los 2 returns, si si lo encuentra que lo muestre con Optinal.of("iterador")
//        // y que si no hay nada por mostrar que simplemente sea un Opcional.empy();
//    }

    // Esta es otra forma o logica mucho mas corta para
    // traer encontrar datos por id:

    @Override
    public Optional<Todo> findById(Long id) {
        return todos.stream().filter(todo  -> todo.getId().equals(id)).findFirst();
        // stream lo que hace es ayudar a procesar los datos que hay
        // con filtros, ordenes, condiciones, etc, es muy util ya que evitas codigo al estilo de for
        // asi que las proximas veces que vaya a utilizar for, me acordare que existe el .stream para una mayor
        // manipulacion de datos en java.
    }



    @Override
    public boolean toggleDone(Long id) {
        Optional<Todo> todoOpt = findById(id);
        if (todoOpt.isPresent()) {
            Todo todo = todoOpt.get();
            todo.setDone(!todo.isDone());
            return true;
        }
        return false;
    }


    // Esta es una posible lógica para guardar los objetos en memoria
    // Se fundamenta en los ID, si el ID del objeto que está en el
    // parámetro es igual a null, se le va a asignar un ID correspondiente
    // con la función de incrementar y luego se va a añadir a la "DB" que es
    // en realidad una lista en memoria.
    // Si no encuentra que el ID del objeto es null, entonces
    @Override
    public Todo save(Todo todo){
        if(todo.getId() == null){
            todo.setId(idGenerator.getAndIncrement());
            todos.add(todo);
        } else{
            todos.removeIf(t -> t.getId().equals(todo.getId()));
            todos.add(todo);
        }
        return todo;
    }


}
