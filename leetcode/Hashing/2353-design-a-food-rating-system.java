class FoodRatings {
    private Map<String, TreeSet<String>> cuisineToFoods;
    private Map<String, Integer> foodToRating;
    private Map<String, String> foodToCuisine;

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        cuisineToFoods = new HashMap<>();
        foodToRating = new HashMap<>();
        foodToCuisine = new HashMap<>();

        for(int i = 0; i < foods.length; i++) {
            String food = foods[i];
            String cuisine = cuisines[i];
            int rating = ratings[i];

            foodToRating.put(food, rating);
            foodToCuisine.put(food, cuisine);

            cuisineToFoods.computeIfAbsent(cuisine, k -> new TreeSet<>((a, b) -> {
                int ratingA = foodToRating.get(a);
                int ratingB = foodToRating.get(b);
                if(ratingA != ratingB) {
                    return Integer.compare(ratingB, ratingA);
                }
                return a.compareTo(b);
            })).add(food); 
        }
    }
    public void changeRating(String food, int newRating) {
        String cuisine = foodToCuisine.get(food);
        TreeSet<String> foodSet = cuisineToFoods.get(cuisine);

        foodSet.remove(food);
        foodToRating.put(food, newRating);
        foodSet.add(food);    
    }
    
    public String highestRated(String cuisine) {
        return cuisineToFoods.get(cuisine).first();
    }
}

/**
 * Your FoodRatings object will be instantiated and called as such:
 * FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
 * obj.changeRating(food,newRating);
 * String param_2 = obj.highestRated(cuisine);
 */