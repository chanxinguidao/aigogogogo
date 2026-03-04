package ILil.p036llL1ii;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* compiled from: RectEvaluator.java */
/* renamed from: ILil.ll丨L1ii.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public class lIlii implements TypeEvaluator<Rect> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Rect f3553IL1Iii;

    public lIlii() {
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f, Rect rect, Rect rect2) {
        int i = rect.left + ((int) ((rect2.left - r0) * f));
        int i2 = rect.top + ((int) ((rect2.top - r1) * f));
        int i3 = rect.right + ((int) ((rect2.right - r2) * f));
        int i4 = rect.bottom + ((int) ((rect2.bottom - r6) * f));
        Rect rect3 = this.f3553IL1Iii;
        if (rect3 == null) {
            return new Rect(i, i2, i3, i4);
        }
        rect3.set(i, i2, i3, i4);
        return this.f3553IL1Iii;
    }

    public lIlii(Rect rect) {
        this.f3553IL1Iii = rect;
    }
}
