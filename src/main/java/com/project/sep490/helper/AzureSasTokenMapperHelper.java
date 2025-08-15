package com.project.sep490.helper;

import com.project.sep490.service.azureStorage.AzureStorageService;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AzureSasTokenMapperHelper {

    @Autowired
    private AzureStorageService azureStorageService;

    @Named("generateSASToken")
    public String generateSASToken(String path) {
        return azureStorageService.getBlobUrlWithSasToken(path);
    }
}