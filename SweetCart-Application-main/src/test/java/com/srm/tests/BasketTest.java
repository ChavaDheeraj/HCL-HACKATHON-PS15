package com.srm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.srm.base.BaseTest;
import com.srm.pages.*;

public class BasketTest extends BaseTest {

    @Test
    public void basketTest() {

        HomePage home = new HomePage(driver);
        SweetsPage sweets = new SweetsPage(driver);
        BasketPage basket = new BasketPage(driver);

        home.clickSweets();
        

        sweets.addFirstProduct();
        

        basket.openBasket();
        

        boolean isBasketPage = basket.isBasketPageDisplayed();

       

        Assert.assertTrue(isBasketPage);

        basket.enterDetails();
        
        basket.clickContinue();
       

        boolean result = basket.isContinueDisplayed();

       
        Assert.assertTrue(result);
    }
}