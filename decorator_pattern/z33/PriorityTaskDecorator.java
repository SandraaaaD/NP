package z33;

import java.time.LocalDateTime;

public class PriorityTaskDecorator extends TaskDecorator {
    int priority;
    public PriorityTaskDecorator(ITask wrappedTask, int priority) {
        super(wrappedTask);
        this.priority=priority;
    }

    @Override
    public LocalDateTime getDeadline() {
        return wrappedTask.getDeadline();
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public String getCategory() {
        return wrappedTask.getCategory();
    }

    @Override
    public String getName() {
        return wrappedTask.getName();
    }

    @Override
    public String getDescription() {
        return wrappedTask.getDescription();
    }

//    @Override
//    public String toString() {
//        StringBuilder sb=new StringBuilder();
//        sb.append("Task{" +
//                "name='" + getName() + '\'' +
//                ", description='" + getDescription() + '\'' );
//
//        if (getDeadline()!=LocalDateTime.MAX)
//            sb.append(", deadline="+getDeadline());
//
//        if (getPriority()!=Integer.MAX_VALUE)
//            sb.append(", priority="+getPriority());
//
//        sb.append('}');
//
//
//        return sb.toString();
//
//    }


    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append(wrappedTask.toString().substring(0,wrappedTask.toString().length()-1));

        if (getPriority()!=Integer.MAX_VALUE)
            sb.append(", priority="+getPriority());

        sb.append('}');

        return sb.toString();
    }
}
