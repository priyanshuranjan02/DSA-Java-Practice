class TaskManager {
    private Map<Integer, int[]> taskMap;
    private TreeSet<int[]> priorityQueue;

    public TaskManager(List<List<Integer>> tasks) {
        taskMap = new HashMap<>();
        priorityQueue = new TreeSet<>((a, b) -> {
            if(a[0] != b[0]) {
                return Integer.compare(b[0], a[0]);
            }
            return Integer.compare(b[1], a[1]);
        });

        for(List<Integer> task : tasks) {
            add(task.get(0), task.get(1), task.get(2));
        }
    }
    
    public void add(int userId, int taskId, int priority) {
        taskMap.put(taskId, new int[]{userId, priority});
        priorityQueue.add(new int[]{priority, taskId});
    }
    
    public void edit(int taskId, int newPriority) {
        int[] taskInfo = taskMap.get(taskId);
        int userId = taskInfo[0];
        int oldPriority = taskInfo[1];

        priorityQueue.remove(new int[]{oldPriority, taskId});
        taskMap.put(taskId, new int[]{userId, newPriority});
        priorityQueue.add(new int[]{newPriority, taskId});
    }
    
    public void rmv(int taskId) {
        int[] taskInfo = taskMap.remove(taskId);
        int priority = taskInfo[1];
        priorityQueue.remove(new int[]{priority, taskId});
    }
    
    public int execTop() {
        if(priorityQueue.isEmpty()) {
            return -1;
        }

        int[] topTask = priorityQueue.pollFirst();
        int taskId = topTask[1];
        int[] taskInfo = taskMap.remove(taskId);
        return taskInfo[0];
    }
}

/**
 * Your TaskManager object will be instantiated and called as such:
 * TaskManager obj = new TaskManager(tasks);
 * obj.add(userId,taskId,priority);
 * obj.edit(taskId,newPriority);
 * obj.rmv(taskId);
 * int param_4 = obj.execTop();
 */