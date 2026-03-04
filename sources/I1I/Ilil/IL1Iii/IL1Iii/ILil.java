package I1I.ILil.IL1Iii.IL1Iii;

import android.app.Application;
import android.content.Context;
import com.google.android.flexbox.BuildConfig;

/* compiled from: DeviceIdentifier.java */
/* loaded from: classes.dex */
public final class ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public static volatile String f2502I1I = null;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static volatile boolean f2503IL1Iii = false;

    /* renamed from: ILil, reason: collision with root package name */
    public static volatile String f2504ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static volatile String f176IL;

    @Deprecated
    public static String I1I() {
        if (f176IL == null) {
            synchronized (ILil.class) {
                if (f176IL == null) {
                    f176IL = IL1Iii.Lil();
                }
            }
        }
        if (f176IL == null) {
            f176IL = BuildConfig.FLAVOR;
        }
        return f176IL;
    }

    public static String IL1Iii(Context context) {
        if (f2502I1I == null) {
            synchronized (ILil.class) {
                if (f2502I1I == null) {
                    f2502I1I = IL1Iii.m380IL(context);
                }
            }
        }
        if (f2502I1I == null) {
            f2502I1I = BuildConfig.FLAVOR;
        }
        return f2502I1I;
    }

    public static String ILil(Context context) {
        if (f2504ILil == null) {
            synchronized (ILil.class) {
                if (f2504ILil == null) {
                    f2504ILil = IL1Iii.ILL(context);
                }
            }
        }
        if (f2504ILil == null) {
            f2504ILil = BuildConfig.FLAVOR;
        }
        return f2504ILil;
    }

    public static void Ilil(Application application, lLi1LL lli1ll) {
        m391lLi1LL(application, false, lli1ll);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m390IL(Application application) {
        Ilil(application, null);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m391lLi1LL(Application application, boolean z, lLi1LL lli1ll) {
        if (f2503IL1Iii || application == null) {
            return;
        }
        synchronized (ILil.class) {
            if (!f2503IL1Iii) {
                IL1Iii.LlLI1(application, z, lli1ll);
                f2503IL1Iii = true;
            }
        }
    }
}
