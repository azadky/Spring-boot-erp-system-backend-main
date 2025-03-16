package org.kilicmarble.erp.services.mapper;

import org.kilicmarble.erp.domain.AppSettings;
import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.dto.request.AppSettingsDTO;
import org.kilicmarble.erp.dto.request.CompanyDTO;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface AppSettingsMapper extends EntityMapper<AppSettingsDTO, AppSettings> {
    AppSettingsDTO toDto(AppSettings s);

}
