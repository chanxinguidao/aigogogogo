package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public int I11L;
    public int I11li1;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f1884L111;
    public int LL1IL;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f1885LlLLL;
    public int iIi1;
    public int iIlLiL;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean f1886lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f1887lIlii;
    public int llI;
    public final Paint llliI;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public int f1888lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final Rect f1889l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public float f1890;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public float f1891LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f18921;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            PagerTabStrip.this.f4319ILil.setCurrentItem(r2.getCurrentItem() - 1);
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            ViewPager viewPager = PagerTabStrip.this.f4319ILil;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: I丨L, reason: contains not printable characters */
    public void mo2604IL(int i, float f, boolean z) {
        Rect rect = this.f1889l;
        int height = getHeight();
        int left = this.f1895IL.getLeft() - this.I11L;
        int right = this.f1895IL.getRight() + this.I11L;
        int i2 = height - this.iIi1;
        rect.set(left, i2, right, height);
        super.mo2604IL(i, f, z);
        this.f18921 = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f1895IL.getLeft() - this.I11L, i2, this.f1895IL.getRight() + this.I11L, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f1885LlLLL;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f1888lL);
    }

    public int getTabIndicatorColor() {
        return this.f1887lIlii;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f1895IL.getLeft() - this.I11L;
        int right = this.f1895IL.getRight() + this.I11L;
        int i = height - this.iIi1;
        this.llliI.setColor((this.f18921 << 24) | (this.f1887lIlii & 16777215));
        float f = height;
        canvas.drawRect(left, i, right, f, this.llliI);
        if (this.f1885LlLLL) {
            this.llliI.setColor((-16777216) | (this.f1887lIlii & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.LL1IL, getWidth() - getPaddingRight(), f, this.llliI);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction();
        if (action != 0 && this.f1884L111) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.f1891LLlI1 = x;
            this.f1890 = y;
            this.f1884L111 = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x - this.f1891LLlI1) > this.llI || Math.abs(y - this.f1890) > this.llI)) {
                this.f1884L111 = true;
            }
        } else if (x < this.f1895IL.getLeft() - this.I11L) {
            ViewPager viewPager = this.f4319ILil;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x > this.f1895IL.getRight() + this.I11L) {
            ViewPager viewPager2 = this.f4319ILil;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (this.f1886lIII) {
            return;
        }
        this.f1885LlLLL = (i & WebView.NIGHT_MODE_COLOR) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f1886lIII) {
            return;
        }
        this.f1885LlLLL = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (this.f1886lIII) {
            return;
        }
        this.f1885LlLLL = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.f1885LlLLL = z;
        this.f1886lIII = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.iIlLiL;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.f1887lIlii = i;
        this.llliI.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(ILil.p020IiL.p027lLi1LL.IL1Iii.ILil(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.I11li1;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.llliI = paint;
        this.f1889l = new Rect();
        this.f18921 = 255;
        this.f1885LlLLL = false;
        this.f1886lIII = false;
        int i = this.Lil;
        this.f1887lIlii = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.iIi1 = (int) ((3.0f * f) + 0.5f);
        this.iIlLiL = (int) ((6.0f * f) + 0.5f);
        this.I11li1 = (int) (64.0f * f);
        this.I11L = (int) ((16.0f * f) + 0.5f);
        this.LL1IL = (int) ((1.0f * f) + 0.5f);
        this.f1888lL = (int) ((f * 32.0f) + 0.5f);
        this.llI = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f4318I1I.setFocusable(true);
        this.f4318I1I.setOnClickListener(new IL1Iii());
        this.f4320Ilil.setFocusable(true);
        this.f4320Ilil.setOnClickListener(new ILil());
        if (getBackground() == null) {
            this.f1885LlLLL = true;
        }
    }
}
