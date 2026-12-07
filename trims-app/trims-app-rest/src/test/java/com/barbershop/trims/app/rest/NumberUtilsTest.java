package com.barbershop.trims.app.rest;

import org.junit.jupiter.api.Test;

import com.barbershop.trims.app.rest.utils.NumberUtils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;

public class NumberUtilsTest {
    
    private NumberUtils numberUtils;
    
    @BeforeEach
    void setup(){
        numberUtils = new NumberUtils();
    }
    
    @Test
    void shouldReturnTrueWhenPositive(){
        boolean result = numberUtils.isPositive(1);
        
        assertTrue(result);
    }
    
    @Test
    void shouldReturnFalseWhenZero(){
        boolean result = numberUtils.isPositive(0);
        
        assertFalse(result);
    }
}
