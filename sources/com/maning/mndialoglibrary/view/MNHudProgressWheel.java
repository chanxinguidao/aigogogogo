package com.maning.mndialoglibrary.view;

import I1I.p006IL.IL1Iii.lLi1LL;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;

/* loaded from: classes.dex */
public class MNHudProgressWheel extends View {
    public boolean I11L;
    public boolean I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public int f4488I1I;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f4489ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public Paint f2022ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4490Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f2023IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public float f2024IiL;
    public RectF Lil;
    public float LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f2025Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f2026L11I;
    public float iIi1;
    public float iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public double f2027iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public Paint f2028lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f2029lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public long f2030llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public double f2031lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public long f2032il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public ILil f2033lL;

    public interface ILil {
        void IL1Iii(float f);
    }

    public static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new IL1Iii();

        /* renamed from: I1I, reason: collision with root package name */
        public float f4491I1I;
        public boolean ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public float f4492ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public float f4493Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f2034IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int f2035IiL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f2036Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f2037L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f2038iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f2039lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public int f2040il;

        public static class IL1Iii implements Parcelable.Creator<WheelSavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public WheelSavedState createFromParcel(Parcel parcel) {
                return new WheelSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public WheelSavedState[] newArray(int i) {
                return new WheelSavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f4492ILil);
            parcel.writeFloat(this.f4491I1I);
            parcel.writeByte(this.f2034IL ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f4493Ilil);
            parcel.writeInt(this.f2039lLi1LL);
            parcel.writeInt(this.f2038iILLL1);
            parcel.writeInt(this.f2035IiL);
            parcel.writeInt(this.f2037L11I);
            parcel.writeInt(this.f2040il);
            parcel.writeByte(this.ILL ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f2036Ll1 ? (byte) 1 : (byte) 0);
        }

        public WheelSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public WheelSavedState(Parcel parcel) {
            super(parcel);
            this.f4492ILil = parcel.readFloat();
            this.f4491I1I = parcel.readFloat();
            this.f2034IL = parcel.readByte() != 0;
            this.f4493Ilil = parcel.readFloat();
            this.f2039lLi1LL = parcel.readInt();
            this.f2038iILLL1 = parcel.readInt();
            this.f2035IiL = parcel.readInt();
            this.f2037L11I = parcel.readInt();
            this.f2040il = parcel.readInt();
            this.ILL = parcel.readByte() != 0;
            this.f2036Ll1 = parcel.readByte() != 0;
        }
    }

    public MNHudProgressWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4489ILil = 28;
        this.f4488I1I = 4;
        this.f2023IL = 4;
        this.f4490Ilil = false;
        this.f2031lLi1LL = 0.0d;
        this.f2027iILLL1 = 460.0d;
        this.f2024IiL = 0.0f;
        this.f2026L11I = true;
        this.f2032il = 0L;
        this.ILL = -1442840576;
        this.f2025Ll1 = 16777215;
        this.f2028lIiI = new Paint();
        this.f2022ILl = new Paint();
        this.Lil = new RectF();
        this.LlLI1 = 230.0f;
        this.f2030llL1ii = 0L;
        this.iIi1 = 0.0f;
        this.iIlLiL = 0.0f;
        this.I11li1 = false;
        IL1Iii(context.obtainStyledAttributes(attributeSet, lLi1LL.MNHudProgressWheel));
        m2714IL();
    }

    public final void I1I(float f) {
        ILil iLil = this.f2033lL;
        if (iLil != null) {
            iLil.IL1Iii(f);
        }
    }

    public final void IL1Iii(TypedArray typedArray) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f4488I1I = (int) TypedValue.applyDimension(1, this.f4488I1I, displayMetrics);
        this.f2023IL = (int) TypedValue.applyDimension(1, this.f2023IL, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f4489ILil, displayMetrics);
        this.f4489ILil = iApplyDimension;
        this.f4489ILil = (int) typedArray.getDimension(lLi1LL.MNHudProgressWheel_mn_circleRadius, iApplyDimension);
        this.f4490Ilil = typedArray.getBoolean(lLi1LL.MNHudProgressWheel_mn_fillRadius, false);
        this.f4488I1I = (int) typedArray.getDimension(lLi1LL.MNHudProgressWheel_mn_barWidth, this.f4488I1I);
        this.f2023IL = (int) typedArray.getDimension(lLi1LL.MNHudProgressWheel_mn_rimWidth, this.f2023IL);
        this.LlLI1 = typedArray.getFloat(lLi1LL.MNHudProgressWheel_mn_spinSpeed, this.LlLI1 / 360.0f) * 360.0f;
        this.f2027iILLL1 = typedArray.getInt(lLi1LL.MNHudProgressWheel_mn_barSpinCycleTime, (int) this.f2027iILLL1);
        this.ILL = typedArray.getColor(lLi1LL.MNHudProgressWheel_mn_barColor, this.ILL);
        this.f2025Ll1 = typedArray.getColor(lLi1LL.MNHudProgressWheel_mn_rimColor, this.f2025Ll1);
        this.f2029lIlii = typedArray.getBoolean(lLi1LL.MNHudProgressWheel_mn_linearProgress, false);
        if (typedArray.getBoolean(lLi1LL.MNHudProgressWheel_mn_progressIndeterminate, false)) {
            m2716iILLL1();
        }
        typedArray.recycle();
    }

    public final void ILil() {
        if (this.f2033lL != null) {
            this.f2033lL.IL1Iii(Math.round((this.iIi1 * 100.0f) / 360.0f) / 100.0f);
        }
    }

    public final void Ilil(int i, int i2) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.f4490Ilil) {
            int i3 = this.f4488I1I;
            this.Lil = new RectF(paddingLeft + i3, paddingTop + i3, (i - paddingRight) - i3, (i2 - paddingBottom) - i3);
            return;
        }
        int i4 = (i - paddingLeft) - paddingRight;
        int iMin = Math.min(Math.min(i4, (i2 - paddingBottom) - paddingTop), (this.f4489ILil * 2) - (this.f4488I1I * 2));
        int i5 = ((i4 - iMin) / 2) + paddingLeft;
        int i6 = ((((i2 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
        int i7 = this.f4488I1I;
        this.Lil = new RectF(i5 + i7, i6 + i7, (i5 + iMin) - i7, (i6 + iMin) - i7);
    }

    @TargetApi(17)
    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m2714IL() {
        this.I11L = (Build.VERSION.SDK_INT >= 17 ? Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) : Settings.System.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f)) != 0.0f;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2715IiL(long j) {
        long j2 = this.f2032il;
        if (j2 < 200) {
            this.f2032il = j2 + j;
            return;
        }
        double d = this.f2031lLi1LL + j;
        this.f2031lLi1LL = d;
        double d2 = this.f2027iILLL1;
        if (d > d2) {
            this.f2031lLi1LL = d - d2;
            this.f2032il = 0L;
            this.f2026L11I = !this.f2026L11I;
        }
        float fCos = (((float) Math.cos(((this.f2031lLi1LL / d2) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        if (this.f2026L11I) {
            this.f2024IiL = fCos * 254.0f;
            return;
        }
        float f = (1.0f - fCos) * 254.0f;
        this.iIi1 += this.f2024IiL - f;
        this.f2024IiL = f;
    }

    public int getBarColor() {
        return this.ILL;
    }

    public int getBarWidth() {
        return this.f4488I1I;
    }

    public int getCircleRadius() {
        return this.f4489ILil;
    }

    public float getProgress() {
        if (this.I11li1) {
            return -1.0f;
        }
        return this.iIi1 / 360.0f;
    }

    public int getRimColor() {
        return this.f2025Ll1;
    }

    public int getRimWidth() {
        return this.f2023IL;
    }

    public float getSpinSpeed() {
        return this.LlLI1 / 360.0f;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2716iILLL1() {
        this.f2030llL1ii = SystemClock.uptimeMillis();
        this.I11li1 = true;
        invalidate();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2717lLi1LL() {
        this.f2028lIiI.setColor(this.ILL);
        this.f2028lIiI.setAntiAlias(true);
        this.f2028lIiI.setStyle(Paint.Style.STROKE);
        this.f2028lIiI.setStrokeWidth(this.f4488I1I);
        this.f2022ILl.setColor(this.f2025Ll1);
        this.f2022ILl.setAntiAlias(true);
        this.f2022ILl.setStyle(Paint.Style.STROKE);
        this.f2022ILl.setStrokeWidth(this.f2023IL);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        canvas.drawArc(this.Lil, 360.0f, 360.0f, false, this.f2022ILl);
        if (this.I11L) {
            float fPow = 0.0f;
            boolean z = true;
            if (this.I11li1) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f2030llL1ii;
                float f3 = (jUptimeMillis * this.LlLI1) / 1000.0f;
                m2715IiL(jUptimeMillis);
                float f4 = this.iIi1 + f3;
                this.iIi1 = f4;
                if (f4 > 360.0f) {
                    this.iIi1 = f4 - 360.0f;
                    I1I(-1.0f);
                }
                this.f2030llL1ii = SystemClock.uptimeMillis();
                float f5 = this.iIi1 - 90.0f;
                float f6 = this.f2024IiL + 16.0f;
                if (isInEditMode()) {
                    f = 0.0f;
                    f2 = 135.0f;
                } else {
                    f = f5;
                    f2 = f6;
                }
                canvas.drawArc(this.Lil, f, f2, false, this.f2028lIiI);
            } else {
                float f7 = this.iIi1;
                if (f7 != this.iIlLiL) {
                    this.iIi1 = Math.min(this.iIi1 + (((SystemClock.uptimeMillis() - this.f2030llL1ii) / 1000.0f) * this.LlLI1), this.iIlLiL);
                    this.f2030llL1ii = SystemClock.uptimeMillis();
                } else {
                    z = false;
                }
                if (f7 != this.iIi1) {
                    ILil();
                }
                float fPow2 = this.iIi1;
                if (!this.f2029lIlii) {
                    fPow = ((float) (1.0d - Math.pow(1.0f - (fPow2 / 360.0f), 4.0f))) * 360.0f;
                    fPow2 = ((float) (1.0d - Math.pow(1.0f - (this.iIi1 / 360.0f), 2.0f))) * 360.0f;
                }
                canvas.drawArc(this.Lil, fPow - 90.0f, isInEditMode() ? 360.0f : fPow2, false, this.f2028lIiI);
            }
            if (z) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int paddingLeft = this.f4489ILil + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f4489ILil + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            paddingLeft = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.iIi1 = wheelSavedState.f4492ILil;
        this.iIlLiL = wheelSavedState.f4491I1I;
        this.I11li1 = wheelSavedState.f2034IL;
        this.LlLI1 = wheelSavedState.f4493Ilil;
        this.f4488I1I = wheelSavedState.f2039lLi1LL;
        this.ILL = wheelSavedState.f2038iILLL1;
        this.f2023IL = wheelSavedState.f2035IiL;
        this.f2025Ll1 = wheelSavedState.f2037L11I;
        this.f4489ILil = wheelSavedState.f2040il;
        this.f2029lIlii = wheelSavedState.ILL;
        this.f4490Ilil = wheelSavedState.f2036Ll1;
        this.f2030llL1ii = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f4492ILil = this.iIi1;
        wheelSavedState.f4491I1I = this.iIlLiL;
        wheelSavedState.f2034IL = this.I11li1;
        wheelSavedState.f4493Ilil = this.LlLI1;
        wheelSavedState.f2039lLi1LL = this.f4488I1I;
        wheelSavedState.f2038iILLL1 = this.ILL;
        wheelSavedState.f2035IiL = this.f2023IL;
        wheelSavedState.f2037L11I = this.f2025Ll1;
        wheelSavedState.f2040il = this.f4489ILil;
        wheelSavedState.ILL = this.f2029lIlii;
        wheelSavedState.f2036Ll1 = this.f4490Ilil;
        return wheelSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Ilil(i, i2);
        m2717lLi1LL();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            this.f2030llL1ii = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i) {
        this.ILL = i;
        m2717lLi1LL();
        if (this.I11li1) {
            return;
        }
        invalidate();
    }

    public void setBarWidth(int i) {
        this.f4488I1I = i;
        if (this.I11li1) {
            return;
        }
        invalidate();
    }

    public void setCallback(ILil iLil) {
        this.f2033lL = iLil;
        if (this.I11li1) {
            return;
        }
        ILil();
    }

    public void setCircleRadius(int i) {
        this.f4489ILil = i;
        if (this.I11li1) {
            return;
        }
        invalidate();
    }

    public void setInstantProgress(float f) {
        if (this.I11li1) {
            this.iIi1 = 0.0f;
            this.I11li1 = false;
        }
        if (f > 1.0f) {
            f -= 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        if (f == this.iIlLiL) {
            return;
        }
        float fMin = Math.min(f * 360.0f, 360.0f);
        this.iIlLiL = fMin;
        this.iIi1 = fMin;
        this.f2030llL1ii = SystemClock.uptimeMillis();
        invalidate();
    }

    public void setLinearProgress(boolean z) {
        this.f2029lIlii = z;
        if (this.I11li1) {
            return;
        }
        invalidate();
    }

    public void setProgress(float f) {
        if (this.I11li1) {
            this.iIi1 = 0.0f;
            this.I11li1 = false;
            ILil();
        }
        if (f > 1.0f) {
            f -= 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = this.iIlLiL;
        if (f == f2) {
            return;
        }
        if (this.iIi1 == f2) {
            this.f2030llL1ii = SystemClock.uptimeMillis();
        }
        this.iIlLiL = Math.min(f * 360.0f, 360.0f);
        invalidate();
    }

    public void setRimColor(int i) {
        this.f2025Ll1 = i;
        m2717lLi1LL();
        if (this.I11li1) {
            return;
        }
        invalidate();
    }

    public void setRimWidth(int i) {
        this.f2023IL = i;
        if (this.I11li1) {
            return;
        }
        invalidate();
    }

    public void setSpinSpeed(float f) {
        this.LlLI1 = f * 360.0f;
    }

    public MNHudProgressWheel(Context context) {
        super(context);
        this.f4489ILil = 28;
        this.f4488I1I = 4;
        this.f2023IL = 4;
        this.f4490Ilil = false;
        this.f2031lLi1LL = 0.0d;
        this.f2027iILLL1 = 460.0d;
        this.f2024IiL = 0.0f;
        this.f2026L11I = true;
        this.f2032il = 0L;
        this.ILL = -1442840576;
        this.f2025Ll1 = 16777215;
        this.f2028lIiI = new Paint();
        this.f2022ILl = new Paint();
        this.Lil = new RectF();
        this.LlLI1 = 230.0f;
        this.f2030llL1ii = 0L;
        this.iIi1 = 0.0f;
        this.iIlLiL = 0.0f;
        this.I11li1 = false;
        m2714IL();
    }
}
