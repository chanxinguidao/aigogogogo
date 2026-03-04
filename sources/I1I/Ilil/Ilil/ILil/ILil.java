package I1I.Ilil.Ilil.ILil;

import android.os.Bundle;

/* compiled from: ActionArgument.java */
/* loaded from: classes.dex */
public abstract class ILil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f2640IL1Iii;

    /* compiled from: ActionArgument.java */
    public static class I1I extends ILil {

        /* renamed from: ILil, reason: collision with root package name */
        public final float f2641ILil;

        public I1I(String str, float f) {
            super(str);
            this.f2641ILil = f;
        }

        @Override // I1I.Ilil.Ilil.ILil.ILil
        public void IL1Iii(Bundle bundle) {
            bundle.putFloat(this.f2640IL1Iii, this.f2641ILil);
        }
    }

    /* compiled from: ActionArgument.java */
    /* renamed from: I1I.Ilil.Ilil.ILil.ILil$ILil, reason: collision with other inner class name */
    public static class C0022ILil extends ILil {

        /* renamed from: ILil, reason: collision with root package name */
        public final CharSequence f2642ILil;

        public C0022ILil(String str, CharSequence charSequence) {
            super(str);
            this.f2642ILil = charSequence;
        }

        @Override // I1I.Ilil.Ilil.ILil.ILil
        public void IL1Iii(Bundle bundle) {
            bundle.putCharSequence(this.f2640IL1Iii, this.f2642ILil);
        }
    }

    /* compiled from: ActionArgument.java */
    /* renamed from: I1I.Ilil.Ilil.ILil.ILil$I丨L, reason: invalid class name */
    public static class IL extends ILil {

        /* renamed from: ILil, reason: collision with root package name */
        public final int f2643ILil;

        public IL(String str, int i) {
            super(str);
            this.f2643ILil = i;
        }

        @Override // I1I.Ilil.Ilil.ILil.ILil
        public void IL1Iii(Bundle bundle) {
            bundle.putInt(this.f2640IL1Iii, this.f2643ILil);
        }
    }

    public abstract void IL1Iii(Bundle bundle);

    public ILil(String str) {
        this.f2640IL1Iii = str;
    }
}
