package ILil.ILL.IL1Iii;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: FragmentManager.java */
/* renamed from: ILil.ILL.IL1Iii.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class IiL {

    /* renamed from: I1I, reason: collision with root package name */
    public static final lLi1LL f2741I1I = new lLi1LL();

    /* renamed from: ILil, reason: collision with root package name */
    public lLi1LL f2742ILil = null;

    /* compiled from: FragmentManager.java */
    /* renamed from: ILil.ILL.IL1Iii.I丨iL$IL1Iii */
    public static abstract class IL1Iii {
        public abstract void I1I(IiL iiL, Fragment fragment, Bundle bundle);

        public abstract void IL1Iii(IiL iiL, Fragment fragment, Bundle bundle);

        public abstract void ILL(IiL iiL, Fragment fragment);

        public abstract void ILil(IiL iiL, Fragment fragment, Context context);

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public abstract void m676ILl(IiL iiL, Fragment fragment);

        public abstract void Ilil(IiL iiL, Fragment fragment);

        /* renamed from: I丨L, reason: contains not printable characters */
        public abstract void m677IL(IiL iiL, Fragment fragment);

        /* renamed from: I丨iL, reason: contains not printable characters */
        public abstract void m678IiL(IiL iiL, Fragment fragment, Bundle bundle);

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public abstract void m679Ll1(IiL iiL, Fragment fragment);

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public abstract void m680L11I(IiL iiL, Fragment fragment);

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public abstract void m681iILLL1(IiL iiL, Fragment fragment, Context context);

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public abstract void m682lIiI(IiL iiL, Fragment fragment, View view, Bundle bundle);

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract void m683lLi1LL(IiL iiL, Fragment fragment);

        /* renamed from: 丨il, reason: contains not printable characters */
        public abstract void m684il(IiL iiL, Fragment fragment, Bundle bundle);
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: ILil.ILL.IL1Iii.I丨iL$ILil */
    public interface ILil {
        void IL1Iii();
    }

    public abstract boolean I1I();

    public abstract ILL IL1Iii();

    public abstract void ILil(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public lLi1LL Ilil() {
        if (this.f2742ILil == null) {
            this.f2742ILil = f2741I1I;
        }
        return this.f2742ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public abstract Fragment mo671IL(String str);

    /* renamed from: I丨iL, reason: contains not printable characters */
    public abstract boolean mo672IiL();

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m673L11I(lLi1LL lli1ll) {
        this.f2742ILil = lli1ll;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo674iILLL1(int i, int i2);

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract List<Fragment> mo675lLi1LL();
}
