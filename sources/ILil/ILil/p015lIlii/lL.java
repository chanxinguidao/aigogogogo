package ILil.ILil.p015lIlii;

import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.iILLL1;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.widget.ListPopupWindow;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: MenuPopupWindow.java */
/* renamed from: ILil.ILil.lI丨lii.丨lL, reason: invalid class name */
/* loaded from: classes.dex */
public class lL extends ListPopupWindow implements I11li1 {

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public static Method f506IIi;

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public I11li1 f507iILLl;

    /* compiled from: MenuPopupWindow.java */
    /* renamed from: ILil.ILil.lI丨lii.丨lL$IL1Iii */
    public static class IL1Iii extends lIlii {
        public final int LlLI1;
        public MenuItem iIi1;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public I11li1 f508lIlii;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public final int f509llL1ii;

        public IL1Iii(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.LlLI1 = 22;
                this.f509llL1ii = 21;
            } else {
                this.LlLI1 = 21;
                this.f509llL1ii = 22;
            }
        }

        @Override // ILil.ILil.p015lIlii.lIlii, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int headersCount;
            iILLL1 iilll1;
            int iPointToPosition;
            int i;
            if (this.f508lIlii != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    iilll1 = (iILLL1) headerViewListAdapter.getWrappedAdapter();
                } else {
                    headersCount = 0;
                    iilll1 = (iILLL1) adapter;
                }
                C0116il item = null;
                if (motionEvent.getAction() != 10 && (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i = iPointToPosition - headersCount) >= 0 && i < iilll1.getCount()) {
                    item = iilll1.getItem(i);
                }
                MenuItem menuItem = this.iIi1;
                if (menuItem != item) {
                    IiL iiLILil = iilll1.ILil();
                    if (menuItem != null) {
                        this.f508lIlii.mo893lLi1LL(iiLILil, menuItem);
                    }
                    this.iIi1 = item;
                    if (item != null) {
                        this.f508lIlii.I1I(iiLILil, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.LlLI1) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i != this.f509llL1ii) {
                return super.onKeyDown(i, keyEvent);
            }
            setSelection(-1);
            ((iILLL1) getAdapter()).ILil().close(false);
            return true;
        }

        public void setHoverListener(I11li1 i11li1) {
            this.f508lIlii = i11li1;
        }

        @Override // ILil.ILil.p015lIlii.lIlii, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f506IIi = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public lL(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // ILil.ILil.p015lIlii.I11li1
    public void I1I(IiL iiL, MenuItem menuItem) {
        I11li1 i11li1 = this.f507iILLl;
        if (i11li1 != null) {
            i11li1.I1I(iiL, menuItem);
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m1033L11(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT > 28) {
            this.f1528.setTouchModal(z);
            return;
        }
        Method method = f506IIi;
        if (method != null) {
            try {
                method.invoke(this.f1528, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m1034LIll(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1528.setEnterTransition((Transition) obj);
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public void m1035ill(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1528.setExitTransition((Transition) obj);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public lIlii mo1036llL1ii(Context context, boolean z) {
        IL1Iii iL1Iii = new IL1Iii(context, z);
        iL1Iii.setHoverListener(this);
        return iL1Iii;
    }

    @Override // ILil.ILil.p015lIlii.I11li1
    /* renamed from: l丨Li1LL */
    public void mo893lLi1LL(IiL iiL, MenuItem menuItem) {
        I11li1 i11li1 = this.f507iILLl;
        if (i11li1 != null) {
            i11li1.mo893lLi1LL(iiL, menuItem);
        }
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m1037(I11li1 i11li1) {
        this.f507iILLl = i11li1;
    }
}
