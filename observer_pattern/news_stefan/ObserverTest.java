package news_stefan;


import java.util.ArrayList;
import java.util.List;

interface NewsSubscriber { //observer interface, od nego nasledvat site tipoj na subscribers
    void update(String article); //metod preku koj komunicirat news i subscribers
    //sekoj koj sho saka da prima novosti mora da go implementira(site subscribers)

    //argument e to sho go primat, i vo klasata na sekoj subscriber ima parametar povrzan so nego
}

class User implements NewsSubscriber{
    String username;
    List<String> receivedNews;

    public User(String username) {
        this.username = username;
        this.receivedNews=new ArrayList<>();
    }

    @Override
    public void update(String article) { //sekoj tip na subscribers si kazhva kako ke se spravi so news sho gi dobiva
        receivedNews.add(article);
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", receivedNews=" + receivedNews +
                '}';
    }
}

class NewsOutlet{//klasa za novosta
    List<String> articles; //lista na site objaveni statii
    List<NewsSubscriber> newsSubscribers; //lista na subscribers, mora da ja ima za da znaj koj da izvestva

    public NewsOutlet() {
        this.articles=new ArrayList<>();
        this.newsSubscribers=new ArrayList<>();
    }

    //mora da gi ima
    public void subscribe(NewsSubscriber newsSubscriber){
        newsSubscribers.add(newsSubscriber);

    }
    public void unsubscribe(NewsSubscriber newsSubscriber){
        newsSubscribers.remove(newsSubscriber);

    }
    //

    public void addArticle(String article) { //trigerot
        articles.add(article);

        for (NewsSubscriber subscriber:newsSubscribers){
            subscriber.update(article); //ne se zamara kakov tip na subscriber e samo znaj deka sigurno go ima ovoj metod
        }
    }

}






public class ObserverTest {
    public static void main(String[] args) {
        NewsSubscriber s1 = new User("stefan");
        NewsSubscriber s2 = new User("ana");

        NewsOutlet outlet = new NewsOutlet();
        outlet.subscribe(s1);
        outlet.subscribe(s2);

        for (int i=0;i<100;i++){
            String article = "article" + i;
            outlet.addArticle(article);

            if (i==33){
                outlet.unsubscribe(s1);

            }
            if (i==82){
                outlet.subscribe(s1);
            }
        }

        System.out.println(outlet);


        System.out.println(s1);

        System.out.println(s2);
    }
}
