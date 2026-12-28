package com.example.demo.service;

import com.example.demo.dto.request.InvoiceRequest;
import com.example.demo.dto.response.InvoiceResponse;

import java.util.List;
import java.util.UUID;

import com.example.demo.repository.IInvoiceRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@Service
public class InvoiceService implements IInvoiceService {
private final IInvoiceRepository invoiceRepository;

    @Transactional
    @Override
    public List<InvoiceResponse> findAll() {
        return invoiceRepository.findAll()
                .stream()
                .map(invoice -> new InvoiceResponse(
                        invoice.getCustomerName(),
                        invoice.getQuantity(),
                        invoice.getTotalAmount(),
                        invoice.getStatus()
                ))
                .toList();
    }
    @Transactional
    @Override
    public InvoiceResponse findById(UUID id) {
        var invoice = invoiceRepository.findById(id);
        if (invoice == null) {
            throw new IllegalArgumentException("Không tìm thấy hóa đơn với id: " + id);
        }
        return new InvoiceResponse(
                invoice.getCustomerName(),
                invoice.getQuantity(),
                invoice.getTotalAmount(),
                invoice.getStatus()
        );
    }
    @Transactional
    @Override
    public InvoiceResponse save(InvoiceRequest invoice) {
        var invoiceEntity = new com.example.demo.entity.Invoice();
        invoiceEntity.setCustomerName(invoice.customerName());
        invoiceEntity.setQuantity(invoice.quantity());
        invoiceEntity.setTotalAmount(invoice.totalAmount());
        invoiceEntity.setStatus(invoice.status());

        var savedInvoice = invoiceRepository.save(invoiceEntity);

        return new InvoiceResponse(
                savedInvoice.getCustomerName(),
                savedInvoice.getQuantity(),
                savedInvoice.getTotalAmount(),
                savedInvoice.getStatus()
        );
    }
    @Transactional
    @Override
    public void deleteById(UUID id) {
        invoiceRepository.deleteById(id);
    }
    @Override
    public InvoiceResponse update(UUID id, InvoiceRequest invoice) {
        var existingInvoice = invoiceRepository.findById(id);
        if (existingInvoice == null) {
            throw new IllegalArgumentException("Không tìm thấy hóa đơn với id: " + id);
        }

        existingInvoice.setCustomerName(invoice.customerName());
        existingInvoice.setQuantity(invoice.quantity());
        existingInvoice.setTotalAmount(invoice.totalAmount());
        existingInvoice.setStatus(invoice.status());

        var updatedInvoice = invoiceRepository.save(existingInvoice);

        return new InvoiceResponse(
                updatedInvoice.getCustomerName(),
                updatedInvoice.getQuantity(),
                updatedInvoice.getTotalAmount(),
                updatedInvoice.getStatus()
        );
    }
}

    
