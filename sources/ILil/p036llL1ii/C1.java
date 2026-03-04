package ILil.p036llL1ii;

import android.view.View;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* renamed from: ILil.ll丨L1ii.丨丨丨1丨, reason: invalid class name */
/* loaded from: classes.dex */
public class C1 {

    /* renamed from: ILil, reason: collision with root package name */
    public View f3582ILil;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Map<String, Object> f3581IL1Iii = new HashMap();

    /* renamed from: I1I, reason: collision with root package name */
    public final ArrayList<Transition> f3580I1I = new ArrayList<>();

    @Deprecated
    public C1() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1)) {
            return false;
        }
        C1 c1 = (C1) obj;
        return this.f3582ILil == c1.f3582ILil && this.f3581IL1Iii.equals(c1.f3581IL1Iii);
    }

    public int hashCode() {
        return (this.f3582ILil.hashCode() * 31) + this.f3581IL1Iii.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f3582ILil + "\n") + "    values:";
        for (String str2 : this.f3581IL1Iii.keySet()) {
            str = str + "    " + str2 + ": " + this.f3581IL1Iii.get(str2) + "\n";
        }
        return str;
    }

    public C1(View view) {
        this.f3582ILil = view;
    }
}
