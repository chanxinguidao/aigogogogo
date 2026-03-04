package com.tencent.smtt.sdk;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class ProxyController {

    public static class a {
        public static final ProxyController a = new e();
    }

    public static ProxyController getInstance() {
        return a.a;
    }

    public abstract void clearProxyOverride(Executor executor, Runnable runnable);

    public abstract void setProxyOverride(ProxyConfig proxyConfig, Executor executor, Runnable runnable);
}
