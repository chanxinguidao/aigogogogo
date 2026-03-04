package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ScreenRec.java */
/* renamed from: I1I.I1I.ILil.ILL丨Ii, reason: invalid class name */
/* loaded from: classes.dex */
public class ILLIi extends MediaProjection.Callback {

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static final ILLIi f9ILl = new ILLIi();
    public static C0009 Lil = null;
    public boolean ILL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f12Ll1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f15lIiI;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Handler f2209IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public WindowManager f2210ILil = null;

    /* renamed from: I1I, reason: collision with root package name */
    public Context f2208I1I = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public MediaProjection f10IL = null;

    /* renamed from: Ilil, reason: collision with root package name */
    public ImageReader f2211Ilil = null;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public VirtualDisplay f16lLi1LL = null;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public MediaProjectionManager f14iILLL1 = null;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Intent f11IiL = null;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f13L11I = 1;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f17il = false;

    /* compiled from: ScreenRec.java */
    /* renamed from: I1I.I1I.ILil.ILL丨Ii$I1I */
    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ILLIi.this.m44lIiI();
        }
    }

    /* compiled from: ScreenRec.java */
    /* renamed from: I1I.I1I.ILil.ILL丨Ii$IL1Iii */
    public class IL1Iii extends MediaProjection.Callback {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ MediaProjection f2213IL1Iii;

        public IL1Iii(MediaProjection mediaProjection) {
            this.f2213IL1Iii = mediaProjection;
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            Log.d(I1I.IL1Iii.IL1Iii(new byte[]{124, 110}, I1I.IL1Iii.IL1Iii(new byte[]{6, 3, 84, 85, 0, 85}, I1I.IL1Iii.IL1Iii(new byte[]{6, 0, 87, 6, 95, 5}, "2531f3"))), I1I.IL1Iii.IL1Iii(new byte[]{122, 81, 7, 91, 85, 24, 71, 70, 12, 88, 81, 91, 67, 93, 12, 92, 20, 75, 67, 91, 19, 66, 81, 92, 13, 20, 35}, I1I.IL1Iii.IL1Iii(new byte[]{83, 6, 1, 10, 0, 94}, I1I.IL1Iii.IL1Iii(new byte[]{82, 3, 82, 92, 86, 86}, "610db0"))) + Integer.toHexString(this.f2213IL1Iii.hashCode()));
            ILLIi.this.ILL = true;
        }
    }

    /* compiled from: ScreenRec.java */
    /* renamed from: I1I.I1I.ILil.ILL丨Ii$ILil */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ILLIi.this.Lil();
                ILLIi iLLIi = ILLIi.this;
                iLLIi.LlLI1(iLLIi.f2210ILil.getDefaultDisplay().getRotation());
                ILLIi.this.m44lIiI();
            } catch (Exception e) {
                Log.i(I1I.IL1Iii.IL1Iii(new byte[]{119, 110}, I1I.IL1Iii.IL1Iii(new byte[]{14, 1, 84, 10, 84, 94}, I1I.IL1Iii.IL1Iii(new byte[]{85, 82, 4, 11, 86, 4}, "bef3cb"))), e.toString());
            }
        }
    }

    public ILLIi() {
        new AtomicReference();
        this.f12Ll1 = -1;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ILLIi m38lLi1LL() {
        return f9ILl;
    }

    public synchronized C0009 ILL() {
        try {
            Image imageIlil = Ilil();
            if (imageIlil == null) {
                return Lil;
            }
            Lil = new C0009(imageIlil);
            imageIlil.close();
            return Lil;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m39ILl(Handler handler) {
    }

    public synchronized Image Ilil() {
        try {
        } catch (Exception e) {
            if (this.f17il || !(e instanceof UnsupportedOperationException)) {
                return null;
            }
            this.f17il = true;
            this.f13L11I = 2;
            this.f2209IL1Iii.post(new I1I());
            return null;
        }
        return this.f2211Ilil.acquireLatestImage();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m40IiL(Context context) {
        try {
            this.f2208I1I = context;
            this.f2209IL1Iii = new Handler();
            this.f2210ILil = (WindowManager) context.getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{79, 15, 86, 82, 91, 68}, I1I.IL1Iii.IL1Iii(new byte[]{91, 7, 14, 4, 6, 10}, I1I.IL1Iii.IL1Iii(new byte[]{1, 3, 5, 2, 80, 8}, "bb30b1"))));
            this.f14iILLL1 = (MediaProjectionManager) context.getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{15, 7, 6, 13, 86, 62, 18, 16, 13, 14, 82, 2, 22, 11, 13, 10}, I1I.IL1Iii.IL1Iii(new byte[]{4, 81, 6, 7, 81, 88}, I1I.IL1Iii.IL1Iii(new byte[]{5, 7, 84, 81, 81, 92}, "c4027e"))));
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{121, 107}, I1I.IL1Iii.IL1Iii(new byte[]{82, 82, 4, 13, 80, 82}, I1I.IL1Iii.IL1Iii(new byte[]{87, 85, 87, 1, 1, 83}, "245977"))), e.toString());
        }
    }

    public final void Lil() {
        if (m46il()) {
            return;
        }
        this.f10IL = m43iILLL1();
    }

    public void LlLI1(int i) {
        if (this.f12Ll1 != i) {
            this.f12Ll1 = i;
            this.f15lIiI = i;
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m41Ll1() {
        int rotation;
        if (this.f11IiL == null || this.f15lIiI == (rotation = this.f2210ILil.getDefaultDisplay().getRotation())) {
            return;
        }
        this.f15lIiI = rotation;
        try {
            m44lIiI();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m42L11I(int i, int i2, int i3) {
        int i4 = 3;
        this.f2211Ilil = ImageReader.newInstance(i, i2, this.f13L11I, 3);
        do {
            try {
                this.f16lLi1LL = this.f10IL.createVirtualDisplay(this.f2208I1I.getPackageName(), i, i2, i3, 16, this.f2211Ilil.getSurface(), null, null);
                return;
            } catch (SecurityException unused) {
                Lil();
                i4--;
            }
        } while (i4 > 0);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final synchronized MediaProjection m43iILLL1() {
        MediaProjection mediaProjection;
        mediaProjection = this.f14iILLL1.getMediaProjection(-1, (Intent) this.f11IiL.clone());
        this.ILL = false;
        mediaProjection.registerCallback(new IL1Iii(mediaProjection), this.f2209IL1Iii);
        return mediaProjection;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final void m44lIiI() {
        if (this.f11IiL == null) {
            return;
        }
        try {
            ImageReader imageReader = this.f2211Ilil;
            if (imageReader != null) {
                imageReader.close();
            }
        } catch (Exception unused) {
        }
        try {
            VirtualDisplay virtualDisplay = this.f16lLi1LL;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Exception unused2) {
        }
        Point pointM291IIi = lIlii.m291IIi(this.f2208I1I);
        m42L11I(pointM291IIi.x, pointM291IIi.y, Resources.getSystem().getDisplayMetrics().densityDpi);
        m39ILl(this.f2209IL1Iii);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m45llL1ii(Intent intent) {
        this.f11IiL = intent;
        this.f2209IL1Iii.post(new ILil());
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m46il() {
        return (this.f10IL == null || this.ILL) ? false : true;
    }
}
