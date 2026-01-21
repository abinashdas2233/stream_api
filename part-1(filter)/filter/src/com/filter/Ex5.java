package com.filter;

import java.util.Arrays;
import java.util.List;

class Product{
	/*create a product class object which having attribute product_id,productName,price*/
	int productId;
	String productName;
	double price;
	public Product(int productId,String productName,double price) {
		this.productId=productId;
		this.productName=productName;
		this.price=price;
		
	}
}

public class Ex5 {

	public static void main(String[] args) {
		List<Product>list=Arrays.asList(new Product(1,"I phone",75000.00),new Product(2,"led bulb",150.00),new Product(3,"mac-book",65000.00),new Product(4,"earphone",1000.00));
		list.stream().filter((i)->i.price>50000.00).forEach((i)->System.out.println(i.productId+"->"+i.productName+"->"+i.price));
		

	}

}
