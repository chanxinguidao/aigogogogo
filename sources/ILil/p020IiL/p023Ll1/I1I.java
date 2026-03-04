package ILil.p020IiL.p023Ll1;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* compiled from: PrecomputedTextCompat.java */
/* loaded from: classes.dex */
public class I1I implements Spannable {

    /* renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f3245I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final Spannable f3246ILil;

    public IL1Iii IL1Iii() {
        return this.f3245I1I;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f3246ILil.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f3246ILil.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f3246ILil.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f3246ILil.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return (T[]) this.f3246ILil.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3246ILil.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f3246ILil.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f3246ILil.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f3246ILil.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f3246ILil.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f3246ILil.toString();
    }

    /* compiled from: PrecomputedTextCompat.java */
    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f3247I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final TextPaint f3248IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final TextDirectionHeuristic f3249ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final PrecomputedText.Params f3250Ilil = null;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final int f782IL;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: ILil.I丨iL.Ll丨1.I1I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C0050IL1Iii {

            /* renamed from: I1I, reason: collision with root package name */
            public int f3251I1I;

            /* renamed from: IL1Iii, reason: collision with root package name */
            public final TextPaint f3252IL1Iii;

            /* renamed from: ILil, reason: collision with root package name */
            public TextDirectionHeuristic f3253ILil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public int f783IL;

            public C0050IL1Iii(TextPaint textPaint) {
                this.f3252IL1Iii = textPaint;
                int i = Build.VERSION.SDK_INT;
                if (i >= 23) {
                    this.f3251I1I = 1;
                    this.f783IL = 1;
                } else {
                    this.f783IL = 0;
                    this.f3251I1I = 0;
                }
                if (i >= 18) {
                    this.f3253ILil = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f3253ILil = null;
                }
            }

            public C0050IL1Iii I1I(int i) {
                this.f783IL = i;
                return this;
            }

            public IL1Iii IL1Iii() {
                return new IL1Iii(this.f3252IL1Iii, this.f3253ILil, this.f3251I1I, this.f783IL);
            }

            public C0050IL1Iii ILil(int i) {
                this.f3251I1I = i;
                return this;
            }

            /* renamed from: I丨L, reason: contains not printable characters */
            public C0050IL1Iii m1431IL(TextDirectionHeuristic textDirectionHeuristic) {
                this.f3253ILil = textDirectionHeuristic;
                return this;
            }
        }

        public IL1Iii(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.f3248IL1Iii = textPaint;
            this.f3249ILil = textDirectionHeuristic;
            this.f3247I1I = i;
            this.f782IL = i2;
        }

        public int I1I() {
            return this.f782IL;
        }

        public boolean IL1Iii(IL1Iii iL1Iii) {
            PrecomputedText.Params params = this.f3250Ilil;
            if (params != null) {
                return params.equals(iL1Iii.f3250Ilil);
            }
            int i = Build.VERSION.SDK_INT;
            if ((i >= 23 && (this.f3247I1I != iL1Iii.ILil() || this.f782IL != iL1Iii.I1I())) || this.f3248IL1Iii.getTextSize() != iL1Iii.Ilil().getTextSize() || this.f3248IL1Iii.getTextScaleX() != iL1Iii.Ilil().getTextScaleX() || this.f3248IL1Iii.getTextSkewX() != iL1Iii.Ilil().getTextSkewX()) {
                return false;
            }
            if ((i >= 21 && (this.f3248IL1Iii.getLetterSpacing() != iL1Iii.Ilil().getLetterSpacing() || !TextUtils.equals(this.f3248IL1Iii.getFontFeatureSettings(), iL1Iii.Ilil().getFontFeatureSettings()))) || this.f3248IL1Iii.getFlags() != iL1Iii.Ilil().getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f3248IL1Iii.getTextLocales().equals(iL1Iii.Ilil().getTextLocales())) {
                    return false;
                }
            } else if (i >= 17 && !this.f3248IL1Iii.getTextLocale().equals(iL1Iii.Ilil().getTextLocale())) {
                return false;
            }
            return this.f3248IL1Iii.getTypeface() == null ? iL1Iii.Ilil().getTypeface() == null : this.f3248IL1Iii.getTypeface().equals(iL1Iii.Ilil().getTypeface());
        }

        public int ILil() {
            return this.f3247I1I;
        }

        public TextPaint Ilil() {
            return this.f3248IL1Iii;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public TextDirectionHeuristic m1430IL() {
            return this.f3249ILil;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IL1Iii)) {
                return false;
            }
            IL1Iii iL1Iii = (IL1Iii) obj;
            if (IL1Iii(iL1Iii)) {
                return Build.VERSION.SDK_INT < 18 || this.f3249ILil == iL1Iii.m1430IL();
            }
            return false;
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            return i >= 24 ? ILil.p020IiL.p026lIiI.I1I.ILil(Float.valueOf(this.f3248IL1Iii.getTextSize()), Float.valueOf(this.f3248IL1Iii.getTextScaleX()), Float.valueOf(this.f3248IL1Iii.getTextSkewX()), Float.valueOf(this.f3248IL1Iii.getLetterSpacing()), Integer.valueOf(this.f3248IL1Iii.getFlags()), this.f3248IL1Iii.getTextLocales(), this.f3248IL1Iii.getTypeface(), Boolean.valueOf(this.f3248IL1Iii.isElegantTextHeight()), this.f3249ILil, Integer.valueOf(this.f3247I1I), Integer.valueOf(this.f782IL)) : i >= 21 ? ILil.p020IiL.p026lIiI.I1I.ILil(Float.valueOf(this.f3248IL1Iii.getTextSize()), Float.valueOf(this.f3248IL1Iii.getTextScaleX()), Float.valueOf(this.f3248IL1Iii.getTextSkewX()), Float.valueOf(this.f3248IL1Iii.getLetterSpacing()), Integer.valueOf(this.f3248IL1Iii.getFlags()), this.f3248IL1Iii.getTextLocale(), this.f3248IL1Iii.getTypeface(), Boolean.valueOf(this.f3248IL1Iii.isElegantTextHeight()), this.f3249ILil, Integer.valueOf(this.f3247I1I), Integer.valueOf(this.f782IL)) : i >= 18 ? ILil.p020IiL.p026lIiI.I1I.ILil(Float.valueOf(this.f3248IL1Iii.getTextSize()), Float.valueOf(this.f3248IL1Iii.getTextScaleX()), Float.valueOf(this.f3248IL1Iii.getTextSkewX()), Integer.valueOf(this.f3248IL1Iii.getFlags()), this.f3248IL1Iii.getTextLocale(), this.f3248IL1Iii.getTypeface(), this.f3249ILil, Integer.valueOf(this.f3247I1I), Integer.valueOf(this.f782IL)) : i >= 17 ? ILil.p020IiL.p026lIiI.I1I.ILil(Float.valueOf(this.f3248IL1Iii.getTextSize()), Float.valueOf(this.f3248IL1Iii.getTextScaleX()), Float.valueOf(this.f3248IL1Iii.getTextSkewX()), Integer.valueOf(this.f3248IL1Iii.getFlags()), this.f3248IL1Iii.getTextLocale(), this.f3248IL1Iii.getTypeface(), this.f3249ILil, Integer.valueOf(this.f3247I1I), Integer.valueOf(this.f782IL)) : ILil.p020IiL.p026lIiI.I1I.ILil(Float.valueOf(this.f3248IL1Iii.getTextSize()), Float.valueOf(this.f3248IL1Iii.getTextScaleX()), Float.valueOf(this.f3248IL1Iii.getTextSkewX()), Integer.valueOf(this.f3248IL1Iii.getFlags()), this.f3248IL1Iii.getTypeface(), this.f3249ILil, Integer.valueOf(this.f3247I1I), Integer.valueOf(this.f782IL));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f3248IL1Iii.getTextSize());
            sb.append(", textScaleX=" + this.f3248IL1Iii.getTextScaleX());
            sb.append(", textSkewX=" + this.f3248IL1Iii.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                sb.append(", letterSpacing=" + this.f3248IL1Iii.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f3248IL1Iii.isElegantTextHeight());
            }
            if (i >= 24) {
                sb.append(", textLocale=" + this.f3248IL1Iii.getTextLocales());
            } else if (i >= 17) {
                sb.append(", textLocale=" + this.f3248IL1Iii.getTextLocale());
            }
            sb.append(", typeface=" + this.f3248IL1Iii.getTypeface());
            if (i >= 26) {
                sb.append(", variationSettings=" + this.f3248IL1Iii.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f3249ILil);
            sb.append(", breakStrategy=" + this.f3247I1I);
            sb.append(", hyphenationFrequency=" + this.f782IL);
            sb.append("}");
            return sb.toString();
        }

        public IL1Iii(PrecomputedText.Params params) {
            this.f3248IL1Iii = params.getTextPaint();
            this.f3249ILil = params.getTextDirection();
            this.f3247I1I = params.getBreakStrategy();
            this.f782IL = params.getHyphenationFrequency();
        }
    }
}
