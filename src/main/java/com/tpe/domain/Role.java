package com.tpe.domain;

import com.tpe.domain.enums.RoleType;
import lombok.*;

import javax.persistence.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer id;

    @Enumerated(EnumType.STRING)//db'de string olarak tutulmasını sağlar
    @Column(nullable = false)
    private RoleType type;//enum yapı kullanıcam buda rollerimin belirli roller olmasını sağlar
}
