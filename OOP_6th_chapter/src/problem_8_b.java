class Restaurant {
    public double calculateTotalBill(double foodPrice) {
        return foodPrice + (foodPrice * 0.10);
    }

    public int estimateDeliveryTime() {
        return 40;
    }
}

class FastFoodRestaurant extends Restaurant {
    @Override
    public double calculateTotalBill(double foodPrice) {
        return foodPrice + (foodPrice * 0.15);
    }

    @Override
    public int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {
    @Override
    public int estimateDeliveryTime() {
        return 60;
    }
}

public class problem_8_b {
    public static void main(String[] args) {
        Restaurant r1 = new Restaurant();
        Restaurant r2 = new FastFoodRestaurant();
        Restaurant r3 = new FineDiningRestaurant();

        System.out.println("General Restaurant -> Bill: " + r1.calculateTotalBill(1000) + " | Time: " + r1.estimateDeliveryTime() + " mins");
        System.out.println("Fast-Food Restaurant -> Bill: " + r2.calculateTotalBill(1000) + " | Time: " + r2.estimateDeliveryTime() + " mins");
        System.out.println("Fine-Dining Restaurant -> Bill: " + r3.calculateTotalBill(1000) + " | Time: " + r3.estimateDeliveryTime() + " mins");
    }
}