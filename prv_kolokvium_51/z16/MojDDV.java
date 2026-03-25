package z16;

import java.io.*;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class MojDDV {
    List<Korisnik> lista_korisnici;

    public MojDDV() {
        this.lista_korisnici = new ArrayList<>();
    }


    public void readRecords(InputStream in) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));

        lista_korisnici=reader.lines().filter(Objects::nonNull).map(linija-> {
            try {
                return Korisnik.createKorisnik(linija);
            } catch (AmountNotAllowedException e) {
                System.out.println(e.getMessage());

                return null;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList());
    }


    public void printTaxReturns(PrintStream out) {
        PrintWriter printWriter=new PrintWriter(out);

        lista_korisnici.stream().forEach(korisnik->printWriter.println(korisnik));
        printWriter.flush();
    }

    public void printStatistics(PrintStream out) {
        PrintWriter printWriter=new PrintWriter(out);

        DoubleSummaryStatistics dss=new DoubleSummaryStatistics();

        dss=lista_korisnici.stream().map(korisnik->korisnik.tax_return()).mapToDouble(suma->suma.doubleValue()).summaryStatistics();
        printWriter.write(String.format("min:\\t%5.3f%nmax:\\t%5.3f%nsum:\\t%5.3f%ncount:\\t%-5d%navg:\\t%5.3f%n",dss.getMin(),dss.getMax(),dss.getSum(),dss.getCount(),dss.getAverage()));

        printWriter.flush();
    }





}
