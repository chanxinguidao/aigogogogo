package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m2578lL();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final void m2578lL() {
        m2595lIlii(1);
        m2597lLi1LL(new Fade(2));
        m2597lLi1LL(new ChangeBounds());
        m2597lLi1LL(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m2578lL();
    }
}
