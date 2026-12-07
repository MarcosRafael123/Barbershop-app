package com.barbershop.trims.app.core.mapper;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;


public interface TrimsEntityMapperI<D, E> {

    E toEntity(D dto);

    D toDto(E entity);
    
    // E toEntityLinkId(D dto);
    
    E patchEntity(E entity, D dto);
    
    default List <E> toEntity(Collection<D> dtoList){
    	if(dtoList == null) return null;
		return dtoList.stream().map( x-> toEntity(x)).collect(Collectors.toList());
	}

    default List <D> toDto(Collection<E> entityList){
    	if(entityList == null) return null;
		return entityList.stream().map( x-> toDto(x)).collect(Collectors.toList());
	}
}
