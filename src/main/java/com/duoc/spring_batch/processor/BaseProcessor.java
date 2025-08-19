package com.duoc.spring_batch.processor;

import org.springframework.batch.item.ItemProcessor;

public abstract class BaseProcessor<T> implements ItemProcessor<T, T> {

    @Override
    public T process(T item) throws Exception {
        validate(item);
        normalize(item);
        return item;
    }

    protected abstract void validate(T item);
    protected abstract void normalize(T item);
}