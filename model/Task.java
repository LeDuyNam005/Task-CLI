package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private int id;
    private String description;
    private String status;
    private String createdAt;
    private String updatedAt;

    public Task(int id, String description, String status) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = now();
        this.updatedAt = this.createdAt;
    }

    private String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getCreatedAt() { return createdAt; }
    public String getUpdatedAt() { return updatedAt; }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = now();
    }

    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = now();
    }

    public String toJSON() {
        return String.format(
            "{\"id\":%d,\"description\":\"%s\",\"status\":\"%s\",\"createdAt\":\"%s\",\"updatedAt\":\"%s\"}",
            id, description.replace("\"", "'"), status, createdAt, updatedAt
        );
    }

    public static Task fromJSON(String line) {
        line = line.replaceAll("[{}\"]", "");
        String[] pairs = line.split(",");
        int id = 0;
        String desc = "", status = "", createdAt = "", updatedAt = "";
        for (String p : pairs) {
            String[] kv = p.split(":", 2);
            if (kv.length < 2) continue;
            switch (kv[0].trim()) {
                case "id": id = Integer.parseInt(kv[1].trim()); break;
                case "description": desc = kv[1].trim(); break;
                case "status": status = kv[1].trim(); break;
                case "createdAt": createdAt = kv[1].trim(); break;
                case "updatedAt": updatedAt = kv[1].trim(); break;
            }
        }
        Task t = new Task(id, desc, status);
        t.createdAt = createdAt;
        t.updatedAt = updatedAt;
        return t;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-30s | %-12s | %s",
                id, description, status.toUpperCase(), createdAt);
    }
}

