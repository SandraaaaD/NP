package z3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class ComparatorOpagjachkiTotal implements Comparator<Ad> {

    @Override
    public int compare(Ad o1, Ad o2) {
        return Double.compare(o2.totalScore(),o1.totalScore());
    }
}

public class AdNetwork {
    private List<Ad> ads;

    public AdNetwork() {
        this.ads=new ArrayList<>();
    }

    private int relevanceScore(Ad ad, AdRequest req) {
        int score = 0;
        if (ad.getCategory().equalsIgnoreCase(req.getCategory())) score += 10;
        String[] adWords = ad.getContent().toLowerCase().split("\\s+");
        String[] keywords = req.getKeywords().toLowerCase().split("\\s+");
        for (String kw : keywords) {
            for (String aw : adWords) {
                if (kw.equals(aw)) score++;
            }
        }
        return score;
    }

    public void readAds(BufferedReader reader) throws IOException {
//        ads=reader.lines().filter(Objects::nonNull).map(red->Ad.createAd(red)).collect(Collectors.toList());
//        ads.stream().forEach(ad-> System.out.println(ad));

        String linija;
        while ((linija=reader.readLine())!=null && !linija.trim().isEmpty()){
            String [] parts=linija.split("\\s+");
            String id=parts[0];
            String category=parts[1];
            double bidValue=Double.parseDouble(parts[2]);
            double ctr=Double.parseDouble(parts[3]);
            String content="";
            for (int i=4;i< parts.length;i++){
                content+=parts[i]+" ";
            }

            ads.add(new Ad(id,category,bidValue,ctr,content));
        }
//        ads.stream().forEach(ad-> System.out.println(ad));

    }


    public List<Ad> placeAds(BufferedReader reader, int k, PrintWriter pw) throws IOException {
        String linija=reader.readLine();
        String [] parts=linija.split("\\s+");

        String id=parts[0];
        String category=parts[1];
        double floorBid=Double.parseDouble(parts[2]);
        String keywords="";
        for (int i=3;i<parts.length;i++){
            keywords+=parts[i]+" ";
        }

        AdRequest adRequest=new AdRequest(id,category,floorBid,keywords);
//        System.out.println(adRequest);

        ads=ads.stream().filter(ad->ad.getBidValue()>=adRequest.getFloorBid()).collect(Collectors.toList());
        ads.stream().forEach(ad->ad.setPomoshna(relevanceScore(ad,adRequest)));

        ads=ads.stream().sorted(new ComparatorOpagjachkiTotal()).limit(k).collect(Collectors.toList());


        ads=ads.stream().sorted().collect(Collectors.toList());
        pw.println("Top ads for request "+adRequest.getId()+":");
        ads.stream().forEach(ad-> pw.println(ad));

        return ads;

    }
}
