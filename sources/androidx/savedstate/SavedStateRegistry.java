package androidx.savedstate;

import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.lLi1LL;
import android.annotation.SuppressLint;
import android.os.Bundle;
import java.util.Map;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4235I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ILil.I1I.IL1Iii.ILil.ILil<String, ILil> f4236IL1Iii = new ILil.I1I.IL1Iii.ILil.ILil<>();

    /* renamed from: ILil, reason: collision with root package name */
    public Bundle f4237ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f1837IL;

    public interface IL1Iii {
        void IL1Iii(ILil.LlLI1.ILil iLil);
    }

    public interface ILil {
        Bundle IL1Iii();
    }

    public void I1I(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f4237ILil;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        ILil.I1I.IL1Iii.ILil.ILil<String, ILil>.IL ilM621IL = this.f4236IL1Iii.m621IL();
        while (ilM621IL.hasNext()) {
            Map.Entry next = ilM621IL.next();
            bundle2.putBundle((String) next.getKey(), ((ILil) next.getValue()).IL1Iii());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public Bundle IL1Iii(String str) {
        if (!this.f4235I1I) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f4237ILil;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f4237ILil.remove(str);
        if (this.f4237ILil.isEmpty()) {
            this.f4237ILil = null;
        }
        return bundle2;
    }

    public void ILil(IL il, Bundle bundle) {
        if (this.f4235I1I) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            this.f4237ILil = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        il.IL1Iii(new lLi1LL() { // from class: androidx.savedstate.SavedStateRegistry.1
            @Override // ILil.p034lIiI.lLi1LL
            public void I1I(IiL iiL, IL.IL1Iii iL1Iii) {
                if (iL1Iii == IL.IL1Iii.ON_START) {
                    SavedStateRegistry.this.f1837IL = true;
                } else if (iL1Iii == IL.IL1Iii.ON_STOP) {
                    SavedStateRegistry.this.f1837IL = false;
                }
            }
        });
        this.f4235I1I = true;
    }
}
