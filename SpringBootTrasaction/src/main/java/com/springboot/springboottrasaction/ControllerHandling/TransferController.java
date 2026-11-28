package com.springboot.springboottrasaction.ControllerHandling;

import com.springboot.springboottrasaction.EntityHandling.TransferEntity;
import com.springboot.springboottrasaction.ServiceHandliing.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {

    TransferService transferService;

    TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferEntity> create(@RequestBody TransferEntity transferEntity) {

        transferService.save(transferEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body(transferEntity);
    }

}
