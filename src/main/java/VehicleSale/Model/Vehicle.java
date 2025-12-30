package VehicleSale.Model;

import jakarta.persistence.*;

@Entity
@Table(name="vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private  String color;
    private String capacity;

    @ManyToOne
    private Model model;



}
