package I1I.Ilil.Ilil.ILil;

import I1I.I1I.ILil.lL;
import I1I.I1I.p000IL.lIlii;
import I1I.Ilil.Ilil.IL1Iii.IL;
import I1I.Ilil.Ilil.ILil.ILil;
import ILil.p020IiL.p021ILl.LL1IL.I1I;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.flexbox.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.opencv.calib3d.Calib3d;

/* compiled from: UiObject.java */
/* renamed from: I1I.Ilil.Ilil.ILil.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final String f234lLi1LL = I1I.IL1Iii.IL1Iii(new byte[]{98, 91, 122, 80, 94, 85, 84, 70}, I1I.IL1Iii.IL1Iii(new byte[]{6, 10, 80, 83, 13, 7}, I1I.IL1Iii.IL1Iii(new byte[]{80, 13, 80, 80, 12, 6}, "a55151")));

    /* renamed from: I1I, reason: collision with root package name */
    public String f2653I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public AccessibilityNodeInfo f2654IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public List<AccessibilityNodeInfo> f2655ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f2656Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f235IL;

    public lLi1LL(List<AccessibilityNodeInfo> list, IL il, int i, int i2) {
        this.f2654IL1Iii = null;
        this.f2655ILil = null;
        this.f2653I1I = BuildConfig.FLAVOR;
        this.f235IL = 0;
        this.f2655ILil = list;
        this.f235IL = i;
        this.f2656Ilil = i2;
    }

    public static lLi1LL I11L(List<AccessibilityNodeInfo> list, IL il) {
        return new lLi1LL(list, il, 0, 0);
    }

    public static lLi1LL I11li1(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new lLi1LL(accessibilityNodeInfo, (IL) null, 0, -1);
    }

    public static Bundle ILil(ILil[] iLilArr) {
        Bundle bundle = new Bundle();
        for (ILil iLil : iLilArr) {
            iLil.IL1Iii(bundle);
        }
        return bundle;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public static lLi1LL m552lL(AccessibilityNodeInfo accessibilityNodeInfo, IL il) {
        return new lLi1LL(accessibilityNodeInfo, il, 0, -1);
    }

    public boolean I1() {
        return iIilII1(4096);
    }

    public Rect I1I() {
        int i;
        int i2;
        if (this.f2655ILil != null) {
            try {
                Point pointILI1Ll = lIlii.ILI1Ll();
                if (lL.I1I().ILil() % 2 != 0) {
                    i = pointILI1Ll.y;
                    i2 = pointILI1Ll.x;
                } else {
                    i = pointILI1Ll.x;
                    i2 = pointILI1Ll.y;
                }
                Rect rect = new Rect(0, 0, i, i2);
                I1I.Ilil.Ilil.IL1Iii.lLi1LL.I1I(rect);
                return rect;
            } catch (Exception unused) {
            }
        }
        return I1I.Ilil.Ilil.IL1Iii.lLi1LL.ILil(this.f2654IL1Iii);
    }

    public boolean I1IILIIL() {
        try {
            return this.f2654IL1Iii.isScrollable();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public lLi1LL m553I1L11L() {
        AccessibilityNodeInfo parent;
        try {
            if (this.f2655ILil == null && (parent = this.f2654IL1Iii.getParent()) != null) {
                return new lLi1LL(parent, this.f235IL - 1, -1);
            }
            return null;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean m554IIiI() {
        try {
            return this.f2654IL1Iii.isEditable();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean IL1Iii() {
        return iIilII1(64);
    }

    public boolean ILL() {
        return iIilII1(128);
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean m555ILLIi() {
        try {
            return this.f2654IL1Iii.isPassword();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m556ILl() {
        try {
            return this.f2654IL1Iii.isClickable();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean Ilil() {
        try {
            return this.f2654IL1Iii.isCheckable();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public int m557I() {
        try {
            if (this.f2654IL1Iii.getCollectionItemInfo() == null) {
                return -1;
            }
            return this.f2654IL1Iii.getCollectionItemInfo().getRowSpan();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public CharSequence m558IIi() {
        try {
            return this.f2654IL1Iii.isPassword() ? BuildConfig.FLAVOR : this.f2654IL1Iii.getText();
        } catch (Exception unused) {
            return BuildConfig.FLAVOR;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Rect m559IL() {
        int i;
        int i2;
        if (this.f2655ILil != null) {
            try {
                Point pointILI1Ll = lIlii.ILI1Ll();
                if (lL.I1I().ILil() % 2 != 0) {
                    i = pointILI1Ll.y;
                    i2 = pointILI1Ll.x;
                } else {
                    i = pointILI1Ll.x;
                    i2 = pointILI1Ll.y;
                }
                Rect rect = new Rect(0, 0, i, i2);
                I1I.Ilil.Ilil.IL1Iii.lLi1LL.I1I(rect);
                return rect;
            } catch (Exception unused) {
            }
        }
        return I1I.Ilil.Ilil.IL1Iii.lLi1LL.IL1Iii(this.f2654IL1Iii);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int m560IiL() {
        try {
            List<AccessibilityNodeInfo> list = this.f2655ILil;
            return list != null ? list.size() : this.f2654IL1Iii.getChildCount();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public boolean m561L11() {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return this.f2654IL1Iii.isContextClickable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean m562L111() {
        return iIilII1(Calib3d.CALIB_TILTED_MODEL);
    }

    public boolean L1iI1() {
        return iIilII1(I1I.IL1Iii.f704lIlii.ILil());
    }

    public boolean LI11(String str) {
        return m576ili11(Calib3d.CALIB_FIX_TANGENT_DIST, new ILil.C0022ILil(I1I.IL1Iii.IL1Iii(new byte[]{116, 38, 48, 112, 126, 119, 106, 36, 54, 126, 100, 116, 112, 43, 48, 102, 98, 124, 97, 58, 48, 124, 105, 109, 106, 38, 44, 120, 99, 106, 112, 52, 49, 124, 127, 122, 112}, I1I.IL1Iii.IL1Iii(new byte[]{87, 87, 86, 92, 4, 0}, I1I.IL1Iii.IL1Iii(new byte[]{1, 11, 6, 86, 83, 13}, "c943f4"))), str));
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public void m563LIl() {
        try {
            this.f2654IL1Iii.recycle();
        } catch (Exception e) {
            Log.w(f234lLi1LL, this.f2653I1I, e);
        }
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public String m564LIll() {
        try {
            return this.f2654IL1Iii.getViewIdResourceName();
        } catch (Exception unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public boolean LL() {
        try {
            return this.f2654IL1Iii.isVisibleToUser();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean LL1IL() {
        try {
            return this.f2654IL1Iii.isEnabled();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean LLL() {
        try {
            return this.f2654IL1Iii.isLongClickable();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean LiL1() {
        return iIilII1(I1I.IL1Iii.f703lIiI.ILil());
    }

    public String Liil1L1l() {
        CharSequence text;
        try {
            text = this.f2654IL1Iii.getText();
        } catch (Exception unused) {
            text = null;
        }
        return text == null ? BuildConfig.FLAVOR : text.toString();
    }

    public boolean Lil() {
        return iIilII1(Calib3d.CALIB_FIX_TAUX_TAUY);
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public boolean m565LlIl() {
        try {
            return this.f2654IL1Iii.isDismissable();
        } catch (Exception unused) {
            return false;
        }
    }

    public int LlLI1() {
        try {
            if (this.f2654IL1Iii.getCollectionItemInfo() == null) {
                return -1;
            }
            return this.f2654IL1Iii.getCollectionItemInfo().getColumnIndex();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int m566LlLiLL() {
        try {
            if (this.f2654IL1Iii.getCollectionInfo() == null) {
                return 0;
            }
            return this.f2654IL1Iii.getCollectionInfo().getRowCount();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m567Ll1() {
        return iIilII1(2);
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m568L1l(Rect rect) {
        int i;
        int i2;
        try {
            if (this.f2655ILil == null) {
                this.f2654IL1Iii.getBoundsInScreen(rect);
                return;
            }
            Point pointILI1Ll = lIlii.ILI1Ll();
            if (lL.I1I().ILil() % 2 != 0) {
                i = pointILI1Ll.y;
                i2 = pointILI1Ll.x;
            } else {
                i = pointILI1Ll.x;
                i2 = pointILI1Ll.y;
            }
            rect.left = 0;
            rect.top = 0;
            rect.right = i;
            rect.bottom = i2;
        } catch (Exception unused) {
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public iILLL1 m569L11I() {
        int iM560IiL = m560IiL();
        ArrayList arrayList = new ArrayList(iM560IiL);
        for (int i = 0; i < iM560IiL; i++) {
            arrayList.add(m573iILLL1(i));
        }
        return iILLL1.m549IL(arrayList);
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m570LlLLL() {
        return iIilII1(1048576);
    }

    public boolean i1(int i, Bundle bundle) {
        try {
            return this.f2654IL1Iii.performAction(i, bundle);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public int iI() {
        try {
            if (this.f2654IL1Iii.getCollectionItemInfo() == null) {
                return -1;
            }
            return this.f2654IL1Iii.getCollectionItemInfo().getRowIndex();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public String m571iI1iI() {
        CharSequence packageName;
        try {
            packageName = this.f2654IL1Iii.getPackageName();
        } catch (Exception unused) {
            packageName = null;
        }
        if (packageName == null) {
            return null;
        }
        return packageName.toString();
    }

    public boolean iIi1() {
        return iIilII1(I1I.IL1Iii.iIi1.ILil());
    }

    public boolean iIilII1(int i) {
        try {
            return this.f2654IL1Iii.performAction(i);
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{44, 108}, I1I.IL1Iii.IL1Iii(new byte[]{3, 13, 85, 95, 90, 15}, I1I.IL1Iii.IL1Iii(new byte[]{89, 92, 4, 85, 82, 12}, "8e3305"))), I1I.IL1Iii.IL1Iii(new byte[]{68, 86, 16, 81, 95, 22, 89, 114, 1, 67, 89, 11, 90, 27}, I1I.IL1Iii.IL1Iii(new byte[]{81, 7, 90, 15, 5, 81}, I1I.IL1Iii.IL1Iii(new byte[]{80, 80, 91, 91, 80, 81}, "5dcced"))) + i + I1I.IL1Iii.IL1Iii(new byte[]{77, 24, 92, 65, 71, 92, 89, 6}, I1I.IL1Iii.IL1Iii(new byte[]{6, 15, 93, 82, 7, 82}, I1I.IL1Iii.IL1Iii(new byte[]{80, 6, 81, 5, 6, 7}, "215d44"))) + e.toString());
            return false;
        }
    }

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean m572iIl1il(int i, int i2) {
        return m576ili11(131072, new ILil.IL(I1I.IL1Iii.IL1Iii(new byte[]{114, 113, 98, 44, 118, 122, 108, 115, 100, 34, 108, 121, 118, 124, 98, 58, 106, 113, 127, 119, 117, 49, 112, 123, 125, 109, 101, 49, 120, 102, 103, 109, 127, 43, 109}, I1I.IL1Iii.IL1Iii(new byte[]{81, 87, 87, 82, 10, 87}, I1I.IL1Iii.IL1Iii(new byte[]{90, 82, 88, 0, 1, 82}, "879721"))), i), new ILil.IL(I1I.IL1Iii.IL1Iii(new byte[]{34, 115, 98, 126, 42, 126, 60, 113, 100, 112, 48, 125, 38, 126, 98, 104, 54, 117, 47, 117, 117, 99, 44, 127, 45, 111, 115, 121, 33, 111, 42, 126, 98}, I1I.IL1Iii.IL1Iii(new byte[]{83, 4, 15, 81, 84, 5}, I1I.IL1Iii.IL1Iii(new byte[]{84, 13, 92, 95, 9, 4}, "d9e981"))), i2));
    }

    public boolean iIlLiL() {
        return iIilII1(16384);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public lLi1LL m573iILLL1(int i) {
        try {
            List<AccessibilityNodeInfo> list = this.f2655ILil;
            AccessibilityNodeInfo child = list != null ? list.get(i) : this.f2654IL1Iii.getChild(i);
            if (child == null) {
                return null;
            }
            return new lLi1LL(child, this.f235IL + 1, i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean m574iILilI() {
        return iIilII1(I1I.IL1Iii.f705llL1ii.ILil());
    }

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean m575iiIIi11() {
        return iIilII1(8192);
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public boolean m576ili11(int i, ILil... iLilArr) {
        try {
            return this.f2654IL1Iii.performAction(i, ILil(iLilArr));
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean ill1LI1l() {
        return iIilII1(4);
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public int m577ill() {
        return this.f2656Ilil;
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m578l1IIi1(Rect rect) {
        try {
            this.f2654IL1Iii.getBoundsInParent(rect);
        } catch (Exception unused) {
        }
    }

    public boolean l1Lll() {
        return iIilII1(I1I.IL1Iii.Lil.ILil());
    }

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean m579lIIiIlL() {
        try {
            return this.f2654IL1Iii.isSelected();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m580lIiI() {
        return iIilII1(16);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public int m581lIII() {
        if (Build.VERSION.SDK_INT < 24) {
            return 0;
        }
        try {
            return this.f2654IL1Iii.getDrawingOrder();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int m582lIlii() {
        try {
            if (this.f2654IL1Iii.getCollectionItemInfo() == null) {
                return -1;
            }
            return this.f2654IL1Iii.getCollectionItemInfo().getColumnSpan();
        } catch (Exception unused) {
            return -1;
        }
    }

    public boolean lL(int i, int i2) {
        return m576ili11(I1I.IL1Iii.f698ILl.ILil(), new ILil.IL(I1I.IL1Iii.IL1Iii(new byte[]{86, 13, 85, 64, 11, 88, 83, 77, 71, 91, 1, 70, 25, 2, 82, 81, 1, 66, 68, 10, 83, 91, 8, 88, 67, 26, 31, 83, 7, 69, 94, 12, 95, 28, 37, 99, 112, 54, 124, 119, 42, 101, 104, 49, 126, 101, 59, 120, 121, 55}, I1I.IL1Iii.IL1Iii(new byte[]{0, 83, 83, 10, 86, 4}, I1I.IL1Iii.IL1Iii(new byte[]{7, 84, 81, 91, 81, 6}, "0d3cc3"))), i), new ILil.IL(I1I.IL1Iii.IL1Iii(new byte[]{4, 88, 81, 71, 14, 11, 1, 24, 67, 92, 4, 21, 75, 87, 86, 86, 4, 17, 22, 95, 87, 92, 13, 11, 17, 79, 27, 84, 2, 22, 12, 89, 91, 27, 32, 48, 34, 99, 120, 112, 47, 54, 58, 117, 122, 121, 52, 47, 43, 105, 124, 123, 53}, I1I.IL1Iii.IL1Iii(new byte[]{7, 83, 80, 4, 5, 90}, I1I.IL1Iii.IL1Iii(new byte[]{91, 87, 82, 8, 81, 12}, "927954"))), i2));
    }

    public boolean llI() {
        try {
            return this.f2654IL1Iii.isFocused();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean llliI() {
        return iIilII1(65536);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m583llL1ii() {
        try {
            if (this.f2654IL1Iii.getCollectionInfo() == null) {
                return 0;
            }
            return this.f2654IL1Iii.getCollectionInfo().getColumnCount();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m584lLi1LL() {
        try {
            return this.f2654IL1Iii.isChecked();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m585lliiI1() {
        return iIilII1(32);
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean m586li11() {
        return iIilII1(32768);
    }

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean m587i11i() {
        return iIilII1(I1I.IL1Iii.LlLI1.ILil());
    }

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean m588i11LL(float f) {
        return m576ili11(I1I.IL1Iii.iIlLiL.ILil(), new ILil.I1I(I1I.IL1Iii.IL1Iii(new byte[]{82, 89, 80, 20, 13, 94, 87, 25, 66, 15, 7, 64, 29, 86, 87, 5, 7, 68, 64, 94, 86, 15, 14, 94, 71, 78, 26, 7, 1, 67, 90, 88, 90, 72, 35, 101, 116, 98, 121, 35, 44, 99, 108, 103, 102, 41, 37, 101, 118, 100, 103, 57, 52, 118, 127, 98, 113}, I1I.IL1Iii.IL1Iii(new byte[]{7, 82, 2, 95, 84, 86}, I1I.IL1Iii.IL1Iii(new byte[]{4, 93, 15, 10, 14, 87}, "089386"))), f));
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public AccessibilityNodeInfo m589iILLl() {
        return this.f2654IL1Iii;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public String m590il() {
        CharSequence className;
        try {
            className = this.f2654IL1Iii.getClassName();
        } catch (Exception unused) {
            className = null;
        }
        if (className == null) {
            return null;
        }
        return className.toString();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public int m591l() {
        return this.f235IL;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public boolean m592() {
        try {
            return this.f2654IL1Iii.isFocusable();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean m593LLlI1() {
        return iIilII1(1);
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public String m5941() {
        CharSequence contentDescription;
        try {
            contentDescription = this.f2654IL1Iii.getContentDescription();
        } catch (Exception unused) {
            contentDescription = null;
        }
        if (contentDescription == null) {
            return null;
        }
        return contentDescription.toString();
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean m595() {
        try {
            return this.f2654IL1Iii.isAccessibilityFocused();
        } catch (Exception unused) {
            return false;
        }
    }

    public lLi1LL(AccessibilityNodeInfo accessibilityNodeInfo, IL il, int i, int i2) {
        this.f2654IL1Iii = null;
        this.f2655ILil = null;
        this.f2653I1I = BuildConfig.FLAVOR;
        this.f235IL = 0;
        this.f2654IL1Iii = accessibilityNodeInfo;
        this.f235IL = i;
        this.f2656Ilil = i2;
    }

    public lLi1LL(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
        this(accessibilityNodeInfo, (IL) null, i, i2);
    }
}
