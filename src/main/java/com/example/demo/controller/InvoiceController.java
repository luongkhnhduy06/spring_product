package com.example.demo.controller;



import com.example.demo.dto.request.InvoiceRequest;
import com.example.demo.dto.response.InvoiceResponse;
import com.example.demo.service.IInvoiceService;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor

public class InvoiceController {
 private final IInvoiceService invoiceService;

    @GetMapping
    public List<InvoiceResponse> getAllInvoices() {
        return invoiceService.findAll();
    }

    @GetMapping("/{id}")
    public InvoiceResponse getInvoiceById( @PathVariable UUID id) {
        return invoiceService.findById(id);
    }

    @PostMapping
    public InvoiceResponse createInvoice(@Valid @RequestBody InvoiceRequest request) {
        return invoiceService.save(request);
    }

    @PutMapping("/{id}")
    public InvoiceResponse updateInvoice(@Valid @PathVariable UUID id, @Valid @RequestBody InvoiceRequest request) {
        return invoiceService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteInvoice(@Valid @PathVariable UUID id) {
        invoiceService.deleteById(id);
    }
}
