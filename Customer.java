class Customer {

	static void Product(String name) {
		System.out.println(name);
	}

	static void Product(int quantity, double price) {
		System.out.println(quantity);
		System.out.println(price);
	}

	static void Product(char grade, float rating, String brand) {
		System.out.println(grade);
		System.out.println(rating);
		System.out.println(brand);
	}

	static void Product(boolean available, long productId, String category) {
		System.out.println(available);
		System.out.println(productId);
		System.out.println(category);
	}
}

