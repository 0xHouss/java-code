import java.util.*;

class Flight {
  Date departDatetime;
  Aeroport departAeroport;
  Date arrivalDatetime;
  Aeroport arrivalAeroport;
  boolean state;
  Company company;
  ArrayList<Reservation> reservations;

  public Flight(Date departDatetime, Aeroport departAeroport, Date arrivalDatetime, Aeroport arrivalAeroport,
      boolean state, Company company, ArrayList<Reservation> reservations) {
    this.departDatetime = departDatetime;
    this.departAeroport = departAeroport;
    this.arrivalDatetime = arrivalDatetime;
    this.arrivalAeroport = arrivalAeroport;
    this.state = state;
    this.company = company;
    this.reservations = reservations;
  }
}

class Company {
  String name;
  Flight[] flights;

  public Company(String name, Flight[] flights) {
    this.name = name;
    this.flights = flights;
  }
}

class Reservation {
  int id;
  Date datetime;
  boolean state;
  Flight flight;

  public Reservation(int id, Date datetime, boolean state, Flight flight) {
    this.id = id;
    this.datetime = datetime;
    this.state = state;
    this.flight = flight;
  }
}

class Aeroport {
  String name;
  City city;
  Flight[] flights;

  public Aeroport(String name, City city, Flight[] flights) {
    this.name = name;
    this.city = city;
    this.flights = flights;
  }
}

class City {
  String name;
  Aeroport[] aeroports;

  public City(String name, Aeroport[] aeroports) {
    this.name = name;
    this.aeroports = aeroports;
  }
}

public class AirAlgerie {
  public static void main(String[] args) {
    Company airAlgerie = new Company("Air Algerie", new ArrayList<Flight>());
    Company airFrance = new Company("Air France", new ArrayList<Flight>());

    City alger = new City("Alger", new ArrayList<Aeroport>());
    City paris = new City("Paris", new ArrayList<Aeroport>());
    City marseille = new City("Marseille", new ArrayList<Aeroport>());
    City oran = new City("Oran", new ArrayList<Aeroport>());

    Aeroport algerA = new Aeroport("Alger", alger, new ArrayList<Flight());
    Aeroport parisA = new Aeroport("Paris", paris, new ArrayList<Flight>());
    Aeroport marseilleA = new Aeroport("Marseille", marseille, new ArrayList<Flight>());
    Aeroport oranA = new Aeroport("Oran", oran, new ArrayList<Flight>());
  }
}
