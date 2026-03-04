package I1I.Ilil.ILil;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xjfz.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: UiShowPagerAdapter.java */
/* renamed from: I1I.Ilil.ILil.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL extends ILil.iIlLiL.IL1Iii.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public List<LinearLayout> f2589I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public List<LinearLayout> f2590Ilil = new ArrayList();

    /* renamed from: I丨L, reason: contains not printable characters */
    public List<String> f215IL;

    public IiL(List<LinearLayout> list, List<String> list2) {
        this.f2589I1I = list;
        this.f215IL = list2;
    }

    public void I11L(View view, String str, String str2) {
        for (LinearLayout linearLayout : this.f2589I1I) {
            if (linearLayout.getTag().equals(str)) {
                ((LinearLayout) linearLayout.findViewWithTag(str2)).addView(view);
            }
        }
    }

    @Override // ILil.iIlLiL.IL1Iii.IL1Iii
    public boolean ILL(View view, Object obj) {
        return view == obj;
    }

    @Override // ILil.iIlLiL.IL1Iii.IL1Iii
    public void ILil(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView(this.f2589I1I.get(i));
    }

    @Override // ILil.iIlLiL.IL1Iii.IL1Iii
    public int Ilil() {
        return this.f2589I1I.size();
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m456LlLLL(String str, int i) {
        for (LinearLayout linearLayout : this.f2590Ilil) {
            String str2 = (String) linearLayout.getTag(R.id.tagGroupId);
            if (!TextUtils.isEmpty(str2) && str2.compareTo(str) == 0) {
                linearLayout.setVisibility(i);
            }
        }
    }

    @Override // ILil.iIlLiL.IL1Iii.IL1Iii
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public CharSequence mo457iILLL1(int i) {
        return this.f215IL.get(i);
    }

    public View llliI(String str) {
        Iterator<LinearLayout> it = this.f2589I1I.iterator();
        while (it.hasNext()) {
            View viewFindViewWithTag = it.next().findViewWithTag(str);
            if (viewFindViewWithTag != null) {
                return viewFindViewWithTag;
            }
        }
        return null;
    }

    @Override // ILil.iIlLiL.IL1Iii.IL1Iii
    /* renamed from: 丨il, reason: contains not printable characters */
    public Object mo458il(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = this.f2589I1I.get(i);
        viewGroup.addView(linearLayout);
        llliI(I1I.IL1Iii.IL1Iii(new byte[]{80, 17, 87, 10, 40, 87, 3}, I1I.IL1Iii.IL1Iii(new byte[]{10, 86, 88, 80, 82, 81}, I1I.IL1Iii.IL1Iii(new byte[]{89, 80, 0, 5, 3, 91}, "aca109"))));
        return linearLayout;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m459lL(LinearLayout linearLayout, String str) {
        this.f2589I1I.add(linearLayout);
        this.f215IL.add(str);
        m1681Ll1();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public View m460l(int i) {
        if (this.f2589I1I.size() > 0) {
            return this.f2589I1I.get(i);
        }
        return null;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m4611(String str, String str2, int i, int i2, String str3) {
        for (LinearLayout linearLayout : this.f2589I1I) {
            if (linearLayout.getTag().equals(str2)) {
                LinearLayout linearLayoutLlLI1 = lLi1LL.Lil(linearLayout.getContext()).LlLI1(1, str, i, i2);
                if (!TextUtils.isEmpty(str3)) {
                    linearLayoutLlLI1.setTag(R.id.tagGroupId, str3);
                    this.f2590Ilil.add(linearLayoutLlLI1);
                }
                linearLayout.addView(linearLayoutLlLI1);
            }
        }
    }
}
