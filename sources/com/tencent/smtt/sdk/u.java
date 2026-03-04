package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* loaded from: classes.dex */
public class u {
    private static u a;
    private static FileLock f;
    private v b;
    private boolean c;
    private boolean d = false;
    private boolean e;

    private u() {
    }

    public static u a() {
        if (a == null) {
            synchronized (u.class) {
                if (a == null) {
                    a = new u();
                }
            }
        }
        return a;
    }

    public v a(boolean z) {
        return z ? this.b : c();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf A[Catch: all -> 0x022f, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0025, B:13:0x0050, B:15:0x0054, B:24:0x008c, B:26:0x009a, B:27:0x00a1, B:30:0x00b3, B:32:0x00cf, B:48:0x0130, B:50:0x013c, B:51:0x0176, B:60:0x022b, B:52:0x017b, B:47:0x0127, B:53:0x01b6, B:55:0x01bc, B:56:0x01f8, B:57:0x020c, B:59:0x0228, B:21:0x0075, B:22:0x0084, B:28:0x00a4, B:36:0x00e0, B:38:0x00e6, B:39:0x00f2, B:41:0x00f6, B:42:0x0119, B:44:0x011d, B:16:0x0066, B:18:0x006e), top: B:68:0x0001, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x020c A[Catch: all -> 0x022f, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0025, B:13:0x0050, B:15:0x0054, B:24:0x008c, B:26:0x009a, B:27:0x00a1, B:30:0x00b3, B:32:0x00cf, B:48:0x0130, B:50:0x013c, B:51:0x0176, B:60:0x022b, B:52:0x017b, B:47:0x0127, B:53:0x01b6, B:55:0x01bc, B:56:0x01f8, B:57:0x020c, B:59:0x0228, B:21:0x0075, B:22:0x0084, B:28:0x00a4, B:36:0x00e0, B:38:0x00e6, B:39:0x00f2, B:41:0x00f6, B:42:0x0119, B:44:0x011d, B:16:0x0066, B:18:0x006e), top: B:68:0x0001, inners: #1, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.u.a(android.content.Context):void");
    }

    public FileLock b(Context context) {
        String str;
        String str2;
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (u.class) {
            if (f == null) {
                FileLock fileLockD = FileUtil.d(context);
                f = fileLockD;
                if (fileLockD == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f;
                }
                TbsLog.i(str, str2);
            }
        }
        return f;
    }

    public boolean b() {
        if (QbSdk.a || QbSdk.getIsSysWebViewForcedByOuter()) {
            return false;
        }
        return this.c;
    }

    public v c() {
        if (QbSdk.a) {
            return null;
        }
        return this.b;
    }

    public boolean d() {
        return this.d;
    }
}
