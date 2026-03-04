package ILil.p020IiL.p026lIiI;

import java.util.Objects;

/* compiled from: Preconditions.java */
/* renamed from: ILil.I丨iL.lIi丨I.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public final class L11I {
    public static int I1I(int i) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException();
    }

    public static void IL1Iii(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void ILil(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static <T> T Ilil(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static <T> T m1492IL(T t) {
        Objects.requireNonNull(t);
        return t;
    }
}
