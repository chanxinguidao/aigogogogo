package ILil.p020IiL.p021ILl;

import ILil.p020IiL.I1I;
import android.os.Build;
import android.view.ViewGroup;

/* compiled from: ViewGroupCompat.java */
/* renamed from: ILil.I丨iL.IL丨丨l.丨lL, reason: invalid class name */
/* loaded from: classes.dex */
public final class lL {
    public static boolean IL1Iii(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(I1I.tag_transition_group);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && iIlLiL.llI(viewGroup) == null) ? false : true;
    }
}
