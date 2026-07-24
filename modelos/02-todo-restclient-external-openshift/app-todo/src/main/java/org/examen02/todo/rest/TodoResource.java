package org.examen02.todo.rest;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.examen02.todo.clients.UserRestClient;
import org.examen02.todo.db.Todo;
import org.examen02.todo.dtos.TodoEnrichedDto;
import org.examen02.todo.dtos.UserDto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Path("/todos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TodoResource {

    @Inject
    @RestClient
    UserRestClient userRestClient;

    @GET
    public List<TodoEnrichedDto> getAllTodos() {
        List<Todo> todos = Todo.listAll();
        Map<Integer, UserDto> userMap = fetchUsersMap();

        return todos.stream()
                .map(todo -> enrichTodo(todo, userMap.get(todo.getUserId())))
                .collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    public Response getTodoById(@PathParam("id") Integer id) {
        Todo todo = Todo.findById(id);
        if (todo == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        UserDto user = userRestClient.getUserById(todo.getUserId());
        return Response.ok(enrichTodo(todo, user)).build();
    }

    @GET
    @Path("/user/{userId}")
    public List<TodoEnrichedDto> getTodosByUserId(@PathParam("userId") Integer userId) {
        List<Todo> todos = Todo.list("userId", userId);
        UserDto user = userRestClient.getUserById(userId);
        return todos.stream()
                .map(todo -> enrichTodo(todo, user))
                .collect(Collectors.toList());
    }

    @POST
    @Transactional
    public Response createTodo(Todo todo) {
        todo.persist();
        return Response.status(Response.Status.CREATED).entity(todo).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }

    private Map<Integer, UserDto> fetchUsersMap() {
        try {
            List<UserDto> users = userRestClient.getUsers();
            return users.stream().collect(Collectors.toMap(UserDto::getId, u -> u, (u1, u2) -> u1));
        } catch (Exception e) {
            return Map.of();
        }
    }

    private TodoEnrichedDto enrichTodo(Todo todo, UserDto user) {
        String username = (user != null && user.getUsername() != null) ? user.getUsername() : "desconocido";
        String name = (user != null && user.getName() != null) ? user.getName() : "Usuario Desconocido";

        return TodoEnrichedDto.builder()
                .id(todo.getId())
                .userId(todo.getUserId())
                .username(username)
                .name(name)
                .title(todo.getTitle())
                .completed(todo.getCompleted())
                .build();
    }
}
