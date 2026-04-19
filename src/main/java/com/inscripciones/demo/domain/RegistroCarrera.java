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
@Table(name = "registrocarrera")
@Entity
@Builder
public class RegistroCarrera {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "carrera", nullable = false)
    private Carrera carrera;

    @Column(name = "identificacion", nullable = false)
    private String identificacion;

    @Column(name = "numero_registro", nullable = false)
    private int numeroRegistro;

    @Column(name = "fecha_registro", nullable = false)
    private Timestamp fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "corredor", nullable = false)
    private Corredor corredor;

    @ManyToOne
    @JoinColumn(name = "grupo", nullable = true)
    private Grupo grupo;

    @Column(name = "estado", nullable = false)
    private Boolean estado = true;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private Timestamp fechaCreacion;

    @Column(name = "fecha_modificacion")
    private Timestamp fechaModificacion;

    @PrePersist
    protected void onCreate() {
        if (fechaCreacion == null) {
            fechaCreacion = Timestamp.from(Instant.now());
            fechaRegistro = Timestamp.from(Instant.now());
        }
        if (estado == null) {
            estado = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        fechaModificacion = Timestamp.from(Instant.now());
    }
}
