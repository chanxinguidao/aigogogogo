package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.main.engine.ImageRender;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ScrcpyNative.java */
/* renamed from: I1I.I1I.ILil.I1L丨11L, reason: invalid class name */
/* loaded from: classes.dex */
public class I1L11L {

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final I1L11L f4L11I = new I1L11L();

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Handler f2195IL1Iii;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ImageReader f6IiL;

    /* renamed from: ILil, reason: collision with root package name */
    public C0086Lil f2196ILil = null;

    /* renamed from: I1I, reason: collision with root package name */
    public IBinder f2194I1I = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f5IL = 1;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f2197Ilil = false;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public C0009 f8lLi1LL = null;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public ImageRender f7iILLL1 = null;

    /* compiled from: ScrcpyNative.java */
    /* renamed from: I1I.I1I.ILil.I1L丨11L$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            Looper.prepare();
            I1L11L.this.f2195IL1Iii = new Handler();
            while (true) {
                try {
                    I1L11L.ILil(I1L11L.this);
                    throw null;
                } catch (Exception e) {
                    Log.i(I1I.IL1Iii.IL1Iii(new byte[]{43, 111}, I1I.IL1Iii.IL1Iii(new byte[]{7, 5, 6, 3, 81, 6}, I1I.IL1Iii.IL1Iii(new byte[]{84, 1, 7, 5, 82, 0}, "63ec31"))), I1I.IL1Iii.IL1Iii(new byte[]{22, 92, 22, 70, 4, 74, 16, 4, 88, 12}, I1I.IL1Iii.IL1Iii(new byte[]{81, 9, 93, 83, 3, 0}, I1I.IL1Iii.IL1Iii(new byte[]{12, 83, 92, 7, 81, 94}, "9cdf7f"))) + e.toString());
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static /* synthetic */ void ILil(I1L11L i1l11l) throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        i1l11l.m16iILLL1();
        throw null;
    }

    public static IBinder Ilil() {
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 30 || (i == 30 && !I1I.IL1Iii.IL1Iii(new byte[]{55}, I1I.IL1Iii.IL1Iii(new byte[]{6, 85, 86, 13, 87, 2}, I1I.IL1Iii.IL1Iii(new byte[]{1, 84, 0, 12, 7, 6}, "c24821"))).equals(Build.VERSION.CODENAME))) {
            z = true;
        }
        return LIl.ILil(lIlii.LiL1() + I1I.IL1Iii.IL1Iii(new byte[]{108, 23, 83, 68, 75}, I1I.IL1Iii.IL1Iii(new byte[]{87, 92, 1, 4, 6, 85}, I1I.IL1Iii.IL1Iii(new byte[]{87, 89, 3, 84, 6, 12}, "3a2d28"))), z);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static I1L11L m12lLi1LL() {
        return f4L11I;
    }

    public final Bitmap I1I() {
        try {
            return this.f7iILLL1.acquireImage();
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{125, 108}, I1I.IL1Iii.IL1Iii(new byte[]{1, 1, 1, 7, 5, 6}, I1I.IL1Iii.IL1Iii(new byte[]{81, 3, 3, 87, 14, 3}, "c61a84"))), e.toString());
            return null;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Image m13IL() {
        try {
            return this.f6IiL.acquireLatestImage();
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{47, 109}, I1I.IL1Iii.IL1Iii(new byte[]{5, 86, 0, 2, 0, 2}, I1I.IL1Iii.IL1Iii(new byte[]{5, 84, 95, 86, 81, 3}, "a79ccb"))), e.toString());
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0102: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:37:0x0102 */
    /* renamed from: I丨iL, reason: contains not printable characters */
    public synchronized C0009 m14IiL() {
        Bitmap bitmap;
        Bitmap bitmapI1I;
        Image imageM13IL;
        Bitmap bitmap2 = null;
        Image image = null;
        try {
            try {
                if (this.f7iILLL1 != null) {
                    try {
                        bitmapI1I = I1I();
                    } catch (Exception e) {
                        e = e;
                        bitmapI1I = null;
                    } catch (Throwable th) {
                        th = th;
                        if (bitmap2 != null) {
                            try {
                                if (!bitmap2.isRecycled()) {
                                    bitmap2.recycle();
                                }
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                    try {
                        if (bitmapI1I == null) {
                            C0009 c0009 = this.f8lLi1LL;
                            if (bitmapI1I != null) {
                                try {
                                    if (!bitmapI1I.isRecycled()) {
                                        bitmapI1I.recycle();
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                            return c0009;
                        }
                        C0009 c00092 = new C0009(bitmapI1I);
                        this.f8lLi1LL = c00092;
                        if (bitmapI1I != null) {
                            try {
                                if (!bitmapI1I.isRecycled()) {
                                    bitmapI1I.recycle();
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        return c00092;
                    } catch (Exception e2) {
                        e = e2;
                        Log.i(I1I.IL1Iii.IL1Iii(new byte[]{42, 104}, I1I.IL1Iii.IL1Iii(new byte[]{1, 3, 87, 10, 89, 88}, I1I.IL1Iii.IL1Iii(new byte[]{84, 7, 81, 85, 89, 81}, "14ef80"))), I1I.IL1Iii.IL1Iii(new byte[]{90, 85, 16, 85, 8, 8, 21, 82, 22, 70, 91}, I1I.IL1Iii.IL1Iii(new byte[]{7, 84, 93, 0, 81, 85}, I1I.IL1Iii.IL1Iii(new byte[]{4, 86, 92, 0, 6, 6}, "65e465"))) + e.toString());
                        if (bitmapI1I != null) {
                            if (!bitmapI1I.isRecycled()) {
                                bitmapI1I.recycle();
                            }
                        }
                        return null;
                    }
                }
                if (this.f6IiL != null) {
                    try {
                        imageM13IL = m13IL();
                        if (imageM13IL != null) {
                            try {
                                this.f8lLi1LL = new C0009(imageM13IL);
                            } catch (Exception unused4) {
                                imageM13IL.close();
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                image = imageM13IL;
                                try {
                                    image.close();
                                } catch (Exception unused5) {
                                }
                                throw th;
                            }
                        }
                        C0009 c00093 = this.f8lLi1LL;
                        try {
                            imageM13IL.close();
                        } catch (Exception unused6) {
                        }
                        return c00093;
                    } catch (Exception unused7) {
                        imageM13IL = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (Exception unused8) {
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            bitmap2 = bitmap;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:0|2|47|3|4|(1:6)(1:7)|8|45|9|(1:11)|12|(2:14|(8:16|43|23|(1:25)|(1:29)(2:(1:33)(1:32)|34)|35|36|37)(3:49|17|(1:19)))(1:21)|22|43|23|(0)|(0)(0)|35|36|37|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0239 A[Catch: Exception -> 0x0240, all -> 0x0284, TRY_LEAVE, TryCatch #0 {Exception -> 0x0240, blocks: (B:23:0x0235, B:25:0x0239), top: B:43:0x0235 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0243 A[Catch: all -> 0x0284, TRY_ENTER, TryCatch #2 {all -> 0x0284, blocks: (B:3:0x000b, B:9:0x0017, B:11:0x001b, B:12:0x0020, B:14:0x0050, B:23:0x0235, B:25:0x0239, B:29:0x0243, B:35:0x0274, B:32:0x0252, B:34:0x026b, B:33:0x025b, B:17:0x0143, B:19:0x0147, B:21:0x014f), top: B:47:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x024e  */
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15L11I(android.os.IBinder r26, int r27, int r28, int r29, android.graphics.Rect r30, android.graphics.Rect r31, int r32) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.I1L11L.m15L11I(android.os.IBinder, int, int, int, android.graphics.Rect, android.graphics.Rect, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16iILLL1() throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.I1L11L.m16iILLL1():void");
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m17il() {
        new Thread(new IL1Iii()).start();
    }
}
