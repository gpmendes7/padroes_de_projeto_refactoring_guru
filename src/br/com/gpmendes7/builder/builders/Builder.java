package br.com.gpmendes7.builder.builders;

import br.com.gpmendes7.builder.cars.CarType;
import br.com.gpmendes7.builder.components.Engine;
import br.com.gpmendes7.builder.components.GPSNavigator;
import br.com.gpmendes7.builder.components.Transmission;
import br.com.gpmendes7.builder.components.TripComputer;

public interface Builder {

    void setCarType(CarType type);
    void setSeats(int seats);
    void setEngine(Engine engine);
    void setTransmission(Transmission transmission);
    void setTripComputer(TripComputer tripComputer);
    void setGPSNavigator(GPSNavigator gpsNavigator);

}
