package service;

import dao.BusDAO;
import model.Bus;
import java.util.*;

public class BusService {
    private List<Bus> busList = new ArrayList<>();
    private BusDAO busDAO = new BusDAO();

    public void loadBusesFromDB() {
        busList = busDAO.getAllBuses();
    }

    public void addBus(Bus bus) {
        busList.add(bus);
        busDAO.insertBus(bus);
    }

    public List<Bus> getAllBuses() {
        return busList;
    }

    public Bus getBusById(int id) {
        for (Bus bus : busList) {
            if (bus.getBusId() == id)
                return bus;
        }
        return null;
    }
}
