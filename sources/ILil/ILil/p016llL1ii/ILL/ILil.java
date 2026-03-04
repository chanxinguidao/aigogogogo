package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.ILil.p016llL1ii.ILL.Lil;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: BaseMenuPresenter.java */
/* loaded from: classes.dex */
public abstract class ILil implements InterfaceC0115ILl {

    /* renamed from: I1I, reason: collision with root package name */
    public Context f2986I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public Context f2987ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public LayoutInflater f2988Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public IiL f537IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f538IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Lil f539L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f540iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public InterfaceC0115ILl.IL1Iii f541lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f542il;

    public ILil(Context context, int i, int i2) {
        this.f2987ILil = context;
        this.f2988Ilil = LayoutInflater.from(context);
        this.f540iILLL1 = i;
        this.f538IiL = i2;
    }

    public abstract void I1I(C0116il c0116il, Lil.IL1Iii iL1Iii);

    public void ILil(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f539L11I).addView(view, i);
    }

    public boolean Ilil(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Lil.IL1Iii m1058IL(ViewGroup viewGroup) {
        return (Lil.IL1Iii) this.f2988Ilil.inflate(this.f538IiL, viewGroup, false);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Lil mo1059IiL(ViewGroup viewGroup) {
        if (this.f539L11I == null) {
            Lil lil = (Lil) this.f2988Ilil.inflate(this.f540iILLL1, viewGroup, false);
            this.f539L11I = lil;
            lil.initialize(this.f537IL);
            updateMenuView(true);
        }
        return this.f539L11I;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1060L11I(int i) {
        this.f542il = i;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean collapseItemActionView(IiL iiL, C0116il c0116il) {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean expandItemActionView(IiL iiL, C0116il c0116il) {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public int getId() {
        return this.f542il;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public View mo1061iILLL1(C0116il c0116il, View view, ViewGroup viewGroup) {
        Lil.IL1Iii iL1IiiM1058IL = view instanceof Lil.IL1Iii ? (Lil.IL1Iii) view : m1058IL(viewGroup);
        I1I(c0116il, iL1IiiM1058IL);
        return (View) iL1IiiM1058IL;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void initForMenu(Context context, IiL iiL) {
        this.f2986I1I = context;
        LayoutInflater.from(context);
        this.f537IL = iiL;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public InterfaceC0115ILl.IL1Iii m1062lLi1LL() {
        return this.f541lLi1LL;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onCloseMenu(IiL iiL, boolean z) {
        InterfaceC0115ILl.IL1Iii iL1Iii = this.f541lLi1LL;
        if (iL1Iii != null) {
            iL1Iii.onCloseMenu(iiL, z);
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean onSubMenuSelected(iIi1 iii1) {
        InterfaceC0115ILl.IL1Iii iL1Iii = this.f541lLi1LL;
        if (iL1Iii != null) {
            return iL1Iii.IL1Iii(iii1);
        }
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void setCallback(InterfaceC0115ILl.IL1Iii iL1Iii) {
        this.f541lLi1LL = iL1Iii;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void updateMenuView(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f539L11I;
        if (viewGroup == null) {
            return;
        }
        IiL iiL = this.f537IL;
        int i = 0;
        if (iiL != null) {
            iiL.flagActionItems();
            ArrayList<C0116il> visibleItems = this.f537IL.getVisibleItems();
            int size = visibleItems.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0116il c0116il = visibleItems.get(i3);
                if (mo1063il(i2, c0116il)) {
                    View childAt = viewGroup.getChildAt(i2);
                    C0116il itemData = childAt instanceof Lil.IL1Iii ? ((Lil.IL1Iii) childAt).getItemData() : null;
                    View viewMo1061iILLL1 = mo1061iILLL1(c0116il, childAt, viewGroup);
                    if (c0116il != itemData) {
                        viewMo1061iILLL1.setPressed(false);
                        viewMo1061iILLL1.jumpDrawablesToCurrentState();
                    }
                    if (viewMo1061iILLL1 != childAt) {
                        ILil(viewMo1061iILLL1, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!Ilil(viewGroup, i)) {
                i++;
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public abstract boolean mo1063il(int i, C0116il c0116il);
}
