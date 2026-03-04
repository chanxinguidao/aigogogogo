package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.app.INXCoreNative;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.RemoteException;
import com.main.app.AccRequestActivity;
import com.main.app.RSNativeActivity;

/* compiled from: AccessibiltyEngine.java */
/* renamed from: I1I.I1I.ILil.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends lIlii implements C1 {

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILL f23IL;

    /* compiled from: AccessibiltyEngine.java */
    /* renamed from: I1I.I1I.ILil.I丨L$I1I */
    public abstract class I1I {
        public I1I(IL il) {
        }

        public abstract void I1I();

        /* renamed from: I丨L, reason: contains not printable characters */
        public abstract void mo53IL(long j);
    }

    /* compiled from: AccessibiltyEngine.java */
    /* renamed from: I1I.I1I.ILil.I丨L$ILil */
    public class ILil extends I1I implements I11L {

        /* renamed from: I1I, reason: collision with root package name */
        public lLi1LL f2225I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public Context f2226IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public LlLLL f2227ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f24IL;

        public ILil(Context context, LlLLL llLLL) {
            super();
            this.f24IL = false;
            this.f2226IL1Iii = context;
            this.f2227ILil = llLLL;
            lLi1LL lli1ll = new lLi1LL(IL.this, 6000L, 500L, this);
            this.f2225I1I = lli1ll;
            lli1ll.start();
        }

        @Override // I1I.I1I.ILil.IL.I1I
        public synchronized void I1I() {
            Ilil();
        }

        @Override // I1I.I1I.ILil.I11L
        public synchronized void IL1Iii() {
            lLi1LL lli1ll = this.f2225I1I;
            if (lli1ll != null) {
                lli1ll.cancel();
            }
            Ilil();
        }

        @Override // I1I.I1I.ILil.I11L
        public synchronized void ILil() {
            if (lIlii.Ilil()) {
                if (!this.f24IL) {
                    this.f24IL = true;
                    IL.this.Lil(this.f2226IL1Iii, this.f2227ILil);
                }
                this.f2225I1I.cancel();
                return;
            }
            this.f2225I1I.cancel();
            lLi1LL lli1ll = new lLi1LL(IL.this, 30000L, 500L, this);
            this.f2225I1I = lli1ll;
            lli1ll.start();
        }

        public final void Ilil() {
            if (lIlii.Ilil()) {
                if (this.f24IL) {
                    return;
                }
                this.f24IL = true;
                IL.this.Lil(this.f2226IL1Iii, this.f2227ILil);
                return;
            }
            if (this.f24IL) {
                return;
            }
            this.f24IL = true;
            this.f2227ILil.IL1Iii();
        }

        @Override // I1I.I1I.ILil.IL.I1I
        /* renamed from: I丨L */
        public synchronized void mo53IL(long j) {
            if (lIlii.Ilil()) {
                IL.this.Lil(this.f2226IL1Iii, this.f2227ILil);
                lLi1LL lli1ll = this.f2225I1I;
                if (lli1ll != null) {
                    lli1ll.cancel();
                }
            }
        }
    }

    /* compiled from: AccessibiltyEngine.java */
    /* renamed from: I1I.I1I.ILil.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public class C0001IL extends I1I implements I11L {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f2229I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public LlLLL f2230IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public lLi1LL f2231ILil;

        public C0001IL(Context context, LlLLL llLLL) {
            super();
            this.f2229I1I = false;
            this.f2230IL1Iii = llLLL;
            lLi1LL lli1ll = new lLi1LL(IL.this, 6000L, 500L, this);
            this.f2231ILil = lli1ll;
            lli1ll.start();
        }

        @Override // I1I.I1I.ILil.IL.I1I
        public synchronized void I1I() {
            m54lLi1LL();
        }

        @Override // I1I.I1I.ILil.I11L
        public synchronized void IL1Iii() {
            this.f2231ILil.cancel();
            m54lLi1LL();
        }

        @Override // I1I.I1I.ILil.I11L
        public synchronized void ILil() {
            if (iIilII1.LLL().m134I1L11L()) {
                if (!this.f2229I1I) {
                    this.f2229I1I = true;
                    this.f2230IL1Iii.ILil();
                }
                this.f2231ILil.cancel();
                return;
            }
            this.f2231ILil.cancel();
            lLi1LL lli1ll = new lLi1LL(IL.this, 30000L, 500L, this);
            this.f2231ILil = lli1ll;
            lli1ll.start();
        }

        public final void Ilil() {
            try {
                if (lIlii.Ilil()) {
                    InterfaceC0093LLlI1 interfaceC0093LLlI1ObtainUiSelectorProxy = iIilII1.LLL().obtainUiSelectorProxy(0);
                    long jObtain = interfaceC0093LLlI1ObtainUiSelectorProxy.obtain();
                    interfaceC0093LLlI1ObtainUiSelectorProxy.text(jObtain, I1I.IL1Iii.IL1Iii(new byte[]{-126, -97, -72, -122, -76, -124, -128, -120, -77, -122, -98, -68}, I1I.IL1Iii.IL1Iii(new byte[]{80, 13, 6, 90, 8, 2}, I1I.IL1Iii.IL1Iii(new byte[]{13, 1, 4, 92, 1, 6}, "881e03"))));
                    long jFindOneEx = interfaceC0093LLlI1ObtainUiSelectorProxy.findOneEx(jObtain, 10L);
                    if (jFindOneEx != 0) {
                        i11i.ILL().click(jFindOneEx);
                        i11i.ILL().gc(jFindOneEx);
                    }
                    L1iI1.m62lIiI().release(jObtain);
                }
            } catch (Exception unused) {
            }
        }

        @Override // I1I.I1I.ILil.IL.I1I
        /* renamed from: I丨L */
        public synchronized void mo53IL(long j) {
            Ilil();
            if (iIilII1.LLL().m134I1L11L()) {
                if (!this.f2229I1I) {
                    this.f2229I1I = true;
                    this.f2230IL1Iii.ILil();
                }
                this.f2231ILil.cancel();
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m54lLi1LL() {
            if (this.f2229I1I) {
                return;
            }
            this.f2229I1I = true;
            if (iIilII1.LLL().m134I1L11L()) {
                this.f2230IL1Iii.ILil();
            } else {
                this.f2230IL1Iii.IL1Iii();
            }
        }
    }

    /* compiled from: AccessibiltyEngine.java */
    /* renamed from: I1I.I1I.ILil.I丨L$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends CountDownTimer {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public I1I f2232IL1Iii;

        public lLi1LL(IL il, long j, long j2, I1I i1i) {
            super(j, j2);
            this.f2232IL1Iii = i1i;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f2232IL1Iii.I1I();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            this.f2232IL1Iii.mo53IL(j);
        }
    }

    @Override // I1I.I1I.ILil.C1
    public void ILL(Context context, LlLLL llLLL) {
        if (lIlii.Ilil()) {
            Lil(context, llLLL);
        } else {
            m52ILl(context, llLLL);
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m52ILl(Context context, LlLLL llLLL) {
        AccRequestActivity.ILil(context, new ILil(context, llLLL));
    }

    @Override // I1I.I1I.ILil.C1
    public String Ilil(int i, int i2, int i3, String str) {
        return null;
    }

    @Override // I1I.I1I.ILil.C1
    /* renamed from: I丨L */
    public void mo10IL(Context context, Bundle bundle) {
        ILL ill = this.f23IL;
        if (ill != null) {
            ill.I1I();
        }
        this.f23IL = new ILL(this, bundle, null);
    }

    public final void Lil(Context context, LlLLL llLLL) {
        if (iIilII1.LLL().m134I1L11L()) {
            llLLL.ILil();
        } else {
            RSNativeActivity.ILil(context, new C0001IL(context, llLLL));
        }
    }

    public boolean LlLI1() {
        return lIlii.Ilil();
    }

    @Override // android.app.INXCoreNative
    public l obtainDataTask() {
        return null;
    }

    @Override // android.app.INXCoreNative
    public INXCoreNative obtainScriptProxy(int i) throws RemoteException {
        return null;
    }

    @Override // android.app.INXCoreNative
    public L111 obtainUiObjectProxy(int i) throws RemoteException {
        return null;
    }

    @Override // android.app.INXCoreNative
    public InterfaceC0093LLlI1 obtainUiSelectorProxy(int i) throws RemoteException {
        return null;
    }

    @Override // android.app.INXCoreNative
    public String sendCmd(int i, int i2, int i3, String str) throws RemoteException {
        return null;
    }
}
