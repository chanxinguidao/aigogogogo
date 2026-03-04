package com.tencent.smtt.sdk;

import android.content.Context;
import com.google.android.flexbox.BuildConfig;
import java.io.IOException;
import java.util.UnknownFormatConversionException;

/* loaded from: classes.dex */
public class d {
    public static int a = 5;
    public static int b = 16;
    public static char[] c = new char[16];
    public static String d = "dex2oat-cmdline";
    public static long e = 4096;

    public static String a(Context context, String str) throws Exception {
        com.tencent.smtt.utils.c cVar = new com.tencent.smtt.utils.c(str);
        cVar.a(c);
        cVar.a(c[a] == 1);
        cVar.a(e);
        return a(new String(a(cVar)));
    }

    private static String a(String str) {
        String[] strArrSplit = str.split(new String("\u0000"));
        int i = 0;
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            String str2 = strArrSplit[i];
            int i3 = i2 + 1;
            String str3 = strArrSplit[i2];
            if (str2.equals(d)) {
                return str3;
            }
            i = i3;
        }
        return BuildConfig.FLAVOR;
    }

    public static char[] a(com.tencent.smtt.utils.c cVar) throws IOException {
        char[] cArr = new char[4];
        char[] cArr2 = new char[4];
        cVar.a(cArr);
        if (cArr[0] != 'o' || cArr[1] != 'a' || cArr[2] != 't') {
            throw new UnknownFormatConversionException(String.format("Invalid art magic %c%c%c", Character.valueOf(cArr[0]), Character.valueOf(cArr[1]), Character.valueOf(cArr[2])));
        }
        cVar.a(cArr2);
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        if (cArr2[1] <= '4') {
            cVar.b();
            cVar.b();
            cVar.b();
        }
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        cVar.b();
        char[] cArr3 = new char[cVar.b()];
        cVar.a(cArr3);
        return cArr3;
    }
}
