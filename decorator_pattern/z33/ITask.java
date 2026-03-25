package z33;

import java.time.LocalDateTime;

public interface ITask {
    String getCategory();
    String getName();
    String getDescription();

    LocalDateTime getDeadline();
    int getPriority();

}
