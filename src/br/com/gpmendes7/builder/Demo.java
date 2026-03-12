package br.com.gpmendes7.builder;

import br.com.gpmendes7.builder.builders.CarBuilder;
import br.com.gpmendes7.builder.builders.CarManualBuilder;
import br.com.gpmendes7.builder.cars.Car;
import br.com.gpmendes7.builder.cars.Manual;
import br.com.gpmendes7.builder.director.Director;

public class Demo {

    public static void main(String[] args) {
        Director director = new Director();

        CarBuilder builder = new CarBuilder();
        director.constructSportsCar(builder);
        Car car = builder.getResult();
        System.out.println("Car built:\n" + car.getCarType());

        CarManualBuilder manualBuilder = new CarManualBuilder();
        director.constructSportsCar(manualBuilder);
        Manual carManual = manualBuilder.getResult();
        System.out.println("\nCar manual built:\n" + carManual.print());
    }

}
