package com.nommm.mbapi.dto;


import lombok.Builder;

@Builder
public record MediaRespone (
         String name,
         String uri,
        String type
){

}
