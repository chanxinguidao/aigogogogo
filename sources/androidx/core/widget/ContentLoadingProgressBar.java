package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4083I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public long f4084ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4085Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f1666IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Runnable f1667iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Runnable f1668lLi1LL;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            contentLoadingProgressBar.f4083I1I = false;
            contentLoadingProgressBar.f4084ILil = -1L;
            contentLoadingProgressBar.setVisibility(8);
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            contentLoadingProgressBar.f1666IL = false;
            if (contentLoadingProgressBar.f4085Ilil) {
                return;
            }
            contentLoadingProgressBar.f4084ILil = System.currentTimeMillis();
            ContentLoadingProgressBar.this.setVisibility(0);
        }
    }

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public final void IL1Iii() {
        removeCallbacks(this.f1668lLi1LL);
        removeCallbacks(this.f1667iILLL1);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IL1Iii();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IL1Iii();
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4085Ilil = false;
        this.f1668lLi1LL = new IL1Iii();
        this.f1667iILLL1 = new ILil();
    }
}
