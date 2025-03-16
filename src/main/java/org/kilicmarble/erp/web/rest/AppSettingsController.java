package org.kilicmarble.erp.web.rest;

import org.kilicmarble.erp.domain.AppSettings;
import org.kilicmarble.erp.dto.request.AppSettingsDTO;
import org.kilicmarble.erp.services.AppSettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/app-settings")
public class AppSettingsController {

    private final AppSettingsService appSettingsService;

    public AppSettingsController(AppSettingsService appSettingsService) {
        this.appSettingsService = appSettingsService;
    }

    @GetMapping
    public ResponseEntity<AppSettingsDTO> getAppSettings() {
        AppSettingsDTO appSettingsDTO = appSettingsService.getAppSettings();
        return ResponseEntity.ok(appSettingsDTO);
    }

    @PutMapping
    @PreAuthorize("hasAuthority('APP_SETTINGS')")
    public ResponseEntity<AppSettingsDTO> updateAppSettings(@RequestBody AppSettingsDTO appSettingsDTO) {
        return appSettingsService.update(appSettingsDTO);
    }
}
