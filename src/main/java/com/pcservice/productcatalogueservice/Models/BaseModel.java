package com.pcservice.productcatalogueservice.Models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter

public abstract class BaseModel {

    private Long id;
    private Date creationDate;
    private Date lastUpdateDate;
    private State state;

}
