package com.tencent.smtt.sdk;

import android.content.Context;
import com.google.android.flexbox.BuildConfig;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes.dex */
public class TbsVideoUtils {
    private static q a;

    private static void a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (a == null) {
                f.a(true).a(context, false, false);
                s sVarA = f.a(true).a();
                DexLoader dexLoaderC = sVarA != null ? sVarA.c() : null;
                if (dexLoaderC != null) {
                    a = new q(dexLoaderC);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        a(context);
        q qVar = a;
        if (qVar != null) {
            qVar.a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        a(context);
        q qVar = a;
        return qVar != null ? qVar.a(context) : BuildConfig.FLAVOR;
    }
}
