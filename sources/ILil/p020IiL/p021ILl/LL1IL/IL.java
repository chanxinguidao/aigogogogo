package ILil.p020IiL.p021ILl.LL1IL;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AccessibilityNodeProviderCompat.java */
/* renamed from: ILil.I丨iL.IL丨丨l.LL1IL.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object f3160IL1Iii;

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: ILil.I丨iL.IL丨丨l.LL1IL.I丨L$IL1Iii */
    public static class IL1Iii extends AccessibilityNodeProvider {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final IL f3161IL1Iii;

        public IL1Iii(IL il) {
            this.f3161IL1Iii = il;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            I1I i1iIL1Iii = this.f3161IL1Iii.IL1Iii(i);
            if (i1iIL1Iii == null) {
                return null;
            }
            return i1iIL1Iii.m12731iIl();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<I1I> listILil = this.f3161IL1Iii.ILil(str, i);
            if (listILil == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listILil.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listILil.get(i2).m12731iIl());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f3161IL1Iii.Ilil(i, i2, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: ILil.I丨iL.IL丨丨l.LL1IL.I丨L$ILil */
    public static class ILil extends IL1Iii {
        public ILil(IL il) {
            super(il);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            I1I I1I2 = this.f3161IL1Iii.I1I(i);
            if (I1I2 == null) {
                return null;
            }
            return I1I2.m12731iIl();
        }
    }

    public IL() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            this.f3160IL1Iii = new ILil(this);
        } else if (i >= 16) {
            this.f3160IL1Iii = new IL1Iii(this);
        } else {
            this.f3160IL1Iii = null;
        }
    }

    public I1I I1I(int i) {
        return null;
    }

    public I1I IL1Iii(int i) {
        return null;
    }

    public List<I1I> ILil(String str, int i) {
        return null;
    }

    public boolean Ilil(int i, int i2, Bundle bundle) {
        return false;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Object m1283IL() {
        return this.f3160IL1Iii;
    }

    public IL(Object obj) {
        this.f3160IL1Iii = obj;
    }
}
