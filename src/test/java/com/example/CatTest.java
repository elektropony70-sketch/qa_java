package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

public class CatTest {
    @Test
    public void testGetSoundReturnsMeow() {

        Feline felineMock = Mockito.mock(Feline.class);
        Cat cat = new Cat(felineMock);


        Assert.assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void testGetFoodReturnsPredatorFood() throws Exception {

        Feline felineMock = Mockito.mock(Feline.class);
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");


        Mockito.when(felineMock.eatMeat()).thenReturn(expectedFood);

        Cat cat = new Cat(felineMock);


        Assert.assertEquals(expectedFood, cat.getFood());
    }
}
