package ILil.I11li1.I1I;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* compiled from: CompositeOnPageChangeCallback.java */
/* loaded from: classes.dex */
public final class ILil extends ViewPager2.AbstractC0158il {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final List<ViewPager2.AbstractC0158il> f2696IL1Iii;

    public ILil(int i) {
        this.f2696IL1Iii = new ArrayList(i);
    }

    public final void I1I(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    public void IL1Iii(ViewPager2.AbstractC0158il abstractC0158il) {
        this.f2696IL1Iii.add(abstractC0158il);
    }

    public void ILil(ViewPager2.AbstractC0158il abstractC0158il) {
        this.f2696IL1Iii.remove(abstractC0158il);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0158il
    public void onPageScrollStateChanged(int i) {
        try {
            Iterator<ViewPager2.AbstractC0158il> it = this.f2696IL1Iii.iterator();
            while (it.hasNext()) {
                it.next().onPageScrollStateChanged(i);
            }
        } catch (ConcurrentModificationException e) {
            I1I(e);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0158il
    public void onPageScrolled(int i, float f, int i2) {
        try {
            Iterator<ViewPager2.AbstractC0158il> it = this.f2696IL1Iii.iterator();
            while (it.hasNext()) {
                it.next().onPageScrolled(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            I1I(e);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0158il
    public void onPageSelected(int i) {
        try {
            Iterator<ViewPager2.AbstractC0158il> it = this.f2696IL1Iii.iterator();
            while (it.hasNext()) {
                it.next().onPageSelected(i);
            }
        } catch (ConcurrentModificationException e) {
            I1I(e);
            throw null;
        }
    }
}
