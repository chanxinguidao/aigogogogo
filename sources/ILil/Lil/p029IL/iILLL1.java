package ILil.Lil.p029IL;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LayoutState.java */
/* renamed from: ILil.Lil.I丨L.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3388I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3390ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3391Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f852IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f853IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f854L11I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f3389IL1Iii = true;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f856lLi1LL = 0;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f855iILLL1 = 0;

    public boolean IL1Iii(RecyclerView.C1 c1) {
        int i = this.f3388I1I;
        return i >= 0 && i < c1.ILil();
    }

    public View ILil(RecyclerView.lL lLVar) {
        View viewLil = lLVar.Lil(this.f3388I1I);
        this.f3388I1I += this.f852IL;
        return viewLil;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3390ILil + ", mCurrentPosition=" + this.f3388I1I + ", mItemDirection=" + this.f852IL + ", mLayoutDirection=" + this.f3391Ilil + ", mStartLine=" + this.f856lLi1LL + ", mEndLine=" + this.f855iILLL1 + '}';
    }
}
