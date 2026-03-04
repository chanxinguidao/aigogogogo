package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.app.Instrumentation;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* compiled from: TouchEngine.java */
/* renamed from: I1I.I1I.ILil.LlLiL丨L丨, reason: invalid class name */
/* loaded from: classes.dex */
public class LlLiLL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public long f2271IL1Iii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static LlLiLL f46lLi1LL = new LlLiLL();

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int f45iILLL1 = -1;

    /* renamed from: ILil, reason: collision with root package name */
    public Instrumentation f2272ILil = null;

    /* renamed from: I1I, reason: collision with root package name */
    public final LlIl f2270I1I = new LlIl();

    /* renamed from: I丨L, reason: contains not printable characters */
    public final MotionEvent.PointerProperties[] f47IL = new MotionEvent.PointerProperties[10];

    /* renamed from: Ilil, reason: collision with root package name */
    public final MotionEvent.PointerCoords[] f2273Ilil = new MotionEvent.PointerCoords[10];

    public static LlLiLL IL1Iii() {
        return f46lLi1LL;
    }

    public boolean I1I(InputEvent inputEvent) {
        return m90IL(inputEvent, 0);
    }

    public void ILil() {
        this.f2272ILil = new Instrumentation();
        for (int i = 0; i < 10; i++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.toolType = 1;
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = 0.0f;
            pointerCoords.size = 1.0f;
            this.f47IL[i] = pointerProperties;
            this.f2273Ilil[i] = pointerCoords;
        }
    }

    public boolean Ilil(int i, int i2) {
        if (!lIlii.m353IlL1ll1()) {
            return false;
        }
        try {
            if (i2 == 0 || i2 == 1) {
                this.f2272ILil.sendKeySync(new KeyEvent(i2, i));
                return true;
            }
            if (i2 != 2) {
                return false;
            }
            this.f2272ILil.sendKeyDownUpSync(i);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m90IL(InputEvent inputEvent, int i) {
        return i1.Ilil().m115IL().ILil(inputEvent, i);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m91lLi1LL(int i, int i2, int i3, int i4) {
        int i5 = i2;
        if (lIlii.m353IlL1ll1()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int iI1I = this.f2270I1I.I1I(i);
            if (iI1I == -1) {
                return false;
            }
            C0011 c0011 = new C0011(i3, i4);
            L11 l11ILil = this.f2270I1I.ILil(iI1I);
            if (i5 != 1 || l11ILil.I1I() == null) {
                l11ILil.m60lLi1LL(c0011);
            }
            l11ILil.m59iILLL1(1.0f);
            l11ILil.m58IiL(i5 == 1);
            int iM85iILLL1 = this.f2270I1I.m85iILLL1(this.f47IL, this.f2273Ilil);
            if (iM85iILLL1 == 1) {
                if (i5 == 0) {
                    this.f2271IL1Iii = jUptimeMillis;
                }
            } else if (i5 == 1) {
                i5 = (iI1I << 8) | 6;
            } else if (i5 == 0) {
                i5 = (iI1I << 8) | 5;
            }
            try {
                return I1I(MotionEvent.obtain(this.f2271IL1Iii, jUptimeMillis, i5, iM85iILLL1, this.f47IL, this.f2273Ilil, 0, 0, 1.0f, 1.0f, f45iILLL1, 0, 4098, 0));
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
