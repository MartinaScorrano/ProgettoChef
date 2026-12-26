package it.univaq.business;
@FunctionalInterface
public interface FilterCriterion<T> {
    boolean filter(T element);

    default FilterCriterion<T> andWithFilters(FilterCriterion<? super T> otherFilter){
        return e->filter(e) && otherFilter.filter(e);
    }
}
