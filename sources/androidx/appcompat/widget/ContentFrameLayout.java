package androidx.appcompat.widget;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: I1I, reason: collision with root package name */
    public TypedValue f3978I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public TypedValue f3979ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public TypedValue f3980Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public TypedValue f1505IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final Rect f1506IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f1507L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public TypedValue f1508iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public TypedValue f1509lLi1LL;

    public interface IL1Iii {
        void IL1Iii();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void IL1Iii(Rect rect) {
        fitSystemWindows(rect);
    }

    public void ILil(int i, int i2, int i3, int i4) {
        this.f1506IiL.set(i, i2, i3, i4);
        if (iIlLiL.m1297LlIl(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1509lLi1LL == null) {
            this.f1509lLi1LL = new TypedValue();
        }
        return this.f1509lLi1LL;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1508iILLL1 == null) {
            this.f1508iILLL1 = new TypedValue();
        }
        return this.f1508iILLL1;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1505IL == null) {
            this.f1505IL = new TypedValue();
        }
        return this.f1505IL;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f3980Ilil == null) {
            this.f3980Ilil = new TypedValue();
        }
        return this.f3980Ilil;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f3979ILil == null) {
            this.f3979ILil = new TypedValue();
        }
        return this.f3979ILil;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f3978I1I == null) {
            this.f3978I1I = new TypedValue();
        }
        return this.f3978I1I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IL1Iii iL1Iii = this.f1507L11I;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IL1Iii iL1Iii = this.f1507L11I;
        if (iL1Iii != null) {
            iL1Iii.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(IL1Iii iL1Iii) {
        this.f1507L11I = iL1Iii;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1506IiL = new Rect();
    }
}
