package br.com.evidnex.casefile.controller;

import br.com.evidnex.casefile.dto.CaseFileCreateRequest;
import br.com.evidnex.casefile.dto.CaseFileResponse;
import br.com.evidnex.casefile.dto.CaseFileUpdateRequest;
import br.com.evidnex.casefile.service.CaseFileService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cases")
public class CaseFileController {

    private final CaseFileService caseFileService;

    public CaseFileController(CaseFileService caseFileService) {
        this.caseFileService = caseFileService;
    }

    @PostMapping
    public CaseFileResponse create(@Valid @RequestBody CaseFileCreateRequest request) {
        return caseFileService.create(request);
    }

    @GetMapping
    public List<CaseFileResponse> list() {
        return caseFileService.list();
    }

    @GetMapping("/{id}")
    public CaseFileResponse detail(@PathVariable UUID id) {
        return caseFileService.detail(id);
    }

    @PutMapping("/{id}")
    public CaseFileResponse update(@PathVariable UUID id, @Valid @RequestBody CaseFileUpdateRequest request) {
        return caseFileService.update(id, request);
    }

    @PostMapping("/{id}/archive")
    public CaseFileResponse archive(@PathVariable UUID id) {
        return caseFileService.archive(id);
    }

    @PostMapping("/{id}/reopen")
    public CaseFileResponse reopen(@PathVariable UUID id) {
        return caseFileService.reopen(id);
    }
}
