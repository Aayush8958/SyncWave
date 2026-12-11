package com.syncwave.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class SyncWaveService {

  public ResponseEntity<String> getSyncWave(){
     return ResponseEntity.ok("SyncWave");
 }

}
