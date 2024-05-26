package com.accenture.techpubs.utils;

@FunctionalInterface
public interface FunctionThrowable<T, R> {

    R apply(T t) throws Throwable;
}
