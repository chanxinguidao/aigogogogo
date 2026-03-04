package com.tencent.smtt.utils;

import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class f {
    private static f b;
    private final Map<Integer, String> a;

    private f() {
        HashMap map = new HashMap();
        this.a = map;
        map.put(Integer.valueOf(TbsListener.ErrorCode.THROWABLE_INITX5CORE), "if NoSuchMethodError, please check the Class in base.apk which is conflict with x5.");
        map.put(Integer.valueOf(TbsListener.ErrorCode.ERROR_CPU_NOT_SUPPORT), "your CPU is i686|mips|x86_64? sorry X5 is not support them.");
        map.put(402, "QbSdk.forceSysWebView() has been called! Check it.");
        map.put(404, "try to restart your app.");
    }

    public static f a() {
        if (b == null) {
            b = new f();
        }
        return b;
    }

    public String a(int i) {
        if (i >= 303 && i <= 324) {
            return "Core has some problem, try to reinstall the app.";
        }
        try {
            return this.a.get(Integer.valueOf(i));
        } catch (Exception unused) {
            return "Unexpected load error.";
        }
    }
}
