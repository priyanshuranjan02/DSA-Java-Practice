class MovieRentingSystem {
    private Map<Integer, TreeSet<int[]>> unrented = new HashMap<>();
    private TreeSet<int[]> rented = new TreeSet<>((a, b) -> {
        if (a[0] != b[0]) return Integer.compare(a[0], b[0]); // price
        if (a[1] != b[1]) return Integer.compare(a[1], b[1]); // shop
        return Integer.compare(a[2], b[2]); // movie
    });
    private Map<String, Integer> shopMovieToPrice = new HashMap<>();
    
    public MovieRentingSystem(int n, int[][] entries) {
        for (int[] entry : entries) {
            int shop = entry[0];
            int movie = entry[1];
            int price = entry[2];
            
            unrented.computeIfAbsent(movie, k -> new TreeSet<>((a, b) -> {
                if (a[0] != b[0]) return Integer.compare(a[0], b[0]); // price
                return Integer.compare(a[1], b[1]); // shop
            })).add(new int[]{price, shop});
            
            shopMovieToPrice.put(shop + "," + movie, price);
        }
    }
    
    public List<Integer> search(int movie) {
        List<Integer> result = new ArrayList<>();
        if (!unrented.containsKey(movie)) return result;
        
        int count = 0;
        for (int[] entry : unrented.get(movie)) {
            if (count == 5) break;
            result.add(entry[1]); // shop
            count++;
        }
        return result;
    }
    
    public void rent(int shop, int movie) {
        int price = shopMovieToPrice.get(shop + "," + movie);
        unrented.get(movie).remove(new int[]{price, shop});
        rented.add(new int[]{price, shop, movie});
    }
    
    public void drop(int shop, int movie) {
        int price = shopMovieToPrice.get(shop + "," + movie);
        rented.remove(new int[]{price, shop, movie});
        unrented.get(movie).add(new int[]{price, shop});
    }
    
    public List<List<Integer>> report() {
        List<List<Integer>> result = new ArrayList<>();
        int count = 0;
        for (int[] entry : rented) {
            if (count == 5) break;
            result.add(Arrays.asList(entry[1], entry[2])); // shop, movie
            count++;
        }
        return result;
    }
}

/**
 * Your MovieRentingSystem object will be instantiated and called as such:
 * MovieRentingSystem obj = new MovieRentingSystem(n, entries);
 * List<Integer> param_1 = obj.search(movie);
 * obj.rent(shop,movie);
 * obj.drop(shop,movie);
 * List<List<Integer>> param_4 = obj.report();
 */