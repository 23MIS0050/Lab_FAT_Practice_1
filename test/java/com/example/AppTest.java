package com.example;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest
{
    @Test
    public void testfact()
    {
        Factorial ob = new Factorial();
        assertEquals(120,ob.fact(5));
    }
}
