package ILil.p037lLi1LL.ILil;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.Guideline;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ConstraintSet.java */
/* loaded from: classes.dex */
public class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public static SparseIntArray f3647I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public static final int[] f3648ILil = {0, 4, 8};

    /* renamed from: IL1Iii, reason: collision with root package name */
    public HashMap<Integer, ILil> f3649IL1Iii = new HashMap<>();

    /* compiled from: ConstraintSet.java */
    public static class ILil {
        public float I1;
        public String I11L;
        public float I11li1;

        /* renamed from: I1I, reason: collision with root package name */
        public int f3650I1I;
        public int I1IILIIL;

        /* renamed from: I1L丨11L, reason: contains not printable characters */
        public float f1088I1L11L;

        /* renamed from: IIi丨丨I, reason: contains not printable characters */
        public float f1089IIiI;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3651IL1Iii;
        public int ILL;

        /* renamed from: ILL丨Ii, reason: contains not printable characters */
        public boolean f1090ILLIi;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3652ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public int f1091ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3653Ilil;

        /* renamed from: I丨, reason: contains not printable characters */
        public float f1092I;

        /* renamed from: I丨Ii, reason: contains not printable characters */
        public int f1093IIi;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1094IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int f1095IiL;

        /* renamed from: L11丨, reason: contains not printable characters */
        public int f1096L11;

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public int f1097L111;
        public boolean L1iI1;
        public float LI11;

        /* renamed from: LI丨l, reason: contains not printable characters */
        public float f1098LIl;

        /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public int f1099LIll;
        public int LL;
        public int LL1IL;
        public int LLL;
        public boolean LiL1;
        public int Liil1L1l;
        public int Lil;

        /* renamed from: LlIl丨, reason: contains not printable characters */
        public int f1100LlIl;
        public int LlLI1;

        /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
        public float f1101LlLiLL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public int f1102Ll1;

        /* renamed from: L丨1l, reason: contains not printable characters */
        public int f1103L1l;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f1104L11I;

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public int f1105LlLLL;
        public float i1;
        public float iI;

        /* renamed from: iI1i丨I, reason: contains not printable characters */
        public int f1106iI1iI;
        public int iIi1;
        public float iIilII1;

        /* renamed from: iIl1il丨, reason: contains not printable characters */
        public float f1107iIl1il;
        public int iIlLiL;

        /* renamed from: iI丨1LI, reason: contains not printable characters */
        public String f1108iI1LI;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public float f1109iILLL1;

        /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
        public float f1110iILilI;

        /* renamed from: iiIIi丨11, reason: contains not printable characters */
        public float f1111iiIIi11;

        /* renamed from: ili丨11, reason: contains not printable characters */
        public float f1112ili11;
        public int ill1LI1l;

        /* renamed from: il丨l丨, reason: contains not printable characters */
        public int f1113ill;

        /* renamed from: i丨1I1I1l, reason: contains not printable characters */
        public int[] f1114i1I1I1l;

        /* renamed from: l1IIi1丨, reason: contains not printable characters */
        public int f1115l1IIi1;
        public int l1Lll;

        /* renamed from: lIIiIlL丨, reason: contains not printable characters */
        public int f1116lIIiIlL;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public int f1117lIiI;

        /* renamed from: lI丨II, reason: contains not printable characters */
        public int f1118lIII;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public int f1119lIlii;
        public int lL;
        public int llI;
        public int llliI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f1120llL1ii;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1121lLi1LL;

        /* renamed from: l丨liiI1, reason: contains not printable characters */
        public float f1122lliiI1;

        /* renamed from: l丨丨i11, reason: contains not printable characters */
        public float f1123li11;

        /* renamed from: 丨i1丨1i, reason: contains not printable characters */
        public boolean f1124i11i;

        /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
        public int f1125i11LL;

        /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public int f1126iILLl;

        /* renamed from: 丨il, reason: contains not printable characters */
        public int f1127il;

        /* renamed from: 丨lL, reason: contains not printable characters */
        public float f1128lL;

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public int f1129l;

        /* renamed from: 丨丨, reason: contains not printable characters */
        public int f1130;

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public int f1131LLlI1;

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public float f11321;

        /* renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f1133;

        public ILil() {
            this.f3651IL1Iii = false;
            this.f3653Ilil = -1;
            this.f1121lLi1LL = -1;
            this.f1109iILLL1 = -1.0f;
            this.f1095IiL = -1;
            this.f1104L11I = -1;
            this.f1127il = -1;
            this.ILL = -1;
            this.f1102Ll1 = -1;
            this.f1117lIiI = -1;
            this.f1091ILl = -1;
            this.Lil = -1;
            this.LlLI1 = -1;
            this.f1120llL1ii = -1;
            this.f1119lIlii = -1;
            this.iIi1 = -1;
            this.iIlLiL = -1;
            this.I11li1 = 0.5f;
            this.f1128lL = 0.5f;
            this.I11L = null;
            this.llliI = -1;
            this.f1129l = 0;
            this.f11321 = 0.0f;
            this.f1105LlLLL = -1;
            this.f1118lIII = -1;
            this.LL1IL = -1;
            this.f1097L111 = -1;
            this.f1131LLlI1 = -1;
            this.f1130 = -1;
            this.llI = -1;
            this.f1115l1IIi1 = -1;
            this.f1103L1l = -1;
            this.f1126iILLl = 0;
            this.f1093IIi = -1;
            this.f1099LIll = -1;
            this.f1113ill = -1;
            this.f1133 = -1;
            this.f1096L11 = -1;
            this.f1100LlIl = -1;
            this.f1089IIiI = 0.0f;
            this.f1122lliiI1 = 0.0f;
            this.LLL = 0;
            this.f1106iI1iI = 0;
            this.f1088I1L11L = 1.0f;
            this.f1090ILLIi = false;
            this.f1123li11 = 0.0f;
            this.iIilII1 = 0.0f;
            this.i1 = 0.0f;
            this.f1112ili11 = 0.0f;
            this.f1098LIl = 1.0f;
            this.iI = 1.0f;
            this.f1101LlLiLL = Float.NaN;
            this.f1092I = Float.NaN;
            this.f1111iiIIi11 = 0.0f;
            this.f1110iILilI = 0.0f;
            this.I1 = 0.0f;
            this.f1124i11i = false;
            this.L1iI1 = false;
            this.lL = 0;
            this.l1Lll = 0;
            this.I1IILIIL = -1;
            this.ill1LI1l = -1;
            this.f1116lIIiIlL = -1;
            this.f1125i11LL = -1;
            this.f1107iIl1il = 1.0f;
            this.LI11 = 1.0f;
            this.LiL1 = false;
            this.Liil1L1l = -1;
            this.LL = -1;
        }

        public void I1I(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.f1596IL = this.f1095IiL;
            layoutParams.f4039Ilil = this.f1104L11I;
            layoutParams.f1619lLi1LL = this.f1127il;
            layoutParams.f1609iILLL1 = this.ILL;
            layoutParams.f1597IiL = this.f1102Ll1;
            layoutParams.f1606L11I = this.f1117lIiI;
            layoutParams.f1624il = this.f1091ILl;
            layoutParams.ILL = this.Lil;
            layoutParams.f1604Ll1 = this.LlLI1;
            layoutParams.LlLI1 = this.f1120llL1ii;
            layoutParams.f1618llL1ii = this.f1119lIlii;
            layoutParams.f1617lIlii = this.iIi1;
            layoutParams.iIi1 = this.iIlLiL;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.f1097L111;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = this.f1131LLlI1;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f1130;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.llI;
            layoutParams.llliI = this.f1100LlIl;
            layoutParams.f1626l = this.f1096L11;
            layoutParams.f16291 = this.I11li1;
            layoutParams.f1607LlLLL = this.f1128lL;
            layoutParams.f1615lIiI = this.llliI;
            layoutParams.f1593ILl = this.f1129l;
            layoutParams.Lil = this.f11321;
            layoutParams.f1616lIII = this.I11L;
            layoutParams.f1602LlIl = this.f1105LlLLL;
            layoutParams.f1591IIiI = this.f1118lIII;
            layoutParams.f1628LLlI1 = this.f1089IIiI;
            layoutParams.f1599L111 = this.f1122lliiI1;
            layoutParams.llI = this.f1106iI1iI;
            layoutParams.f1627 = this.LLL;
            layoutParams.LLL = this.f1124i11i;
            layoutParams.f1608iI1iI = this.L1iI1;
            layoutParams.f1614l1IIi1 = this.lL;
            layoutParams.f1605L1l = this.l1Lll;
            layoutParams.f1601LIll = this.I1IILIIL;
            layoutParams.f1613ill = this.ill1LI1l;
            layoutParams.f1623iILLl = this.f1116lIIiIlL;
            layoutParams.f1595IIi = this.f1125i11LL;
            layoutParams.f1630 = this.f1107iIl1il;
            layoutParams.f1598L11 = this.LI11;
            layoutParams.f1620lliiI1 = this.LL1IL;
            layoutParams.f4036I1I = this.f1109iILLL1;
            layoutParams.f4037IL1Iii = this.f3653Ilil;
            layoutParams.f4038ILil = this.f1121lLi1LL;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = this.f3652ILil;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f3650I1I;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.f1103L1l);
                layoutParams.setMarginEnd(this.f1115l1IIi1);
            }
            layoutParams.IL1Iii();
        }

        public final void Ilil(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.f1094IL = i;
            this.f1095IiL = layoutParams.f1596IL;
            this.f1104L11I = layoutParams.f4039Ilil;
            this.f1127il = layoutParams.f1619lLi1LL;
            this.ILL = layoutParams.f1609iILLL1;
            this.f1102Ll1 = layoutParams.f1597IiL;
            this.f1117lIiI = layoutParams.f1606L11I;
            this.f1091ILl = layoutParams.f1624il;
            this.Lil = layoutParams.ILL;
            this.LlLI1 = layoutParams.f1604Ll1;
            this.f1120llL1ii = layoutParams.LlLI1;
            this.f1119lIlii = layoutParams.f1618llL1ii;
            this.iIi1 = layoutParams.f1617lIlii;
            this.iIlLiL = layoutParams.iIi1;
            this.I11li1 = layoutParams.f16291;
            this.f1128lL = layoutParams.f1607LlLLL;
            this.I11L = layoutParams.f1616lIII;
            this.llliI = layoutParams.f1615lIiI;
            this.f1129l = layoutParams.f1593ILl;
            this.f11321 = layoutParams.Lil;
            this.f1105LlLLL = layoutParams.f1602LlIl;
            this.f1118lIII = layoutParams.f1591IIiI;
            this.LL1IL = layoutParams.f1620lliiI1;
            this.f1109iILLL1 = layoutParams.f4036I1I;
            this.f3653Ilil = layoutParams.f4037IL1Iii;
            this.f1121lLi1LL = layoutParams.f4038ILil;
            this.f3652ILil = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            this.f3650I1I = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            this.f1097L111 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            this.f1131LLlI1 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.f1130 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            this.llI = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.f1089IIiI = layoutParams.f1628LLlI1;
            this.f1122lliiI1 = layoutParams.f1599L111;
            this.f1106iI1iI = layoutParams.llI;
            this.LLL = layoutParams.f1627;
            boolean z = layoutParams.LLL;
            this.f1124i11i = z;
            this.L1iI1 = layoutParams.f1608iI1iI;
            this.lL = layoutParams.f1614l1IIi1;
            this.l1Lll = layoutParams.f1605L1l;
            this.f1124i11i = z;
            this.I1IILIIL = layoutParams.f1601LIll;
            this.ill1LI1l = layoutParams.f1613ill;
            this.f1116lIIiIlL = layoutParams.f1623iILLl;
            this.f1125i11LL = layoutParams.f1595IIi;
            this.f1107iIl1il = layoutParams.f1630;
            this.LI11 = layoutParams.f1598L11;
            if (Build.VERSION.SDK_INT >= 17) {
                this.f1115l1IIi1 = layoutParams.getMarginEnd();
                this.f1103L1l = layoutParams.getMarginStart();
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ILil clone() {
            ILil iLil = new ILil();
            iLil.f3651IL1Iii = this.f3651IL1Iii;
            iLil.f3652ILil = this.f3652ILil;
            iLil.f3650I1I = this.f3650I1I;
            iLil.f3653Ilil = this.f3653Ilil;
            iLil.f1121lLi1LL = this.f1121lLi1LL;
            iLil.f1109iILLL1 = this.f1109iILLL1;
            iLil.f1095IiL = this.f1095IiL;
            iLil.f1104L11I = this.f1104L11I;
            iLil.f1127il = this.f1127il;
            iLil.ILL = this.ILL;
            iLil.f1102Ll1 = this.f1102Ll1;
            iLil.f1117lIiI = this.f1117lIiI;
            iLil.f1091ILl = this.f1091ILl;
            iLil.Lil = this.Lil;
            iLil.LlLI1 = this.LlLI1;
            iLil.f1120llL1ii = this.f1120llL1ii;
            iLil.f1119lIlii = this.f1119lIlii;
            iLil.iIi1 = this.iIi1;
            iLil.iIlLiL = this.iIlLiL;
            iLil.I11li1 = this.I11li1;
            iLil.f1128lL = this.f1128lL;
            iLil.I11L = this.I11L;
            iLil.f1105LlLLL = this.f1105LlLLL;
            iLil.f1118lIII = this.f1118lIII;
            iLil.I11li1 = this.I11li1;
            iLil.I11li1 = this.I11li1;
            iLil.I11li1 = this.I11li1;
            iLil.I11li1 = this.I11li1;
            iLil.I11li1 = this.I11li1;
            iLil.LL1IL = this.LL1IL;
            iLil.f1097L111 = this.f1097L111;
            iLil.f1131LLlI1 = this.f1131LLlI1;
            iLil.f1130 = this.f1130;
            iLil.llI = this.llI;
            iLil.f1115l1IIi1 = this.f1115l1IIi1;
            iLil.f1103L1l = this.f1103L1l;
            iLil.f1126iILLl = this.f1126iILLl;
            iLil.f1093IIi = this.f1093IIi;
            iLil.f1099LIll = this.f1099LIll;
            iLil.f1113ill = this.f1113ill;
            iLil.f1133 = this.f1133;
            iLil.f1096L11 = this.f1096L11;
            iLil.f1100LlIl = this.f1100LlIl;
            iLil.f1089IIiI = this.f1089IIiI;
            iLil.f1122lliiI1 = this.f1122lliiI1;
            iLil.LLL = this.LLL;
            iLil.f1106iI1iI = this.f1106iI1iI;
            iLil.f1088I1L11L = this.f1088I1L11L;
            iLil.f1090ILLIi = this.f1090ILLIi;
            iLil.f1123li11 = this.f1123li11;
            iLil.iIilII1 = this.iIilII1;
            iLil.i1 = this.i1;
            iLil.f1112ili11 = this.f1112ili11;
            iLil.f1098LIl = this.f1098LIl;
            iLil.iI = this.iI;
            iLil.f1101LlLiLL = this.f1101LlLiLL;
            iLil.f1092I = this.f1092I;
            iLil.f1111iiIIi11 = this.f1111iiIIi11;
            iLil.f1110iILilI = this.f1110iILilI;
            iLil.I1 = this.I1;
            iLil.f1124i11i = this.f1124i11i;
            iLil.L1iI1 = this.L1iI1;
            iLil.lL = this.lL;
            iLil.l1Lll = this.l1Lll;
            iLil.I1IILIIL = this.I1IILIIL;
            iLil.ill1LI1l = this.ill1LI1l;
            iLil.f1116lIIiIlL = this.f1116lIIiIlL;
            iLil.f1125i11LL = this.f1125i11LL;
            iLil.f1107iIl1il = this.f1107iIl1il;
            iLil.LI11 = this.LI11;
            iLil.Liil1L1l = this.Liil1L1l;
            iLil.LL = this.LL;
            int[] iArr = this.f1114i1I1I1l;
            if (iArr != null) {
                iLil.f1114i1I1I1l = Arrays.copyOf(iArr, iArr.length);
            }
            iLil.llliI = this.llliI;
            iLil.f1129l = this.f1129l;
            iLil.f11321 = this.f11321;
            iLil.LiL1 = this.LiL1;
            return iLil;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m1934iILLL1(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            m1935lLi1LL(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                this.LL = 1;
                Barrier barrier = (Barrier) constraintHelper;
                this.Liil1L1l = barrier.getType();
                this.f1114i1I1I1l = barrier.getReferencedIds();
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m1935lLi1LL(int i, Constraints.LayoutParams layoutParams) {
            Ilil(i, layoutParams);
            this.f1088I1L11L = layoutParams.ill1LI1l;
            this.iIilII1 = layoutParams.f1631iIl1il;
            this.i1 = layoutParams.LI11;
            this.f1112ili11 = layoutParams.LiL1;
            this.f1098LIl = layoutParams.Liil1L1l;
            this.iI = layoutParams.LL;
            this.f1101LlLiLL = layoutParams.f1633i1I1I1l;
            this.f1092I = layoutParams.f1632iI1LI;
            this.f1111iiIIi11 = layoutParams.f16361;
            this.f1110iILilI = layoutParams.f1634iILiiLl;
            this.I1 = layoutParams.ILI1Ll;
            this.f1123li11 = layoutParams.f1637i11LL;
            this.f1090ILLIi = layoutParams.f1635lIIiIlL;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3647I1I = sparseIntArray;
        sparseIntArray.append(I1I.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintRight_toRightOf, 30);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintTop_toTopOf, 36);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        f3647I1I.append(I1I.ConstraintSet_layout_editor_absoluteX, 6);
        f3647I1I.append(I1I.ConstraintSet_layout_editor_absoluteY, 7);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintGuide_begin, 17);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintGuide_end, 18);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintGuide_percent, 19);
        f3647I1I.append(I1I.ConstraintSet_android_orientation, 27);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintStart_toEndOf, 32);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintStart_toStartOf, 33);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        f3647I1I.append(I1I.ConstraintSet_layout_goneMarginLeft, 13);
        f3647I1I.append(I1I.ConstraintSet_layout_goneMarginTop, 16);
        f3647I1I.append(I1I.ConstraintSet_layout_goneMarginRight, 14);
        f3647I1I.append(I1I.ConstraintSet_layout_goneMarginBottom, 11);
        f3647I1I.append(I1I.ConstraintSet_layout_goneMarginStart, 15);
        f3647I1I.append(I1I.ConstraintSet_layout_goneMarginEnd, 12);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintVertical_weight, 40);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHorizontal_weight, 39);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHorizontal_bias, 20);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintVertical_bias, 37);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintDimensionRatio, 5);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintLeft_creator, 75);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintTop_creator, 75);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintRight_creator, 75);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintBottom_creator, 75);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintBaseline_creator, 75);
        f3647I1I.append(I1I.ConstraintSet_android_layout_marginLeft, 24);
        f3647I1I.append(I1I.ConstraintSet_android_layout_marginRight, 28);
        f3647I1I.append(I1I.ConstraintSet_android_layout_marginStart, 31);
        f3647I1I.append(I1I.ConstraintSet_android_layout_marginEnd, 8);
        f3647I1I.append(I1I.ConstraintSet_android_layout_marginTop, 34);
        f3647I1I.append(I1I.ConstraintSet_android_layout_marginBottom, 2);
        f3647I1I.append(I1I.ConstraintSet_android_layout_width, 23);
        f3647I1I.append(I1I.ConstraintSet_android_layout_height, 21);
        f3647I1I.append(I1I.ConstraintSet_android_visibility, 22);
        f3647I1I.append(I1I.ConstraintSet_android_alpha, 43);
        f3647I1I.append(I1I.ConstraintSet_android_elevation, 44);
        f3647I1I.append(I1I.ConstraintSet_android_rotationX, 45);
        f3647I1I.append(I1I.ConstraintSet_android_rotationY, 46);
        f3647I1I.append(I1I.ConstraintSet_android_rotation, 60);
        f3647I1I.append(I1I.ConstraintSet_android_scaleX, 47);
        f3647I1I.append(I1I.ConstraintSet_android_scaleY, 48);
        f3647I1I.append(I1I.ConstraintSet_android_transformPivotX, 49);
        f3647I1I.append(I1I.ConstraintSet_android_transformPivotY, 50);
        f3647I1I.append(I1I.ConstraintSet_android_translationX, 51);
        f3647I1I.append(I1I.ConstraintSet_android_translationY, 52);
        f3647I1I.append(I1I.ConstraintSet_android_translationZ, 53);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintWidth_default, 54);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHeight_default, 55);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintWidth_max, 56);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHeight_max, 57);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintWidth_min, 58);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHeight_min, 59);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintCircle, 61);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintCircleRadius, 62);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintCircleAngle, 63);
        f3647I1I.append(I1I.ConstraintSet_android_id, 38);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintWidth_percent, 69);
        f3647I1I.append(I1I.ConstraintSet_layout_constraintHeight_percent, 70);
        f3647I1I.append(I1I.ConstraintSet_chainUseRtl, 71);
        f3647I1I.append(I1I.ConstraintSet_barrierDirection, 72);
        f3647I1I.append(I1I.ConstraintSet_constraint_referenced_ids, 73);
        f3647I1I.append(I1I.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m1930lLi1LL(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public final int[] I1I(View view, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        Object objI1I;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = ILil.p037lLi1LL.ILil.ILil.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objI1I = ((ConstraintLayout) view.getParent()).I1I(0, strTrim)) != null && (objI1I instanceof Integer)) {
                iIntValue = ((Integer) objI1I).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public void IL1Iii(ConstraintLayout constraintLayout) throws IllegalAccessException, IllegalArgumentException {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f3649IL1Iii.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (this.f3649IL1Iii.containsKey(Integer.valueOf(id))) {
                hashSet.remove(Integer.valueOf(id));
                ILil iLil = this.f3649IL1Iii.get(Integer.valueOf(id));
                if (childAt instanceof Barrier) {
                    iLil.LL = 1;
                }
                int i2 = iLil.LL;
                if (i2 != -1 && i2 == 1) {
                    Barrier barrier = (Barrier) childAt;
                    barrier.setId(id);
                    barrier.setType(iLil.Liil1L1l);
                    barrier.setAllowsGoneWidget(iLil.LiL1);
                    int[] iArr = iLil.f1114i1I1I1l;
                    if (iArr != null) {
                        barrier.setReferencedIds(iArr);
                    } else {
                        String str = iLil.f1108iI1LI;
                        if (str != null) {
                            int[] iArrI1I = I1I(barrier, str);
                            iLil.f1114i1I1I1l = iArrI1I;
                            barrier.setReferencedIds(iArrI1I);
                        }
                    }
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                iLil.I1I(layoutParams);
                childAt.setLayoutParams(layoutParams);
                childAt.setVisibility(iLil.f1126iILLl);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 17) {
                    childAt.setAlpha(iLil.f1088I1L11L);
                    childAt.setRotation(iLil.iIilII1);
                    childAt.setRotationX(iLil.i1);
                    childAt.setRotationY(iLil.f1112ili11);
                    childAt.setScaleX(iLil.f1098LIl);
                    childAt.setScaleY(iLil.iI);
                    if (!Float.isNaN(iLil.f1101LlLiLL)) {
                        childAt.setPivotX(iLil.f1101LlLiLL);
                    }
                    if (!Float.isNaN(iLil.f1092I)) {
                        childAt.setPivotY(iLil.f1092I);
                    }
                    childAt.setTranslationX(iLil.f1111iiIIi11);
                    childAt.setTranslationY(iLil.f1110iILilI);
                    if (i3 >= 21) {
                        childAt.setTranslationZ(iLil.I1);
                        if (iLil.f1090ILLIi) {
                            childAt.setElevation(iLil.f1123li11);
                        }
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ILil iLil2 = this.f3649IL1Iii.get(num);
            int i4 = iLil2.LL;
            if (i4 != -1 && i4 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = iLil2.f1114i1I1I1l;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = iLil2.f1108iI1LI;
                    if (str2 != null) {
                        int[] iArrI1I2 = I1I(barrier2, str2);
                        iLil2.f1114i1I1I1l = iArrI1I2;
                        barrier2.setReferencedIds(iArrI1I2);
                    }
                }
                barrier2.setType(iLil2.Liil1L1l);
                ConstraintLayout.LayoutParams layoutParamsIL1Iii = constraintLayout.generateDefaultLayoutParams();
                barrier2.m2350lLi1LL();
                iLil2.I1I(layoutParamsIL1Iii);
                constraintLayout.addView(barrier2, layoutParamsIL1Iii);
            }
            if (iLil2.f3651IL1Iii) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParamsIL1Iii2 = constraintLayout.generateDefaultLayoutParams();
                iLil2.I1I(layoutParamsIL1Iii2);
                constraintLayout.addView(guideline, layoutParamsIL1Iii2);
            }
        }
    }

    public void ILil(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f3649IL1Iii.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f3649IL1Iii.containsKey(Integer.valueOf(id))) {
                this.f3649IL1Iii.put(Integer.valueOf(id), new ILil());
            }
            ILil iLil = this.f3649IL1Iii.get(Integer.valueOf(id));
            if (childAt instanceof ConstraintHelper) {
                iLil.m1934iILLL1((ConstraintHelper) childAt, id, layoutParams);
            }
            iLil.m1935lLi1LL(id, layoutParams);
        }
    }

    public void Ilil(Context context, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    ILil iLilM1931IL = m1931IL(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        iLilM1931IL.f3651IL1Iii = true;
                    }
                    this.f3649IL1Iii.put(Integer.valueOf(iLilM1931IL.f1094IL), iLilM1931IL);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final ILil m1931IL(Context context, AttributeSet attributeSet) {
        ILil iLil = new ILil();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I1I.ConstraintSet);
        m1932iILLL1(iLil, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return iLil;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1932iILLL1(ILil iLil, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = f3647I1I.get(index);
            switch (i2) {
                case 1:
                    iLil.LlLI1 = m1930lLi1LL(typedArray, index, iLil.LlLI1);
                    break;
                case 2:
                    iLil.llI = typedArray.getDimensionPixelSize(index, iLil.llI);
                    break;
                case 3:
                    iLil.Lil = m1930lLi1LL(typedArray, index, iLil.Lil);
                    break;
                case 4:
                    iLil.f1091ILl = m1930lLi1LL(typedArray, index, iLil.f1091ILl);
                    break;
                case 5:
                    iLil.I11L = typedArray.getString(index);
                    break;
                case 6:
                    iLil.f1105LlLLL = typedArray.getDimensionPixelOffset(index, iLil.f1105LlLLL);
                    break;
                case 7:
                    iLil.f1118lIII = typedArray.getDimensionPixelOffset(index, iLil.f1118lIII);
                    break;
                case 8:
                    iLil.f1115l1IIi1 = typedArray.getDimensionPixelSize(index, iLil.f1115l1IIi1);
                    break;
                case 9:
                    iLil.iIlLiL = m1930lLi1LL(typedArray, index, iLil.iIlLiL);
                    break;
                case 10:
                    iLil.iIi1 = m1930lLi1LL(typedArray, index, iLil.iIi1);
                    break;
                case 11:
                    iLil.f1133 = typedArray.getDimensionPixelSize(index, iLil.f1133);
                    break;
                case 12:
                    iLil.f1096L11 = typedArray.getDimensionPixelSize(index, iLil.f1096L11);
                    break;
                case 13:
                    iLil.f1093IIi = typedArray.getDimensionPixelSize(index, iLil.f1093IIi);
                    break;
                case 14:
                    iLil.f1113ill = typedArray.getDimensionPixelSize(index, iLil.f1113ill);
                    break;
                case 15:
                    iLil.f1100LlIl = typedArray.getDimensionPixelSize(index, iLil.f1100LlIl);
                    break;
                case 16:
                    iLil.f1099LIll = typedArray.getDimensionPixelSize(index, iLil.f1099LIll);
                    break;
                case 17:
                    iLil.f3653Ilil = typedArray.getDimensionPixelOffset(index, iLil.f3653Ilil);
                    break;
                case 18:
                    iLil.f1121lLi1LL = typedArray.getDimensionPixelOffset(index, iLil.f1121lLi1LL);
                    break;
                case 19:
                    iLil.f1109iILLL1 = typedArray.getFloat(index, iLil.f1109iILLL1);
                    break;
                case 20:
                    iLil.I11li1 = typedArray.getFloat(index, iLil.I11li1);
                    break;
                case 21:
                    iLil.f3650I1I = typedArray.getLayoutDimension(index, iLil.f3650I1I);
                    break;
                case 22:
                    int i3 = typedArray.getInt(index, iLil.f1126iILLl);
                    iLil.f1126iILLl = i3;
                    iLil.f1126iILLl = f3648ILil[i3];
                    break;
                case 23:
                    iLil.f3652ILil = typedArray.getLayoutDimension(index, iLil.f3652ILil);
                    break;
                case 24:
                    iLil.f1097L111 = typedArray.getDimensionPixelSize(index, iLil.f1097L111);
                    break;
                case 25:
                    iLil.f1095IiL = m1930lLi1LL(typedArray, index, iLil.f1095IiL);
                    break;
                case 26:
                    iLil.f1104L11I = m1930lLi1LL(typedArray, index, iLil.f1104L11I);
                    break;
                case 27:
                    iLil.LL1IL = typedArray.getInt(index, iLil.LL1IL);
                    break;
                case 28:
                    iLil.f1131LLlI1 = typedArray.getDimensionPixelSize(index, iLil.f1131LLlI1);
                    break;
                case 29:
                    iLil.f1127il = m1930lLi1LL(typedArray, index, iLil.f1127il);
                    break;
                case 30:
                    iLil.ILL = m1930lLi1LL(typedArray, index, iLil.ILL);
                    break;
                case 31:
                    iLil.f1103L1l = typedArray.getDimensionPixelSize(index, iLil.f1103L1l);
                    break;
                case 32:
                    iLil.f1120llL1ii = m1930lLi1LL(typedArray, index, iLil.f1120llL1ii);
                    break;
                case 33:
                    iLil.f1119lIlii = m1930lLi1LL(typedArray, index, iLil.f1119lIlii);
                    break;
                case 34:
                    iLil.f1130 = typedArray.getDimensionPixelSize(index, iLil.f1130);
                    break;
                case 35:
                    iLil.f1117lIiI = m1930lLi1LL(typedArray, index, iLil.f1117lIiI);
                    break;
                case 36:
                    iLil.f1102Ll1 = m1930lLi1LL(typedArray, index, iLil.f1102Ll1);
                    break;
                case 37:
                    iLil.f1128lL = typedArray.getFloat(index, iLil.f1128lL);
                    break;
                case 38:
                    iLil.f1094IL = typedArray.getResourceId(index, iLil.f1094IL);
                    break;
                case 39:
                    iLil.f1122lliiI1 = typedArray.getFloat(index, iLil.f1122lliiI1);
                    break;
                case 40:
                    iLil.f1089IIiI = typedArray.getFloat(index, iLil.f1089IIiI);
                    break;
                case 41:
                    iLil.LLL = typedArray.getInt(index, iLil.LLL);
                    break;
                case 42:
                    iLil.f1106iI1iI = typedArray.getInt(index, iLil.f1106iI1iI);
                    break;
                case 43:
                    iLil.f1088I1L11L = typedArray.getFloat(index, iLil.f1088I1L11L);
                    break;
                case 44:
                    iLil.f1090ILLIi = true;
                    iLil.f1123li11 = typedArray.getDimension(index, iLil.f1123li11);
                    break;
                case 45:
                    iLil.i1 = typedArray.getFloat(index, iLil.i1);
                    break;
                case 46:
                    iLil.f1112ili11 = typedArray.getFloat(index, iLil.f1112ili11);
                    break;
                case 47:
                    iLil.f1098LIl = typedArray.getFloat(index, iLil.f1098LIl);
                    break;
                case 48:
                    iLil.iI = typedArray.getFloat(index, iLil.iI);
                    break;
                case 49:
                    iLil.f1101LlLiLL = typedArray.getFloat(index, iLil.f1101LlLiLL);
                    break;
                case 50:
                    iLil.f1092I = typedArray.getFloat(index, iLil.f1092I);
                    break;
                case 51:
                    iLil.f1111iiIIi11 = typedArray.getDimension(index, iLil.f1111iiIIi11);
                    break;
                case 52:
                    iLil.f1110iILilI = typedArray.getDimension(index, iLil.f1110iILilI);
                    break;
                case 53:
                    iLil.I1 = typedArray.getDimension(index, iLil.I1);
                    break;
                default:
                    switch (i2) {
                        case 60:
                            iLil.iIilII1 = typedArray.getFloat(index, iLil.iIilII1);
                            break;
                        case 61:
                            iLil.llliI = m1930lLi1LL(typedArray, index, iLil.llliI);
                            break;
                        case 62:
                            iLil.f1129l = typedArray.getDimensionPixelSize(index, iLil.f1129l);
                            break;
                        case 63:
                            iLil.f11321 = typedArray.getFloat(index, iLil.f11321);
                            break;
                        default:
                            switch (i2) {
                                case 69:
                                    iLil.f1107iIl1il = typedArray.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    iLil.LI11 = typedArray.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    iLil.Liil1L1l = typedArray.getInt(index, iLil.Liil1L1l);
                                    break;
                                case 73:
                                    iLil.f1108iI1LI = typedArray.getString(index);
                                    break;
                                case 74:
                                    iLil.LiL1 = typedArray.getBoolean(index, iLil.LiL1);
                                    break;
                                case 75:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3647I1I.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3647I1I.get(index));
                                    break;
                            }
                    }
            }
        }
    }
}
