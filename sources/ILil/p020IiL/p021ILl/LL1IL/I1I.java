package ILil.p020IiL.p021ILl.LL1IL;

import ILil.p020IiL.p021ILl.LL1IL.iILLL1;
import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import org.opencv.calib3d.Calib3d;

/* compiled from: AccessibilityNodeInfoCompat.java */
/* loaded from: classes.dex */
public class I1I {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int f697IL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final AccessibilityNodeInfo f3150IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3151ILil = -1;

    /* renamed from: I1I, reason: collision with root package name */
    public int f3149I1I = -1;

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: ILil.I丨iL.IL丨丨l.LL1IL.I1I$I1I, reason: collision with other inner class name */
    public static class C0045I1I {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Object f3152IL1Iii;

        public C0045I1I(Object obj) {
            this.f3152IL1Iii = obj;
        }

        public static C0045I1I IL1Iii(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            return i5 >= 21 ? new C0045I1I(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2)) : i5 >= 19 ? new C0045I1I(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z)) : new C0045I1I(null);
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    public static class IL1Iii {
        public static final IL1Iii ILL;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public static final IL1Iii f698ILl;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public static final IL1Iii f699IiL;
        public static final IL1Iii Lil;
        public static final IL1Iii LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public static final IL1Iii f700Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static final IL1Iii f701L11I;
        public static final IL1Iii iIi1;
        public static final IL1Iii iIlLiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final IL1Iii f702iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public static final IL1Iii f703lIiI;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public static final IL1Iii f704lIlii;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public static final IL1Iii f705llL1ii;

        /* renamed from: 丨il, reason: contains not printable characters */
        public static final IL1Iii f707il;

        /* renamed from: I1I, reason: collision with root package name */
        public final Class<? extends iILLL1.IL1Iii> f3154I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Object f3155IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f3156ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final iILLL1 f708IL;

        /* renamed from: Ilil, reason: collision with root package name */
        public static final IL1Iii f3153Ilil = new IL1Iii(1, null);

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final IL1Iii f706lLi1LL = new IL1Iii(2, null);

        static {
            new IL1Iii(4, null);
            new IL1Iii(8, null);
            f702iILLL1 = new IL1Iii(16, null);
            new IL1Iii(32, null);
            new IL1Iii(64, null);
            new IL1Iii(128, null);
            new IL1Iii(256, null, iILLL1.ILil.class);
            new IL1Iii(512, null, iILLL1.ILil.class);
            new IL1Iii(1024, null, iILLL1.I1I.class);
            new IL1Iii(2048, null, iILLL1.I1I.class);
            f699IiL = new IL1Iii(4096, null);
            f701L11I = new IL1Iii(8192, null);
            new IL1Iii(16384, null);
            new IL1Iii(32768, null);
            new IL1Iii(65536, null);
            new IL1Iii(131072, null, iILLL1.IiL.class);
            f707il = new IL1Iii(Calib3d.CALIB_TILTED_MODEL, null);
            ILL = new IL1Iii(Calib3d.CALIB_FIX_TAUX_TAUY, null);
            f700Ll1 = new IL1Iii(1048576, null);
            new IL1Iii(Calib3d.CALIB_FIX_TANGENT_DIST, null, iILLL1.L11I.class);
            int i = Build.VERSION.SDK_INT;
            f703lIiI = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
            f698ILl = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, iILLL1.lLi1LL.class);
            Lil = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
            LlLI1 = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
            f705llL1ii = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
            f704lIlii = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
            iIi1 = new IL1Iii(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
            iIlLiL = new IL1Iii(i >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, iILLL1.C0046iILLL1.class);
            new IL1Iii(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, iILLL1.IL.class);
            new IL1Iii(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            new IL1Iii(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        }

        public IL1Iii(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        public boolean I1I(View view, Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            if (this.f708IL == null) {
                return false;
            }
            iILLL1.IL1Iii iL1Iii = null;
            Class<? extends iILLL1.IL1Iii> cls = this.f3154I1I;
            if (cls != null) {
                try {
                    iILLL1.IL1Iii iL1IiiNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        iL1IiiNewInstance.IL1Iii(bundle);
                        iL1Iii = iL1IiiNewInstance;
                    } catch (Exception e) {
                        e = e;
                        iL1Iii = iL1IiiNewInstance;
                        Class<? extends iILLL1.IL1Iii> cls2 = this.f3154I1I;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                        return this.f708IL.perform(view, iL1Iii);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return this.f708IL.perform(view, iL1Iii);
        }

        public IL1Iii IL1Iii(CharSequence charSequence, iILLL1 iilll1) {
            return new IL1Iii(null, this.f3156ILil, charSequence, iilll1, this.f3154I1I);
        }

        public int ILil() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f3155IL1Iii).getId();
            }
            return 0;
        }

        public IL1Iii(int i, CharSequence charSequence, Class<? extends iILLL1.IL1Iii> cls) {
            this(null, i, charSequence, null, cls);
        }

        public IL1Iii(Object obj, int i, CharSequence charSequence, iILLL1 iilll1, Class<? extends iILLL1.IL1Iii> cls) {
            this.f3156ILil = i;
            this.f708IL = iilll1;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                this.f3155IL1Iii = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            } else {
                this.f3155IL1Iii = obj;
            }
            this.f3154I1I = cls;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    public static class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Object f3157IL1Iii;

        public ILil(Object obj) {
            this.f3157IL1Iii = obj;
        }

        public static ILil IL1Iii(int i, int i2, boolean z) {
            return Build.VERSION.SDK_INT >= 19 ? new ILil(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new ILil(null);
        }

        public static ILil ILil(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            return i4 >= 21 ? new ILil(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3)) : i4 >= 19 ? new ILil(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new ILil(null);
        }
    }

    public I1I(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3150IL1Iii = accessibilityNodeInfo;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public static I1I m1233L11(I1I i1i) {
        return LII(AccessibilityNodeInfo.obtain(i1i.f3150IL1Iii));
    }

    public static I1I LII(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new I1I(accessibilityNodeInfo);
    }

    public static ClickableSpan[] LlLI1(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m1234L11I(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            default:
                return "ACTION_UNKNOWN";
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public static I1I m1235ill() {
        return LII(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static I1I m1236(View view) {
        return LII(AccessibilityNodeInfo.obtain(view));
    }

    public void I1(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3150IL1Iii.setDismissable(z);
        }
    }

    public String I11L() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f3150IL1Iii.getViewIdResourceName();
        }
        return null;
    }

    public final SparseArray<WeakReference<ClickableSpan>> I11li1(View view) {
        return (SparseArray) view.getTag(ILil.p020IiL.I1I.tag_accessibility_clickable_spans);
    }

    public void I1I(View view) {
        this.f3150IL1Iii.addChild(view);
    }

    public void I1IILIIL(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3150IL1Iii.setHeading(z);
        } else {
            m1237I1L11L(2, z);
        }
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m1237I1L11L(int i, boolean z) {
        Bundle bundleM1266lIlii = m1266lIlii();
        if (bundleM1266lIlii != null) {
            int i2 = bundleM1266lIlii.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i);
            if (!z) {
                i = 0;
            }
            bundleM1266lIlii.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m1238IIiI() {
        this.f3150IL1Iii.recycle();
    }

    public void IL1Iii(int i) {
        this.f3150IL1Iii.addAction(i);
    }

    public void ILI1Ll(CharSequence charSequence) {
        this.f3150IL1Iii.setText(charSequence);
    }

    public final boolean ILL(int i) {
        Bundle bundleM1266lIlii = m1266lIlii();
        return bundleM1266lIlii != null && (bundleM1266lIlii.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m1239ILLIi(Rect rect) {
        this.f3150IL1Iii.setBoundsInParent(rect);
    }

    public void ILil(IL1Iii iL1Iii) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3150IL1Iii.addAction((AccessibilityNodeInfo.AccessibilityAction) iL1Iii.f3155IL1Iii);
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int m1240ILl() {
        return this.f3150IL1Iii.getChildCount();
    }

    public final void Ilil(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public void m1241I(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3150IL1Iii.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C0045I1I) obj).f3152IL1Iii);
        }
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public boolean m1242IIi() {
        return Build.VERSION.SDK_INT >= 26 ? this.f3150IL1Iii.isShowingHintText() : ILL(4);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1243IL(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3150IL1Iii.addChild(view, i);
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final List<Integer> m1244IiL(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f3150IL1Iii.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3150IL1Iii.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean m1245L111() {
        return this.f3150IL1Iii.isEnabled();
    }

    public void L1iI1(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3150IL1Iii.setError(charSequence);
        }
    }

    public void LI11(View view) {
        this.f3151ILil = -1;
        this.f3150IL1Iii.setParent(view);
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public void m1246LIl(CharSequence charSequence) {
        this.f3150IL1Iii.setClassName(charSequence);
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean m1247LIll() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3150IL1Iii.isVisibleToUser();
        }
        return false;
    }

    public void LL(boolean z) {
        this.f3150IL1Iii.setScrollable(z);
    }

    public boolean LL1IL() {
        return this.f3150IL1Iii.isClickable();
    }

    public final void LLL(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayI11li1 = I11li1(view);
        if (sparseArrayI11li1 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < sparseArrayI11li1.size(); i++) {
                if (sparseArrayI11li1.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sparseArrayI11li1.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    public void LiL1(View view, int i) {
        this.f3151ILil = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3150IL1Iii.setParent(view, i);
        }
    }

    public void Liil1L1l(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3150IL1Iii.setScreenReaderFocusable(z);
        } else {
            m1237I1L11L(1, z);
        }
    }

    public CharSequence Lil() {
        return this.f3150IL1Iii.getClassName();
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public boolean m1248LlIl(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3150IL1Iii.performAction(i, bundle);
        }
        return false;
    }

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m1249LlLiLL(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3150IL1Iii.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((ILil) obj).f3157IL1Iii);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1250Ll1(Rect rect) {
        this.f3150IL1Iii.getBoundsInParent(rect);
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public boolean m1251L1l() {
        return this.f3150IL1Iii.isScrollable();
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m1252LlLLL() {
        return this.f3150IL1Iii.isCheckable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || I1I.class != obj.getClass()) {
            return false;
        }
        I1I i1i = (I1I) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3150IL1Iii;
        if (accessibilityNodeInfo == null) {
            if (i1i.f3150IL1Iii != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(i1i.f3150IL1Iii)) {
            return false;
        }
        return this.f3149I1I == i1i.f3149I1I && this.f3151ILil == i1i.f3151ILil;
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3150IL1Iii;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i1(boolean z) {
        this.f3150IL1Iii.setCheckable(z);
    }

    public void iI(boolean z) {
        this.f3150IL1Iii.setClickable(z);
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public void m1253iI1iI(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3150IL1Iii.setAccessibilityFocused(z);
        }
    }

    public final SparseArray<WeakReference<ClickableSpan>> iIi1(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayI11li1 = I11li1(view);
        if (sparseArrayI11li1 != null) {
            return sparseArrayI11li1;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(ILil.p020IiL.I1I.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    public void iIilII1(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3150IL1Iii.setCanOpenPopup(z);
        }
    }

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public void m1254iIl1il(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f3150IL1Iii.setPaneTitle(charSequence);
        } else if (i >= 19) {
            this.f3150IL1Iii.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public CharSequence iIlLiL() {
        return this.f3150IL1Iii.getPackageName();
    }

    /* renamed from: iI丨1LI, reason: contains not printable characters */
    public void m1255iI1LI(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3150IL1Iii.setShowingHintText(z);
        } else {
            m1237I1L11L(4, z);
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1256iILLL1() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3150IL1Iii.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f3150IL1Iii.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f3150IL1Iii.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f3150IL1Iii.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m1257iILilI(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3150IL1Iii.setContentInvalid(z);
        }
    }

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m1258iiIIi11(CharSequence charSequence) {
        this.f3150IL1Iii.setContentDescription(charSequence);
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public void m1259ili11(boolean z) {
        this.f3150IL1Iii.setChecked(z);
    }

    public void ill1LI1l(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f3150IL1Iii.setHintText(charSequence);
        } else if (i >= 19) {
            this.f3150IL1Iii.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m1260i1I1I1l(boolean z) {
        this.f3150IL1Iii.setSelected(z);
    }

    /* renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m1261iILiiLl(View view, int i) {
        this.f3149I1I = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3150IL1Iii.setSource(view, i);
        }
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m1262l1IIi1() {
        return this.f3150IL1Iii.isPassword();
    }

    public void l1Lll(boolean z) {
        this.f3150IL1Iii.setFocused(z);
    }

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m1263lIIiIlL(boolean z) {
        this.f3150IL1Iii.setLongClickable(z);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m1264lIiI(Rect rect) {
        this.f3150IL1Iii.getBoundsInScreen(rect);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean m1265lIII() {
        return this.f3150IL1Iii.isChecked();
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public Bundle m1266lIlii() {
        return Build.VERSION.SDK_INT >= 19 ? this.f3150IL1Iii.getExtras() : new Bundle();
    }

    public void lL(boolean z) {
        this.f3150IL1Iii.setFocusable(z);
    }

    public boolean llI() {
        return this.f3150IL1Iii.isLongClickable();
    }

    public final boolean llliI() {
        return !m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public CharSequence m1267llL1ii() {
        return this.f3150IL1Iii.getContentDescription();
    }

    /* renamed from: l丨, reason: contains not printable characters */
    public void m1268l(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3150IL1Iii.setVisibleToUser(z);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1269lLi1LL(CharSequence charSequence, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i < 19 || i >= 26) {
            return;
        }
        m1256iILLL1();
        LLL(view);
        ClickableSpan[] clickableSpanArrLlLI1 = LlLI1(charSequence);
        if (clickableSpanArrLlLI1 == null || clickableSpanArrLlLI1.length <= 0) {
            return;
        }
        m1266lIlii().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", ILil.p020IiL.I1I.accessibility_action_clickable_span);
        SparseArray<WeakReference<ClickableSpan>> sparseArrayIIi1 = iIi1(view);
        for (int i2 = 0; clickableSpanArrLlLI1 != null && i2 < clickableSpanArrLlLI1.length; i2++) {
            int iM1279l = m1279l(clickableSpanArrLlLI1[i2], sparseArrayIIi1);
            sparseArrayIIi1.put(iM1279l, new WeakReference<>(clickableSpanArrLlLI1[i2]));
            Ilil(clickableSpanArrLlLI1[i2], (Spanned) charSequence, iM1279l);
        }
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m1270lliiI1(IL1Iii iL1Iii) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f3150IL1Iii.removeAction((AccessibilityNodeInfo.AccessibilityAction) iL1Iii.f3155IL1Iii);
        }
        return false;
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public void m1271li11(Rect rect) {
        this.f3150IL1Iii.setBoundsInScreen(rect);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m1250Ll1(rect);
        sb.append("; boundsInParent: " + rect);
        m1264lIiI(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(iIlLiL());
        sb.append("; className: ");
        sb.append(Lil());
        sb.append("; text: ");
        sb.append(m1278lL());
        sb.append("; contentDescription: ");
        sb.append(m1267llL1ii());
        sb.append("; viewId: ");
        sb.append(I11L());
        sb.append("; checkable: ");
        sb.append(m1252LlLLL());
        sb.append("; checked: ");
        sb.append(m1265lIII());
        sb.append("; focusable: ");
        sb.append(m1281LLlI1());
        sb.append("; focused: ");
        sb.append(m1280());
        sb.append("; selected: ");
        sb.append(m1276iILLl());
        sb.append("; clickable: ");
        sb.append(LL1IL());
        sb.append("; longClickable: ");
        sb.append(llI());
        sb.append("; enabled: ");
        sb.append(m1245L111());
        sb.append("; password: ");
        sb.append(m1262l1IIi1());
        sb.append("; scrollable: " + m1251L1l());
        sb.append("; [");
        int iM1277il = m1277il();
        while (iM1277il != 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(iM1277il);
            iM1277il &= ~iNumberOfTrailingZeros;
            sb.append(m1234L11I(iNumberOfTrailingZeros));
            if (iM1277il != 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: 丨1, reason: contains not printable characters */
    public void m12721(View view) {
        this.f3149I1I = -1;
        this.f3150IL1Iii.setSource(view);
    }

    /* renamed from: 丨1丨iIl, reason: contains not printable characters */
    public AccessibilityNodeInfo m12731iIl() {
        return this.f3150IL1Iii;
    }

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m1274i11i(boolean z) {
        this.f3150IL1Iii.setEnabled(z);
    }

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m1275i11LL(CharSequence charSequence) {
        this.f3150IL1Iii.setPackageName(charSequence);
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m1276iILLl() {
        return this.f3150IL1Iii.isSelected();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public int m1277il() {
        return this.f3150IL1Iii.getActions();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public CharSequence m1278lL() {
        if (!llliI()) {
            return this.f3150IL1Iii.getText();
        }
        List<Integer> listM1244IiL = m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listM1244IiL2 = m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listM1244IiL3 = m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listM1244IiL4 = m1244IiL("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3150IL1Iii.getText(), 0, this.f3150IL1Iii.getText().length()));
        for (int i = 0; i < listM1244IiL.size(); i++) {
            spannableString.setSpan(new ILil.p020IiL.p021ILl.LL1IL.IL1Iii(listM1244IiL4.get(i).intValue(), this, m1266lIlii().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listM1244IiL.get(i).intValue(), listM1244IiL2.get(i).intValue(), listM1244IiL3.get(i).intValue());
        }
        return spannableString;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final int m1279l(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f697IL;
        f697IL = i2 + 1;
        return i2;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public boolean m1280() {
        return this.f3150IL1Iii.isFocused();
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean m1281LLlI1() {
        return this.f3150IL1Iii.isFocusable();
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m12821() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f3150IL1Iii.isAccessibilityFocused();
        }
        return false;
    }
}
