package com.demo.validator;

import com.demo.exception.BadRequestException;
import com.demo.exception.NotFoundException;

public final class Require {
    private Require() {}

    public static <T> T notNull(T v, String name) {
        if (v == null) throw new BadRequestException(name + " is required");
        return v;
    }

    public static Integer positive(Integer v, String name) {
    	 if (v == null) throw new BadRequestException(name + " is required");
        if (v <= 0) throw new BadRequestException(name + " must be > 0");
        return v;
    }

    public static Integer nonNegative(Integer v, String name) {
        if (v == null) throw new BadRequestException(name + " is required");
        if (v < 0) throw new BadRequestException(name + " must be >= 0");
        return v;
    }


    public static <T> T found(T obj, String msg) {
        if (obj == null) throw new NotFoundException(msg);
        return obj;
    }
}

