package z47;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class ComparatorVreme implements Comparator<Product> {

    @Override
    public int compare(Product o1, Product o2) {
        return o1.getCreatedAt().compareTo(o2.getCreatedAt());
    }
}


class ComparatorCena implements Comparator<Product> {

    @Override
    public int compare(Product o1, Product o2) {
        return Double.compare(o1.getPrice(),o2.getPrice());
    }
}

class OnlineShop {
    private List<Product> lista_products;

    public List<Product> getProducts() {
        return lista_products;
    }

    OnlineShop() {
        this.lista_products=new ArrayList<>();
    }

    void addProduct(String category, String id, String name, LocalDateTime createdAt, double price){
        lista_products.add(new Product(category,id,name,createdAt,price));
    }

    double buyProduct(String id, int quantity) throws ProductNotFoundException{
        Product najden_product=lista_products.stream().filter(product -> product.getId().equals(id)).findFirst().orElse(null);
        if (najden_product==null)
            throw new ProductNotFoundException("");
        else
            return najden_product.getPrice()*quantity;
    }

    List<List<Product>> listProducts(String category, COMPARATOR_TYPE comparatorType, int pageSize) {
        List<List<Product>> result = new ArrayList<>();

        if (category!=null)
            lista_products=lista_products.stream().filter(product -> product.getCategory().equals(category)).collect(Collectors.toList());


        int brojac_za_strana=0;
        int brojac_el=0;
        List<Product> polnenje=new ArrayList<>();
        for (int i=0;i<lista_products.size();i++){
            brojac_za_strana++;
            polnenje.add(lista_products.get(i));

            brojac_el++;

            if (brojac_za_strana==pageSize || brojac_el==lista_products.size()){
                result.add(polnenje);
                polnenje=new ArrayList<>();
                brojac_za_strana=0;
            }
        }

        return result;
    }

}
