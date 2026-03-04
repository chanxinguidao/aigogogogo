package ILil.ILil.p016llL1ii;

import ILil.p020IiL.p021ILl.C1;
import ILil.p020IiL.p021ILl.l;
import ILil.p020IiL.p021ILl.llliI;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ViewPropertyAnimatorCompatSet.java */
/* renamed from: ILil.ILil.ll丨L1ii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I {

    /* renamed from: I1I, reason: collision with root package name */
    public Interpolator f3044I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f3047Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public l f630IL;

    /* renamed from: ILil, reason: collision with root package name */
    public long f3046ILil = -1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final C1 f631lLi1LL = new IL1Iii();

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ArrayList<llliI> f3045IL1Iii = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* renamed from: ILil.ILil.ll丨L1ii.L丨1丨1丨I$IL1Iii */
    public class IL1Iii extends C1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3049IL1Iii = false;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3050ILil = 0;

        public IL1Iii() {
        }

        @Override // ILil.p020IiL.p021ILl.C1, ILil.p020IiL.p021ILl.l
        public void I1I(View view) {
            if (this.f3049IL1Iii) {
                return;
            }
            this.f3049IL1Iii = true;
            l lVar = L11I.this.f630IL;
            if (lVar != null) {
                lVar.I1I(null);
            }
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            int i = this.f3050ILil + 1;
            this.f3050ILil = i;
            if (i == L11I.this.f3045IL1Iii.size()) {
                l lVar = L11I.this.f630IL;
                if (lVar != null) {
                    lVar.ILil(null);
                }
                m1118IL();
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m1118IL() {
            this.f3050ILil = 0;
            this.f3049IL1Iii = false;
            L11I.this.ILil();
        }
    }

    public L11I I1I(llliI lllii) {
        if (!this.f3047Ilil) {
            this.f3045IL1Iii.add(lllii);
        }
        return this;
    }

    public void IL1Iii() {
        if (this.f3047Ilil) {
            Iterator<llliI> it = this.f3045IL1Iii.iterator();
            while (it.hasNext()) {
                it.next().ILil();
            }
            this.f3047Ilil = false;
        }
    }

    public void ILil() {
        this.f3047Ilil = false;
    }

    public L11I Ilil(long j) {
        if (!this.f3047Ilil) {
            this.f3046ILil = j;
        }
        return this;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public L11I m1114IL(llliI lllii, llliI lllii2) {
        this.f3045IL1Iii.add(lllii);
        lllii2.m1356IiL(lllii.I1I());
        this.f3045IL1Iii.add(lllii2);
        return this;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1115IiL() {
        if (this.f3047Ilil) {
            return;
        }
        Iterator<llliI> it = this.f3045IL1Iii.iterator();
        while (it.hasNext()) {
            llliI next = it.next();
            long j = this.f3046ILil;
            if (j >= 0) {
                next.m1355IL(j);
            }
            Interpolator interpolator = this.f3044I1I;
            if (interpolator != null) {
                next.Ilil(interpolator);
            }
            if (this.f630IL != null) {
                next.m1359lLi1LL(this.f631lLi1LL);
            }
            next.m1360il();
        }
        this.f3047Ilil = true;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public L11I m1116iILLL1(l lVar) {
        if (!this.f3047Ilil) {
            this.f630IL = lVar;
        }
        return this;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I m1117lLi1LL(Interpolator interpolator) {
        if (!this.f3047Ilil) {
            this.f3044I1I = interpolator;
        }
        return this;
    }
}
