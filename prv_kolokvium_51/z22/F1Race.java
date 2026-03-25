package z22;

import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class F1Race {
    private List<Driver> drivers;
    public F1Race() {
        this.drivers=new ArrayList<>();
    }

    public void readResults(InputStream in) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));
        drivers=reader.lines()
                .filter(Objects::nonNull)
                .map(red->Driver.createDriver(red))
                .collect(Collectors.toList());

    }

    public void printSorted(PrintStream out) {
        drivers=drivers.stream().sorted().collect(Collectors.toList());


        PrintWriter writer = new PrintWriter(out);
        int c = 1;

        for (Driver driver : drivers) {
            writer.println(c + ". " + driver.toString());
            c++;
        }
        writer.flush();
        writer.close();
    }
}
