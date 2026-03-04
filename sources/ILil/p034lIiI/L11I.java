package ILil.p034lIiI;

import ILil.p034lIiI.IL;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: LifecycleRegistry.java */
/* renamed from: ILil.lIi丨I.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I extends IL {

    /* renamed from: I1I, reason: collision with root package name */
    public final WeakReference<IiL> f3451I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ILil.I1I.IL1Iii.ILil.IL1Iii<iILLL1, ILil> f3452IL1Iii = new ILil.I1I.IL1Iii.ILil.IL1Iii<>();

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f878IL = 0;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f3454Ilil = false;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f880lLi1LL = false;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public ArrayList<IL.ILil> f879iILLL1 = new ArrayList<>();

    /* renamed from: ILil, reason: collision with root package name */
    public IL.ILil f3453ILil = IL.ILil.INITIALIZED;

    /* compiled from: LifecycleRegistry.java */
    /* renamed from: ILil.lIi丨I.L丨1丨1丨I$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f3455IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public static final /* synthetic */ int[] f3456ILil;

        static {
            int[] iArr = new int[IL.ILil.values().length];
            f3456ILil = iArr;
            try {
                iArr[IL.ILil.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3456ILil[IL.ILil.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3456ILil[IL.ILil.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3456ILil[IL.ILil.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3456ILil[IL.ILil.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[IL.IL1Iii.values().length];
            f3455IL1Iii = iArr2;
            try {
                iArr2[IL.IL1Iii.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3455IL1Iii[IL.IL1Iii.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3455IL1Iii[IL.IL1Iii.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3455IL1Iii[IL.IL1Iii.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3455IL1Iii[IL.IL1Iii.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3455IL1Iii[IL.IL1Iii.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3455IL1Iii[IL.IL1Iii.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* compiled from: LifecycleRegistry.java */
    /* renamed from: ILil.lIi丨I.L丨1丨1丨I$ILil */
    public static class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public IL.ILil f3457IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public lLi1LL f3458ILil;

        public ILil(iILLL1 iilll1, IL.ILil iLil) {
            this.f3458ILil = ILL.m1696lLi1LL(iilll1);
            this.f3457IL1Iii = iLil;
        }

        public void IL1Iii(IiL iiL, IL.IL1Iii iL1Iii) {
            IL.ILil iLilM1700IiL = L11I.m1700IiL(iL1Iii);
            this.f3457IL1Iii = L11I.m1701Ll1(this.f3457IL1Iii, iLilM1700IiL);
            this.f3458ILil.I1I(iiL, iL1Iii);
            this.f3457IL1Iii = iLilM1700IiL;
        }
    }

    public L11I(IiL iiL) {
        this.f3451I1I = new WeakReference<>(iiL);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static IL.ILil m1700IiL(IL.IL1Iii iL1Iii) {
        switch (IL1Iii.f3455IL1Iii[iL1Iii.ordinal()]) {
            case 1:
            case 2:
                return IL.ILil.CREATED;
            case 3:
            case 4:
                return IL.ILil.STARTED;
            case 5:
                return IL.ILil.RESUMED;
            case 6:
                return IL.ILil.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + iL1Iii);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static IL.ILil m1701Ll1(IL.ILil iLil, IL.ILil iLil2) {
        return (iLil2 == null || iLil2.compareTo(iLil) >= 0) ? iLil : iLil2;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public static IL.IL1Iii m1702lIlii(IL.ILil iLil) {
        int i = IL1Iii.f3456ILil[iLil.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return IL.IL1Iii.ON_START;
            }
            if (i == 3) {
                return IL.IL1Iii.ON_RESUME;
            }
            if (i == 4) {
                throw new IllegalArgumentException();
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + iLil);
            }
        }
        return IL.IL1Iii.ON_CREATE;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL.IL1Iii m1703lLi1LL(IL.ILil iLil) {
        int i = IL1Iii.f3456ILil[iLil.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException();
        }
        if (i == 2) {
            return IL.IL1Iii.ON_DESTROY;
        }
        if (i == 3) {
            return IL.IL1Iii.ON_STOP;
        }
        if (i == 4) {
            return IL.IL1Iii.ON_PAUSE;
        }
        if (i == 5) {
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Unexpected state value " + iLil);
    }

    @Override // ILil.p034lIiI.IL
    public void I1I(iILLL1 iilll1) {
        this.f3452IL1Iii.mo618IiL(iilll1);
    }

    @Override // ILil.p034lIiI.IL
    public void IL1Iii(iILLL1 iilll1) {
        IiL iiL;
        IL.ILil iLil = this.f3453ILil;
        IL.ILil iLil2 = IL.ILil.DESTROYED;
        if (iLil != iLil2) {
            iLil2 = IL.ILil.INITIALIZED;
        }
        ILil iLil3 = new ILil(iilll1, iLil2);
        if (this.f3452IL1Iii.mo620iILLL1(iilll1, iLil3) == null && (iiL = this.f3451I1I.get()) != null) {
            boolean z = this.f878IL != 0 || this.f3454Ilil;
            IL.ILil Ilil2 = Ilil(iilll1);
            this.f878IL++;
            while (iLil3.f3457IL1Iii.compareTo(Ilil2) < 0 && this.f3452IL1Iii.contains(iilll1)) {
                Lil(iLil3.f3457IL1Iii);
                iLil3.IL1Iii(iiL, m1702lIlii(iLil3.f3457IL1Iii));
                m1704ILl();
                Ilil2 = Ilil(iilll1);
            }
            if (!z) {
                m1709llL1ii();
            }
            this.f878IL--;
        }
    }

    @Deprecated
    public void ILL(IL.ILil iLil) {
        LlLI1(iLil);
    }

    @Override // ILil.p034lIiI.IL
    public IL.ILil ILil() {
        return this.f3453ILil;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m1704ILl() {
        this.f879iILLL1.remove(r0.size() - 1);
    }

    public final IL.ILil Ilil(iILLL1 iilll1) {
        Map.Entry<iILLL1, ILil> entryM619L11I = this.f3452IL1Iii.m619L11I(iilll1);
        IL.ILil iLil = null;
        IL.ILil iLil2 = entryM619L11I != null ? entryM619L11I.getValue().f3457IL1Iii : null;
        if (!this.f879iILLL1.isEmpty()) {
            iLil = this.f879iILLL1.get(r0.size() - 1);
        }
        return m1701Ll1(m1701Ll1(this.f3453ILil, iLil2), iLil);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1705IL(IiL iiL) {
        Iterator<Map.Entry<iILLL1, ILil>> itIL1Iii = this.f3452IL1Iii.IL1Iii();
        while (itIL1Iii.hasNext() && !this.f880lLi1LL) {
            Map.Entry<iILLL1, ILil> next = itIL1Iii.next();
            ILil value = next.getValue();
            while (value.f3457IL1Iii.compareTo(this.f3453ILil) > 0 && !this.f880lLi1LL && this.f3452IL1Iii.contains(next.getKey())) {
                IL.IL1Iii iL1IiiM1703lLi1LL = m1703lLi1LL(value.f3457IL1Iii);
                Lil(m1700IiL(iL1IiiM1703lLi1LL));
                value.IL1Iii(iiL, iL1IiiM1703lLi1LL);
                m1704ILl();
            }
        }
    }

    public final void Lil(IL.ILil iLil) {
        this.f879iILLL1.add(iLil);
    }

    public void LlLI1(IL.ILil iLil) {
        m1708lIiI(iLil);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1706L11I(IL.IL1Iii iL1Iii) {
        m1708lIiI(m1700IiL(iL1Iii));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1707iILLL1(IiL iiL) {
        ILil.I1I.IL1Iii.ILil.ILil<iILLL1, ILil>.IL ilM621IL = this.f3452IL1Iii.m621IL();
        while (ilM621IL.hasNext() && !this.f880lLi1LL) {
            Map.Entry next = ilM621IL.next();
            ILil iLil = (ILil) next.getValue();
            while (iLil.f3457IL1Iii.compareTo(this.f3453ILil) < 0 && !this.f880lLi1LL && this.f3452IL1Iii.contains(next.getKey())) {
                Lil(iLil.f3457IL1Iii);
                iLil.IL1Iii(iiL, m1702lIlii(iLil.f3457IL1Iii));
                m1704ILl();
            }
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final void m1708lIiI(IL.ILil iLil) {
        if (this.f3453ILil == iLil) {
            return;
        }
        this.f3453ILil = iLil;
        if (this.f3454Ilil || this.f878IL != 0) {
            this.f880lLi1LL = true;
            return;
        }
        this.f3454Ilil = true;
        m1709llL1ii();
        this.f3454Ilil = false;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m1709llL1ii() {
        IiL iiL = this.f3451I1I.get();
        if (iiL == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!m1710il()) {
            this.f880lLi1LL = false;
            if (this.f3453ILil.compareTo(this.f3452IL1Iii.ILil().getValue().f3457IL1Iii) < 0) {
                m1705IL(iiL);
            }
            Map.Entry<iILLL1, ILil> entryIlil = this.f3452IL1Iii.Ilil();
            if (!this.f880lLi1LL && entryIlil != null && this.f3453ILil.compareTo(entryIlil.getValue().f3457IL1Iii) > 0) {
                m1707iILLL1(iiL);
            }
        }
        this.f880lLi1LL = false;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final boolean m1710il() {
        if (this.f3452IL1Iii.size() == 0) {
            return true;
        }
        IL.ILil iLil = this.f3452IL1Iii.ILil().getValue().f3457IL1Iii;
        IL.ILil iLil2 = this.f3452IL1Iii.Ilil().getValue().f3457IL1Iii;
        return iLil == iLil2 && this.f3453ILil == iLil2;
    }
}
