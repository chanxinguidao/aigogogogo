package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.IL;
import ILil.ILil.IiL;
import ILil.ILil.p015lIlii.lL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;

/* compiled from: StandardMenuPopup.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIlii extends Ll1 implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC0115ILl, View.OnKeyListener {
    public static final int I11L = IiL.abc_popup_menu_item_layout;

    /* renamed from: I1I, reason: collision with root package name */
    public final Context f3013I1I;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public View f572ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final iILLL1 f3014Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final IiL f573IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final int f574IiL;
    public View Lil;
    public InterfaceC0115ILl.IL1Iii LlLI1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f576L11I;
    public boolean iIi1;
    public int iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f577iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f578lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f579lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public ViewTreeObserver f580llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f581lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final lL f582il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f583lL;
    public final ViewTreeObserver.OnGlobalLayoutListener ILL = new IL1Iii();

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final View.OnAttachStateChangeListener f575Ll1 = new ILil();
    public int I11li1 = 0;

    /* compiled from: StandardMenuPopup.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.lI丨lii$IL1Iii */
    public class IL1Iii implements ViewTreeObserver.OnGlobalLayoutListener {
        public IL1Iii() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (!lIlii.this.IL1Iii() || lIlii.this.f582il.m2318lL()) {
                return;
            }
            View view = lIlii.this.Lil;
            if (view == null || !view.isShown()) {
                lIlii.this.dismiss();
            } else {
                lIlii.this.f582il.show();
            }
        }
    }

    /* compiled from: StandardMenuPopup.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.lI丨lii$ILil */
    public class ILil implements View.OnAttachStateChangeListener {
        public ILil() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = lIlii.this.f580llL1ii;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lIlii.this.f580llL1ii = view.getViewTreeObserver();
                }
                lIlii lilii = lIlii.this;
                lilii.f580llL1ii.removeGlobalOnLayoutListener(lilii.ILL);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public lIlii(Context context, IiL iiL, View view, int i, int i2, boolean z) {
        this.f3013I1I = context;
        this.f573IL = iiL;
        this.f581lLi1LL = z;
        this.f3014Ilil = new iILLL1(iiL, LayoutInflater.from(context), z, I11L);
        this.f574IiL = i;
        this.f576L11I = i2;
        Resources resources = context.getResources();
        this.f577iILLL1 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(IL.abc_config_prefDialogWidth));
        this.f572ILl = view;
        this.f582il = new lL(context, null, i, i2);
        iiL.addMenuPresenter(this, context);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public boolean IL1Iii() {
        return !this.f579lIlii && this.f582il.IL1Iii();
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    public void ILL(int i) {
        this.f582il.m2307IL(i);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    public void ILil(IiL iiL) {
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: IL丨丨l */
    public void mo1064ILl(int i) {
        this.f582il.m2317il(i);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    /* renamed from: I丨iL */
    public ListView mo1065IiL() {
        return this.f582il.mo1065IiL();
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: Ll丨1 */
    public void mo1066Ll1(PopupWindow.OnDismissListener onDismissListener) {
        this.f578lIiI = onDismissListener;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: L丨1丨1丨I */
    public void mo1067L11I(boolean z) {
        this.f3014Ilil.m1076IL(z);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public void dismiss() {
        if (IL1Iii()) {
            this.f582il.dismiss();
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean flagActionItems() {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: lIi丨I */
    public void mo1068lIiI(boolean z) {
        this.f583lL = z;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m1086llL1ii() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view;
        if (IL1Iii()) {
            return true;
        }
        if (this.f579lIlii || (view = this.f572ILl) == null) {
            return false;
        }
        this.Lil = view;
        this.f582il.m2321LLlI1(this);
        this.f582il.m2320(this);
        this.f582il.m2308L111(true);
        View view2 = this.Lil;
        boolean z = this.f580llL1ii == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f580llL1ii = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.ILL);
        }
        view2.addOnAttachStateChangeListener(this.f575Ll1);
        this.f582il.llliI(view2);
        this.f582il.m2310LlLLL(this.I11li1);
        if (!this.iIi1) {
            this.iIlLiL = Ll1.Ilil(this.f3014Ilil, null, this.f3013I1I, this.f577iILLL1);
            this.iIi1 = true;
        }
        this.f582il.m23221(this.iIlLiL);
        this.f582il.LL1IL(2);
        this.f582il.m2314lIII(m1074IL());
        this.f582il.show();
        ListView listViewMo1065IiL = this.f582il.mo1065IiL();
        listViewMo1065IiL.setOnKeyListener(this);
        if (this.f583lL && this.f573IL.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f3013I1I).inflate(IiL.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo1065IiL, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f573IL.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            listViewMo1065IiL.addHeaderView(frameLayout, null, false);
        }
        this.f582il.mo2295ILl(this.f3014Ilil);
        this.f582il.show();
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: l丨Li1LL */
    public void mo1071lLi1LL(View view) {
        this.f572ILl = view;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onCloseMenu(IiL iiL, boolean z) {
        if (iiL != this.f573IL) {
            return;
        }
        dismiss();
        InterfaceC0115ILl.IL1Iii iL1Iii = this.LlLI1;
        if (iL1Iii != null) {
            iL1Iii.onCloseMenu(iiL, z);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f579lIlii = true;
        this.f573IL.close();
        ViewTreeObserver viewTreeObserver = this.f580llL1ii;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f580llL1ii = this.Lil.getViewTreeObserver();
            }
            this.f580llL1ii.removeGlobalOnLayoutListener(this.ILL);
            this.f580llL1ii = null;
        }
        this.Lil.removeOnAttachStateChangeListener(this.f575Ll1);
        PopupWindow.OnDismissListener onDismissListener = this.f578lIiI;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean onSubMenuSelected(iIi1 iii1) {
        if (iii1.hasVisibleItems()) {
            lIiI liii = new lIiI(this.f3013I1I, iii1, this.Lil, this.f581lLi1LL, this.f574IiL, this.f576L11I);
            liii.m1085il(this.LlLI1);
            liii.m1082iILLL1(Ll1.Lil(iii1));
            liii.m1081L11I(this.f578lIiI);
            this.f578lIiI = null;
            this.f573IL.close(false);
            int iILil = this.f582il.ILil();
            int iM2313lIiI = this.f582il.m2313lIiI();
            if ((Gravity.getAbsoluteGravity(this.I11li1, iIlLiL.m1330l(this.f572ILl)) & 7) == 5) {
                iILil += this.f572ILl.getWidth();
            }
            if (liii.m1077ILl(iILil, iM2313lIiI)) {
                InterfaceC0115ILl.IL1Iii iL1Iii = this.LlLI1;
                if (iL1Iii == null) {
                    return true;
                }
                iL1Iii.IL1Iii(iii1);
                return true;
            }
        }
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void setCallback(InterfaceC0115ILl.IL1Iii iL1Iii) {
        this.LlLI1 = iL1Iii;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public void show() {
        if (!m1086llL1ii()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void updateMenuView(boolean z) {
        this.iIi1 = false;
        iILLL1 iilll1 = this.f3014Ilil;
        if (iilll1 != null) {
            iilll1.notifyDataSetChanged();
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: 丨il */
    public void mo1072il(int i) {
        this.I11li1 = i;
    }
}
