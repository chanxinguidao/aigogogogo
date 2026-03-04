package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.IiL;
import ILil.ILil.p015lIlii.I11li1;
import ILil.ILil.p015lIlii.lL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CascadingMenuPopup.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public final class IL extends Ll1 implements InterfaceC0115ILl, View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int LL1IL = IiL.abc_cascading_menu_item_layout;
    public int I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public final Context f2989I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f2990Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f544IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final Handler f545IiL;
    public View LlLI1;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f548LlLLL;
    public boolean iIi1;
    public boolean iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f549iILLL1;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean f551lIII;
    public boolean llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public View f553llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f554lLi1LL;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public int f556lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public InterfaceC0115ILl.IL1Iii f557l;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public ViewTreeObserver f5581;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List<IiL> f547L11I = new ArrayList();

    /* renamed from: 丨il, reason: contains not printable characters */
    public final List<C0038IL> f555il = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener ILL = new IL1Iii();

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final View.OnAttachStateChangeListener f546Ll1 = new ILil();

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final I11li1 f550lIiI = new I1I();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f543ILl = 0;
    public int Lil = 0;
    public boolean I11L = false;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f552lIlii = I11li1();

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.I丨L$I1I */
    public class I1I implements I11li1 {

        /* compiled from: CascadingMenuPopup.java */
        /* renamed from: ILil.ILil.ll丨L1ii.ILL.I丨L$I1I$IL1Iii */
        public class IL1Iii implements Runnable {

            /* renamed from: I1I, reason: collision with root package name */
            public final /* synthetic */ MenuItem f2992I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ C0038IL f2993ILil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public final /* synthetic */ IiL f559IL;

            public IL1Iii(C0038IL c0038il, MenuItem menuItem, IiL iiL) {
                this.f2993ILil = c0038il;
                this.f2992I1I = menuItem;
                this.f559IL = iiL;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0038IL c0038il = this.f2993ILil;
                if (c0038il != null) {
                    IL.this.f551lIII = true;
                    c0038il.f2999ILil.close(false);
                    IL.this.f551lIII = false;
                }
                if (this.f2992I1I.isEnabled() && this.f2992I1I.hasSubMenu()) {
                    this.f559IL.performItemAction(this.f2992I1I, 4);
                }
            }
        }

        public I1I() {
        }

        @Override // ILil.ILil.p015lIlii.I11li1
        public void I1I(IiL iiL, MenuItem menuItem) {
            IL.this.f545IiL.removeCallbacksAndMessages(null);
            int size = IL.this.f555il.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (iiL == IL.this.f555il.get(i).f2999ILil) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            IL.this.f545IiL.postAtTime(new IL1Iii(i2 < IL.this.f555il.size() ? IL.this.f555il.get(i2) : null, menuItem, iiL), iiL, SystemClock.uptimeMillis() + 200);
        }

        @Override // ILil.ILil.p015lIlii.I11li1
        /* renamed from: l丨Li1LL */
        public void mo893lLi1LL(IiL iiL, MenuItem menuItem) {
            IL.this.f545IiL.removeCallbacksAndMessages(iiL);
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.I丨L$IL1Iii */
    public class IL1Iii implements ViewTreeObserver.OnGlobalLayoutListener {
        public IL1Iii() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (!IL.this.IL1Iii() || IL.this.f555il.size() <= 0 || IL.this.f555il.get(0).f2998IL1Iii.m2318lL()) {
                return;
            }
            View view = IL.this.f553llL1ii;
            if (view == null || !view.isShown()) {
                IL.this.dismiss();
                return;
            }
            Iterator<C0038IL> it = IL.this.f555il.iterator();
            while (it.hasNext()) {
                it.next().f2998IL1Iii.show();
            }
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.I丨L$ILil */
    public class ILil implements View.OnAttachStateChangeListener {
        public ILil() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = IL.this.f5581;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    IL.this.f5581 = view.getViewTreeObserver();
                }
                IL il = IL.this;
                il.f5581.removeGlobalOnLayoutListener(il.ILL);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public static class C0038IL {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f2997I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final lL f2998IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final IiL f2999ILil;

        public C0038IL(lL lLVar, IiL iiL, int i) {
            this.f2998IL1Iii = lLVar;
            this.f2999ILil = iiL;
            this.f2997I1I = i;
        }

        public ListView IL1Iii() {
            return this.f2998IL1Iii.mo1065IiL();
        }
    }

    public IL(Context context, View view, int i, int i2, boolean z) {
        this.f2989I1I = context;
        this.LlLI1 = view;
        this.f2990Ilil = i;
        this.f554lLi1LL = i2;
        this.f549iILLL1 = z;
        Resources resources = context.getResources();
        this.f544IL = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(ILil.ILil.IL.abc_config_prefDialogWidth));
        this.f545IiL = new Handler();
    }

    public final void I11L(IiL iiL) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C0038IL c0038il;
        View viewIIlLiL;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2989I1I);
        iILLL1 iilll1 = new iILLL1(iiL, layoutInflaterFrom, this.f549iILLL1, LL1IL);
        if (!IL1Iii() && this.I11L) {
            iilll1.m1076IL(true);
        } else if (IL1Iii()) {
            iilll1.m1076IL(Ll1.Lil(iiL));
        }
        int iIlil = Ll1.Ilil(iilll1, null, this.f2989I1I, this.f544IL);
        lL lLVarM1070llL1ii = m1070llL1ii();
        lLVarM1070llL1ii.mo2295ILl(iilll1);
        lLVarM1070llL1ii.m23221(iIlil);
        lLVarM1070llL1ii.m2310LlLLL(this.Lil);
        if (this.f555il.size() > 0) {
            List<C0038IL> list = this.f555il;
            c0038il = list.get(list.size() - 1);
            viewIIlLiL = iIlLiL(c0038il, iiL);
        } else {
            c0038il = null;
            viewIIlLiL = null;
        }
        if (viewIIlLiL != null) {
            lLVarM1070llL1ii.m1033L11(false);
            lLVarM1070llL1ii.m1034LIll(null);
            int iM1073lL = m1073lL(iIlil);
            boolean z = iM1073lL == 1;
            this.f552lIlii = iM1073lL;
            if (Build.VERSION.SDK_INT >= 26) {
                lLVarM1070llL1ii.llliI(viewIIlLiL);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.LlLI1.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewIIlLiL.getLocationOnScreen(iArr2);
                if ((this.Lil & 7) == 5) {
                    iArr[0] = iArr[0] + this.LlLI1.getWidth();
                    iArr2[0] = iArr2[0] + viewIIlLiL.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.Lil & 5) == 5) {
                if (!z) {
                    iIlil = viewIIlLiL.getWidth();
                    i3 = i - iIlil;
                }
                i3 = i + iIlil;
            } else {
                if (z) {
                    iIlil = viewIIlLiL.getWidth();
                    i3 = i + iIlil;
                }
                i3 = i - iIlil;
            }
            lLVarM1070llL1ii.m2307IL(i3);
            lLVarM1070llL1ii.llI(true);
            lLVarM1070llL1ii.m2317il(i2);
        } else {
            if (this.iIi1) {
                lLVarM1070llL1ii.m2307IL(this.I11li1);
            }
            if (this.iIlLiL) {
                lLVarM1070llL1ii.m2317il(this.f556lL);
            }
            lLVarM1070llL1ii.m2314lIII(m1074IL());
        }
        this.f555il.add(new C0038IL(lLVarM1070llL1ii, iiL, this.f552lIlii));
        lLVarM1070llL1ii.show();
        ListView listViewMo1065IiL = lLVarM1070llL1ii.mo1065IiL();
        listViewMo1065IiL.setOnKeyListener(this);
        if (c0038il == null && this.llliI && iiL.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(IiL.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo1065IiL, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(iiL.getHeaderTitle());
            listViewMo1065IiL.addHeaderView(frameLayout, null, false);
            lLVarM1070llL1ii.show();
        }
    }

    public final int I11li1() {
        return iIlLiL.m1330l(this.LlLI1) == 1 ? 0 : 1;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    public boolean I1I() {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public boolean IL1Iii() {
        return this.f555il.size() > 0 && this.f555il.get(0).f2998IL1Iii.IL1Iii();
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    public void ILL(int i) {
        this.iIi1 = true;
        this.I11li1 = i;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    public void ILil(IiL iiL) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        iiL.addMenuPresenter(this, this.f2989I1I);
        if (IL1Iii()) {
            I11L(iiL);
        } else {
            this.f547L11I.add(iiL);
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo1064ILl(int i) {
        this.iIlLiL = true;
        this.f556lL = i;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    /* renamed from: I丨iL, reason: contains not printable characters */
    public ListView mo1065IiL() {
        if (this.f555il.isEmpty()) {
            return null;
        }
        return this.f555il.get(r0.size() - 1).IL1Iii();
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void mo1066Ll1(PopupWindow.OnDismissListener onDismissListener) {
        this.f548LlLLL = onDismissListener;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo1067L11I(boolean z) {
        this.I11L = z;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public void dismiss() {
        int size = this.f555il.size();
        if (size > 0) {
            C0038IL[] c0038ilArr = (C0038IL[]) this.f555il.toArray(new C0038IL[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0038IL c0038il = c0038ilArr[i];
                if (c0038il.f2998IL1Iii.IL1Iii()) {
                    c0038il.f2998IL1Iii.dismiss();
                }
            }
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean flagActionItems() {
        return false;
    }

    public final MenuItem iIi1(IiL iiL, IiL iiL2) {
        int size = iiL.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = iiL.getItem(i);
            if (item.hasSubMenu() && iiL2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    public final View iIlLiL(C0038IL c0038il, IiL iiL) {
        iILLL1 iilll1;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemIIi1 = iIi1(c0038il.f2999ILil, iiL);
        if (menuItemIIi1 == null) {
            return null;
        }
        ListView listViewIL1Iii = c0038il.IL1Iii();
        ListAdapter adapter = listViewIL1Iii.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            iilll1 = (iILLL1) headerViewListAdapter.getWrappedAdapter();
        } else {
            iilll1 = (iILLL1) adapter;
            headersCount = 0;
        }
        int count = iilll1.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemIIi1 == iilll1.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewIL1Iii.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewIL1Iii.getChildCount()) {
            return listViewIL1Iii.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void mo1068lIiI(boolean z) {
        this.llliI = z;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final int m1069lIlii(IiL iiL) {
        int size = this.f555il.size();
        for (int i = 0; i < size; i++) {
            if (iiL == this.f555il.get(i).f2999ILil) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final lL m1070llL1ii() {
        lL lLVar = new lL(this.f2989I1I, null, this.f2990Ilil, this.f554lLi1LL);
        lLVar.m1037(this.f550lIiI);
        lLVar.m2320(this);
        lLVar.m2321LLlI1(this);
        lLVar.llliI(this.LlLI1);
        lLVar.m2310LlLLL(this.Lil);
        lLVar.m2308L111(true);
        lLVar.LL1IL(2);
        return lLVar;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo1071lLi1LL(View view) {
        if (this.LlLI1 != view) {
            this.LlLI1 = view;
            this.Lil = ILil.p020IiL.p021ILl.I1I.ILil(this.f543ILl, iIlLiL.m1330l(view));
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onCloseMenu(IiL iiL, boolean z) {
        int iM1069lIlii = m1069lIlii(iiL);
        if (iM1069lIlii < 0) {
            return;
        }
        int i = iM1069lIlii + 1;
        if (i < this.f555il.size()) {
            this.f555il.get(i).f2999ILil.close(false);
        }
        C0038IL c0038ilRemove = this.f555il.remove(iM1069lIlii);
        c0038ilRemove.f2999ILil.removeMenuPresenter(this);
        if (this.f551lIII) {
            c0038ilRemove.f2998IL1Iii.m1035ill(null);
            c0038ilRemove.f2998IL1Iii.m2319l(0);
        }
        c0038ilRemove.f2998IL1Iii.dismiss();
        int size = this.f555il.size();
        if (size > 0) {
            this.f552lIlii = this.f555il.get(size - 1).f2997I1I;
        } else {
            this.f552lIlii = I11li1();
        }
        if (size != 0) {
            if (z) {
                this.f555il.get(0).f2999ILil.close(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0115ILl.IL1Iii iL1Iii = this.f557l;
        if (iL1Iii != null) {
            iL1Iii.onCloseMenu(iiL, true);
        }
        ViewTreeObserver viewTreeObserver = this.f5581;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f5581.removeGlobalOnLayoutListener(this.ILL);
            }
            this.f5581 = null;
        }
        this.f553llL1ii.removeOnAttachStateChangeListener(this.f546Ll1);
        this.f548LlLLL.onDismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0038IL c0038il;
        int size = this.f555il.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0038il = null;
                break;
            }
            c0038il = this.f555il.get(i);
            if (!c0038il.f2998IL1Iii.IL1Iii()) {
                break;
            } else {
                i++;
            }
        }
        if (c0038il != null) {
            c0038il.f2999ILil.close(false);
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
    public boolean onSubMenuSelected(iIi1 iii1) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        for (C0038IL c0038il : this.f555il) {
            if (iii1 == c0038il.f2999ILil) {
                c0038il.IL1Iii().requestFocus();
                return true;
            }
        }
        if (!iii1.hasVisibleItems()) {
            return false;
        }
        ILil(iii1);
        InterfaceC0115ILl.IL1Iii iL1Iii = this.f557l;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(iii1);
        }
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void setCallback(InterfaceC0115ILl.IL1Iii iL1Iii) {
        this.f557l = iL1Iii;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public void show() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (IL1Iii()) {
            return;
        }
        Iterator<IiL> it = this.f547L11I.iterator();
        while (it.hasNext()) {
            I11L(it.next());
        }
        this.f547L11I.clear();
        View view = this.LlLI1;
        this.f553llL1ii = view;
        if (view != null) {
            boolean z = this.f5581 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f5581 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.ILL);
            }
            this.f553llL1ii.addOnAttachStateChangeListener(this.f546Ll1);
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void updateMenuView(boolean z) {
        Iterator<C0038IL> it = this.f555il.iterator();
        while (it.hasNext()) {
            Ll1.LlLI1(it.next().IL1Iii().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Ll1
    /* renamed from: 丨il, reason: contains not printable characters */
    public void mo1072il(int i) {
        if (this.f543ILl != i) {
            this.f543ILl = i;
            this.Lil = ILil.p020IiL.p021ILl.I1I.ILil(i, iIlLiL.m1330l(this.LlLI1));
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final int m1073lL(int i) {
        List<C0038IL> list = this.f555il;
        ListView listViewIL1Iii = list.get(list.size() - 1).IL1Iii();
        int[] iArr = new int[2];
        listViewIL1Iii.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f553llL1ii.getWindowVisibleDisplayFrame(rect);
        return this.f552lIlii == 1 ? (iArr[0] + listViewIL1Iii.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }
}
