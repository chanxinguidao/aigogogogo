package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* loaded from: classes.dex */
public class m implements Runnable {
    public static String a = "TBSFileLock";
    private static Object f = new Object();
    private static Object g = new Object();
    private static HashMap<m, Object> h;
    private static Handler i;
    public File b;
    public RandomAccessFile c = null;
    public FileLock d = null;
    public long e = 0;

    public m(File file, String str) {
        this.b = null;
        this.b = new File(file, "." + str + ".lock");
    }

    public Handler a() {
        if (i == null) {
            synchronized (m.class) {
                if (i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[Catch: all -> 0x0050, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0022, B:10:0x002a, B:11:0x002c, B:13:0x0030, B:17:0x0038, B:18:0x003a, B:20:0x003e, B:22:0x0046, B:24:0x004b, B:16:0x0035, B:9:0x0027), top: B:30:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0022, B:10:0x002a, B:11:0x002c, B:13:0x0030, B:17:0x0038, B:18:0x003a, B:20:0x003e, B:22:0x0046, B:24:0x004b, B:16:0x0035, B:9:0x0027), top: B:30:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(boolean r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = com.tencent.smtt.utils.m.a     // Catch: java.lang.Throwable -> L50
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r1.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = ">>> release lock: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L50
            java.io.File r2 = r6.b     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L50
            r1.append(r2)     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L50
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L50
            java.nio.channels.FileLock r0 = r6.d     // Catch: java.lang.Throwable -> L50
            r1 = 0
            if (r0 == 0) goto L2c
            r0.release()     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L50
            goto L2a
        L26:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L50
        L2a:
            r6.d = r1     // Catch: java.lang.Throwable -> L50
        L2c:
            java.io.RandomAccessFile r0 = r6.c     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L3a
            r0.close()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L50
            goto L38
        L34:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L50
        L38:
            r6.c = r1     // Catch: java.lang.Throwable -> L50
        L3a:
            android.os.Handler r0 = com.tencent.smtt.utils.m.i     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L49
            long r1 = r6.e     // Catch: java.lang.Throwable -> L50
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L49
            r0.removeCallbacks(r6)     // Catch: java.lang.Throwable -> L50
        L49:
            if (r7 == 0) goto L4e
            r6.d()     // Catch: java.lang.Throwable -> L50
        L4e:
            monitor-exit(r6)
            return
        L50:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.m.a(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0095 A[Catch: all -> 0x000d, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:9:0x0014, B:11:0x0018, B:13:0x001e, B:15:0x0026, B:16:0x002f, B:17:0x0034, B:23:0x0048, B:27:0x0050, B:29:0x005f, B:26:0x004d, B:30:0x0066, B:21:0x003c, B:31:0x0091, B:33:0x0095, B:8:0x0011), top: B:38:0x0001, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void b() {
        /*
            r9 = this;
            monitor-enter(r9)
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            java.io.File r1 = r9.b     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            java.lang.String r2 = "rw"
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            r9.c = r0     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            goto L14
        Ld:
            r0 = move-exception
            goto L9a
        L10:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Ld
        L14:
            java.io.RandomAccessFile r0 = r9.c     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L91
            java.nio.channels.FileChannel r0 = r0.getChannel()     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L91
            long r1 = r9.e     // Catch: java.lang.Throwable -> Ld
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L2f
            android.os.Handler r1 = r9.a()     // Catch: java.lang.Throwable -> Ld
            long r2 = r9.e     // Catch: java.lang.Throwable -> Ld
            r1.postDelayed(r9, r2)     // Catch: java.lang.Throwable -> Ld
        L2f:
            r1 = 0
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Ld
        L34:
            java.nio.channels.FileLock r1 = r0.lock()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L3b
            if (r1 == 0) goto L46
            goto L66
        L3b:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = com.tencent.smtt.utils.m.a     // Catch: java.lang.Throwable -> Ld
            java.lang.String r5 = ">>> lock failed, sleep..."
            android.util.Log.d(r4, r5)     // Catch: java.lang.Throwable -> Ld
        L46:
            r4 = 50
            java.lang.Thread.sleep(r4)     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> L4c
            goto L50
        L4c:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Throwable -> Ld
        L50:
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Ld
            long r4 = r4 - r2
            long r4 = java.lang.Math.abs(r4)     // Catch: java.lang.Throwable -> Ld
            r6 = 1000(0x3e8, double:4.94E-321)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L34
            java.lang.String r0 = com.tencent.smtt.utils.m.a     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = ">>> lock timeout, quit..."
            android.util.Log.d(r0, r4)     // Catch: java.lang.Throwable -> Ld
        L66:
            r9.d = r1     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = com.tencent.smtt.utils.m.a     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            r1.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = ">>> lock ["
            r1.append(r4)     // Catch: java.lang.Throwable -> Ld
            java.io.File r4 = r9.b     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> Ld
            r1.append(r4)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = "] cost: "
            r1.append(r4)     // Catch: java.lang.Throwable -> Ld
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Ld
            long r4 = r4 - r2
            r1.append(r4)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Ld
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> Ld
        L91:
            java.nio.channels.FileLock r0 = r9.d     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L98
            r9.c()     // Catch: java.lang.Throwable -> Ld
        L98:
            monitor-exit(r9)
            return
        L9a:
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.m.b():void");
    }

    public void c() {
        synchronized (g) {
            if (h == null) {
                h = new HashMap<>();
            }
            h.put(this, f);
        }
    }

    public void d() {
        synchronized (g) {
            HashMap<m, Object> map = h;
            if (map == null) {
                return;
            }
            map.remove(this);
        }
    }

    public void e() {
        a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(a, ">>> releaseLock on TimeOut");
        e();
    }
}
