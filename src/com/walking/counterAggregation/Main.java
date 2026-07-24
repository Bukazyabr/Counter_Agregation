package com.walking.counterAggregation;

import com.walking.counterAggregation.Model.Counter;
import com.walking.counterAggregation.Model.Unit;
import com.walking.counterAggregation.Service.CounterService;

// Ответственность класса, содержащего main() — создание счетчиков.
// Также реализовать в классе Main приватный метод, который позволяет вывести значения счетчиков в виде:
//    <Название счетчика>: <Значение счетчика>
public class Main {
    void main() {

        Counter meterGas = new Counter("Счётчик газа", Unit.CUBIC_METERS, 2356);
        Counter meterColdWater = new Counter("Счётчик холодной воды", Unit.CUBIC_METERS, 123);
        Counter meterHotWater = new Counter("Счётчик горячей воды", Unit.CUBIC_METERS, 89);
        Counter meterElectricity = new Counter("Счётчик электричества", Unit.KILOWATT, 3345);

        CounterService serviceCounter = new CounterService();
        serviceCounter.addCounter(meterGas);
        serviceCounter.addCounter(meterColdWater);
        serviceCounter.addCounter(meterHotWater);
        serviceCounter.addCounter(meterElectricity);

        printDataCounters(serviceCounter);

    }

    private static void printDataCounters(CounterService serviceCounter) {
        for (Counter counter : serviceCounter.getArrayCounters()) {
            System.out.printf("%s : %d (%s)\n", counter.getNAME(), counter.getCount(), counter.getUNIT().getLabel());
        }
    }
}
