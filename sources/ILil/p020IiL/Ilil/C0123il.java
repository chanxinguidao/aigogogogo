package ILil.p020IiL.Ilil;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.Set;

/* compiled from: RemoteInput.java */
/* renamed from: ILil.I丨iL.Ilil.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123il {
    public static RemoteInput IL1Iii(C0123il c0123il) {
        return new RemoteInput.Builder(c0123il.m1392IiL()).setLabel(c0123il.m1393iILLL1()).setChoices(c0123il.Ilil()).setAllowFreeFormInput(c0123il.I1I()).addExtras(c0123il.m1394lLi1LL()).build();
    }

    public static RemoteInput[] ILil(C0123il[] c0123ilArr) {
        if (c0123ilArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[c0123ilArr.length];
        for (int i = 0; i < c0123ilArr.length; i++) {
            remoteInputArr[i] = IL1Iii(c0123ilArr[i]);
        }
        return remoteInputArr;
    }

    public boolean I1I() {
        throw null;
    }

    public CharSequence[] Ilil() {
        throw null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Set<String> m1391IL() {
        throw null;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public String m1392IiL() {
        throw null;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public CharSequence m1393iILLL1() {
        throw null;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Bundle m1394lLi1LL() {
        throw null;
    }
}
