package mx.com.gda.bitacora.cotizacion.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "turbine_user")
@Data
public class TurbineUser {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "login_name")
    private String loginName;

    @Column(name = "password_value")
    private String passwordValue;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String email;

    @Column(name = "confirm_value")
    private String confirmValue;

    private Date modified;
    private Date created;

    @Column(name = "last_login")
    private Date lastLogin;

    private byte[] objectdata;
}
