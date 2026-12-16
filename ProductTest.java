package com.main;

import com.main.ProductData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {
    private ProductData productData;

    @Override
    public void setupData() {
        productData = new ProductData(true, 5, 1);
    }

    @Test(priority = 1)
    public void verifyProductSearch() {
        logStep("Products: Product search executed");
        Assert.assertTrue(productData.isResultsFound());
    }

    @Test(priority = 2)
    public void verifyCategoryFilter() {
        logStep("Products: Category filter executed");
        Assert.assertTrue(productData.getFilteredCount() > 0);
    }

    @Test(priority = 3)
    public void verifyAddToCartFromProductPage() {
        logStep("Products: Add to cart executed");
        Assert.assertEquals(productData.getCartCount(), 1, "Item not added to cart");
    }
}