package edu.mce.preepoo.mobileshop.services;

import edu.mce.preepoo.mobileshop.models.Mobile;
import edu.mce.preepoo.mobileshop.repositories.MobileRepository;
import edu.mce.preepoo.mobileshop.utils.BrandFilter;
import edu.mce.preepoo.mobileshop.utils.PriceFilter;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private  MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo=new MobileRepository();
        scan=new Scanner(System.in);
        mobiles=repo.readMobiles();
    }
    public void showAllMobiles(){
        for(int index=0;index<mobiles.size();index++) {
            System.out.println(mobiles.get(index));
        }
    }
    public void filterMobilesByBrand(){
        String brand;
        System.out.println("Enter Brand Name to filter:");
        brand=scan.nextLine();
        mobiles.removeIf(new BrandFilter(brand));
    }
    public void filterMobilesByPrice(){
        Double price;
        System.out.println("Enter price to Filter:");
        price= scan.nextDouble();
        mobiles.removeIf(new PriceFilter(price));
    }
}
