package VehicleSale.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="type")
public class Type {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    @OneToMany(mappedBy = "type")
    private List<Model> models;
}
