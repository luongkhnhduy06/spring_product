package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import com.example.demo.dto.request.InvoiceRequest;
import com.example.demo.dto.response.InvoiceResponse;

public interface IInvoiceService {
    List<InvoiceResponse> findAll();
    InvoiceResponse findById(UUID id);
    InvoiceResponse save(InvoiceRequest invoice);
    void deleteById(UUID id);
    InvoiceResponse update(UUID id, InvoiceRequest invoice);
   
}
