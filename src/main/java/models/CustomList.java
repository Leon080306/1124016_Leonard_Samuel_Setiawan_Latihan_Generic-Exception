package models;

import java.util.ArrayList;
import java.util.List;
import models.NegativeNumberException;

public class CustomList<T extends Number> {
    private List<T> numList;

    public CustomList() {
        this.numList = new ArrayList<>();
    }

    public List<T> getNumList() {
        return numList;
    }

    public void add(T num) throws NegativeNumberException {
        if(num.doubleValue() < 0) {
            throw new NegativeNumberException();
        }
        numList.add(num);
    }

    public T getNumIndex(int index) {
        return numList.get(index);
    }

    public int getListSize() {
        return numList.size();
    }
}
