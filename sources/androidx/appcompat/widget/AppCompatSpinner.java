package androidx.appcompat.widget;

import ILil.ILil.p013Ll1.IL1Iii;
import ILil.ILil.p015lIlii.C0111ill;
import ILil.ILil.p015lIlii.LL1IL;
import ILil.ILil.p015lIlii.iIlLiL;
import ILil.ILil.p016llL1ii.ILL.llL1ii;
import ILil.p020IiL.p021ILl.iIi1;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements iIi1 {
    private static final int[] ATTRS_ANDROID_SPINNERMODE = {R.attr.spinnerMode};
    private static final int MAX_ITEMS_MEASURED = 15;
    private static final int MODE_DIALOG = 0;
    private static final int MODE_DROPDOWN = 1;
    private static final int MODE_THEME = -1;
    private static final String TAG = "AppCompatSpinner";
    private final ILil.ILil.p015lIlii.IL mBackgroundTintHelper;
    public int mDropDownWidth;
    private iIlLiL mForwardingListener;
    private iILLL1 mPopup;
    private final Context mPopupContext;
    private final boolean mPopupSet;
    private SpinnerAdapter mTempAdapter;
    public final Rect mTempRect;

    public class I1I implements iILLL1, DialogInterface.OnClickListener {

        /* renamed from: I1I, reason: collision with root package name */
        public ListAdapter f3964I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public ILil.ILil.p013Ll1.IL1Iii f3965ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public CharSequence f1497IL;

        public I1I() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public boolean IL1Iii() {
            ILil.ILil.p013Ll1.IL1Iii iL1Iii = this.f3965ILil;
            if (iL1Iii != null) {
                return iL1Iii.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public void ILL(int i) {
            Log.e(AppCompatSpinner.TAG, "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public int ILil() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public void mo2295ILl(ListAdapter listAdapter) {
            this.f3964I1I = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public CharSequence Ilil() {
            return this.f1497IL;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: I丨L, reason: contains not printable characters */
        public void mo2296IL(int i) {
            Log.e(AppCompatSpinner.TAG, "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: Ll丨1, reason: contains not printable characters */
        public void mo2297Ll1(int i, int i2) {
            if (this.f3964I1I == null) {
                return;
            }
            IL1Iii.C0032IL1Iii c0032IL1Iii = new IL1Iii.C0032IL1Iii(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f1497IL;
            if (charSequence != null) {
                c0032IL1Iii.setTitle(charSequence);
            }
            ILil.ILil.p013Ll1.IL1Iii iL1IiiCreate = c0032IL1Iii.setSingleChoiceItems(this.f3964I1I, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f3965ILil = iL1IiiCreate;
            ListView listViewIL1Iii = iL1IiiCreate.IL1Iii();
            if (Build.VERSION.SDK_INT >= 17) {
                listViewIL1Iii.setTextDirection(i);
                listViewIL1Iii.setTextAlignment(i2);
            }
            this.f3965ILil.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void mo2298L11I(CharSequence charSequence) {
            this.f1497IL = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public void dismiss() {
            ILil.ILil.p013Ll1.IL1Iii iL1Iii = this.f3965ILil;
            if (iL1Iii != null) {
                iL1Iii.dismiss();
                this.f3965ILil = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public Drawable mo2299iILLL1() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: lIi丨I, reason: contains not printable characters */
        public int mo2300lIiI() {
            return 0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.f3964I1I.getItemId(i));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public void setBackgroundDrawable(Drawable drawable) {
            Log.e(AppCompatSpinner.TAG, "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: 丨il, reason: contains not printable characters */
        public void mo2301il(int i) {
            Log.e(AppCompatSpinner.TAG, "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }
    }

    public class IL1Iii extends iIlLiL {
        public final /* synthetic */ lLi1LL ILL;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(View view, lLi1LL lli1ll) {
            super(view);
            this.ILL = lli1ll;
        }

        @Override // ILil.ILil.p015lIlii.iIlLiL
        @SuppressLint({"SyntheticAccessor"})
        public boolean I1I() {
            if (AppCompatSpinner.this.getInternalPopup().IL1Iii()) {
                return true;
            }
            AppCompatSpinner.this.showPopup();
            return true;
        }

        @Override // ILil.ILil.p015lIlii.iIlLiL
        public llL1ii ILil() {
            return this.ILL;
        }
    }

    public class ILil implements ViewTreeObserver.OnGlobalLayoutListener {
        public ILil() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().IL1Iii()) {
                AppCompatSpinner.this.showPopup();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                } else {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$I丨L, reason: invalid class name */
    public static class IL implements ListAdapter, SpinnerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public ListAdapter f3968I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public SpinnerAdapter f3969ILil;

        public IL(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f3969ILil = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f3968I1I = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof LL1IL) {
                    LL1IL ll1il = (LL1IL) spinnerAdapter;
                    if (ll1il.getDropDownViewTheme() == null) {
                        ll1il.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f3968I1I;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f3968I1I;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f3969ILil;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f3970ILil;

        public static class IL1Iii implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f3970ILil ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f3970ILil = parcel.readByte() != 0;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$iI丨LLL1, reason: invalid class name */
    public interface iILLL1 {
        boolean IL1Iii();

        void ILL(int i);

        int ILil();

        /* renamed from: IL丨丨l */
        void mo2295ILl(ListAdapter listAdapter);

        CharSequence Ilil();

        /* renamed from: I丨L */
        void mo2296IL(int i);

        /* renamed from: Ll丨1 */
        void mo2297Ll1(int i, int i2);

        /* renamed from: L丨1丨1丨I */
        void mo2298L11I(CharSequence charSequence);

        void dismiss();

        /* renamed from: iI丨LLL1 */
        Drawable mo2299iILLL1();

        /* renamed from: lIi丨I */
        int mo2300lIiI();

        void setBackgroundDrawable(Drawable drawable);

        /* renamed from: 丨il */
        void mo2301il(int i);
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends ListPopupWindow implements iILLL1 {

        /* renamed from: I丨Ii, reason: contains not printable characters */
        public ListAdapter f1499IIi;

        /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public final Rect f1500LIll;

        /* renamed from: il丨l丨, reason: contains not printable characters */
        public int f1501ill;

        /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public CharSequence f1502iILLl;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$l丨Li1LL$I1I */
        public class I1I implements PopupWindow.OnDismissListener {

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f3972ILil;

            public I1I(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f3972ILil = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f3972ILil);
                }
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$l丨Li1LL$IL1Iii */
        public class IL1Iii implements AdapterView.OnItemClickListener {
            public IL1Iii(AppCompatSpinner appCompatSpinner) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                AppCompatSpinner.this.setSelection(i);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    lLi1LL lli1ll = lLi1LL.this;
                    AppCompatSpinner.this.performItemClick(view, i, lli1ll.f1499IIi.getItemId(i));
                }
                lLi1LL.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$l丨Li1LL$ILil */
        public class ILil implements ViewTreeObserver.OnGlobalLayoutListener {
            public ILil() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                lLi1LL lli1ll = lLi1LL.this;
                if (!lli1ll.m2303L11(AppCompatSpinner.this)) {
                    lLi1LL.this.dismiss();
                } else {
                    lLi1LL.this.m2304ill();
                    lLi1LL.super.show();
                }
            }
        }

        public lLi1LL(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f1500LIll = new Rect();
            llliI(AppCompatSpinner.this);
            m2308L111(true);
            m2309L1l(0);
            m2320(new IL1Iii(AppCompatSpinner.this));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public void ILL(int i) {
            this.f1501ill = i;
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: IL丨丨l */
        public void mo2295ILl(ListAdapter listAdapter) {
            super.mo2295ILl(listAdapter);
            this.f1499IIi = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        public CharSequence Ilil() {
            return this.f1502iILLl;
        }

        /* renamed from: L11丨, reason: contains not printable characters */
        public boolean m2303L11(View view) {
            return ILil.p020IiL.p021ILl.iIlLiL.m1293L11(view) && view.getGlobalVisibleRect(this.f1500LIll);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: Ll丨1 */
        public void mo2297Ll1(int i, int i2) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            ViewTreeObserver viewTreeObserver;
            boolean zIL1Iii = IL1Iii();
            m2304ill();
            LL1IL(2);
            super.show();
            ListView listViewMo1065IiL = mo1065IiL();
            listViewMo1065IiL.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                listViewMo1065IiL.setTextDirection(i);
                listViewMo1065IiL.setTextAlignment(i2);
            }
            m2316iILLl(AppCompatSpinner.this.getSelectedItemPosition());
            if (zIL1Iii || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            ILil iLil = new ILil();
            viewTreeObserver.addOnGlobalLayoutListener(iLil);
            m2321LLlI1(new I1I(iLil));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.iILLL1
        /* renamed from: L丨1丨1丨I */
        public void mo2298L11I(CharSequence charSequence) {
            this.f1502iILLl = charSequence;
        }

        /* renamed from: il丨l丨, reason: contains not printable characters */
        public void m2304ill() {
            Drawable drawableM2311iILLL1 = m2311iILLL1();
            int i = 0;
            if (drawableM2311iILLL1 != null) {
                drawableM2311iILLL1.getPadding(AppCompatSpinner.this.mTempRect);
                i = C0111ill.ILil(AppCompatSpinner.this) ? AppCompatSpinner.this.mTempRect.right : -AppCompatSpinner.this.mTempRect.left;
            } else {
                Rect rect = AppCompatSpinner.this.mTempRect;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i2 = appCompatSpinner.mDropDownWidth;
            if (i2 == -2) {
                int iCompatMeasureContentWidth = appCompatSpinner.compatMeasureContentWidth((SpinnerAdapter) this.f1499IIi, m2311iILLL1());
                int i3 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.mTempRect;
                int i4 = (i3 - rect2.left) - rect2.right;
                if (iCompatMeasureContentWidth > i4) {
                    iCompatMeasureContentWidth = i4;
                }
                m23221(Math.max(iCompatMeasureContentWidth, (width - paddingLeft) - paddingRight));
            } else if (i2 == -1) {
                m23221((width - paddingLeft) - paddingRight);
            } else {
                m23221(i2);
            }
            m2307IL(C0111ill.ILil(AppCompatSpinner.this) ? i + (((width - paddingRight) - iIlLiL()) - m2305()) : i + paddingLeft + m2305());
        }

        /* renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int m2305() {
            return this.f1501ill;
        }
    }

    public AppCompatSpinner(Context context) {
        this(context, (AttributeSet) null);
    }

    public int compatMeasureContentWidth(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.mTempRect);
        Rect rect = this.mTempRect;
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            il.ILil();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            return iilll1.ILil();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            return iilll1.mo2300lIiI();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.mPopup != null) {
            return this.mDropDownWidth;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    public final iILLL1 getInternalPopup() {
        return this.mPopup;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            return iilll1.mo2299iILLL1();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.mPopupContext;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        iILLL1 iilll1 = this.mPopup;
        return iilll1 != null ? iilll1.Ilil() : super.getPrompt();
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public ColorStateList getSupportBackgroundTintList() {
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            return il.I1I();
        }
        return null;
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            return il.m922IL();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 == null || !iilll1.IL1Iii()) {
            return;
        }
        this.mPopup.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mPopup == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), compatMeasureContentWidth(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f3970ILil || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ILil());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        iILLL1 iilll1 = this.mPopup;
        savedState.f3970ILil = iilll1 != null && iilll1.IL1Iii();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        iIlLiL iillil = this.mForwardingListener;
        if (iillil == null || !iillil.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 == null) {
            return super.performClick();
        }
        if (iilll1.IL1Iii()) {
            return true;
        }
        showPopup();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            il.m926lLi1LL(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            il.m925iILLL1(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            iilll1.ILL(i);
            this.mPopup.mo2296IL(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            iilll1.mo2301il(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.mPopup != null) {
            this.mDropDownWidth = i;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            iilll1.setBackgroundDrawable(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        iILLL1 iilll1 = this.mPopup;
        if (iilll1 != null) {
            iilll1.mo2298L11I(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            il.m924L11I(colorStateList);
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ILil.ILil.p015lIlii.IL il = this.mBackgroundTintHelper;
        if (il != null) {
            il.m927il(mode);
        }
    }

    public void showPopup() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.mPopup.mo2297Ll1(getTextDirection(), getTextAlignment());
        } else {
            this.mPopup.mo2297Ll1(-1, -1);
        }
    }

    public AppCompatSpinner(Context context, int i) {
        this(context, null, ILil.ILil.IL1Iii.spinnerStyle, i);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.mPopupSet) {
            this.mTempAdapter = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.mPopup != null) {
            Context context = this.mPopupContext;
            if (context == null) {
                context = getContext();
            }
            this.mPopup.mo2295ILl(new IL(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ILil.ILil.IL1Iii.spinnerStyle);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[PHI: r10 r11
  0x004a: PHI (r10v2 int) = (r10v0 int), (r10v4 int) binds: [B:24:0x005b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x004a: PHI (r11v7 android.content.res.TypedArray) = (r11v6 android.content.res.TypedArray), (r11v9 android.content.res.TypedArray) binds: [B:24:0x005b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) throws java.lang.Throwable {
        /*
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.mTempRect = r0
            int[] r0 = ILil.ILil.ILL.Spinner
            r1 = 0
            ILil.ILil.lI丨lii.llI r0 = ILil.ILil.p015lIlii.llI.I11li1(r7, r8, r0, r9, r1)
            ILil.ILil.lI丨lii.I丨L r2 = new ILil.ILil.lI丨lii.I丨L
            r2.<init>(r6)
            r6.mBackgroundTintHelper = r2
            if (r11 == 0) goto L22
            ILil.ILil.ll丨L1ii.I丨L r2 = new ILil.ILil.ll丨L1ii.I丨L
            r2.<init>(r7, r11)
            r6.mPopupContext = r2
            goto L34
        L22:
            int r11 = ILil.ILil.ILL.Spinner_popupTheme
            int r11 = r0.m1011ILl(r11, r1)
            if (r11 == 0) goto L32
            ILil.ILil.ll丨L1ii.I丨L r2 = new ILil.ILil.ll丨L1ii.I丨L
            r2.<init>(r7, r11)
            r6.mPopupContext = r2
            goto L34
        L32:
            r6.mPopupContext = r7
        L34:
            r11 = -1
            r2 = 0
            if (r10 != r11) goto L66
            int[] r11 = androidx.appcompat.widget.AppCompatSpinner.ATTRS_ANDROID_SPINNERMODE     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            android.content.res.TypedArray r11 = r7.obtainStyledAttributes(r8, r11, r9, r1)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            boolean r3 = r11.hasValue(r1)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L5e
            if (r3 == 0) goto L48
            int r10 = r11.getInt(r1, r1)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L5e
        L48:
            if (r11 == 0) goto L66
        L4a:
            r11.recycle()
            goto L66
        L4e:
            r3 = move-exception
            goto L54
        L50:
            r7 = move-exception
            goto L60
        L52:
            r3 = move-exception
            r11 = r2
        L54:
            java.lang.String r4 = "AppCompatSpinner"
            java.lang.String r5 = "Could not read android:spinnerMode"
            android.util.Log.i(r4, r5, r3)     // Catch: java.lang.Throwable -> L5e
            if (r11 == 0) goto L66
            goto L4a
        L5e:
            r7 = move-exception
            r2 = r11
        L60:
            if (r2 == 0) goto L65
            r2.recycle()
        L65:
            throw r7
        L66:
            r11 = 1
            if (r10 == 0) goto La3
            if (r10 == r11) goto L6c
            goto Lb3
        L6c:
            androidx.appcompat.widget.AppCompatSpinner$l丨Li1LL r10 = new androidx.appcompat.widget.AppCompatSpinner$l丨Li1LL
            android.content.Context r3 = r6.mPopupContext
            r10.<init>(r3, r8, r9)
            android.content.Context r3 = r6.mPopupContext
            int[] r4 = ILil.ILil.ILL.Spinner
            ILil.ILil.lI丨lii.llI r1 = ILil.ILil.p015lIlii.llI.I11li1(r3, r8, r4, r9, r1)
            int r3 = ILil.ILil.ILL.Spinner_android_dropDownWidth
            r4 = -2
            int r3 = r1.m1017lIiI(r3, r4)
            r6.mDropDownWidth = r3
            int r3 = ILil.ILil.ILL.Spinner_android_popupBackground
            android.graphics.drawable.Drawable r3 = r1.m1016iILLL1(r3)
            r10.setBackgroundDrawable(r3)
            int r3 = ILil.ILil.ILL.Spinner_android_prompt
            java.lang.String r3 = r0.Lil(r3)
            r10.mo2298L11I(r3)
            r1.m1022lL()
            r6.mPopup = r10
            androidx.appcompat.widget.AppCompatSpinner$IL1Iii r1 = new androidx.appcompat.widget.AppCompatSpinner$IL1Iii
            r1.<init>(r6, r10)
            r6.mForwardingListener = r1
            goto Lb3
        La3:
            androidx.appcompat.widget.AppCompatSpinner$I1I r10 = new androidx.appcompat.widget.AppCompatSpinner$I1I
            r10.<init>()
            r6.mPopup = r10
            int r1 = ILil.ILil.ILL.Spinner_android_prompt
            java.lang.String r1 = r0.Lil(r1)
            r10.mo2298L11I(r1)
        Lb3:
            int r10 = ILil.ILil.ILL.Spinner_android_entries
            java.lang.CharSequence[] r10 = r0.m1019llL1ii(r10)
            if (r10 == 0) goto Lcb
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r7, r3, r10)
            int r7 = ILil.ILil.IiL.support_simple_spinner_dropdown_item
            r1.setDropDownViewResource(r7)
            r6.setAdapter(r1)
        Lcb:
            r0.m1022lL()
            r6.mPopupSet = r11
            android.widget.SpinnerAdapter r7 = r6.mTempAdapter
            if (r7 == 0) goto Ld9
            r6.setAdapter(r7)
            r6.mTempAdapter = r2
        Ld9:
            ILil.ILil.lI丨lii.I丨L r7 = r6.mBackgroundTintHelper
            r7.Ilil(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
