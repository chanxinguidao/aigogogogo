package ILil.ILil.p015lIlii;

import ILil.Ilil.Lil;
import ILil.Ilil.Ll1;
import ILil.Ilil.LlLI1;
import ILil.Ilil.iIi1;
import ILil.p035lIlii.IL1Iii.IL1Iii.L11I;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ResourceManagerInternal.java */
/* loaded from: classes.dex */
public final class I11L {

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static I11L f420L11I;

    /* renamed from: I1I, reason: collision with root package name */
    public iIi1<String> f2852I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public WeakHashMap<Context, iIi1<ColorStateList>> f2853IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Ll1<String, IL> f2854ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public TypedValue f2855Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final WeakHashMap<Context, Lil<WeakReference<Drawable.ConstantState>>> f422IL = new WeakHashMap<>(0);

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public lLi1LL f423iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f424lLi1LL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final PorterDuff.Mode f419IiL = PorterDuff.Mode.SRC_IN;

    /* renamed from: 丨il, reason: contains not printable characters */
    public static final I1I f421il = new I1I(6);

    /* compiled from: ResourceManagerInternal.java */
    public static class I1I extends LlLI1<Integer, PorterDuffColorFilter> {
        public I1I(int i) {
            super(i);
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public static int m889IiL(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public PorterDuffColorFilter m890L11I(int i, PorterDuff.Mode mode) {
            return I1I(Integer.valueOf(m889IiL(i, mode)));
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public PorterDuffColorFilter m891il(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m1138IL(Integer.valueOf(m889IiL(i, mode)), porterDuffColorFilter);
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    public static class IL1Iii implements IL {
        @Override // ILil.ILil.p015lIlii.I11L.IL
        public Drawable IL1Iii(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return ILil.ILil.p012ILl.IL1Iii.IL1Iii.m792lIiI(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    public static class ILil implements IL {
        @Override // ILil.ILil.p015lIlii.I11L.IL
        public Drawable IL1Iii(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return ILil.p035lIlii.IL1Iii.IL1Iii.ILil.IL1Iii(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: ILil.ILil.lI丨lii.I11L$I丨L, reason: invalid class name */
    public interface IL {
        Drawable IL1Iii(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: ILil.ILil.lI丨lii.I11L$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 implements IL {
        @Override // ILil.ILil.p015lIlii.I11L.IL
        public Drawable IL1Iii(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return L11I.I1I(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: ILil.ILil.lI丨lii.I11L$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
        Drawable I1I(I11L i11l, Context context, int i);

        boolean IL1Iii(Context context, int i, Drawable drawable);

        PorterDuff.Mode ILil(int i);

        boolean Ilil(Context context, int i, Drawable drawable);

        /* renamed from: I丨L, reason: contains not printable characters */
        ColorStateList mo892IL(Context context, int i);
    }

    public static void I11L(Drawable drawable, C0114LLlI1 c0114LLlI1, int[] iArr) {
        if (llL1ii.IL1Iii(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = c0114LLlI1.f514IL;
        if (z || c0114LLlI1.f2954I1I) {
            drawable.setColorFilter(m879iILLL1(z ? c0114LLlI1.f2955IL1Iii : null, c0114LLlI1.f2954I1I ? c0114LLlI1.f2956ILil : f419IiL, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public static long Ilil(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static synchronized I11L m877IiL() {
        if (f420L11I == null) {
            I11L i11l = new I11L();
            f420L11I = i11l;
            LlLI1(i11l);
        }
        return f420L11I;
    }

    public static void LlLI1(I11L i11l) {
        if (Build.VERSION.SDK_INT < 24) {
            i11l.IL1Iii("vector", new iILLL1());
            i11l.IL1Iii("animated-vector", new ILil());
            i11l.IL1Iii("animated-selector", new IL1Iii());
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static synchronized PorterDuffColorFilter m878Ll1(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM890L11I;
        I1I i1i = f421il;
        porterDuffColorFilterM890L11I = i1i.m890L11I(i, mode);
        if (porterDuffColorFilterM890L11I == null) {
            porterDuffColorFilterM890L11I = new PorterDuffColorFilter(i, mode);
            i1i.m891il(i, mode, porterDuffColorFilterM890L11I);
        }
        return porterDuffColorFilterM890L11I;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static PorterDuffColorFilter m879iILLL1(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m878Ll1(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m880llL1ii(Drawable drawable) {
        return (drawable instanceof L11I) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    public synchronized void I11li1(lLi1LL lli1ll) {
        this.f423iILLL1 = lli1ll;
    }

    public final void I1I(Context context, int i, ColorStateList colorStateList) {
        if (this.f2853IL1Iii == null) {
            this.f2853IL1Iii = new WeakHashMap<>();
        }
        iIi1<ColorStateList> iii1 = this.f2853IL1Iii.get(context);
        if (iii1 == null) {
            iii1 = new iIi1<>();
            this.f2853IL1Iii.put(context, iii1);
        }
        iii1.IL1Iii(i, colorStateList);
    }

    public final void IL1Iii(String str, IL il) {
        if (this.f2854ILil == null) {
            this.f2854ILil = new Ll1<>();
        }
        this.f2854ILil.put(str, il);
    }

    public synchronized Drawable ILL(Context context, int i, boolean z) {
        Drawable drawableM885lIlii;
        m882IL(context);
        drawableM885lIlii = m885lIlii(context, i);
        if (drawableM885lIlii == null) {
            drawableM885lIlii = m886lLi1LL(context, i);
        }
        if (drawableM885lIlii == null) {
            drawableM885lIlii = ILil.p020IiL.p027lLi1LL.IL1Iii.m1518IL(context, i);
        }
        if (drawableM885lIlii != null) {
            drawableM885lIlii = m888lL(context, i, z, drawableM885lIlii);
        }
        if (drawableM885lIlii != null) {
            llL1ii.ILil(drawableM885lIlii);
        }
        return drawableM885lIlii;
    }

    public final synchronized boolean ILil(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        Lil<WeakReference<Drawable.ConstantState>> lil = this.f422IL.get(context);
        if (lil == null) {
            lil = new Lil<>();
            this.f422IL.put(context, lil);
        }
        lil.ILL(j, new WeakReference<>(constantState));
        return true;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final ColorStateList m881ILl(Context context, int i) {
        iIi1<ColorStateList> iii1;
        WeakHashMap<Context, iIi1<ColorStateList>> weakHashMap = this.f2853IL1Iii;
        if (weakHashMap == null || (iii1 = weakHashMap.get(context)) == null) {
            return null;
        }
        return iii1.Ilil(i);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m882IL(Context context) {
        if (this.f424lLi1LL) {
            return;
        }
        this.f424lLi1LL = true;
        Drawable drawableM887il = m887il(context, ILil.ILil.Lil.IL1Iii.abc_vector_test);
        if (drawableM887il == null || !m880llL1ii(drawableM887il)) {
            this.f424lLi1LL = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    public PorterDuff.Mode Lil(int i) {
        lLi1LL lli1ll = this.f423iILLL1;
        if (lli1ll == null) {
            return null;
        }
        return lli1ll.ILil(i);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final synchronized Drawable m883L11I(Context context, long j) {
        Lil<WeakReference<Drawable.ConstantState>> lil = this.f422IL.get(context);
        if (lil == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceM1136lLi1LL = lil.m1136lLi1LL(j);
        if (weakReferenceM1136lLi1LL != null) {
            Drawable.ConstantState constantState = weakReferenceM1136lLi1LL.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            lil.m1131IL(j);
        }
        return null;
    }

    public synchronized void iIi1(Context context) {
        Lil<WeakReference<Drawable.ConstantState>> lil = this.f422IL.get(context);
        if (lil != null) {
            lil.ILil();
        }
    }

    public synchronized Drawable iIlLiL(Context context, LIll lIll, int i) {
        Drawable drawableM885lIlii = m885lIlii(context, i);
        if (drawableM885lIlii == null) {
            drawableM885lIlii = lIll.I1I(i);
        }
        if (drawableM885lIlii == null) {
            return null;
        }
        return m888lL(context, i, false, drawableM885lIlii);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public synchronized ColorStateList m884lIiI(Context context, int i) {
        ColorStateList colorStateListM881ILl;
        colorStateListM881ILl = m881ILl(context, i);
        if (colorStateListM881ILl == null) {
            lLi1LL lli1ll = this.f423iILLL1;
            colorStateListM881ILl = lli1ll == null ? null : lli1ll.mo892IL(context, i);
            if (colorStateListM881ILl != null) {
                I1I(context, i, colorStateListM881ILl);
            }
        }
        return colorStateListM881ILl;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final Drawable m885lIlii(Context context, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        Ll1<String, IL> ll1 = this.f2854ILil;
        if (ll1 == null || ll1.isEmpty()) {
            return null;
        }
        iIi1<String> iii1 = this.f2852I1I;
        if (iii1 != null) {
            String strIlil = iii1.Ilil(i);
            if ("appcompat_skip_skip".equals(strIlil) || (strIlil != null && this.f2854ILil.get(strIlil) == null)) {
                return null;
            }
        } else {
            this.f2852I1I = new iIi1<>();
        }
        if (this.f2855Ilil == null) {
            this.f2855Ilil = new TypedValue();
        }
        TypedValue typedValue = this.f2855Ilil;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long jIlil = Ilil(typedValue);
        Drawable drawableM883L11I = m883L11I(context, jIlil);
        if (drawableM883L11I != null) {
            return drawableM883L11I;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f2852I1I.IL1Iii(i, name);
                IL il = this.f2854ILil.get(name);
                if (il != null) {
                    drawableM883L11I = il.IL1Iii(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM883L11I != null) {
                    drawableM883L11I.setChangingConfigurations(typedValue.changingConfigurations);
                    ILil(context, jIlil, drawableM883L11I);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (drawableM883L11I == null) {
            this.f2852I1I.IL1Iii(i, "appcompat_skip_skip");
        }
        return drawableM883L11I;
    }

    public boolean llliI(Context context, int i, Drawable drawable) {
        lLi1LL lli1ll = this.f423iILLL1;
        return lli1ll != null && lli1ll.IL1Iii(context, i, drawable);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Drawable m886lLi1LL(Context context, int i) throws Resources.NotFoundException {
        if (this.f2855Ilil == null) {
            this.f2855Ilil = new TypedValue();
        }
        TypedValue typedValue = this.f2855Ilil;
        context.getResources().getValue(i, typedValue, true);
        long jIlil = Ilil(typedValue);
        Drawable drawableM883L11I = m883L11I(context, jIlil);
        if (drawableM883L11I != null) {
            return drawableM883L11I;
        }
        lLi1LL lli1ll = this.f423iILLL1;
        Drawable drawableI1I = lli1ll == null ? null : lli1ll.I1I(this, context, i);
        if (drawableI1I != null) {
            drawableI1I.setChangingConfigurations(typedValue.changingConfigurations);
            ILil(context, jIlil, drawableI1I);
        }
        return drawableI1I;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public synchronized Drawable m887il(Context context, int i) {
        return ILL(context, i, false);
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final Drawable m888lL(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList colorStateListM884lIiI = m884lIiI(context, i);
        if (colorStateListM884lIiI == null) {
            lLi1LL lli1ll = this.f423iILLL1;
            if ((lli1ll == null || !lli1ll.Ilil(context, i, drawable)) && !llliI(context, i, drawable) && z) {
                return null;
            }
            return drawable;
        }
        if (llL1ii.IL1Iii(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableM1453lIlii = ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1453lIlii(drawable);
        ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawableM1453lIlii, colorStateListM884lIiI);
        PorterDuff.Mode modeLil = Lil(i);
        if (modeLil == null) {
            return drawableM1453lIlii;
        }
        ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(drawableM1453lIlii, modeLil);
        return drawableM1453lIlii;
    }
}
