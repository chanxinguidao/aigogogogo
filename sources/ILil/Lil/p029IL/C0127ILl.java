package ILil.Lil.p029IL;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ScrollbarHelper.java */
/* renamed from: ILil.Lil.I丨L.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0127ILl {
    public static int I1I(RecyclerView.C1 c1, ILL ill, View view, View view2, RecyclerView.LlLI1 llLI1, boolean z) {
        if (llLI1.getChildCount() == 0 || c1.ILil() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c1.ILil();
        }
        return (int) (((ill.mo1551IL(view2) - ill.mo1555iILLL1(view)) / (Math.abs(llLI1.getPosition(view) - llLI1.getPosition(view2)) + 1)) * c1.ILil());
    }

    public static int IL1Iii(RecyclerView.C1 c1, ILL ill, View view, View view2, RecyclerView.LlLI1 llLI1, boolean z) {
        if (llLI1.getChildCount() == 0 || c1.ILil() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(llLI1.getPosition(view) - llLI1.getPosition(view2)) + 1;
        }
        return Math.min(ill.mo1550ILl(), ill.mo1551IL(view2) - ill.mo1555iILLL1(view));
    }

    public static int ILil(RecyclerView.C1 c1, ILL ill, View view, View view2, RecyclerView.LlLI1 llLI1, boolean z, boolean z2) {
        if (llLI1.getChildCount() == 0 || c1.ILil() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (c1.ILil() - Math.max(llLI1.getPosition(view), llLI1.getPosition(view2))) - 1) : Math.max(0, Math.min(llLI1.getPosition(view), llLI1.getPosition(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(ill.mo1551IL(view2) - ill.mo1555iILLL1(view)) / (Math.abs(llLI1.getPosition(view) - llLI1.getPosition(view2)) + 1))) + (ill.mo1556lIiI() - ill.mo1555iILLL1(view)));
        }
        return iMax;
    }
}
