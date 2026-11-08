package com.example.imobiliaria.dtos;

import java.util.Date;

public record StandardErrorMessageDto(Date timestamp, int status, String message){

}
