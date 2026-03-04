package com.main.engine;

import I1I.I1I.ILil.L11I;
import I1I.I1I.p000IL.IiL;
import I1I.I1I.p000IL.lIlii;
import I1I.IL1Iii;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import com.google.android.flexbox.BuildConfig;
import com.nx.assist.lua.IOnExitCallBack;
import com.nx.assist.lua.LuaEngine;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Engine {
    private static Map<Integer, String> mCacheStr = new HashMap();
    private static Map<Integer, Long> mCacheLong = new HashMap();
    private static IOnExitCallBack mOnExitCallBack = null;

    private static boolean extractApkAssets(String str, String str2) {
        try {
            return lIlii.m355L1l(lIlii.m340lIII(), IL1Iii.IL1Iii(new byte[]{4, 74, 71, 87, 70, 22, 74, 75, 81, 65, 29}, IL1Iii.IL1Iii(new byte[]{80, 10, 81, 11, 5, 4}, IL1Iii.IL1Iii(new byte[]{81, 5, 81, 14, 83, 84}, "d647d5"))) + str, str2, str);
        } catch (Exception e) {
            IiL.I1I(IL1Iii.IL1Iii(new byte[]{124, 105}, IL1Iii.IL1Iii(new byte[]{83, 82, 81, 6, 5, 11}, IL1Iii.IL1Iii(new byte[]{0, 82, 83, 1, 2, 85}, "a11b2f"))), IL1Iii.IL1Iii(new byte[]{82, 65, 65, 74, 86, 1, 67, 120, 69, 83, 118, 17, 68, 92, 65, 75, 23, 7, 69, 75, 8, 6}, IL1Iii.IL1Iii(new byte[]{85, 91, 87, 11, 85, 1}, IL1Iii.IL1Iii(new byte[]{83, 86, 85, 7, 82, 82}, "147401"))) + e.toString());
            return false;
        }
    }

    public static native int init(Object obj, Object obj2, Object obj3);

    public static boolean installLR(String str) {
        try {
            return L11I.I11L().m104LlLLL(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isMatch(String str, String str2) {
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        if (str2 == null) {
            str2 = BuildConfig.FLAVOR;
        }
        return str != null && str.matches(str2);
    }

    public static int obtainImage(int[] iArr, int[] iArr2, int[] iArr3) {
        try {
            return L11I.I11L().m106l1IIi1(iArr, iArr2, iArr3);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static byte[] obtainImageBytes(int i, int i2, int i3, int i4, int i5, int i6) {
        Bitmap bitmapSnapShot = LuaEngine.snapShot(i, i2, i3, i4);
        if (bitmapSnapShot != null) {
            return lIlii.m374Lii(bitmapSnapShot, i5, i6);
        }
        return null;
    }

    public static String obtainXml(long j) {
        Bundle bundleM110l = L11I.I11L().m110l();
        return bundleM110l != null ? lIlii.m335iLl(bundleM110l) : BuildConfig.FLAVOR;
    }

    public static void onExitCallBack(boolean z, int i) {
        Log.i(IL1Iii.IL1Iii(new byte[]{119, 58}, IL1Iii.IL1Iii(new byte[]{88, 84, 4, 0, 85, 2}, IL1Iii.IL1Iii(new byte[]{86, 85, 15, 4, 82, 4}, "7c91b5"))), IL1Iii.IL1Iii(new byte[]{14, 94, 116, 74, 13, 76, 34, 81, 93, 94, 38, 89, 2, 91, 25}, IL1Iii.IL1Iii(new byte[]{0, 85, 7, 80, 7, 1}, IL1Iii.IL1Iii(new byte[]{7, 87, 80, 84, 81, 12}, "f2f625"))) + mOnExitCallBack + IL1Iii.IL1Iii(new byte[]{3}, IL1Iii.IL1Iii(new byte[]{14, 7, 87, 83, 6, 81}, IL1Iii.IL1Iii(new byte[]{2, 2, 7, 85, 82, 3}, "4a24e3"))) + z + IL1Iii.IL1Iii(new byte[]{25}, IL1Iii.IL1Iii(new byte[]{7, 0, 7, 4, 15, 84}, IL1Iii.IL1Iii(new byte[]{4, 82, 85, 87, 93, 82}, "614feb"))) + i + IL1Iii.IL1Iii(new byte[]{75}, IL1Iii.IL1Iii(new byte[]{86, 0, 81, 83, 6, 81}, IL1Iii.IL1Iii(new byte[]{3, 14, 85, 82, 7, 91}, "77ecb9"))));
        IOnExitCallBack iOnExitCallBack = mOnExitCallBack;
        if (iOnExitCallBack != null) {
            iOnExitCallBack.onExitCallback(z, i);
        }
    }

    public static native void onTouchEvent(int i, int i2, int i3, int i4, int i5);

    public static native String paddleOcr(Object obj);

    public static native int pause();

    public static void printLog(int i, String str, String str2) {
        try {
            L11I.I11L().m114(i, str, str2);
        } catch (Exception unused) {
        }
    }

    public static void registerExitCallback(IOnExitCallBack iOnExitCallBack) {
        mOnExitCallBack = iOnExitCallBack;
    }

    public static native void reset();

    public static boolean restart() {
        try {
            return L11I.I11L().m98IIi();
        } catch (Exception unused) {
            return false;
        }
    }

    public static native int resume();

    public static native String sendEvent(int i, int i2, String str);

    public static long sendEventWithLong(int i, int i2, int i3, String str, String str2) throws Throwable {
        int iM294IiILI;
        if (i == 1) {
            return System.currentTimeMillis();
        }
        if (i == 2) {
            if (i2 != 6) {
                if (i2 == 7) {
                    iM294IiILI = lIlii.LLii1I(i3 == 1);
                } else if (i2 == 5) {
                    if (lIlii.m353IlL1ll1()) {
                        iM294IiILI = lIlii.m294IiILI(i3 == 1);
                    }
                } else if (i2 == 9 && L11I.I11L().LL1IL() && lIlii.m353IlL1ll1()) {
                    String strM282IL11L = lIlii.m282IL11L(str);
                    return (strM282IL11L == null || !strM282IL11L.equals(IL1Iii.IL1Iii(new byte[]{8}, IL1Iii.IL1Iii(new byte[]{90, 93, 92, 90, 80, 5}, IL1Iii.IL1Iii(new byte[]{81, 92, 0, 92, 13, 85}, "298d84"))))) ? 0L : 1L;
                }
                return iM294IiILI;
            }
            if (lIlii.m353IlL1ll1()) {
                lIlii.L11LlL(i3 == 1);
            }
            if (i2 >= 9) {
                String strIlil = L11I.I11L().Ilil(10, i2, i3, str);
                if (strIlil != null) {
                    try {
                        return Long.valueOf(Long.parseLong(strIlil)).longValue();
                    } catch (Exception unused) {
                    }
                }
                return 0L;
            }
            synchronized (mCacheLong) {
                if (i2 == 1) {
                    Long l = mCacheLong.get(Integer.valueOf(i2));
                    if (l != null) {
                        return l.longValue();
                    }
                }
                String strIlil2 = L11I.I11L().Ilil(10, i2, i3, str);
                if (strIlil2 != null) {
                    try {
                        Long lValueOf = Long.valueOf(Long.parseLong(strIlil2));
                        if (i2 == 1) {
                            mCacheLong.put(Integer.valueOf(i2), lValueOf);
                        }
                        return lValueOf.longValue();
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0597 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String sendEventWithString(int r22, int r23, int r24, java.lang.String r25, java.lang.String r26) throws java.lang.IllegalStateException, org.json.JSONException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1829
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.main.engine.Engine.sendEventWithString(int, int, int, java.lang.String, java.lang.String):java.lang.String");
    }

    public static boolean sendKeyEvent(int i, int i2) {
        try {
            return L11I.I11L().sendKeyEvent(i, i2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean sendTouchEvent(int i, int i2, int i3, int i4) {
        try {
            return L11I.I11L().sendTouchEvent(i, i2, i3, i4);
        } catch (Exception unused) {
            return false;
        }
    }

    public static native void setDisplayInfo(int i, int i2, int i3, int i4, int i5);

    public static native void setWorkPath(String str, String str2);

    public static native int start(long j, int i, String str, String str2);

    public static void startCatchPoint() {
        L11I.I11L().m107lIII();
    }
}
