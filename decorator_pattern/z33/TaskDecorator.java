package z33;

abstract public class TaskDecorator implements ITask{
    ITask wrappedTask;

    public TaskDecorator(ITask wrappedTask) {
        this.wrappedTask = wrappedTask;
    }

//    @Override
//    public String toString() {
//        StringBuilder sb=new StringBuilder();
//        sb.append(wrappedTask.toString().substring(0,wrappedTask.toString().length()-1));
//
//        if (getDeadline()!=LocalDateTime.MAX)
//            sb.append(", deadline="+getDeadline());
//
//        if (getPriority()!=Integer.MAX_VALUE)
//            sb.append(", priority="+getPriority());
//
//        sb.append('}');
//
//        return sb.toString();
//    }
}
