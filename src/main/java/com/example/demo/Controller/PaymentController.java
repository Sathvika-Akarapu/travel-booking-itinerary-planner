package com.example.demo.Controller;

import com.example.demo.Entity.Payment;
import com.example.demo.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // 1. Show list of payments
    @GetMapping
    public String listPayments(Model model) {
        List<Payment> payments = paymentService.getAllPayments();
        model.addAttribute("payments", payments);
        return "payments";  // payments.html to list all payments
    }

    // 2. Show form to create a new payment
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("payment", new Payment());
        return "payment-form";  // payment-form.html to create new payment
    }

    // 3. Handle form submission to save new payment
    @PostMapping("/create")
    public String createPayment(@ModelAttribute("payment") Payment payment) {
        paymentService.savePayment(payment);
        return "redirect:/payments";
    }

    // 4. Show form to edit existing payment by id
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Payment payment = paymentService.getPaymentById(id);
        if (payment == null) {
            return "redirect:/payments";
        }
        model.addAttribute("payment", payment);
        return "payment-form";  // reuse payment-form.html for editing
    }

    // 5. Handle form submission to update existing payment
    @PostMapping("/update/{id}")
    public String updatePayment(@PathVariable Long id, @ModelAttribute("payment") Payment payment) {
        paymentService.updatePayment(id, payment);
        return "redirect:/payments";
    }

    // 6. Delete payment by id
    @GetMapping("/delete/{id}")
    public String deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return "redirect:/payments";
    }
}
