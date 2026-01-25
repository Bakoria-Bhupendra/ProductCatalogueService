package com.pcservice.productcatalogueservice.Models;

import java.util.Date;

public abstract class BaseModel {

    private Long id;
    private Date creationDate;
    private Date lastUpdateDate;
    private State state;

}
