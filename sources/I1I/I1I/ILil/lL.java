package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.graphics.Point;
import com.main.engine.RotateMgr;

/* compiled from: VirDispMonister.java */
/* loaded from: classes.dex */
public class lL {

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static lL f117iILLL1;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f2378IL1Iii = 0;

    /* renamed from: ILil, reason: collision with root package name */
    public int f2379ILil = 0;

    /* renamed from: I1I, reason: collision with root package name */
    public int f2377I1I = 0;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f118IL = 0;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2380Ilil = -1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil f119lLi1LL = null;

    /* compiled from: VirDispMonister.java */
    public class IL1Iii implements RotateMgr.IL1Iii {
        public IL1Iii() {
        }

        @Override // com.main.engine.RotateMgr.IL1Iii
        public void IL1Iii(int i) {
            lL.this.IL1Iii(i);
        }
    }

    /* compiled from: VirDispMonister.java */
    public interface ILil {
        void IL1Iii(int i, int i2, int i3, int i4, int i5);
    }

    public static lL I1I() {
        synchronized (lL.class) {
            if (f117iILLL1 == null) {
                f117iILLL1 = new lL();
            }
        }
        return f117iILLL1;
    }

    public synchronized void IL1Iii(int i) {
        ILil iLil = this.f119lLi1LL;
        if (iLil != null) {
            iLil.IL1Iii(this.f2378IL1Iii, this.f2379ILil, this.f2377I1I, this.f118IL, i);
        }
        this.f2380Ilil = i;
    }

    public int ILil() {
        return this.f2380Ilil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m197IL(ILil iLil) {
        if (iLil != null && this.f119lLi1LL == null) {
            this.f119lLi1LL = iLil;
            Point pointM350ILI = lIlii.m350ILI();
            this.f2377I1I = pointM350ILI.x;
            this.f118IL = pointM350ILI.y;
            Point pointILI1Ll = lIlii.ILI1Ll();
            this.f2378IL1Iii = pointILI1Ll.x;
            this.f2379ILil = pointILI1Ll.y;
            try {
                RotateMgr.m2708IL().Ilil(new IL1Iii());
            } catch (Exception unused) {
            }
        }
    }
}
