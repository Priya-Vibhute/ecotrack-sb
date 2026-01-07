package com.learn.ecotrack.services.impl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.learn.ecotrack.services.RazorpayService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

@Service
public class RazorpayServiceImpl implements RazorpayService {

    @Value("${Razorpay.key}")
    private String keyId;

    @Value("${Razorpay.secret}")
    private String keySecret;

    @Override
    public Order createOrder(Double amount) throws RazorpayException {
        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        JSONObject options = new JSONObject();
        options.put("amount", amount * 100);
        options.put("currency", "INR");
        options.put("receipt", "enroll_" + System.currentTimeMillis());

        return client.orders.create(options);
    }

    @Override
    public boolean verifyPayment(String orderId, String paymentId, String signature)
            throws RazorpayException {

        System.out.println("===== VERIFY PAYMENT =====");
        System.out.println("orderId=" + orderId);
        System.out.println("paymentId=" + paymentId);
        System.out.println("signature=" + signature);

        if (orderId == null || paymentId == null || signature == null) {
            System.err.println("NULL VALUES FOUND");
            return false;
        }

        JSONObject options = new JSONObject();
        options.put("razorpay_order_id", orderId);
        options.put("razorpay_payment_id", paymentId);
        options.put("razorpay_signature", signature);

        try {
            Utils.verifyPaymentSignature(options, keySecret);
            System.out.println(" SIGNATURE VERIFIED");
            return true;
        } catch (RazorpayException e) {
            System.err.println("VERIFICATION FAILED: " + e.getMessage());
            return false;
        }
    }

    
}
