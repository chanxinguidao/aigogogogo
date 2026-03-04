package ILil.p018IL.p019iILLL1;

import ILil.p018IL.p019iILLL1.IiL;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: CardViewApi17Impl.java */
/* loaded from: classes.dex */
public class IL1Iii extends I1I {

    /* compiled from: CardViewApi17Impl.java */
    /* renamed from: ILil.I丨L.iI丨LLL1.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0040IL1Iii implements IiL.IL1Iii {
        public C0040IL1Iii(IL1Iii iL1Iii) {
        }

        @Override // ILil.p018IL.p019iILLL1.IiL.IL1Iii
        public void IL1Iii(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // ILil.p018IL.p019iILLL1.I1I, ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: 丨il */
    public void mo1182il() {
        IiL.f666lIlii = new C0040IL1Iii(this);
    }
}
