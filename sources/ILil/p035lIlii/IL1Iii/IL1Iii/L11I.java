package ILil.p035lIlii.IL1Iii.IL1Iii;

import ILil.Ilil.Ll1;
import ILil.p020IiL.p025iILLL1.ILil;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VectorDrawableCompat.java */
/* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I extends ILil.p035lIlii.IL1Iii.IL1Iii.IiL {
    public static final PorterDuff.Mode ILL = PorterDuff.Mode.SRC_IN;

    /* renamed from: I1I, reason: collision with root package name */
    public C0063L11I f3476I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public ColorFilter f3477Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public PorterDuffColorFilter f891IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final float[] f892IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Matrix f893L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f894iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f895lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final Rect f896il;

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$ILil */
    public static class ILil extends iILLL1 {
        public ILil() {
        }

        @Override // ILil.p035lIlii.IL1Iii.IL1Iii.L11I.iILLL1
        public boolean I1I() {
            return true;
        }

        public void Ilil(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (ILil.p020IiL.p027lLi1LL.I1I.IiL.m1515il(xmlPullParser, "pathData")) {
                TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f881IL);
                m1731lLi1LL(typedArrayILL, xmlPullParser);
                typedArrayILL.recycle();
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m1731lLi1LL(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f3493ILil = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f3492IL1Iii = ILil.p020IiL.p025iILLL1.ILil.m1460IL(string2);
            }
            this.f3491I1I = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        public ILil(ILil iLil) {
            super(iLil);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$L丨1丨1丨I, reason: invalid class name and collision with other inner class name */
    public static class C0063L11I extends Drawable.ConstantState {

        /* renamed from: I1I, reason: collision with root package name */
        public ColorStateList f3487I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3488IL1Iii;
        public boolean ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public IiL f3489ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public boolean f3490Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public PorterDuff.Mode f923IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public PorterDuff.Mode f924IiL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public Paint f925Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f926L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public ColorStateList f927iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public Bitmap f928lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public boolean f929il;

        public C0063L11I(C0063L11I c0063l11i) {
            this.f3487I1I = null;
            this.f923IL = L11I.ILL;
            if (c0063l11i != null) {
                this.f3488IL1Iii = c0063l11i.f3488IL1Iii;
                IiL iiL = new IiL(c0063l11i.f3489ILil);
                this.f3489ILil = iiL;
                if (c0063l11i.f3489ILil.f3486Ilil != null) {
                    iiL.f3486Ilil = new Paint(c0063l11i.f3489ILil.f3486Ilil);
                }
                if (c0063l11i.f3489ILil.f915IL != null) {
                    this.f3489ILil.f915IL = new Paint(c0063l11i.f3489ILil.f915IL);
                }
                this.f3487I1I = c0063l11i.f3487I1I;
                this.f923IL = c0063l11i.f923IL;
                this.f3490Ilil = c0063l11i.f3490Ilil;
            }
        }

        public void I1I(int i, int i2) {
            if (this.f928lLi1LL == null || !IL1Iii(i, i2)) {
                this.f928lLi1LL = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.ILL = true;
            }
        }

        public boolean IL1Iii(int i, int i2) {
            return i == this.f928lLi1LL.getWidth() && i2 == this.f928lLi1LL.getHeight();
        }

        public boolean ILil() {
            return !this.ILL && this.f927iILLL1 == this.f3487I1I && this.f924IiL == this.f923IL && this.f929il == this.f3490Ilil && this.f926L11I == this.f3489ILil.getRootAlpha();
        }

        public Paint Ilil(ColorFilter colorFilter) {
            if (!m1740lLi1LL() && colorFilter == null) {
                return null;
            }
            if (this.f925Ll1 == null) {
                Paint paint = new Paint();
                this.f925Ll1 = paint;
                paint.setFilterBitmap(true);
            }
            this.f925Ll1.setAlpha(this.f3489ILil.getRootAlpha());
            this.f925Ll1.setColorFilter(colorFilter);
            return this.f925Ll1;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m1736IL(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f928lLi1LL, (Rect) null, rect, Ilil(colorFilter));
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public boolean m1737IiL(int[] iArr) {
            boolean zM1734iILLL1 = this.f3489ILil.m1734iILLL1(iArr);
            this.ILL |= zM1734iILLL1;
            return zM1734iILLL1;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m1738L11I() {
            this.f927iILLL1 = this.f3487I1I;
            this.f924IiL = this.f923IL;
            this.f926L11I = this.f3489ILil.getRootAlpha();
            this.f929il = this.f3490Ilil;
            this.ILL = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3488IL1Iii;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean m1739iILLL1() {
            return this.f3489ILil.m1735lLi1LL();
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m1740lLi1LL() {
            return this.f3489ILil.getRootAlpha() < 255;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new L11I(this);
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public void m1741il(int i, int i2) {
            this.f928lLi1LL.eraseColor(0);
            this.f3489ILil.ILil(new Canvas(this.f928lLi1LL), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new L11I(this);
        }

        public C0063L11I() {
            this.f3487I1I = null;
            this.f923IL = L11I.ILL;
            this.f3489ILil = new IiL();
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL {
        public lLi1LL() {
        }

        public boolean IL1Iii() {
            return false;
        }

        public boolean ILil(int[] iArr) {
            return false;
        }
    }

    public L11I() {
        this.f894iILLL1 = true;
        this.f892IiL = new float[9];
        this.f893L11I = new Matrix();
        this.f896il = new Rect();
        this.f3476I1I = new C0063L11I();
    }

    public static L11I I1I(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        L11I l11i = new L11I();
        l11i.inflate(resources, xmlPullParser, attributeSet, theme);
        return l11i;
    }

    public static int IL1Iii(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    public static L11I ILil(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            L11I l11i = new L11I();
            l11i.f3475ILil = ILil.p020IiL.p027lLi1LL.I1I.iILLL1.IL1Iii(resources, i, theme);
            new C0131il(l11i.f3475ILil.getConstantState());
            return l11i;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return I1I(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static PorterDuff.Mode m1722iILLL1(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public final void Ilil(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0063L11I c0063l11i = this.f3476I1I;
        IiL iiL = c0063l11i.f3489ILil;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(iiL.f916IiL);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                IL il = (IL) arrayDeque.peek();
                if ("path".equals(name)) {
                    I1I i1i = new I1I();
                    i1i.m1729iILLL1(resources, attributeSet, theme, xmlPullParser);
                    il.f3481ILil.add(i1i);
                    if (i1i.getPathName() != null) {
                        iiL.LlLI1.put(i1i.getPathName(), i1i);
                    }
                    z = false;
                    c0063l11i.f3488IL1Iii = i1i.f930IL | c0063l11i.f3488IL1Iii;
                } else if ("clip-path".equals(name)) {
                    ILil iLil = new ILil();
                    iLil.Ilil(resources, attributeSet, theme, xmlPullParser);
                    il.f3481ILil.add(iLil);
                    if (iLil.getPathName() != null) {
                        iiL.LlLI1.put(iLil.getPathName(), iLil);
                    }
                    c0063l11i.f3488IL1Iii = iLil.f930IL | c0063l11i.f3488IL1Iii;
                } else if ("group".equals(name)) {
                    IL il2 = new IL();
                    il2.I1I(resources, attributeSet, theme, xmlPullParser);
                    il.f3481ILil.add(il2);
                    arrayDeque.push(il2);
                    if (il2.getGroupName() != null) {
                        iiL.LlLI1.put(il2.getGroupName(), il2);
                    }
                    c0063l11i.f3488IL1Iii = il2.ILL | c0063l11i.f3488IL1Iii;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Object m1723IL(String str) {
        return this.f3476I1I.f3489ILil.LlLI1.get(str);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1724IiL(boolean z) {
        this.f894iILLL1 = z;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m1725L11I(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C0063L11I c0063l11i = this.f3476I1I;
        IiL iiL = c0063l11i.f3489ILil;
        c0063l11i.f923IL = m1722iILLL1(ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListI1I = ILil.p020IiL.p027lLi1LL.I1I.IiL.I1I(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListI1I != null) {
            c0063l11i.f3487I1I = colorStateListI1I;
        }
        c0063l11i.f3490Ilil = ILil.p020IiL.p027lLi1LL.I1I.IiL.IL1Iii(typedArray, xmlPullParser, "autoMirrored", 5, c0063l11i.f3490Ilil);
        iiL.ILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "viewportWidth", 7, iiL.ILL);
        float fM1514lLi1LL = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "viewportHeight", 8, iiL.f917Ll1);
        iiL.f917Ll1 = fM1514lLi1LL;
        if (iiL.ILL <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM1514lLi1LL <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        iiL.f918L11I = typedArray.getDimension(3, iiL.f918L11I);
        float dimension = typedArray.getDimension(2, iiL.f922il);
        iiL.f922il = dimension;
        if (iiL.f918L11I <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        iiL.setAlpha(ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "alpha", 4, iiL.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            iiL.f914ILl = string;
            iiL.LlLI1.put(string, iiL);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f3475ILil;
        if (drawable == null) {
            return false;
        }
        ILil.p020IiL.p025iILLL1.ILL.IL1Iii.ILil(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f896il);
        if (this.f896il.width() <= 0 || this.f896il.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f3477Ilil;
        if (colorFilter == null) {
            colorFilter = this.f891IL;
        }
        canvas.getMatrix(this.f893L11I);
        this.f893L11I.getValues(this.f892IiL);
        float fAbs = Math.abs(this.f892IiL[0]);
        float fAbs2 = Math.abs(this.f892IiL[4]);
        float fAbs3 = Math.abs(this.f892IiL[1]);
        float fAbs4 = Math.abs(this.f892IiL[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f896il.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f896il.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f896il;
        canvas.translate(rect.left, rect.top);
        if (m1726lLi1LL()) {
            canvas.translate(this.f896il.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f896il.offsetTo(0, 0);
        this.f3476I1I.I1I(iMin, iMin2);
        if (!this.f894iILLL1) {
            this.f3476I1I.m1741il(iMin, iMin2);
        } else if (!this.f3476I1I.ILil()) {
            this.f3476I1I.m1741il(iMin, iMin2);
            this.f3476I1I.m1738L11I();
        }
        this.f3476I1I.m1736IL(canvas, colorFilter, this.f896il);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1447IL(drawable) : this.f3476I1I.f3489ILil.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3476I1I.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Ilil(drawable) : this.f3477Ilil;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f3475ILil != null && Build.VERSION.SDK_INT >= 24) {
            return new C0131il(this.f3475ILil.getConstantState());
        }
        this.f3476I1I.f3488IL1Iii = getChangingConfigurations();
        return this.f3476I1I;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f3476I1I.f3489ILil.f922il;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f3476I1I.f3489ILil.f918L11I;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1448IiL(drawable) : this.f3476I1I.f3490Ilil;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0063L11I c0063l11i;
        ColorStateList colorStateList;
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((c0063l11i = this.f3476I1I) != null && (c0063l11i.m1739iILLL1() || ((colorStateList = this.f3476I1I.f3487I1I) != null && colorStateList.isStateful())));
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m1726lLi1LL() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1455lLi1LL(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f895lLi1LL && super.mutate() == this) {
            this.f3476I1I = new C0063L11I(this.f3476I1I);
            this.f895lLi1LL = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        C0063L11I c0063l11i = this.f3476I1I;
        ColorStateList colorStateList = c0063l11i.f3487I1I;
        if (colorStateList != null && (mode = c0063l11i.f923IL) != null) {
            this.f891IL = m1727il(this.f891IL, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!c0063l11i.m1739iILLL1() || !c0063l11i.m1737IiL(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f3476I1I.f3489ILil.getRootAlpha() != i) {
            this.f3476I1I.f3489ILil.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1456il(drawable, z);
        } else {
            this.f3476I1I.f3490Ilil = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3477Ilil = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTint(int i) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1446ILl(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawable, colorStateList);
            return;
        }
        C0063L11I c0063l11i = this.f3476I1I;
        if (c0063l11i.f3487I1I != colorStateList) {
            c0063l11i.f3487I1I = colorStateList;
            this.f891IL = m1727il(this.f891IL, colorStateList, c0063l11i.f923IL);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(drawable, mode);
            return;
        }
        C0063L11I c0063l11i = this.f3476I1I;
        if (c0063l11i.f923IL != mode) {
            c0063l11i.f923IL = mode;
            this.f891IL = m1727il(this.f891IL, c0063l11i.f3487I1I, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public PorterDuffColorFilter m1727il(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C0131il extends Drawable.ConstantState {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Drawable.ConstantState f3494IL1Iii;

        public C0131il(Drawable.ConstantState constantState) {
            this.f3494IL1Iii = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f3494IL1Iii.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3494IL1Iii.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            L11I l11i = new L11I();
            l11i.f3475ILil = (VectorDrawable) this.f3494IL1Iii.newDrawable();
            return l11i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            L11I l11i = new L11I();
            l11i.f3475ILil = (VectorDrawable) this.f3494IL1Iii.newDrawable(resources);
            return l11i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            L11I l11i = new L11I();
            l11i.f3475ILil = (VectorDrawable) this.f3494IL1Iii.newDrawable(resources, theme);
            return l11i;
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 extends lLi1LL {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3491I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public ILil.C0053ILil[] f3492IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public String f3493ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f930IL;

        public iILLL1() {
            super();
            this.f3492IL1Iii = null;
            this.f3491I1I = 0;
        }

        public boolean I1I() {
            return false;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m1742IL(Path path) {
            path.reset();
            ILil.C0053ILil[] c0053ILilArr = this.f3492IL1Iii;
            if (c0053ILilArr != null) {
                ILil.C0053ILil.Ilil(c0053ILilArr, path);
            }
        }

        public ILil.C0053ILil[] getPathData() {
            return this.f3492IL1Iii;
        }

        public String getPathName() {
            return this.f3493ILil;
        }

        public void setPathData(ILil.C0053ILil[] c0053ILilArr) {
            if (ILil.p020IiL.p025iILLL1.ILil.ILil(this.f3492IL1Iii, c0053ILilArr)) {
                ILil.p020IiL.p025iILLL1.ILil.m1465il(this.f3492IL1Iii, c0053ILilArr);
            } else {
                this.f3492IL1Iii = ILil.p020IiL.p025iILLL1.ILil.m1464lLi1LL(c0053ILilArr);
            }
        }

        public iILLL1(iILLL1 iilll1) {
            super();
            this.f3492IL1Iii = null;
            this.f3491I1I = 0;
            this.f3493ILil = iilll1.f3493ILil;
            this.f930IL = iilll1.f930IL;
            this.f3492IL1Iii = ILil.p020IiL.p025iILLL1.ILil.m1464lLi1LL(iilll1.f3492IL1Iii);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1451iILLL1(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0063L11I c0063l11i = this.f3476I1I;
        c0063l11i.f3489ILil = new IiL();
        TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f3463IL1Iii);
        m1725L11I(typedArrayILL, xmlPullParser, theme);
        typedArrayILL.recycle();
        c0063l11i.f3488IL1Iii = getChangingConfigurations();
        c0063l11i.ILL = true;
        Ilil(resources, xmlPullParser, attributeSet, theme);
        this.f891IL = m1727il(this.f891IL, c0063l11i.f3487I1I, c0063l11i.f923IL);
    }

    public L11I(C0063L11I c0063l11i) {
        this.f894iILLL1 = true;
        this.f892IiL = new float[9];
        this.f893L11I = new Matrix();
        this.f896il = new Rect();
        this.f3476I1I = c0063l11i;
        this.f891IL = m1727il(this.f891IL, c0063l11i.f3487I1I, c0063l11i.f923IL);
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$I1I */
    public static class I1I extends iILLL1 {
        public float ILL;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public Paint.Cap f897ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public int[] f3478Ilil;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public ILil.p020IiL.p027lLi1LL.I1I.ILil f898IiL;
        public Paint.Join Lil;
        public float LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public float f899Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public float f900L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public float f901iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public float f902lIiI;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil.p020IiL.p027lLi1LL.I1I.ILil f903lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public float f904il;

        public I1I() {
            this.f901iILLL1 = 0.0f;
            this.f900L11I = 1.0f;
            this.f904il = 1.0f;
            this.ILL = 0.0f;
            this.f899Ll1 = 1.0f;
            this.f902lIiI = 0.0f;
            this.f897ILl = Paint.Cap.BUTT;
            this.Lil = Paint.Join.MITER;
            this.LlLI1 = 4.0f;
        }

        @Override // ILil.p035lIlii.IL1Iii.IL1Iii.L11I.lLi1LL
        public boolean IL1Iii() {
            return this.f898IiL.m1505L11I() || this.f903lLi1LL.m1505L11I();
        }

        @Override // ILil.p035lIlii.IL1Iii.IL1Iii.L11I.lLi1LL
        public boolean ILil(int[] iArr) {
            return this.f903lLi1LL.m1507il(iArr) | this.f898IiL.m1507il(iArr);
        }

        public final Paint.Cap Ilil(int i, Paint.Cap cap) {
            return i != 0 ? i != 1 ? i != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final void m1728IiL(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f3478Ilil = null;
            if (ILil.p020IiL.p027lLi1LL.I1I.IiL.m1515il(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f3493ILil = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f3492IL1Iii = ILil.p020IiL.p025iILLL1.ILil.m1460IL(string2);
                }
                this.f898IiL = ILil.p020IiL.p027lLi1LL.I1I.IiL.Ilil(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f904il = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "fillAlpha", 12, this.f904il);
                this.f897ILl = Ilil(ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f897ILl);
                this.Lil = m1730lLi1LL(ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.Lil);
                this.LlLI1 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.LlLI1);
                this.f903lLi1LL = ILil.p020IiL.p027lLi1LL.I1I.IiL.Ilil(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f900L11I = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "strokeAlpha", 11, this.f900L11I);
                this.f901iILLL1 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "strokeWidth", 4, this.f901iILLL1);
                this.f899Ll1 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "trimPathEnd", 6, this.f899Ll1);
                this.f902lIiI = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "trimPathOffset", 7, this.f902lIiI);
                this.ILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "trimPathStart", 5, this.ILL);
                this.f3491I1I = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArray, xmlPullParser, "fillType", 13, this.f3491I1I);
            }
        }

        public float getFillAlpha() {
            return this.f904il;
        }

        public int getFillColor() {
            return this.f898IiL.Ilil();
        }

        public float getStrokeAlpha() {
            return this.f900L11I;
        }

        public int getStrokeColor() {
            return this.f903lLi1LL.Ilil();
        }

        public float getStrokeWidth() {
            return this.f901iILLL1;
        }

        public float getTrimPathEnd() {
            return this.f899Ll1;
        }

        public float getTrimPathOffset() {
            return this.f902lIiI;
        }

        public float getTrimPathStart() {
            return this.ILL;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m1729iILLL1(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f3462I1I);
            m1728IiL(typedArrayILL, xmlPullParser, theme);
            typedArrayILL.recycle();
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Paint.Join m1730lLi1LL(int i, Paint.Join join) {
            return i != 0 ? i != 1 ? i != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        public void setFillAlpha(float f) {
            this.f904il = f;
        }

        public void setFillColor(int i) {
            this.f898IiL.ILL(i);
        }

        public void setStrokeAlpha(float f) {
            this.f900L11I = f;
        }

        public void setStrokeColor(int i) {
            this.f903lLi1LL.ILL(i);
        }

        public void setStrokeWidth(float f) {
            this.f901iILLL1 = f;
        }

        public void setTrimPathEnd(float f) {
            this.f899Ll1 = f;
        }

        public void setTrimPathOffset(float f) {
            this.f902lIiI = f;
        }

        public void setTrimPathStart(float f) {
            this.ILL = f;
        }

        public I1I(I1I i1i) {
            super(i1i);
            this.f901iILLL1 = 0.0f;
            this.f900L11I = 1.0f;
            this.f904il = 1.0f;
            this.ILL = 0.0f;
            this.f899Ll1 = 1.0f;
            this.f902lIiI = 0.0f;
            this.f897ILl = Paint.Cap.BUTT;
            this.Lil = Paint.Join.MITER;
            this.LlLI1 = 4.0f;
            this.f3478Ilil = i1i.f3478Ilil;
            this.f903lLi1LL = i1i.f903lLi1LL;
            this.f901iILLL1 = i1i.f901iILLL1;
            this.f900L11I = i1i.f900L11I;
            this.f898IiL = i1i.f898IiL;
            this.f3491I1I = i1i.f3491I1I;
            this.f904il = i1i.f904il;
            this.ILL = i1i.ILL;
            this.f899Ll1 = i1i.f899Ll1;
            this.f902lIiI = i1i.f902lIiI;
            this.f897ILl = i1i.f897ILl;
            this.Lil = i1i.Lil;
            this.LlLI1 = i1i.LlLI1;
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$I丨iL, reason: invalid class name */
    public static class IiL {

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public static final Matrix f913llL1ii = new Matrix();

        /* renamed from: I1I, reason: collision with root package name */
        public final Matrix f3483I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Path f3484IL1Iii;
        public float ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public final Path f3485ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public String f914ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public Paint f3486Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public Paint f915IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final IL f916IiL;
        public Boolean Lil;
        public final Ll1<String, Object> LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public float f917Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public float f918L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f919iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public int f920lIiI;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public PathMeasure f921lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public float f922il;

        public IiL() {
            this.f3483I1I = new Matrix();
            this.f918L11I = 0.0f;
            this.f922il = 0.0f;
            this.ILL = 0.0f;
            this.f917Ll1 = 0.0f;
            this.f920lIiI = 255;
            this.f914ILl = null;
            this.Lil = null;
            this.LlLI1 = new Ll1<>();
            this.f916IiL = new IL();
            this.f3484IL1Iii = new Path();
            this.f3485ILil = new Path();
        }

        public static float IL1Iii(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public final void I1I(IL il, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            il.f3480IL1Iii.set(matrix);
            il.f3480IL1Iii.preConcat(il.f912il);
            canvas.save();
            for (int i3 = 0; i3 < il.f3481ILil.size(); i3++) {
                lLi1LL lli1ll = il.f3481ILil.get(i3);
                if (lli1ll instanceof IL) {
                    I1I((IL) lli1ll, il.f3480IL1Iii, canvas, i, i2, colorFilter);
                } else if (lli1ll instanceof iILLL1) {
                    m1733IL(il, (iILLL1) lli1ll, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        public void ILil(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            I1I(this.f916IiL, f913llL1ii, canvas, i, i2, colorFilter);
        }

        public final float Ilil(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fIL1Iii = IL1Iii(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fIL1Iii) / fMax;
            }
            return 0.0f;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public final void m1733IL(IL il, iILLL1 iilll1, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.ILL;
            float f2 = i2 / this.f917Ll1;
            float fMin = Math.min(f, f2);
            Matrix matrix = il.f3480IL1Iii;
            this.f3483I1I.set(matrix);
            this.f3483I1I.postScale(f, f2);
            float fIlil = Ilil(matrix);
            if (fIlil == 0.0f) {
                return;
            }
            iilll1.m1742IL(this.f3484IL1Iii);
            Path path = this.f3484IL1Iii;
            this.f3485ILil.reset();
            if (iilll1.I1I()) {
                this.f3485ILil.setFillType(iilll1.f3491I1I == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f3485ILil.addPath(path, this.f3483I1I);
                canvas.clipPath(this.f3485ILil);
                return;
            }
            I1I i1i = (I1I) iilll1;
            float f3 = i1i.ILL;
            if (f3 != 0.0f || i1i.f899Ll1 != 1.0f) {
                float f4 = i1i.f902lIiI;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (i1i.f899Ll1 + f4) % 1.0f;
                if (this.f921lLi1LL == null) {
                    this.f921lLi1LL = new PathMeasure();
                }
                this.f921lLi1LL.setPath(this.f3484IL1Iii, false);
                float length = this.f921lLi1LL.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.f921lLi1LL.getSegment(f7, length, path, true);
                    this.f921lLi1LL.getSegment(0.0f, f8, path, true);
                } else {
                    this.f921lLi1LL.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f3485ILil.addPath(path, this.f3483I1I);
            if (i1i.f898IiL.m1504Ll1()) {
                ILil.p020IiL.p027lLi1LL.I1I.ILil iLil = i1i.f898IiL;
                if (this.f3486Ilil == null) {
                    Paint paint = new Paint(1);
                    this.f3486Ilil = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f3486Ilil;
                if (iLil.m1503IiL()) {
                    Shader shaderM1506lLi1LL = iLil.m1506lLi1LL();
                    shaderM1506lLi1LL.setLocalMatrix(this.f3483I1I);
                    paint2.setShader(shaderM1506lLi1LL);
                    paint2.setAlpha(Math.round(i1i.f904il * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(L11I.IL1Iii(iLil.Ilil(), i1i.f904il));
                }
                paint2.setColorFilter(colorFilter);
                this.f3485ILil.setFillType(i1i.f3491I1I == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f3485ILil, paint2);
            }
            if (i1i.f903lLi1LL.m1504Ll1()) {
                ILil.p020IiL.p027lLi1LL.I1I.ILil iLil2 = i1i.f903lLi1LL;
                if (this.f915IL == null) {
                    Paint paint3 = new Paint(1);
                    this.f915IL = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f915IL;
                Paint.Join join = i1i.Lil;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = i1i.f897ILl;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(i1i.LlLI1);
                if (iLil2.m1503IiL()) {
                    Shader shaderM1506lLi1LL2 = iLil2.m1506lLi1LL();
                    shaderM1506lLi1LL2.setLocalMatrix(this.f3483I1I);
                    paint4.setShader(shaderM1506lLi1LL2);
                    paint4.setAlpha(Math.round(i1i.f900L11I * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(L11I.IL1Iii(iLil2.Ilil(), i1i.f900L11I));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(i1i.f901iILLL1 * fMin * fIlil);
                canvas.drawPath(this.f3485ILil, paint4);
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f920lIiI;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean m1734iILLL1(int[] iArr) {
            return this.f916IiL.ILil(iArr);
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m1735lLi1LL() {
            if (this.Lil == null) {
                this.Lil = Boolean.valueOf(this.f916IiL.IL1Iii());
            }
            return this.Lil.booleanValue();
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f920lIiI = i;
        }

        public IiL(IiL iiL) {
            this.f3483I1I = new Matrix();
            this.f918L11I = 0.0f;
            this.f922il = 0.0f;
            this.ILL = 0.0f;
            this.f917Ll1 = 0.0f;
            this.f920lIiI = 255;
            this.f914ILl = null;
            this.Lil = null;
            Ll1<String, Object> ll1 = new Ll1<>();
            this.LlLI1 = ll1;
            this.f916IiL = new IL(iiL.f916IiL, ll1);
            this.f3484IL1Iii = new Path(iiL.f3484IL1Iii);
            this.f3485ILil = new Path(iiL.f3485ILil);
            this.f918L11I = iiL.f918L11I;
            this.f922il = iiL.f922il;
            this.ILL = iiL.ILL;
            this.f917Ll1 = iiL.f917Ll1;
            this.f919iILLL1 = iiL.f919iILLL1;
            this.f920lIiI = iiL.f920lIiI;
            this.f914ILl = iiL.f914ILl;
            String str = iiL.f914ILl;
            if (str != null) {
                ll1.put(str, this);
            }
            this.Lil = iiL.Lil;
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.L丨1丨1丨I$I丨L, reason: invalid class name */
    public static class IL extends lLi1LL {

        /* renamed from: I1I, reason: collision with root package name */
        public float f3479I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Matrix f3480IL1Iii;
        public int ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public final ArrayList<lLi1LL> f3481ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public float f3482Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public float f905IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public float f906IiL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public int[] f907Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public float f908L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public float f909iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public String f910lIiI;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public float f911lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public final Matrix f912il;

        public IL(IL il, Ll1<String, Object> ll1) {
            iILLL1 iLil;
            super();
            this.f3480IL1Iii = new Matrix();
            this.f3481ILil = new ArrayList<>();
            this.f3479I1I = 0.0f;
            this.f905IL = 0.0f;
            this.f3482Ilil = 0.0f;
            this.f911lLi1LL = 1.0f;
            this.f909iILLL1 = 1.0f;
            this.f906IiL = 0.0f;
            this.f908L11I = 0.0f;
            Matrix matrix = new Matrix();
            this.f912il = matrix;
            this.f910lIiI = null;
            this.f3479I1I = il.f3479I1I;
            this.f905IL = il.f905IL;
            this.f3482Ilil = il.f3482Ilil;
            this.f911lLi1LL = il.f911lLi1LL;
            this.f909iILLL1 = il.f909iILLL1;
            this.f906IiL = il.f906IiL;
            this.f908L11I = il.f908L11I;
            this.f907Ll1 = il.f907Ll1;
            String str = il.f910lIiI;
            this.f910lIiI = str;
            this.ILL = il.ILL;
            if (str != null) {
                ll1.put(str, this);
            }
            matrix.set(il.f912il);
            ArrayList<lLi1LL> arrayList = il.f3481ILil;
            for (int i = 0; i < arrayList.size(); i++) {
                lLi1LL lli1ll = arrayList.get(i);
                if (lli1ll instanceof IL) {
                    this.f3481ILil.add(new IL((IL) lli1ll, ll1));
                } else {
                    if (lli1ll instanceof I1I) {
                        iLil = new I1I((I1I) lli1ll);
                    } else {
                        if (!(lli1ll instanceof ILil)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        iLil = new ILil((ILil) lli1ll);
                    }
                    this.f3481ILil.add(iLil);
                    String str2 = iLil.f3493ILil;
                    if (str2 != null) {
                        ll1.put(str2, iLil);
                    }
                }
            }
        }

        public void I1I(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f3464ILil);
            Ilil(typedArrayILL, xmlPullParser);
            typedArrayILL.recycle();
        }

        @Override // ILil.p035lIlii.IL1Iii.IL1Iii.L11I.lLi1LL
        public boolean IL1Iii() {
            for (int i = 0; i < this.f3481ILil.size(); i++) {
                if (this.f3481ILil.get(i).IL1Iii()) {
                    return true;
                }
            }
            return false;
        }

        @Override // ILil.p035lIlii.IL1Iii.IL1Iii.L11I.lLi1LL
        public boolean ILil(int[] iArr) {
            boolean zILil = false;
            for (int i = 0; i < this.f3481ILil.size(); i++) {
                zILil |= this.f3481ILil.get(i).ILil(iArr);
            }
            return zILil;
        }

        public final void Ilil(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f907Ll1 = null;
            this.f3479I1I = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "rotation", 5, this.f3479I1I);
            this.f905IL = typedArray.getFloat(1, this.f905IL);
            this.f3482Ilil = typedArray.getFloat(2, this.f3482Ilil);
            this.f911lLi1LL = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "scaleX", 3, this.f911lLi1LL);
            this.f909iILLL1 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "scaleY", 4, this.f909iILLL1);
            this.f906IiL = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "translateX", 6, this.f906IiL);
            this.f908L11I = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1514lLi1LL(typedArray, xmlPullParser, "translateY", 7, this.f908L11I);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f910lIiI = string;
            }
            m1732IL();
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public final void m1732IL() {
            this.f912il.reset();
            this.f912il.postTranslate(-this.f905IL, -this.f3482Ilil);
            this.f912il.postScale(this.f911lLi1LL, this.f909iILLL1);
            this.f912il.postRotate(this.f3479I1I, 0.0f, 0.0f);
            this.f912il.postTranslate(this.f906IiL + this.f905IL, this.f908L11I + this.f3482Ilil);
        }

        public String getGroupName() {
            return this.f910lIiI;
        }

        public Matrix getLocalMatrix() {
            return this.f912il;
        }

        public float getPivotX() {
            return this.f905IL;
        }

        public float getPivotY() {
            return this.f3482Ilil;
        }

        public float getRotation() {
            return this.f3479I1I;
        }

        public float getScaleX() {
            return this.f911lLi1LL;
        }

        public float getScaleY() {
            return this.f909iILLL1;
        }

        public float getTranslateX() {
            return this.f906IiL;
        }

        public float getTranslateY() {
            return this.f908L11I;
        }

        public void setPivotX(float f) {
            if (f != this.f905IL) {
                this.f905IL = f;
                m1732IL();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f3482Ilil) {
                this.f3482Ilil = f;
                m1732IL();
            }
        }

        public void setRotation(float f) {
            if (f != this.f3479I1I) {
                this.f3479I1I = f;
                m1732IL();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f911lLi1LL) {
                this.f911lLi1LL = f;
                m1732IL();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f909iILLL1) {
                this.f909iILLL1 = f;
                m1732IL();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f906IiL) {
                this.f906IiL = f;
                m1732IL();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f908L11I) {
                this.f908L11I = f;
                m1732IL();
            }
        }

        public IL() {
            super();
            this.f3480IL1Iii = new Matrix();
            this.f3481ILil = new ArrayList<>();
            this.f3479I1I = 0.0f;
            this.f905IL = 0.0f;
            this.f3482Ilil = 0.0f;
            this.f911lLi1LL = 1.0f;
            this.f909iILLL1 = 1.0f;
            this.f906IiL = 0.0f;
            this.f908L11I = 0.0f;
            this.f912il = new Matrix();
            this.f910lIiI = null;
        }
    }
}
