package com.inscripciones.demo.domain;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "corredorgrupo")
@Entity
@Builder
public class CorredorGrupo {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "corredor_id")
    private Corredor corredor;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "grupo_id")
    private Grupo grupo;

    @Column(name = "capitan")
    private Boolean capitan = false;

    @Column(name = "estado")
    private Boolean estado = true;

    @Column(name = "fechaCreacion")
    private Timestamp fechaCreacion;

    @Column(name = "fechaModificacion")
    private Timestamp fechaModificacion;

    @PrePersist
    protected void onCreate() {
        if (fechaCreacion == null) {
            fechaCreacion = new Timestamp(System.currentTimeMillis());
        }
        if (estado == null) {
            estado = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        fechaModificacion = new Timestamp(System.currentTimeMillis());
    }
}
