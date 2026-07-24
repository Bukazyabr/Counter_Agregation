package com.walking.counterAggregation.Service;

import com.walking.counterAggregation.Model.Counter;

import java.util.ArrayList;
import java.util.List;

// Зона ответственности класса
// - хранение массива доступных счетчиков,
// - получение всех доступных счетчиков,
// - получение доступа к счетчику по названию,
// - увеличение значения счетчика на единицу или заданное значение,
// - сброс счетчика до нулевого значения.
public class CounterService {

    private List<Counter> arrayCounters = new ArrayList<>();

    public List<Counter>getArrayCounters() {
        return arrayCounters;
    }

    public Counter getCounterByName(String name){
        for(Counter counter : arrayCounters){
            if(counter.getNAME().equals(name))
                return counter;
        }
        return null;
    }

    public void addCounter(Counter counter){
        arrayCounters.add(counter);
    }
    //********************************************************************************//
    // Метод увеличения счётчика на заданную величину
    // Входные параметры:
    // - step (шаг для изменения счётчика), тип - int
    //********************************************************************************//
    public void increaseCounter(Counter counter, int step){

        if(counter != null) {
            int currentCount = counter.getCount();
            currentCount += step;
            counter.setCount(currentCount);
        }
    }

    //********************************************************************************//
    // Метод уменьшения счётчика на заданную величину
    // Входные параметры:
    // - step (шаг для изменения счётчика), тип - int
    //********************************************************************************//
    public void reduceCounter(Counter counter, int step){

        if(counter != null){
            int currentCount = counter.getCount();
            currentCount -= step;
            counter.setCount(currentCount);
        }
    }

    //********************************************************************************//
    // Метод увеличения счётчика на единицу
    //********************************************************************************//
    public void increment(Counter counter){

        if(counter != null) {
            int currentCount = counter.getCount();
            currentCount++;
            counter.setCount(currentCount);
        }
    }

    //********************************************************************************//
    // Метод уменьшения счётчика на единицу
    //********************************************************************************//
    public void decrement(Counter counter){

        if(counter != null){
            int currentCount = counter.getCount();
            currentCount--;
            counter.setCount(currentCount);
        }
    }

    //********************************************************************************//
    // Сброс счётчика до нулевого значения
    //********************************************************************************//
    public void reset(Counter counter){

        if(counter != null)
            counter.setCount(0);
    }
}
