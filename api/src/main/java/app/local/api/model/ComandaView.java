package app.local.api.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;
import java.time.LocalDate;
import lombok.Getter;

@Getter
@Entity
@Immutable
@Table(name = "ComandaBfView", schema = "dbo")
public class ComandaView {

    @Id
    @Column(name = "id_unico")
    private Long id;

    @Column(name = "descricao")
    private String descricao;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "data_entrada")
    private LocalDate dataEntrada;
}