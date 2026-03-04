package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import I1I.Ilil.Ilil.IL1Iii.iILLL1;
import android.accessibilityservice.AccessibilityService;
import android.content.Context;

/* compiled from: LocalAccessibilityBridge.java */
/* renamed from: I1I.I1I.ILil.L丨1l, reason: invalid class name */
/* loaded from: classes.dex */
public class L1l extends I1I.Ilil.Ilil.ILil.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public I1I.Ilil.Ilil.IL1Iii.I1I f2275I1I;

    /* renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii f48IL;

    /* compiled from: LocalAccessibilityBridge.java */
    /* renamed from: I1I.I1I.ILil.L丨1l$IL1Iii */
    public interface IL1Iii {
        void IL1Iii();
    }

    public L1l(Context context) {
        this.f2275I1I = new I1I.Ilil.Ilil.IL1Iii.I1I(context.getPackageManager());
        new iILLL1(context);
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    public void IL1Iii() {
        IL1Iii iL1Iii = this.f48IL;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii();
        }
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    public I1I.Ilil.Ilil.IL1Iii.I1I ILil() {
        return this.f2275I1I;
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    /* renamed from: I丨L */
    public AccessibilityService mo18IL() {
        return lIlii.m313LlLLL();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m92IiL(IL1Iii iL1Iii) {
        this.f48IL = iL1Iii;
    }
}
