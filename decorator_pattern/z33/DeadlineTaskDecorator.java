package z33;

import java.time.LocalDateTime;

public class DeadlineTaskDecorator extends TaskDecorator{
    LocalDateTime deadline;
    public DeadlineTaskDecorator(ITask wrappedTask, LocalDateTime deadline) {
        super(wrappedTask);
        this.deadline=deadline;
    }

    @Override
    public LocalDateTime getDeadline() {
        return deadline;
    }

    @Override
    public int getPriority() {
        return wrappedTask.getPriority();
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
//         sb.append("Task{" +
//                "name='" + getName() + '\'' +
//                ", description='" + getDescription() + '\'' );
//
//         if (getDeadline()!=LocalDateTime.MAX)
//             sb.append(", deadline="+getDeadline());
//
//        if (getPriority()!=Integer.MAX_VALUE)
//            sb.append(", priority="+getPriority());
//
//         sb.append('}');
//
//
//         return sb.toString();
//
//    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append(wrappedTask.toString().substring(0,wrappedTask.toString().length()-1));

        if (getDeadline()!=LocalDateTime.MAX)
            sb.append(", deadline="+getDeadline());

        sb.append('}');

        return sb.toString();
    }
}
