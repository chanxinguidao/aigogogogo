package ILil.p020IiL.p027lLi1LL.I1I;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ComplexColorCompat.java */
/* loaded from: classes.dex */
public final class ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3314I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Shader f3315IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final ColorStateList f3316ILil;

    public ILil(Shader shader, ColorStateList colorStateList, int i) {
        this.f3315IL1Iii = shader;
        this.f3316ILil = colorStateList;
        this.f3314I1I = i;
    }

    public static ILil I1I(ColorStateList colorStateList) {
        return new ILil(null, colorStateList, colorStateList.getDefaultColor());
    }

    public static ILil IL1Iii(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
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
        name.hashCode();
        if (name.equals("gradient")) {
            return m1501IL(IL.ILil(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return I1I(IL1Iii.ILil(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    public static ILil ILil(int i) {
        return new ILil(null, null, i);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static ILil m1501IL(Shader shader) {
        return new ILil(shader, null, 0);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static ILil m1502iILLL1(Resources resources, int i, Resources.Theme theme) {
        try {
            return IL1Iii(resources, i, theme);
        } catch (Exception e) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    public void ILL(int i) {
        this.f3314I1I = i;
    }

    public int Ilil() {
        return this.f3314I1I;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean m1503IiL() {
        return this.f3315IL1Iii != null;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m1504Ll1() {
        return m1503IiL() || this.f3314I1I != 0;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m1505L11I() {
        ColorStateList colorStateList;
        return this.f3315IL1Iii == null && (colorStateList = this.f3316ILil) != null && colorStateList.isStateful();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Shader m1506lLi1LL() {
        return this.f3315IL1Iii;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m1507il(int[] iArr) {
        if (m1505L11I()) {
            ColorStateList colorStateList = this.f3316ILil;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f3314I1I) {
                this.f3314I1I = colorForState;
                return true;
            }
        }
        return false;
    }
}
