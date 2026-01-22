package ru.practicum.stats.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;
import ru.practicum.stats.dto.EndpointHitDto;
import ru.practicum.stats.dto.ViewStatsDto;
import ru.practicum.stats.mapper.EndpointHitMapper;
import ru.practicum.stats.model.EndpointHit;
import ru.practicum.stats.repository.EndpointHitRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class EndpointHitServiceImpl implements EndpointHitService {
    private final EndpointHitRepository endpointHitRepository;
    private final EndpointHitMapper endpointHitMapper;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    public EndpointHitServiceImpl(EndpointHitRepository endpointHitRepository, EndpointHitMapper endpointHitMapper) {
        this.endpointHitRepository = endpointHitRepository;
        this.endpointHitMapper = endpointHitMapper;
    }

    @Override
    public void save(EndpointHitDto endpointHitDto) {
        EndpointHit endpointHit = endpointHitMapper.toEndpointHit(endpointHitDto);
        endpointHitRepository.save(endpointHit);
    }

    @Override
    public List<ViewStatsDto> getStats(String start, String end, List<String> uris, boolean unique) {
        LocalDateTime startDt = LocalDateTime.parse(start, FORMATTER);
        LocalDateTime endDt = LocalDateTime.parse(end, FORMATTER);

        if (startDt.isAfter(endDt)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "start must be before end");
        }

        boolean hasUris = uris != null && !uris.isEmpty();

        if (!hasUris && !unique) {
            return endpointHitRepository.findStats(startDt, endDt);
        }
        if (!hasUris) {
            return endpointHitRepository.findStatsUnique(startDt, endDt);
        }
        if (!unique) {
            return endpointHitRepository.findStatsByUris(startDt, endDt, uris);
        }
        return endpointHitRepository.findStatsByUrisUnique(startDt, endDt, uris);
    }
}
