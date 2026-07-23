package com.example.customer.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Setter
@Getter
public class Customer {

    @NonNull
    Integer id;
    @NonNull
    String name;

}
