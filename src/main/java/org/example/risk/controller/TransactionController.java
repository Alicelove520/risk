package org.example.risk.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.risk.model.TransactionRequest;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    @PostMapping("/check")
    public String check(@RequestBody TransactionRequest request) {
        log.info("收到交易请求: userId={}, amount={}", request.getUserId(), request.getAmount());
        return "OK - 风控引擎已收到请求";
    }
}