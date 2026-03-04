package ILil.iIlLiL.IL1Iii;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: PagerAdapter.java */
/* loaded from: classes.dex */
public abstract class IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final DataSetObservable f3433IL1Iii = new DataSetObservable();

    /* renamed from: ILil, reason: collision with root package name */
    public DataSetObserver f3434ILil;

    public void I11li1(DataSetObserver dataSetObserver) {
        this.f3433IL1Iii.unregisterObserver(dataSetObserver);
    }

    @Deprecated
    public void I1I(View view) {
    }

    @Deprecated
    public void IL1Iii(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public abstract boolean ILL(View view, Object obj);

    public void ILil(ViewGroup viewGroup, int i, Object obj) {
        IL1Iii(viewGroup, i, obj);
        throw null;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1678ILl(Parcelable parcelable, ClassLoader classLoader) {
    }

    public abstract int Ilil();

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1679IL(ViewGroup viewGroup) {
        I1I(viewGroup);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public float m1680IiL(int i) {
        return 1.0f;
    }

    public Parcelable Lil() {
        return null;
    }

    @Deprecated
    public void LlLI1(View view, int i, Object obj) {
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1681Ll1() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f3434ILil;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f3433IL1Iii.notifyChanged();
    }

    @Deprecated
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object m1682L11I(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void iIi1(View view) {
    }

    public void iIlLiL(ViewGroup viewGroup) {
        iIi1(viewGroup);
    }

    /* renamed from: iI丨LLL1 */
    public CharSequence mo457iILLL1(int i) {
        return null;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m1683lIiI(DataSetObserver dataSetObserver) {
        this.f3433IL1Iii.registerObserver(dataSetObserver);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m1684lIlii(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f3434ILil = dataSetObserver;
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1685llL1ii(ViewGroup viewGroup, int i, Object obj) {
        LlLI1(viewGroup, i, obj);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1686lLi1LL(Object obj) {
        return -1;
    }

    /* renamed from: 丨il */
    public Object mo458il(ViewGroup viewGroup, int i) {
        m1682L11I(viewGroup, i);
        throw null;
    }
}
