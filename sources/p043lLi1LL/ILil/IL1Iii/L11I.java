package p043lLi1LL.ILil.IL1Iii;

import android.os.Looper;

/* compiled from: MainThreadSupport.java */
/* renamed from: l丨Li1LL.ILil.IL1Iii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public interface L11I {

    /* compiled from: MainThreadSupport.java */
    /* renamed from: l丨Li1LL.ILil.IL1Iii.L丨1丨1丨I$IL1Iii */
    public static class IL1Iii implements L11I {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Looper f4674IL1Iii;

        public IL1Iii(Looper looper) {
            this.f4674IL1Iii = looper;
        }

        @Override // p043lLi1LL.ILil.IL1Iii.L11I
        public lIiI IL1Iii(I1I i1i) {
            return new iILLL1(i1i, this.f4674IL1Iii, 10);
        }

        @Override // p043lLi1LL.ILil.IL1Iii.L11I
        public boolean ILil() {
            return this.f4674IL1Iii == Looper.myLooper();
        }
    }

    lIiI IL1Iii(I1I i1i);

    boolean ILil();
}
