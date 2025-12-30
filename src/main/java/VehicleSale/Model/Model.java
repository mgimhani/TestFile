package VehicleSale.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="model")
public class Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String model_name;

    @ManyToOne
    private Brand brand;

    @ManyToOne
    private Type type;

    @OneToMany(mappedBy = "model")
    private List<Vehicle> vehicles;

}
