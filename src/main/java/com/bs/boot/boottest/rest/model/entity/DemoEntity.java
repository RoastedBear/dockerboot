package com.bs.boot.boottest.rest.model.entity;

import com.bs.boot.boottest.rest.model.dto.DemoDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "DEMO")
@SequenceGenerator(name = "seqDemoNo", sequenceName = "SEQ_DEMO_NO", allocationSize = 1, initialValue = 1)
public class DemoEntity {
    @Id
    @GeneratedValue(generator = "seqDemoNo", strategy = GenerationType.SEQUENCE)
    @Column(name = "DEVNO")
    private Integer devNo;
    @Column(name = "DEVNAME")
    private String devName;
    @Column(name = "DEVAGE")
    private Integer devAge;
    @Column(name = "DEVEMAIL")
    private String devEmail;
    @Column(name = "DEVGENDER")
    private String devGender;
    @Column(name = "DEVLANG")
    private String devLang;

    public DemoDTO convert(){
        return DemoDTO.builder()
                .devNo(devNo)
                .devName(devName)
                .devAge(devAge)
                .devEmail(devEmail)
                .devGender(devGender)
                .devLang(devLang!=null?devLang.split(","):null)
                .build();
    }
}
