package z20;

import java.time.LocalTime;

public class EdenSubtitle {
    private String broj;
    private LocalTime vreme_pochetok;
    private LocalTime vreme_kraj;
    private String prevod;


    public EdenSubtitle(String broj, LocalTime vreme_pochetok, LocalTime vreme_kraj, String prevod) {
        this.broj = broj;
        this.vreme_pochetok = vreme_pochetok;
        this.vreme_kraj = vreme_kraj;
        this.prevod = prevod;
    }

    public String getBroj() {
        return broj;
    }

    public LocalTime getVreme_pochetok() {
        return vreme_pochetok;
    }

    public LocalTime getVreme_kraj() {
        return vreme_kraj;
    }

    public String getPrevod() {
        return prevod;
    }

    public void setVreme_kraj(LocalTime vreme_kraj) {
        this.vreme_kraj = vreme_kraj;
    }

    public void setVreme_pochetok(LocalTime vreme_pochetok) {
        this.vreme_pochetok = vreme_pochetok;
    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append(broj+"\n");
        sb.append(vreme_pochetok+" --> "+vreme_kraj+"\n");
        sb.append(prevod);

        return sb.toString();
    }
}
