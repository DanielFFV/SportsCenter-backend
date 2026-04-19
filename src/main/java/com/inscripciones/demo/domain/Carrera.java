package com.inscripciones.demo.domain;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "carrera")
@Entity
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nombre_carrera", nullable = false)
    private String nombreCarrera;

    @Column(nullable = false)
    private String ubicacion;

    @Column(nullable = false)
    private String responsable;

    @Column(nullable = false, unique = true)
    private String identificacion;

    @Column(nullable = false)
    private Boolean estado;

    @Column(name = "fecha_carrera", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaCarrera;


    @Column(name = "fecha_creacion", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Timestamp fechaCreacion;

    @Column(name = "fecha_modificacion", nullable = true)
    @Temporal(TemporalType.TIMESTAMP)
    private Timestamp fechaModificacion;

    @PrePersist
    protected void onCreate() {
        if (fechaCreacion == null) {
            fechaCreacion = Timestamp.from(Instant.now());
        }
        if (estado == null) {
            estado = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        fechaModificacion = Timestamp.from(Instant.now());
    }
    @Override
    public String toString() {
        return "Carrera{" +
                "id=" + id +
                ", nombre='" + nombreCarrera + '\'' +
                ", fechaCarrera=" + fechaCarrera +
                '}';
    }
}
