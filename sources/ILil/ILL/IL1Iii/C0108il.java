package ILil.ILL.IL1Iii;

import ILil.p034lIiI.lIlii;
import ILil.p034lIiI.llL1ii;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: FragmentManagerViewModel.java */
/* renamed from: ILil.ILL.IL1Iii.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0108il extends ILil.p034lIiI.LlLI1 {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final llL1ii.IL1Iii f351IiL = new IL1Iii();

    /* renamed from: Ilil, reason: collision with root package name */
    public final boolean f2803Ilil;

    /* renamed from: ILil, reason: collision with root package name */
    public final HashSet<Fragment> f2802ILil = new HashSet<>();

    /* renamed from: I1I, reason: collision with root package name */
    public final HashMap<String, C0108il> f2801I1I = new HashMap<>();

    /* renamed from: I丨L, reason: contains not printable characters */
    public final HashMap<String, lIlii> f352IL = new HashMap<>();

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f354lLi1LL = false;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f353iILLL1 = false;

    /* compiled from: FragmentManagerViewModel.java */
    /* renamed from: ILil.ILL.IL1Iii.丨il$IL1Iii */
    public static class IL1Iii implements llL1ii.IL1Iii {
        @Override // ILil.p034lIiI.llL1ii.IL1Iii
        public <T extends ILil.p034lIiI.LlLI1> T IL1Iii(Class<T> cls) {
            return new C0108il(true);
        }
    }

    public C0108il(boolean z) {
        this.f2803Ilil = z;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static C0108il m785iILLL1(lIlii lilii) {
        return (C0108il) new llL1ii(lilii, f351IiL).IL1Iii(C0108il.class);
    }

    @Override // ILil.p034lIiI.LlLI1
    public void I1I() {
        if (L11I.f320L1l) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f354lLi1LL = true;
    }

    public boolean ILL(Fragment fragment) {
        return this.f2802ILil.remove(fragment);
    }

    public void Ilil(Fragment fragment) {
        if (L11I.f320L1l) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        C0108il c0108il = this.f2801I1I.get(fragment.mWho);
        if (c0108il != null) {
            c0108il.I1I();
            this.f2801I1I.remove(fragment.mWho);
        }
        lIlii lilii = this.f352IL.get(fragment.mWho);
        if (lilii != null) {
            lilii.IL1Iii();
            this.f352IL.remove(fragment.mWho);
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m786IL(Fragment fragment) {
        return this.f2802ILil.add(fragment);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Collection<Fragment> m787IiL() {
        return this.f2802ILil;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m788Ll1(Fragment fragment) {
        if (this.f2802ILil.contains(fragment)) {
            return this.f2803Ilil ? this.f354lLi1LL : !this.f353iILLL1;
        }
        return true;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lIlii m789L11I(Fragment fragment) {
        lIlii lilii = this.f352IL.get(fragment.mWho);
        if (lilii != null) {
            return lilii;
        }
        lIlii lilii2 = new lIlii();
        this.f352IL.put(fragment.mWho, lilii2);
        return lilii2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0108il c0108il = (C0108il) obj;
        return this.f2802ILil.equals(c0108il.f2802ILil) && this.f2801I1I.equals(c0108il.f2801I1I) && this.f352IL.equals(c0108il.f352IL);
    }

    public int hashCode() {
        return (((this.f2802ILil.hashCode() * 31) + this.f2801I1I.hashCode()) * 31) + this.f352IL.hashCode();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public C0108il m790lLi1LL(Fragment fragment) {
        C0108il c0108il = this.f2801I1I.get(fragment.mWho);
        if (c0108il != null) {
            return c0108il;
        }
        C0108il c0108il2 = new C0108il(this.f2803Ilil);
        this.f2801I1I.put(fragment.mWho, c0108il2);
        return c0108il2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f2802ILil.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f2801I1I.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f352IL.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m791il() {
        return this.f354lLi1LL;
    }
}
