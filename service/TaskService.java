package service;

import model.Task;
import java.io.*;
import java.util.*;

public class TaskService {
    private static final String FILE = "tasks.json";

    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return tasks;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null && !line.trim().isEmpty()) {
                tasks.add(Task.fromJSON(line));
            }
        } catch (IOException e) {
            System.out.println("❌ Error loading file: " + e.getMessage());
        }
        return tasks;
    }

    public void saveTasks(List<Task> tasks) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Task t : tasks) {
                bw.write(t.toJSON());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Error writing file: " + e.getMessage());
        }
    }

    public void add(String desc) {
        List<Task> tasks = loadTasks();
        int id = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
        Task t = new Task(id, desc, "todo");
        tasks.add(t);
        saveTasks(tasks);
        System.out.println("✅ Task added successfully (ID: " + id + ")");
    }

    public void update(int id, String newDesc) {
        List<Task> tasks = loadTasks();
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setDescription(newDesc);
                saveTasks(tasks);
                System.out.println("✏️ Task updated successfully.");
                return;
            }
        }
        System.out.println("⚠️ Task not found.");
    }

    public void delete(int id) {
        List<Task> tasks = loadTasks();
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) {
            saveTasks(tasks);
            System.out.println("🗑️ Task deleted successfully.");
        } else {
            System.out.println("⚠️ Task not found.");
        }
    }

    public void mark(int id, String status) {
        List<Task> tasks = loadTasks();
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setStatus(status);
                saveTasks(tasks);
                System.out.println("🏷️ Task marked as " + status + ".");
                return;
            }
        }
        System.out.println("⚠️ Task not found.");
    }

    public void list(String filter) {
        List<Task> tasks = loadTasks();
        if (tasks.isEmpty()) {
            System.out.println("📭 No tasks found.");
            return;
        }

        System.out.println("==============================================================");
        System.out.println(" ID  Description                     | Status       | Created");
        System.out.println("--------------------------------------------------------------");
        for (Task t : tasks) {
            if (filter == null || t.getStatus().equalsIgnoreCase(filter))
                System.out.println(t);
        }
    }
}
