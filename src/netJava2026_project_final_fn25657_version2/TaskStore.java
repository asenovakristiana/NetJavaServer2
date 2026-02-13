package netJava2026_project_final_fn25657_version2;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class TaskStore {

    public enum Status {
        FREE, TAKEN, DONE
    }

    public static class TaskInfo {
        public String id;
        public String type;
        public Status status;
        public String owner;
        public String result;
        public String outputFile;

        public TaskInfo(String id, String type) {
            this.id = id;
            this.type = type;
            this.status = Status.FREE;
            this.owner = null;
            this.result = null;
            this.outputFile = null;
        }
    }

    private static final Map<String, TaskInfo> tasks = new HashMap<>();

    static {
        tasks.put("Z1", new TaskInfo("Z1", "zip"));
        tasks.put("Z2", new TaskInfo("Z2", "unzip"));
        tasks.put("Z3", new TaskInfo("Z3", "merge"));
        tasks.put("Z4", new TaskInfo("Z4", "picture"));
        tasks.put("Z5", new TaskInfo("Z5", "read"));
    }

    public static synchronized String listTasks() {
        StringBuilder sb = new StringBuilder();
        for (TaskInfo t : tasks.values()) {
            sb.append(t.id)
              .append(" (").append(t.type).append(")")
              .append(" - ").append(t.status)
              .append(t.owner != null ? (" owner: " + t.owner) : "")
              .append(t.outputFile != null ? (" output: " + t.outputFile) : "")
              .append("\n");
        }
        return sb.toString();
    }

    public static synchronized String takeTask(String taskId, String clientId) {
        TaskInfo t = tasks.get(taskId);
        if (t == null) return "No such task: " + taskId;
        if (t.status != Status.FREE) return "Task not free: " + taskId;

        t.status = Status.TAKEN;
        t.owner = clientId;
        return "Task taken: " + taskId + " by " + clientId;
    }

    public static synchronized String statusTask(String taskId) {
        TaskInfo t = tasks.get(taskId);
        if (t == null) return "No such task: " + taskId;

        return "Task " + taskId + " status: " + t.status +
               (t.owner != null ? (" owner: " + t.owner) : "") +
               (t.result != null ? (" result: " + t.result) : "") +
               (t.outputFile != null ? (" output: " + t.outputFile) : "");
    }

    public static synchronized String resultTask(String taskId, String clientId, String result) {
        TaskInfo t = tasks.get(taskId);
        if (t == null) return "No such task: " + taskId;
        if (t.status != Status.TAKEN) return "Task not in TAKEN state: " + taskId;
        if (!clientId.equals(t.owner)) return "You are not owner of " + taskId;

        t.status = Status.DONE;
        t.result = result;
        return "Result stored for " + taskId;
    }

    public static synchronized String freeTask(String taskId, String clientId) {
        TaskInfo t = tasks.get(taskId);
        if (t == null) return "No such task: " + taskId;

        if (!clientId.equals(t.owner))
            return "You are not owner of " + taskId;

        if (t.outputFile != null) {
            File f = new File(t.outputFile);
            if (f.exists()) f.delete();
        }

        t.status = Status.FREE;
        t.owner = null;
        t.result = null;
        t.outputFile = null;

        return "Task " + taskId + " is now FREE and files deleted";
    }

    public static synchronized TaskInfo getTask(String taskId) {
        return tasks.get(taskId);
    }
}
