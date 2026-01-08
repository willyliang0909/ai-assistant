package com.willy.ai.assistant.model.dto.mapper;

import com.willy.ai.assistant.db.model.Dataset;
import com.willy.ai.assistant.model.dto.request.DatasetCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DatasetMapper {

    DatasetMapper INSTANCE = Mappers.getMapper(DatasetMapper.class);
    
    Dataset toEntity(DatasetCreateRequest request);
}