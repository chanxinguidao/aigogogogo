package ILil.Lil.p029IL;

import android.view.View;
import com.mysql.jdbc.MysqlErrorNumbers;

/* compiled from: ViewBoundsCheck.java */
/* renamed from: ILil.Lil.I丨L.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public class llL1ii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f3399IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public IL1Iii f3400ILil = new IL1Iii();

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: ILil.Lil.I丨L.ll丨L1ii$IL1Iii */
    public static class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3401I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3402IL1Iii = 0;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3403ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3404Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f858IL;

        public int I1I(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        public void IL1Iii(int i) {
            this.f3402IL1Iii = i | this.f3402IL1Iii;
        }

        public boolean ILil() {
            int i = this.f3402IL1Iii;
            if ((i & 7) != 0 && (i & (I1I(this.f858IL, this.f3403ILil) << 0)) == 0) {
                return false;
            }
            int i2 = this.f3402IL1Iii;
            if ((i2 & 112) != 0 && (i2 & (I1I(this.f858IL, this.f3401I1I) << 4)) == 0) {
                return false;
            }
            int i3 = this.f3402IL1Iii;
            if ((i3 & MysqlErrorNumbers.ER_CANT_EXECUTE_IN_READ_ONLY_TRANSACTION) != 0 && (i3 & (I1I(this.f3404Ilil, this.f3403ILil) << 8)) == 0) {
                return false;
            }
            int i4 = this.f3402IL1Iii;
            return (i4 & 28672) == 0 || (i4 & (I1I(this.f3404Ilil, this.f3401I1I) << 12)) != 0;
        }

        public void Ilil(int i, int i2, int i3, int i4) {
            this.f3403ILil = i;
            this.f3401I1I = i2;
            this.f858IL = i3;
            this.f3404Ilil = i4;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m1636IL() {
            this.f3402IL1Iii = 0;
        }
    }

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: ILil.Lil.I丨L.ll丨L1ii$ILil */
    public interface ILil {
        int I1I();

        View IL1Iii(int i);

        int ILil(View view);

        int Ilil(View view);

        /* renamed from: I丨L, reason: contains not printable characters */
        int mo1637IL();
    }

    public llL1ii(ILil iLil) {
        this.f3399IL1Iii = iLil;
    }

    public View IL1Iii(int i, int i2, int i3, int i4) {
        int iI1I = this.f3399IL1Iii.I1I();
        int iMo1637IL = this.f3399IL1Iii.mo1637IL();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewIL1Iii = this.f3399IL1Iii.IL1Iii(i);
            this.f3400ILil.Ilil(iI1I, iMo1637IL, this.f3399IL1Iii.ILil(viewIL1Iii), this.f3399IL1Iii.Ilil(viewIL1Iii));
            if (i3 != 0) {
                this.f3400ILil.m1636IL();
                this.f3400ILil.IL1Iii(i3);
                if (this.f3400ILil.ILil()) {
                    return viewIL1Iii;
                }
            }
            if (i4 != 0) {
                this.f3400ILil.m1636IL();
                this.f3400ILil.IL1Iii(i4);
                if (this.f3400ILil.ILil()) {
                    view = viewIL1Iii;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean ILil(View view, int i) {
        this.f3400ILil.Ilil(this.f3399IL1Iii.I1I(), this.f3399IL1Iii.mo1637IL(), this.f3399IL1Iii.ILil(view), this.f3399IL1Iii.Ilil(view));
        if (i == 0) {
            return false;
        }
        this.f3400ILil.m1636IL();
        this.f3400ILil.IL1Iii(i);
        return this.f3400ILil.ILil();
    }
}
