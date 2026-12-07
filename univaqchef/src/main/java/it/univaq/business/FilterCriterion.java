package it.univaq.business;
@FunctionalInterface
public interface FilterCriterion<T> {
    boolean filter(T element);
}
