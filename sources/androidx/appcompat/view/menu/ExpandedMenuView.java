package androidx.appcompat.view.menu;

import ILil.ILil.p015lIlii.llI;
import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.Lil;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements IiL.ILil, Lil, AdapterView.OnItemClickListener {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final int[] f1415IL = {R.attr.background, R.attr.divider};

    /* renamed from: I1I, reason: collision with root package name */
    public int f3915I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public IiL f3916ILil;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL.ILil
    public boolean IL1Iii(C0116il c0116il) {
        return this.f3916ILil.performItemAction(c0116il, 0);
    }

    public int getWindowAnimations() {
        return this.f3915I1I;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Lil
    public void initialize(IiL iiL) {
        this.f3916ILil = iiL;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        IL1Iii((C0116il) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        llI lliI11li1 = llI.I11li1(context, attributeSet, f1415IL, i, 0);
        if (lliI11li1.m1018lIlii(0)) {
            setBackgroundDrawable(lliI11li1.m1016iILLL1(0));
        }
        if (lliI11li1.m1018lIlii(1)) {
            setDivider(lliI11li1.m1016iILLL1(1));
        }
        lliI11li1.m1022lL();
    }
}
