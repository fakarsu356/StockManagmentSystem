package com.stockapp.service;
import com.stockapp.model.Product;
import java.time.LocalDate;
import java.util.ArrayList;

public class StockService {

    private ArrayList<Product> products;

    public StockService() {
        products = new ArrayList<>();
           addProduct(new Product(101, "Süt (1L)", "Sütaş", "Gıda", 25.50, 100, "Adet", "869001", "Tedarikçi A", LocalDate.now().minusDays(5), LocalDate.now().plusDays(10)));
        
        addProduct(new Product(102, "Ekmek", "Halk", "Gıda", 8.00, 50, "Adet", "869002", "Fırın B", LocalDate.now(), LocalDate.now().plusDays(3)));
        
        addProduct(new Product(103, "Laptop", "Asus", "Elektronik", 15000.0, 10, "Adet", "869003", "Teknoloji C", LocalDate.now().minusMonths(2), LocalDate.now().plusYears(2)));
        
        addProduct(new Product(104, "Kalem (Mavi)", "Faber", "Kırtasiye", 12.50, 500, "Kutu", "869004", "Kırtasiye D", LocalDate.now().minusDays(10), LocalDate.now().plusYears(5)));
        
        addProduct(new Product(105, "Su (0.5L)", "Erikli", "İçecek", 5.00, 200, "Koli", "869005", "Tedarikçi A", LocalDate.now().minusDays(1), LocalDate.now().plusYears(1)));
        addProduct(new Product(201, "Tarihi Geçmiş Yoğurt", "Sütaş", "Gıda", 45.0, 10, "Adet", "869006", "Tedarikçi A", LocalDate.now().minusMonths(1), LocalDate.now().minusDays(10)));


addProduct(new Product(202, "Eski Ekmek", "Halk", "Gıda", 8.0, 5, "Adet", "869007", "Fırın B", LocalDate.now().minusDays(2), LocalDate.now().minusDays(1)));


addProduct(new Product(203, "Taze Süt", "Pınar", "Gıda", 35.0, 20, "Adet", "869008", "Tedarikçi C", LocalDate.now(), LocalDate.now().plusMonths(1)));
    
    }

   
    public Product findProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean addProduct(Product n) {
        if (n == null) {
            return false;
        }

        if (findProduct(n.getId()) != null) {
            return false;
        }

        if (n.getQuantity() < 0 || n.getPrice() < 0) {
            return false;
        }

        products.add(n);
        return true;
    }

    public boolean deleteProduct(int id) {
        Product prod = findProduct(id);
        if (prod == null) {
            return false;
        }

        products.remove(prod);
        return true;
    }

    // SERVİS YAZDIRMAZ, LİSTE DÖNER
    public ArrayList<Product> listProducts() {
        return new ArrayList<>(products);
    }

    public boolean sell(int id, int qty) {
        if (qty <= 0) {
            return false;
        }

        Product prod = findProduct(id);
        if (prod == null) {
            return false;
        }

        if (prod.isExpired(LocalDate.now())) {
            return false;
        }

        if (prod.getQuantity() < qty) {
            return false;
        }

        prod.setQuantity(prod.getQuantity() - qty);
        return true;
    }

    public ArrayList<Product> getExpiringSoon(int days) {
        ArrayList<Product> willExpire = new ArrayList<>();

        if (days <= 0) {
            return willExpire;
        }

        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(days);

        for (Product product : products) {
            LocalDate exp = product.getExpirationDate();

            if (exp == null) {
                continue;
            }

            if (product.isExpired(today)) {
                continue;
            }

            boolean afterOrEqualToday = exp.isAfter(today) || exp.isEqual(today);
            boolean beforeOrEqualLimit = exp.isBefore(limit) || exp.isEqual(limit);

            if (afterOrEqualToday && beforeOrEqualLimit) {
                willExpire.add(product);
            }
        }

        return willExpire;
    }

    public boolean updateProduct(Product p) {
        if (p == null) {
            return false;
        }

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == p.getId()) {

                if (p.getQuantity() < 0 || p.getPrice() < 0) {
                    return false;
                }

                products.set(i, p);
                return true;
            }
        }

        return false;
    }

    public boolean increaseStock(int productId, int qty) {
        if (qty <= 0) {
            return false;
        }

        Product prod = findProduct(productId);
        if (prod == null) {
            return false;
        }

        prod.setQuantity(prod.getQuantity() + qty);
        return true;
    }

    public boolean decreaseStock(int productId, int qty) {
        if (qty <= 0) {
            return false;
        }

        Product prod = findProduct(productId);
        if (prod == null) {
            return false;
        }

        if (prod.getQuantity() < qty) {
            return false;
        }

        prod.setQuantity(prod.getQuantity() - qty);
        return true;
    }

    public boolean adjustStock(int productId, int newQty) {
        if (newQty < 0) {
            return false;
        }

        Product prod = findProduct(productId);
        if (prod == null) {
            return false;
        }

        prod.setQuantity(newQty);
        return true;
    }
    public ArrayList<Product> searchProduct(String name){
        ArrayList<Product> list=new ArrayList<>();
       if(name==null) return null;
        for(Product p:products){
            if(  p.getName().toLowerCase().contains(name.toLowerCase())){
                list.add(p);
            }
        }

        return list;
    }
   public ArrayList<Product> getLowStockProducts(int threshold){
    ArrayList<Product> list=new ArrayList<>();
    for(Product p:products){
        if(p.getQuantity()<=threshold){
            list.add(p);
        }
    }
    return list;
   }
    public double calculateTotalInventoryValue(){
        double total=0;
        for(Product p:products){
            total=total+(p.getPrice()*p.getQuantity());
        }
        return total;
    }
  public boolean removeExpiredProducts() {
    ArrayList<Product> kept = new ArrayList<>();
    LocalDate today = LocalDate.now();

    for (Product p : products) {
        LocalDate exp = p.getExpirationDate();

        
        if (exp == null) {
            kept.add(p);
        } else {
          
            if (!exp.isBefore(today)) {
                kept.add(p);
            }
        }
    }
//git
    products = kept;
    return true;
}

}
