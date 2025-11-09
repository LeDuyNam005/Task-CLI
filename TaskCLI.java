import service.TaskService;

public class TaskCLI {
    public static void main(String[] args) {
        TaskService service = new TaskService();

        if (args.length < 1) {
            System.out.println("Usage: java TaskCLI [add|update|delete|mark-in-progress|mark-done|list]");
            return;
        }

        String cmd = args[0];
        try {
            switch (cmd) {
                case "add":
                    if (args.length < 2) {
                        System.out.println("Missing description.");
                        return;
                    }
                    service.add(String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
                    break;
                case "update":
                    if (args.length < 3) {
                        System.out.println("Usage: java TaskCLI update <id> <new description>");
                        return;
                    }
                    service.update(Integer.parseInt(args[1]),
                            String.join(" ", java.util.Arrays.copyOfRange(args, 2, args.length)));
                    break;
                case "delete":
                    service.delete(Integer.parseInt(args[1]));
                    break;
                case "mark-in-progress":
                    service.mark(Integer.parseInt(args[1]), "in-progress");
                    break;
                case "mark-done":
                    service.mark(Integer.parseInt(args[1]), "done");
                    break;
                case "list":
                    service.list(args.length == 2 ? args[1] : null);
                    break;
                default:
                    System.out.println("Invalid command.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
