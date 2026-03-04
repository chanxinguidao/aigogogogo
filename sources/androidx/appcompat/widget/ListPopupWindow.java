package androidx.appcompat.widget;

import ILil.ILil.ILL;
import ILil.ILil.p015lIlii.lIlii;
import ILil.ILil.p016llL1ii.ILL.llL1ii;
import ILil.p020IiL.Lil.L11I;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.opencv.videoio.Videoio;

/* loaded from: classes.dex */
public class ListPopupWindow implements llL1ii {

    /* renamed from: L丨1l, reason: contains not printable characters */
    public static Method f1510L1l;

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public static Method f1511l1IIi1;
    public static Method llI;
    public AdapterView.OnItemSelectedListener I11L;
    public Drawable I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public ListAdapter f3985I1I;
    public boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public Context f3986ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1512ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3987Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public lIlii f1513IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1514IiL;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public Rect f1515L111;
    public final Rect LL1IL;
    public boolean Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f1516Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1517L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final ILil f1518LlLLL;
    public DataSetObserver iIi1;
    public View iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f1519iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f1520lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final Handler f1521lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f1522lIlii;
    public final iILLL1 llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public View f1523llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1524lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f1525il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public AdapterView.OnItemClickListener f1526lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final lLi1LL f1527l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public PopupWindow f1528;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean f1529LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final IL f15301;

    public class I1I extends DataSetObserver {
        public I1I() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (ListPopupWindow.this.IL1Iii()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    public class IL1Iii implements AdapterView.OnItemSelectedListener {
        public IL1Iii() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            lIlii lilii;
            if (i == -1 || (lilii = ListPopupWindow.this.f1513IL) == null) {
                return;
            }
            lilii.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.LlLI1();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$I丨L, reason: invalid class name */
    public class IL implements AbsListView.OnScrollListener {
        public IL() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (i != 1 || ListPopupWindow.this.I11li1() || ListPopupWindow.this.f1528.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.f1521lIII.removeCallbacks(listPopupWindow.llliI);
            ListPopupWindow.this.llliI.run();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {
        public iILLL1() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            lIlii lilii = ListPopupWindow.this.f1513IL;
            if (lilii == null || !iIlLiL.m1293L11(lilii) || ListPopupWindow.this.f1513IL.getCount() <= ListPopupWindow.this.f1513IL.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f1513IL.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.LlLI1) {
                listPopupWindow.f1528.setInputMethodMode(2);
                ListPopupWindow.this.show();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements View.OnTouchListener {
        public lLi1LL() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.f1528) != null && popupWindow.isShowing() && x >= 0 && x < ListPopupWindow.this.f1528.getWidth() && y >= 0 && y < ListPopupWindow.this.f1528.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f1521lIII.postDelayed(listPopupWindow.llliI, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.f1521lIII.removeCallbacks(listPopupWindow2.llliI);
            return false;
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                llI = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1510L1l = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1511l1IIi1 = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, ILil.ILil.IL1Iii.listPopupWindowStyle);
    }

    public final void I11L() {
        View view = this.f1523llL1ii;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1523llL1ii);
            }
        }
    }

    public boolean I11li1() {
        return this.f1528.getInputMethodMode() == 2;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public boolean IL1Iii() {
        return this.f1528.isShowing();
    }

    public int ILil() {
        return this.f1519iILLL1;
    }

    /* renamed from: IL丨丨l */
    public void mo2295ILl(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.iIi1;
        if (dataSetObserver == null) {
            this.iIi1 = new I1I();
        } else {
            ListAdapter listAdapter2 = this.f3985I1I;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3985I1I = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.iIi1);
        }
        lIlii lilii = this.f1513IL;
        if (lilii != null) {
            lilii.setAdapter(this.f3985I1I);
        }
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public void m2306IIi(int i) {
        this.f1524lLi1LL = i;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2307IL(int i) {
        this.f1519iILLL1 = i;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    /* renamed from: I丨iL */
    public ListView mo1065IiL() {
        return this.f1513IL;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m2308L111(boolean z) {
        this.f1529LLlI1 = z;
        this.f1528.setFocusable(z);
    }

    public void LL1IL(int i) {
        this.f1528.setInputMethodMode(i);
    }

    public final int Lil() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        int i2;
        if (this.f1513IL == null) {
            Context context = this.f3986ILil;
            lIlii liliiMo1036llL1ii = mo1036llL1ii(context, !this.f1529LLlI1);
            this.f1513IL = liliiMo1036llL1ii;
            Drawable drawable = this.I11li1;
            if (drawable != null) {
                liliiMo1036llL1ii.setSelector(drawable);
            }
            this.f1513IL.setAdapter(this.f3985I1I);
            this.f1513IL.setOnItemClickListener(this.f1526lL);
            this.f1513IL.setFocusable(true);
            this.f1513IL.setFocusableInTouchMode(true);
            this.f1513IL.setOnItemSelectedListener(new IL1Iii());
            this.f1513IL.setOnScrollListener(this.f15301);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.I11L;
            if (onItemSelectedListener != null) {
                this.f1513IL.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f1513IL;
            View view2 = this.f1523llL1ii;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.f1522lIlii;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i3 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1522lIlii);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.f1524lLi1LL;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
            }
            this.f1528.setContentView(view);
        } else {
            View view3 = this.f1523llL1ii;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f1528.getBackground();
        if (background != null) {
            background.getPadding(this.LL1IL);
            Rect rect = this.LL1IL;
            int i5 = rect.top;
            i = rect.bottom + i5;
            if (!this.f1525il) {
                this.f1514IiL = -i5;
            }
        } else {
            this.LL1IL.setEmpty();
            i = 0;
        }
        int iIIi1 = iIi1(m2315lIlii(), this.f1514IiL, this.f1528.getInputMethodMode() == 2);
        if (this.f1512ILl || this.f3987Ilil == -1) {
            return iIIi1 + i;
        }
        int i6 = this.f1524lLi1LL;
        if (i6 == -2) {
            int i7 = this.f3986ILil.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.LL1IL;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i6 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, Videoio.CAP_OPENNI_IMAGE_GENERATOR);
        } else {
            int i8 = this.f3986ILil.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.LL1IL;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), Videoio.CAP_OPENNI_IMAGE_GENERATOR);
        }
        int iM1005IL = this.f1513IL.m1005IL(iMakeMeasureSpec, 0, -1, iIIi1 - measuredHeight, -1);
        if (iM1005IL > 0) {
            measuredHeight += i + this.f1513IL.getPaddingTop() + this.f1513IL.getPaddingBottom();
        }
        return iM1005IL + measuredHeight;
    }

    public void LlLI1() {
        lIlii lilii = this.f1513IL;
        if (lilii != null) {
            lilii.setListSelectionHidden(true);
            lilii.requestLayout();
        }
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m2309L1l(int i) {
        this.f1522lIlii = i;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m2310LlLLL(int i) {
        this.f1520lIiI = i;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public void dismiss() {
        this.f1528.dismiss();
        I11L();
        this.f1528.setContentView(null);
        this.f1513IL = null;
        this.f1521lIII.removeCallbacks(this.llliI);
    }

    public final int iIi1(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.f1528.getMaxAvailableHeight(view, i, z);
        }
        Method method = f1511l1IIi1;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f1528, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f1528.getMaxAvailableHeight(view, i);
    }

    public int iIlLiL() {
        return this.f1524lLi1LL;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Drawable m2311iILLL1() {
        return this.f1528.getBackground();
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m2312l1IIi1(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT > 28) {
            this.f1528.setIsClippedToScreen(z);
            return;
        }
        Method method = llI;
        if (method != null) {
            try {
                method.invoke(this.f1528, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int m2313lIiI() {
        if (this.f1525il) {
            return this.f1514IiL;
        }
        return 0;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m2314lIII(Rect rect) {
        this.f1515L111 = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public View m2315lIlii() {
        return this.iIlLiL;
    }

    public void llI(boolean z) {
        this.f1516Ll1 = true;
        this.ILL = z;
    }

    public void llliI(View view) {
        this.iIlLiL = view;
    }

    /* renamed from: ll丨L1ii */
    public lIlii mo1036llL1ii(Context context, boolean z) {
        return new lIlii(context, z);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.f1528.setBackgroundDrawable(drawable);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.llL1ii
    public void show() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iLil = Lil();
        boolean zI11li1 = I11li1();
        L11I.ILil(this.f1528, this.f1517L11I);
        if (this.f1528.isShowing()) {
            if (iIlLiL.m1293L11(m2315lIlii())) {
                int width = this.f1524lLi1LL;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m2315lIlii().getWidth();
                }
                int i = this.f3987Ilil;
                if (i == -1) {
                    if (!zI11li1) {
                        iLil = -1;
                    }
                    if (zI11li1) {
                        this.f1528.setWidth(this.f1524lLi1LL == -1 ? -1 : 0);
                        this.f1528.setHeight(0);
                    } else {
                        this.f1528.setWidth(this.f1524lLi1LL == -1 ? -1 : 0);
                        this.f1528.setHeight(-1);
                    }
                } else if (i != -2) {
                    iLil = i;
                }
                this.f1528.setOutsideTouchable((this.Lil || this.f1512ILl) ? false : true);
                this.f1528.update(m2315lIlii(), this.f1519iILLL1, this.f1514IiL, width < 0 ? -1 : width, iLil < 0 ? -1 : iLil);
                return;
            }
            return;
        }
        int width2 = this.f1524lLi1LL;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m2315lIlii().getWidth();
        }
        int i2 = this.f3987Ilil;
        if (i2 == -1) {
            iLil = -1;
        } else if (i2 != -2) {
            iLil = i2;
        }
        this.f1528.setWidth(width2);
        this.f1528.setHeight(iLil);
        m2312l1IIi1(true);
        this.f1528.setOutsideTouchable((this.Lil || this.f1512ILl) ? false : true);
        this.f1528.setTouchInterceptor(this.f1527l);
        if (this.f1516Ll1) {
            L11I.IL1Iii(this.f1528, this.ILL);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1510L1l;
            if (method != null) {
                try {
                    method.invoke(this.f1528, this.f1515L111);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            this.f1528.setEpicenterBounds(this.f1515L111);
        }
        L11I.I1I(this.f1528, m2315lIlii(), this.f1519iILLL1, this.f1514IiL, this.f1520lIiI);
        this.f1513IL.setSelection(-1);
        if (!this.f1529LLlI1 || this.f1513IL.isInTouchMode()) {
            LlLI1();
        }
        if (this.f1529LLlI1) {
            return;
        }
        this.f1521lIII.post(this.f1518LlLLL);
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m2316iILLl(int i) {
        lIlii lilii = this.f1513IL;
        if (!IL1Iii() || lilii == null) {
            return;
        }
        lilii.setListSelectionHidden(false);
        lilii.setSelection(i);
        if (lilii.getChoiceMode() != 0) {
            lilii.setItemChecked(i, true);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m2317il(int i) {
        this.f1514IiL = i;
        this.f1525il = true;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean m2318lL() {
        return this.f1529LLlI1;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m2319l(int i) {
        this.f1528.setAnimationStyle(i);
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public void m2320(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1526lL = onItemClickListener;
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m2321LLlI1(PopupWindow.OnDismissListener onDismissListener) {
        this.f1528.setOnDismissListener(onDismissListener);
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m23221(int i) {
        Drawable background = this.f1528.getBackground();
        if (background == null) {
            m2306IIi(i);
            return;
        }
        background.getPadding(this.LL1IL);
        Rect rect = this.LL1IL;
        this.f1524lLi1LL = rect.left + rect.right + i;
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ILil.ILil.IL1Iii.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f3987Ilil = -2;
        this.f1524lLi1LL = -2;
        this.f1517L11I = MysqlErrorNumbers.ER_NO;
        this.f1520lIiI = 0;
        this.f1512ILl = false;
        this.Lil = false;
        this.LlLI1 = Integer.MAX_VALUE;
        this.f1522lIlii = 0;
        this.llliI = new iILLL1();
        this.f1527l = new lLi1LL();
        this.f15301 = new IL();
        this.f1518LlLLL = new ILil();
        this.LL1IL = new Rect();
        this.f3986ILil = context;
        this.f1521lIII = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ILL.ListPopupWindow, i, i2);
        this.f1519iILLL1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(ILL.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(ILL.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1514IiL = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1525il = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f1528 = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }
}
