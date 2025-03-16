package org.kilicmarble.erp.services;

import org.kilicmarble.erp.domain.AppSettings;
import org.kilicmarble.erp.dto.request.AppSettingsDTO;
import org.kilicmarble.erp.repository.AppSettingsRepository;
import org.kilicmarble.erp.services.mapper.AppSettingsMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AppSettingsService {

    private final AppSettingsRepository appSettingsRepository;
    private final AppSettingsMapper appSettingsMapper;

    public AppSettingsService(AppSettingsRepository appSettingsRepository, AppSettingsMapper appSettingsMapper) {
        this.appSettingsRepository = appSettingsRepository;
        this.appSettingsMapper = appSettingsMapper;
    }

    public AppSettingsDTO getAppSettings() {
        return appSettingsRepository.findById(1L)
                .map(appSettingsMapper::toDto)
                .orElseGet(() -> appSettingsMapper.toDto(createAppSettings()));
    }

    private AppSettings createAppSettings() {
        AppSettings newAppSettings = new AppSettings();
        newAppSettings.setId(1L);  // ID'yi manuel olarak belirle
        newAppSettings.setAppLogo("default-logo.png");
        newAppSettings.setAppName("Default App Name");
        return appSettingsRepository.save(newAppSettings);
    }

    public ResponseEntity<AppSettingsDTO> update(AppSettingsDTO appSettingsDTO) {
        AppSettings appSettings = appSettingsRepository.findById(1L)
                .orElseGet(this::createAppSettings);
        appSettings.setAppLogo(appSettingsDTO.getAppLogo());
        appSettings.setAppName(appSettingsDTO.getAppName());
        appSettingsRepository.save(appSettings);
        return ResponseEntity.ok(appSettingsMapper.toDto(appSettings));
    }
}
