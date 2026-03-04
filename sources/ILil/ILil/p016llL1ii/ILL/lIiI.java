package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.IL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.p020IiL.p021ILl.I1I;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* compiled from: MenuPopupHelper.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI {

    /* renamed from: I1I, reason: collision with root package name */
    public final boolean f3008I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f3009IL1Iii;
    public PopupWindow.OnDismissListener ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final IiL f3010ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f3011Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f565IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f566IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final PopupWindow.OnDismissListener f567Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public InterfaceC0115ILl.IL1Iii f568L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f569iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public View f570lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public Ll1 f571il;

    /* compiled from: MenuPopupHelper.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.lIi丨I$IL1Iii */
    public class IL1Iii implements PopupWindow.OnDismissListener {
        public IL1Iii() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            lIiI.this.Ilil();
        }
    }

    public lIiI(Context context, IiL iiL, View view, boolean z, int i) {
        this(context, iiL, view, z, i, 0);
    }

    public Ll1 I1I() {
        if (this.f571il == null) {
            this.f571il = IL1Iii();
        }
        return this.f571il;
    }

    public final Ll1 IL1Iii() {
        Display defaultDisplay = ((WindowManager) this.f3009IL1Iii.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        Ll1 il = Math.min(point.x, point.y) >= this.f3009IL1Iii.getResources().getDimensionPixelSize(IL.abc_cascading_menus_min_smallest_width) ? new IL(this.f3009IL1Iii, this.f570lLi1LL, this.f565IL, this.f3011Ilil, this.f3008I1I) : new lIlii(this.f3009IL1Iii, this.f3010ILil, this.f570lLi1LL, this.f565IL, this.f3011Ilil, this.f3008I1I);
        il.ILil(this.f3010ILil);
        il.mo1066Ll1(this.f567Ll1);
        il.mo1071lLi1LL(this.f570lLi1LL);
        il.setCallback(this.f568L11I);
        il.mo1067L11I(this.f566IiL);
        il.mo1072il(this.f569iILLL1);
        return il;
    }

    public void ILL() {
        if (!m1083lIiI()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public void ILil() {
        if (m1078IL()) {
            this.f571il.dismiss();
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m1077ILl(int i, int i2) {
        if (m1078IL()) {
            return true;
        }
        if (this.f570lLi1LL == null) {
            return false;
        }
        m1080Ll1(i, i2, true, true);
        return true;
    }

    public void Ilil() {
        this.f571il = null;
        PopupWindow.OnDismissListener onDismissListener = this.ILL;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1078IL() {
        Ll1 ll1 = this.f571il;
        return ll1 != null && ll1.IL1Iii();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1079IiL(int i) {
        this.f569iILLL1 = i;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1080Ll1(int i, int i2, boolean z, boolean z2) {
        Ll1 ll1I1I = I1I();
        ll1I1I.mo1068lIiI(z2);
        if (z) {
            if ((I1I.ILil(this.f569iILLL1, iIlLiL.m1330l(this.f570lLi1LL)) & 7) == 5) {
                i -= this.f570lLi1LL.getWidth();
            }
            ll1I1I.ILL(i);
            ll1I1I.mo1064ILl(i2);
            int i3 = (int) ((this.f3009IL1Iii.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            ll1I1I.m1075iILLL1(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        ll1I1I.show();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1081L11I(PopupWindow.OnDismissListener onDismissListener) {
        this.ILL = onDismissListener;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1082iILLL1(boolean z) {
        this.f566IiL = z;
        Ll1 ll1 = this.f571il;
        if (ll1 != null) {
            ll1.mo1067L11I(z);
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m1083lIiI() {
        if (m1078IL()) {
            return true;
        }
        if (this.f570lLi1LL == null) {
            return false;
        }
        m1080Ll1(0, 0, false, false);
        return true;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1084lLi1LL(View view) {
        this.f570lLi1LL = view;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1085il(InterfaceC0115ILl.IL1Iii iL1Iii) {
        this.f568L11I = iL1Iii;
        Ll1 ll1 = this.f571il;
        if (ll1 != null) {
            ll1.setCallback(iL1Iii);
        }
    }

    public lIiI(Context context, IiL iiL, View view, boolean z, int i, int i2) {
        this.f569iILLL1 = 8388611;
        this.f567Ll1 = new IL1Iii();
        this.f3009IL1Iii = context;
        this.f3010ILil = iiL;
        this.f570lLi1LL = view;
        this.f3008I1I = z;
        this.f565IL = i;
        this.f3011Ilil = i2;
    }
}
