package Structural;

import java.util.HashMap;
import java.util.Map;
/**
 * Adapter Pattern: converts incompatible interfaces into a unified one.
 * 适配器模式：将不兼容接口转换为统一接口，解耦第三方实现。
 */
public class AdapterPattern {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.pay("alipay");
        service.pay("wechat");
    }
}

/**
 * Payment Interface
 * 支付接口：统一规范（Strategy核心）
 */
interface Payment {
    void pay();
}
/**
 * Third-party Alipay SDK
 * 第三方支付宝SDK（接口不统一）
 */
class Alipay {
    public void doPay() {
        System.out.println("Alipay pay");
    }
}
/**
 * AlipayAdapter
 * 支付宝适配器：将Alipay接口转换为Payment接口
 */
class AlipayAdapter implements Payment {

    // Wrap third-party service
    // 持有第三方对象
    private Alipay alipay = new Alipay();

    @Override
    public void pay() {
        // Convert method
        // 关键：接口转换
        alipay.doPay();
    }
}
/**
 * Third-party Wechat SDK
 * 第三方微信SDK
 */
class WechatPay {
    public void wechatPay() {
        System.out.println("Wechat pay");
    }
}
/**
 * WechatAdapter
 * 微信支付适配器
 */
class WechatAdapter implements Payment {

    private WechatPay wechat = new WechatPay();

    @Override
    public void pay() {
        // Convert method
        // 转换接口调用
        wechat.wechatPay();
    }
}
/**
 * PaymentService
 * 支付服务：统一入口，调用不同支付实现
 */
class PaymentService {

    // Store different payment strategies
    // 存储不同支付实现
    private Map<String, Payment> paymentMap = new HashMap<>();

    public PaymentService() {
        // Register adapters
        // 注册适配器（中级写法，后续可用Spring自动注入替代）
        paymentMap.put("alipay", new AlipayAdapter());
        paymentMap.put("wechat", new WechatAdapter());
    }

    public void pay(String way) {

        // Get corresponding payment implementation
        // 获取对应支付方式
        Payment payment = paymentMap.get(way);

        if (payment == null) {
            throw new RuntimeException("Unsupported payment");
        }

        // Unified call
        // 统一调用
        payment.pay();
    }
}
