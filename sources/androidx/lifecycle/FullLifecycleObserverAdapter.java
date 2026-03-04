package androidx.lifecycle;

import ILil.p034lIiI.IL;
import ILil.p034lIiI.ILil;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.lLi1LL;

/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f4133IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f4134ILil;

    public static /* synthetic */ class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f4135IL1Iii;

        static {
            int[] iArr = new int[IL.IL1Iii.values().length];
            f4135IL1Iii = iArr;
            try {
                iArr[IL.IL1Iii.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4135IL1Iii[IL.IL1Iii.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4135IL1Iii[IL.IL1Iii.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4135IL1Iii[IL.IL1Iii.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4135IL1Iii[IL.IL1Iii.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4135IL1Iii[IL.IL1Iii.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4135IL1Iii[IL.IL1Iii.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(ILil iLil, lLi1LL lli1ll) {
        this.f4133IL1Iii = iLil;
        this.f4134ILil = lli1ll;
    }

    @Override // ILil.p034lIiI.lLi1LL
    public void I1I(IiL iiL, IL.IL1Iii iL1Iii) {
        switch (IL1Iii.f4135IL1Iii[iL1Iii.ordinal()]) {
            case 1:
                this.f4133IL1Iii.ILil(iiL);
                break;
            case 2:
                this.f4133IL1Iii.m1698iILLL1(iiL);
                break;
            case 3:
                this.f4133IL1Iii.IL1Iii(iiL);
                break;
            case 4:
                this.f4133IL1Iii.m1697IL(iiL);
                break;
            case 5:
                this.f4133IL1Iii.Ilil(iiL);
                break;
            case 6:
                this.f4133IL1Iii.m1699lLi1LL(iiL);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        lLi1LL lli1ll = this.f4134ILil;
        if (lli1ll != null) {
            lli1ll.I1I(iiL, iL1Iii);
        }
    }
}
