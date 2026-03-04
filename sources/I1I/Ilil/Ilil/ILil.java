package I1I.Ilil.ILil;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.nx.baseui.SlidingTabLayout;

/* compiled from: SlidingTabStrip.java */
/* loaded from: classes.dex */
public class ILil extends LinearLayout {

    /* renamed from: I1I, reason: collision with root package name */
    public final int f2581I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final Paint f2582ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final C0018ILil f2583Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public SlidingTabLayout.IL f199IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f200IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f201L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f202iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Paint f203lLi1LL;

    /* compiled from: SlidingTabStrip.java */
    /* renamed from: I1I.Ilil.ILil.ILil$ILil, reason: collision with other inner class name */
    public static class C0018ILil implements SlidingTabLayout.IL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int[] f2584IL1Iii;

        @Override // com.nx.baseui.SlidingTabLayout.IL
        public final int IL1Iii(int i) {
            int[] iArr = this.f2584IL1Iii;
            return iArr[i % iArr.length];
        }

        public void ILil(int... iArr) {
            this.f2584IL1Iii = iArr;
        }

        public C0018ILil() {
        }
    }

    public ILil(Context context) {
        this(context, null);
    }

    public static int I1I(int i, byte b) {
        return Color.argb((int) b, Color.red(i), Color.green(i), Color.blue(i));
    }

    public static int IL1Iii(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    public void ILil(int i, float f) {
        this.f200IiL = i;
        this.f201L11I = f;
        invalidate();
    }

    public void Ilil(int... iArr) {
        this.f199IL = null;
        this.f2583Ilil.ILil(iArr);
        invalidate();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m455IL(SlidingTabLayout.IL il) {
        this.f199IL = il;
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        int height = getHeight();
        int childCount = getChildCount();
        SlidingTabLayout.IL il = this.f199IL;
        if (il == null) {
            il = this.f2583Ilil;
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.f200IiL);
            int left = childAt.getLeft();
            int right = childAt.getRight();
            int iIL1Iii = il.IL1Iii(this.f200IiL);
            if (this.f201L11I > 0.0f && this.f200IiL < getChildCount() - 1) {
                int iIL1Iii2 = il.IL1Iii(this.f200IiL + 1);
                if (iIL1Iii != iIL1Iii2) {
                    iIL1Iii = IL1Iii(iIL1Iii2, iIL1Iii, this.f201L11I);
                }
                View childAt2 = getChildAt(this.f200IiL + 1);
                float left2 = this.f201L11I * childAt2.getLeft();
                float f = this.f201L11I;
                left = (int) (left2 + ((1.0f - f) * left));
                right = (int) ((f * childAt2.getRight()) + ((1.0f - this.f201L11I) * right));
            }
            this.f203lLi1LL.setColor(iIL1Iii);
            canvas.drawRect(left, height - this.f202iILLL1, right, height, this.f203lLi1LL);
        }
        canvas.drawRect(0.0f, height - this.f2581I1I, getWidth(), height, this.f2582ILil);
    }

    public ILil(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        float f = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorForeground, typedValue, true);
        int iI1I = I1I(typedValue.data, (byte) 38);
        C0018ILil c0018ILil = new C0018ILil();
        this.f2583Ilil = c0018ILil;
        c0018ILil.ILil(-13388315);
        this.f2581I1I = (int) (0.0f * f);
        Paint paint = new Paint();
        this.f2582ILil = paint;
        paint.setColor(iI1I);
        this.f202iILLL1 = (int) (f * 3.0f);
        this.f203lLi1LL = new Paint();
    }
}
