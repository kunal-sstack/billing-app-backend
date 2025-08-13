package in.kunalkrk.billingsoftware.service;

import com.razorpay.RazorpayException;
import in.kunalkrk.billingsoftware.io.RazorpayOrderResponse;

public interface RazorpayService {

    RazorpayOrderResponse createOrder(Double amount, String currency) throws RazorpayException;
}
