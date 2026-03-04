package com.tencent.smtt.sdk;

import android.content.Context;
import com.google.android.flexbox.BuildConfig;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes.dex */
public class q {
    private DexLoader a;

    public q(DexLoader dexLoader) {
        this.a = null;
        this.a = dexLoader;
    }

    public String a(Context context) {
        Object objNewInstance;
        Object objInvokeMethod;
        DexLoader dexLoader = this.a;
        return (dexLoader == null || (objNewInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null || (objInvokeMethod = this.a.invokeMethod(objNewInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "getCurWDPDecodeType", new Class[]{Context.class}, context)) == null) ? BuildConfig.FLAVOR : String.valueOf(objInvokeMethod);
    }

    public void a(Context context, String str) {
        Object objNewInstance;
        DexLoader dexLoader = this.a;
        if (dexLoader == null || (objNewInstance = dexLoader.newInstance("com.tencent.tbs.utils.TbsVideoUtilsProxy", new Class[0], new Object[0])) == null) {
            return;
        }
        this.a.invokeMethod(objNewInstance, "com.tencent.tbs.utils.TbsVideoUtilsProxy", "deleteVideoCache", new Class[]{Context.class, String.class}, context, str);
    }
}
