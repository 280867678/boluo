package com.example.boluouitest2zhibo.Fragment.xinlei.app;

import com.example.boluouitest2zhibo.Fragment.xinlei.service.BizService;

import org.jetbrains.annotations.NotNull;

public interface PayPwService extends BizService {
    void onPwLFOnClick(@NotNull PayPwListener payPwListener);

    void onPwOnClick(@NotNull PayPwListener payPwListener);
}
