package ILil.p020IiL.p023Ll1;

import java.util.Locale;

/* compiled from: TextDirectionHeuristicsCompat.java */
/* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public final class lLi1LL {

    /* renamed from: I1I, reason: collision with root package name */
    public static final ILil.p020IiL.p023Ll1.IL f3268I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final ILil.p020IiL.p023Ll1.IL f3269IL1Iii = new C0052lLi1LL(null, false);

    /* renamed from: ILil, reason: collision with root package name */
    public static final ILil.p020IiL.p023Ll1.IL f3270ILil = new C0052lLi1LL(null, true);

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final ILil.p020IiL.p023Ll1.IL f790IL;

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL$I1I */
    public interface I1I {
        int IL1Iii(CharSequence charSequence, int i, int i2);
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL$IL1Iii */
    public static class IL1Iii implements I1I {

        /* renamed from: ILil, reason: collision with root package name */
        public static final IL1Iii f3271ILil = new IL1Iii(true);

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f3272IL1Iii;

        public IL1Iii(boolean z) {
            this.f3272IL1Iii = z;
        }

        @Override // ILil.p020IiL.p023Ll1.lLi1LL.I1I
        public int IL1Iii(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int iIL1Iii = lLi1LL.IL1Iii(Character.getDirectionality(charSequence.charAt(i)));
                if (iIL1Iii != 0) {
                    if (iIL1Iii != 1) {
                        continue;
                        i++;
                    } else if (!this.f3272IL1Iii) {
                        return 1;
                    }
                } else if (this.f3272IL1Iii) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f3272IL1Iii ? 1 : 0;
            }
            return 2;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL$ILil */
    public static class ILil implements I1I {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final ILil f3273IL1Iii = new ILil();

        @Override // ILil.p020IiL.p023Ll1.lLi1LL.I1I
        public int IL1Iii(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iILil = 2;
            while (i < i3 && iILil == 2) {
                iILil = lLi1LL.ILil(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iILil;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL$I丨L, reason: invalid class name */
    public static abstract class IL implements ILil.p020IiL.p023Ll1.IL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final I1I f3274IL1Iii;

        public IL(I1I i1i) {
            this.f3274IL1Iii = i1i;
        }

        public final boolean I1I(CharSequence charSequence, int i, int i2) {
            int iIL1Iii = this.f3274IL1Iii.IL1Iii(charSequence, i, i2);
            if (iIL1Iii == 0) {
                return true;
            }
            if (iIL1Iii != 1) {
                return ILil();
            }
            return false;
        }

        @Override // ILil.p020IiL.p023Ll1.IL
        public boolean IL1Iii(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.f3274IL1Iii == null ? ILil() : I1I(charSequence, i, i2);
        }

        public abstract boolean ILil();
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends IL {

        /* renamed from: ILil, reason: collision with root package name */
        public static final iILLL1 f3275ILil = new iILLL1();

        public iILLL1() {
            super(null);
        }

        @Override // ILil.p020IiL.p023Ll1.lLi1LL.IL
        public boolean ILil() {
            return ILil.p020IiL.p023Ll1.iILLL1.ILil(Locale.getDefault()) == 1;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: ILil.I丨iL.Ll丨1.l丨Li1LL$l丨Li1LL, reason: invalid class name and collision with other inner class name */
    public static class C0052lLi1LL extends IL {

        /* renamed from: ILil, reason: collision with root package name */
        public final boolean f3276ILil;

        public C0052lLi1LL(I1I i1i, boolean z) {
            super(i1i);
            this.f3276ILil = z;
        }

        @Override // ILil.p020IiL.p023Ll1.lLi1LL.IL
        public boolean ILil() {
            return this.f3276ILil;
        }
    }

    static {
        ILil iLil = ILil.f3273IL1Iii;
        f3268I1I = new C0052lLi1LL(iLil, false);
        f790IL = new C0052lLi1LL(iLil, true);
        IL1Iii iL1Iii = IL1Iii.f3271ILil;
        iILLL1 iilll1 = iILLL1.f3275ILil;
    }

    public static int IL1Iii(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    public static int ILil(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
