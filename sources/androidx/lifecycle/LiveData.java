package androidx.lifecycle;

import ILil.I1I.IL1Iii.ILil.ILil;
import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.InterfaceC0129ILl;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Object f1760L11I = new Object();

    /* renamed from: Ilil, reason: collision with root package name */
    public volatile Object f4140Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public volatile Object f1761IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1762IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f1763iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1764lLi1LL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object f4138IL1Iii = new Object();

    /* renamed from: ILil, reason: collision with root package name */
    public ILil<InterfaceC0129ILl<? super T>, LiveData<T>.IL1Iii> f4139ILil = new ILil<>();

    /* renamed from: I1I, reason: collision with root package name */
    public int f4137I1I = 0;

    public abstract class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public int f4141I1I = -1;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final InterfaceC0129ILl<? super T> f4142IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f4143ILil;

        public IL1Iii(InterfaceC0129ILl<? super T> interfaceC0129ILl) {
            this.f4142IL1Iii = interfaceC0129ILl;
        }

        public abstract boolean ILL();

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m2444IiL(boolean z) {
            if (z == this.f4143ILil) {
                return;
            }
            this.f4143ILil = z;
            LiveData liveData = LiveData.this;
            int i = liveData.f4137I1I;
            boolean z2 = i == 0;
            liveData.f4137I1I = i + (z ? 1 : -1);
            if (z2 && z) {
                liveData.Ilil();
            }
            LiveData liveData2 = LiveData.this;
            if (liveData2.f4137I1I == 0 && !this.f4143ILil) {
                liveData2.mo1125lLi1LL();
            }
            if (this.f4143ILil) {
                LiveData.this.I1I(this);
            }
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void mo2445L11I() {
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public boolean mo2446il(IiL iiL) {
            return false;
        }
    }

    public class LifecycleBoundObserver extends LiveData<T>.IL1Iii implements Object {

        /* renamed from: Ilil, reason: collision with root package name */
        public final IiL f4144Ilil;

        public LifecycleBoundObserver(IiL iiL, InterfaceC0129ILl<? super T> interfaceC0129ILl) {
            super(interfaceC0129ILl);
            this.f4144Ilil = iiL;
        }

        public void I1I(IiL iiL, IL.IL1Iii iL1Iii) {
            if (this.f4144Ilil.getLifecycle().ILil() == IL.ILil.DESTROYED) {
                LiveData.this.mo1124iILLL1(this.f4142IL1Iii);
            } else {
                m2444IiL(ILL());
            }
        }

        @Override // androidx.lifecycle.LiveData.IL1Iii
        public boolean ILL() {
            return this.f4144Ilil.getLifecycle().ILil().isAtLeast(IL.ILil.STARTED);
        }

        @Override // androidx.lifecycle.LiveData.IL1Iii
        /* renamed from: L丨1丨1丨I */
        public void mo2445L11I() {
            this.f4144Ilil.getLifecycle().I1I(this);
        }

        @Override // androidx.lifecycle.LiveData.IL1Iii
        /* renamed from: 丨il */
        public boolean mo2446il(IiL iiL) {
            return this.f4144Ilil == iiL;
        }
    }

    public LiveData() {
        Object obj = f1760L11I;
        this.f1761IL = obj;
        this.f4140Ilil = obj;
        this.f1764lLi1LL = -1;
    }

    public static void IL1Iii(String str) {
        if (ILil.I1I.IL1Iii.IL1Iii.IL1Iii.ILil().IL1Iii()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public void I1I(LiveData<T>.IL1Iii iL1Iii) {
        if (this.f1763iILLL1) {
            this.f1762IiL = true;
            return;
        }
        this.f1763iILLL1 = true;
        do {
            this.f1762IiL = false;
            if (iL1Iii != null) {
                ILil(iL1Iii);
                iL1Iii = null;
            } else {
                ILil<InterfaceC0129ILl<? super T>, LiveData<T>.IL1Iii>.IL ilM621IL = this.f4139ILil.m621IL();
                while (ilM621IL.hasNext()) {
                    ILil((IL1Iii) ilM621IL.next().getValue());
                    if (this.f1762IiL) {
                        break;
                    }
                }
            }
        } while (this.f1762IiL);
        this.f1763iILLL1 = false;
    }

    public final void ILil(LiveData<T>.IL1Iii iL1Iii) {
        if (iL1Iii.f4143ILil) {
            if (!iL1Iii.ILL()) {
                iL1Iii.m2444IiL(false);
                return;
            }
            int i = iL1Iii.f4141I1I;
            int i2 = this.f1764lLi1LL;
            if (i >= i2) {
                return;
            }
            iL1Iii.f4141I1I = i2;
            iL1Iii.f4142IL1Iii.IL1Iii((Object) this.f1761IL);
        }
    }

    public void Ilil() {
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2443IL(IiL iiL, InterfaceC0129ILl<? super T> interfaceC0129ILl) {
        IL1Iii("observe");
        if (iiL.getLifecycle().ILil() == IL.ILil.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(iiL, interfaceC0129ILl);
        LiveData<T>.IL1Iii iL1IiiMo620iILLL1 = this.f4139ILil.mo620iILLL1(interfaceC0129ILl, lifecycleBoundObserver);
        if (iL1IiiMo620iILLL1 != null && !iL1IiiMo620iILLL1.mo2446il(iiL)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (iL1IiiMo620iILLL1 != null) {
            return;
        }
        iiL.getLifecycle().IL1Iii(lifecycleBoundObserver);
    }

    /* renamed from: I丨iL */
    public void mo1122IiL(T t) {
        IL1Iii("setValue");
        this.f1764lLi1LL++;
        this.f1761IL = t;
        I1I(null);
    }

    /* renamed from: iI丨LLL1 */
    public void mo1124iILLL1(InterfaceC0129ILl<? super T> interfaceC0129ILl) {
        IL1Iii("removeObserver");
        LiveData<T>.IL1Iii iL1IiiMo618IiL = this.f4139ILil.mo618IiL(interfaceC0129ILl);
        if (iL1IiiMo618IiL == null) {
            return;
        }
        iL1IiiMo618IiL.mo2445L11I();
        iL1IiiMo618IiL.m2444IiL(false);
    }

    /* renamed from: l丨Li1LL */
    public void mo1125lLi1LL() {
    }
}
