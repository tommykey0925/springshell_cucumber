package com.example.demo;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import java.util.ArrayList;
import java.util.List;

@ShellComponent
public class TodoCommand {

    private final List<String> todos = new ArrayList<>();

    @ShellMethod(value = "Add a new todo item", key = "add")
    public String add(String item) {
        todos.add(item);
        return "Added: " + item;
    }

    @ShellMethod(value = "List all todo items", key = "list")
    public List<String> list() {
        return todos;
    }

    @ShellMethod(value = "Remove a todo item by index", key = "remove")
    public String remove(int index) {
        if (index < 0 || index >= todos.size()) {
            return "Invalid index";
        }
        return "Removed: " + todos.remove(index);
    }
}
