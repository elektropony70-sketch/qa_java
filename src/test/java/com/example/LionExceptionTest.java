package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

public class LionExceptionTest {

    @Test(expected = Exception.class)
    public void testConstructorThrowsExceptionOnInvalidSex() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);

        new Lion(felineMock, "Нечто странное");
    }

@Test
public void testGetKittens() throws Exception {
    Feline felineMock = Mockito.mock(Feline.class);

     Mockito.when(felineMock.getKittens()).thenReturn(1);

     Lion lion = new Lion(felineMock, "Самец");

    Assert.assertEquals(1, lion.getKittens());
    }

@Test
public void testGetFood() throws Exception {
    Feline felineMock = Mockito.mock(Feline.class);
    List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");

    Mockito.when(felineMock.getFood("Хищник")).thenReturn(expectedFood);

    Lion lion = new Lion(felineMock, "Самка");

    Assert.assertEquals(expectedFood, lion.getFood());
    }
}

