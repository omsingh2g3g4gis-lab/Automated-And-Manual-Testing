package com.main;

public class ProductData {
    private boolean resultsFound;
    private int filteredCount;
    private int cartCount;

    public ProductData(boolean resultsFound, int filteredCount, int cartCount) {
        setResultsFound(resultsFound);
        setFilteredCount(filteredCount);
        setCartCount(cartCount);
    }

    public boolean isResultsFound() {
        return resultsFound;
    }

    public void setResultsFound(boolean resultsFound) {
        this.resultsFound = resultsFound;
    }

    public int getFilteredCount() {
        return filteredCount;
    }

    public void setFilteredCount(int filteredCount) {
        if (filteredCount < 0) {
            throw new IllegalArgumentException("Filtered count cannot be negative");
        }
        this.filteredCount = filteredCount;
    }

    public int getCartCount() {
        return cartCount;
    }

    public void setCartCount(int cartCount) {
        if (cartCount < 0) {
            throw new IllegalArgumentException("Cart count cannot be negative");
        }
        this.cartCount = cartCount;
    }
}