package controllers;

import models.CustomList;
import models.NegativeNumberException;

import java.util.Comparator;
import java.util.List;

public class CustomListController {
    private CustomList<Number> customList;
    public CustomListController() {
        customList = new CustomList<>();
    }

    public void add(Number num) {
        try {
            customList.add(num);
            customList.getNumList().sort(Comparator.comparingDouble(Number :: doubleValue));
        } catch (NegativeNumberException e) {}
    }

    public List<Number> getNumbers() {
        return customList.getNumList();
    }

    public double getTenPercentLowest() {
        int index = (int) (customList.getListSize() * 0.1) - 1;
        return customList.getNumIndex(index).doubleValue();
    }
}
