package I1I.I1I.ILil;

import I1I.I1I.ILil.L1l;
import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;
import okhttp3.internal.http2.Settings;

/* compiled from: RemoteAccessibilityBridge.java */
/* renamed from: I1I.I1I.ILil.IIi丨丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class IIiI extends I1I.Ilil.Ilil.ILil.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public L1l.IL1Iii f2199I1I;

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    public AccessibilityNodeInfo I1I() {
        if (iILilI.I1I().m179lLi1LL()) {
            return iILilI.I1I().m176IL();
        }
        return null;
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    public void IL1Iii() {
        L1l.IL1Iii iL1Iii = this.f2199I1I;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii();
        }
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    public I1I.Ilil.Ilil.IL1Iii.I1I ILil() {
        return null;
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    /* renamed from: I丨L, reason: contains not printable characters */
    public AccessibilityService mo18IL() {
        return null;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m19IiL(L1l.IL1Iii iL1Iii) {
        this.f2199I1I = iL1Iii;
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public List<AccessibilityNodeInfo> mo20iILLL1() {
        if (iILilI.I1I().m179lLi1LL()) {
            return iILilI.I1I().m177IiL();
        }
        return null;
    }

    @Override // I1I.Ilil.Ilil.ILil.IL1Iii
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int mo21lLi1LL(int i) {
        if (i < 0) {
            return 0;
        }
        try {
            if ((((-65536) & i) >> 16) == 1) {
                this.f2638IL1Iii = true;
            } else {
                this.f2638IL1Iii = false;
            }
            int i2 = i & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            iILilI iililiI1I = iILilI.I1I();
            if (iililiI1I != null) {
                return iililiI1I.m178iILLL1(i2);
            }
        } catch (Exception unused) {
        }
        return 0;
    }
}
