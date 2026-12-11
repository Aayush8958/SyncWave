package com.syncwave.controller;

import com.syncwave.service.SyncWaveService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class syncWavecontroller {

private final SyncWaveService syncWaveService;

    public syncWavecontroller(SyncWaveService syncWaveService) {
        this.syncWaveService = syncWaveService;
    }
    @GetMapping("/SyncWave/start")
    private ResponseEntity<String> Start(){
            return syncWaveService.getSyncWave();
    }
}
