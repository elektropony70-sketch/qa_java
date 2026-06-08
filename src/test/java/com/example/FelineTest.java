package com.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

public class FelineTest {

    @Test
    public void testEatMeatReturnsPredatorFood() throws Exception {
        Feline feline = new Feline();
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");

        // Проверяем, что кошачьи едят мясо как хищники
        Assert.assertEquals(expectedFood, feline.eatMeat());
    }

    @Test
    public void testGetFamilyReturnsFeline() {
        Feline feline = new Feline();

        // Проверяем семейство
        Assert.assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensWithoutArgsReturnsOne() {
        Feline feline = new Feline();

        // Метод без параметров по умолчанию должен возвращать 1 котенка
        Assert.assertEquals(1, feline.getKittens());
    }
}
