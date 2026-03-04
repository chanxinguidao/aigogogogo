package p043lLi1LL.ILil.IL1Iii;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p043lLi1LL.ILil.IL1Iii.IiL;
import p043lLi1LL.ILil.IL1Iii.L11I;
import p043lLi1LL.ILil.IL1Iii.iIi1.IL1Iii;
import p043lLi1LL.ILil.IL1Iii.iIlLiL.ILil;

/* compiled from: EventBusBuilder.java */
/* renamed from: l丨Li1LL.ILil.IL1Iii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static final ExecutorService f2154lIiI = Executors.newCachedThreadPool();
    public IiL ILL;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4664Ilil;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f2156IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public L11I f2157Ll1;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f2159iILLL1;

    /* renamed from: 丨il, reason: contains not printable characters */
    public List<ILil> f2161il;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f4662IL1Iii = true;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f4663ILil = true;

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4661I1I = true;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f2155IL = true;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f2160lLi1LL = true;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ExecutorService f2158L11I = f2154lIiI;

    public static Object IL1Iii() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public L11I I1I() {
        Object objIL1Iii;
        L11I l11i = this.f2157Ll1;
        if (l11i != null) {
            return l11i;
        }
        if (!IL1Iii.I1I() || (objIL1Iii = IL1Iii()) == null) {
            return null;
        }
        return new L11I.IL1Iii((Looper) objIL1Iii);
    }

    public IiL ILil() {
        IiL iiL = this.ILL;
        return iiL != null ? iiL : IiL.IL1Iii.IL1Iii();
    }
}
