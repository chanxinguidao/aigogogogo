package ILil.p020IiL.p021ILl.LL1IL;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: AccessibilityClickableSpanCompat.java */
/* loaded from: classes.dex */
public final class IL1Iii extends ClickableSpan {

    /* renamed from: I1I, reason: collision with root package name */
    public final I1I f3158I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final int f3159ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f709IL;

    public IL1Iii(int i, I1I i1i, int i2) {
        this.f3159ILil = i;
        this.f3158I1I = i1i;
        this.f709IL = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3159ILil);
        this.f3158I1I.m1248LlIl(this.f709IL, bundle);
    }
}
