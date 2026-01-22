package ru.practicum.stats.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.practicum.stats.dto.EndpointHitDto;
import ru.practicum.stats.model.EndpointHit;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EndpointHitMapper {
    EndpointHitDto toDto (EndpointHit endpointHit);

    @Mapping(target = "id", ignore = true)
    EndpointHit toEndpointHit (EndpointHitDto endpointHitDto);
}
