package ILil.p017ILl.IL1Iii;

import ILil.Ilil.iIi1;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.InterfaceC0129ILl;
import ILil.p034lIiI.LlLI1;
import ILil.p034lIiI.lIiI;
import ILil.p034lIiI.lIlii;
import ILil.p034lIiI.llL1ii;
import android.os.Bundle;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: LoaderManagerImpl.java */
/* loaded from: classes.dex */
public class ILil extends ILil.p017ILl.IL1Iii.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public static boolean f3058I1I = false;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f3059IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final I1I f3060ILil;

    /* compiled from: LoaderManagerImpl.java */
    public static class I1I extends LlLI1 {

        /* renamed from: I1I, reason: collision with root package name */
        public static final llL1ii.IL1Iii f3061I1I = new IL1Iii();

        /* renamed from: ILil, reason: collision with root package name */
        public iIi1<IL1Iii> f3062ILil = new iIi1<>();

        /* compiled from: LoaderManagerImpl.java */
        public static class IL1Iii implements llL1ii.IL1Iii {
            @Override // ILil.p034lIiI.llL1ii.IL1Iii
            public <T extends LlLI1> T IL1Iii(Class<T> cls) {
                return new I1I();
            }
        }

        public static I1I Ilil(lIlii lilii) {
            return (I1I) new llL1ii(lilii, f3061I1I).IL1Iii(I1I.class);
        }

        @Override // ILil.p034lIiI.LlLI1
        public void I1I() {
            super.I1I();
            if (this.f3062ILil.m1152lIiI() <= 0) {
                this.f3062ILil.ILil();
            } else {
                this.f3062ILil.m1147ILl(0).m1123L11I(true);
                throw null;
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m1120IL(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f3062ILil.m1152lIiI() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                if (this.f3062ILil.m1152lIiI() <= 0) {
                    return;
                }
                IL1Iii iL1IiiM1147ILl = this.f3062ILil.m1147ILl(0);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f3062ILil.m1154il(0));
                printWriter.print(": ");
                printWriter.println(iL1IiiM1147ILl.toString());
                iL1IiiM1147ILl.m1126il(str2, fileDescriptor, printWriter, strArr);
                throw null;
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m1121lLi1LL() {
            int iM1152lIiI = this.f3062ILil.m1152lIiI();
            for (int i = 0; i < iM1152lIiI; i++) {
                this.f3062ILil.m1147ILl(i).ILL();
            }
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<D>] */
    /* compiled from: LoaderManagerImpl.java */
    public static class IL1Iii<D> extends lIiI<D> {
        public final Bundle ILL;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public C0039ILil<D> f638ILl;
        public ILil.p017ILl.ILil.IL1Iii<D> Lil;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public final ILil.p017ILl.ILil.IL1Iii<D> f639Ll1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public IiL f640lIiI;

        /* renamed from: 丨il, reason: contains not printable characters */
        public final int f641il;

        public void ILL() {
            IiL iiL = this.f640lIiI;
            C0039ILil<D> c0039ILil = this.f638ILl;
            if (iiL == null || c0039ILil == null) {
                return;
            }
            super.mo1124iILLL1(c0039ILil);
            m2443IL(iiL, c0039ILil);
        }

        @Override // androidx.lifecycle.LiveData
        public void Ilil() {
            if (ILil.f3058I1I) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f639Ll1.m1127IL();
            throw null;
        }

        @Override // ILil.p034lIiI.lIiI, androidx.lifecycle.LiveData
        /* renamed from: I丨iL, reason: contains not printable characters */
        public void mo1122IiL(D d) {
            super.mo1122IiL(d);
            ILil.p017ILl.ILil.IL1Iii<D> iL1Iii = this.Lil;
            if (iL1Iii == null) {
                return;
            }
            iL1Iii.I1I();
            throw null;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public ILil.p017ILl.ILil.IL1Iii<D> m1123L11I(boolean z) {
            if (ILil.f3058I1I) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f639Ll1.IL1Iii();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void mo1124iILLL1(InterfaceC0129ILl<? super D> interfaceC0129ILl) {
            super.mo1124iILLL1(interfaceC0129ILl);
            this.f640lIiI = null;
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void mo1125lLi1LL() {
            if (ILil.f3058I1I) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f639Ll1.Ilil();
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f641il);
            sb.append(" : ");
            ILil.p020IiL.p026lIiI.IL1Iii.IL1Iii(this.f639Ll1, sb);
            sb.append("}}");
            return sb.toString();
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public void m1126il(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f641il);
            printWriter.print(" mArgs=");
            printWriter.println(this.ILL);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f639Ll1);
            this.f639Ll1.ILil(str + "  ", fileDescriptor, printWriter, strArr);
            throw null;
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: ILil.IL丨丨l.IL1Iii.ILil$ILil, reason: collision with other inner class name */
    public static class C0039ILil<D> implements InterfaceC0129ILl<D> {
    }

    public ILil(IiL iiL, lIlii lilii) {
        this.f3059IL1Iii = iiL;
        this.f3060ILil = I1I.Ilil(lilii);
    }

    @Override // ILil.p017ILl.IL1Iii.IL1Iii
    public void I1I() {
        this.f3060ILil.m1121lLi1LL();
    }

    @Override // ILil.p017ILl.IL1Iii.IL1Iii
    @Deprecated
    public void IL1Iii(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f3060ILil.m1120IL(str, fileDescriptor, printWriter, strArr);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ILil.p020IiL.p026lIiI.IL1Iii.IL1Iii(this.f3059IL1Iii, sb);
        sb.append("}}");
        return sb.toString();
    }
}
