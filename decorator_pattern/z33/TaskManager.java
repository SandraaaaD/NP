package z33;

import java.io.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class TaskManager {
    List<ITask> tasks;

    public TaskManager() {
        this.tasks=new ArrayList<>();
    }

    public static ITask create(String linija){
        String []parts=linija.split(",");
        String category=parts[0];
        String name=parts[1];
        String desc=parts[2];

        ITask task=new Task(category,name,desc);

        if (parts.length==4){
            String neshto=parts[3];
            String [] deloj=neshto.split("-");
            if (deloj.length>1){
                LocalDateTime deadline=LocalDateTime.parse(parts[3]);
                if (deadline.isBefore(LocalDateTime.parse("2020-06-02T23:59:59")))
                    throw new DeadlineNotValidException(String.format("The deadline %s has already passed",deadline));
                task= new DeadlineTaskDecorator(task,deadline);
            }
            else
                task= new PriorityTaskDecorator(task,Integer.parseInt(neshto));
        }

        if (parts.length==5){
            LocalDateTime deadline=LocalDateTime.parse(parts[3]);
            if (deadline.isBefore(LocalDateTime.parse("2020-06-02T23:59:59")))
                throw new DeadlineNotValidException(String.format("The deadline %s has already passed",deadline));

            int priority=Integer.parseInt(parts[4]);

            task=new DeadlineTaskDecorator(task,deadline);
            task=new PriorityTaskDecorator(task,priority);
        }

        return task;
    }

    public void readTasks (InputStream inputStream) throws DeadlineNotValidException{
        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));
        tasks = reader.lines()
                .map(linija -> {
                    try {
                        return create(linija);
                    } catch (DeadlineNotValidException e) {
                        System.out.println(e.getMessage());
                        return null; // или Optional.empty()
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public void printTasks(OutputStream os, boolean includePriority, boolean includeCategory){
        PrintWriter pw=new PrintWriter(os);
        if (includePriority){
            tasks=tasks.stream().sorted(Comparator.comparing(ITask::getPriority).thenComparing(task->(ChronoUnit.DAYS.between(LocalDateTime.now(),task.getDeadline())))).collect(Collectors.toList());
        }

        else {
            tasks=tasks.stream().sorted(Comparator.comparing((ITask task)->(ChronoUnit.DAYS.between(LocalDateTime.now(),task.getDeadline()))).thenComparing(ITask::getDescription)).collect(Collectors.toList());

        }

        if(includeCategory){
            Map<String,List<ITask>> mapa=tasks.stream().collect(Collectors.groupingBy(
                    task->task.getCategory().toUpperCase(),
                    HashMap::new,
                    Collectors.toList()
            ));

            for (String kluch: mapa.keySet()){
                pw.println(kluch);
                mapa.get(kluch).stream().forEach(el-> pw.println(el));
            }
        }

        else {
            tasks.forEach(task->pw.println(task));
        }



        pw.flush();

    }
}
