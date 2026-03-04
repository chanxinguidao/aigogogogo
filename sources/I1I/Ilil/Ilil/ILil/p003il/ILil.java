package I1I.Ilil.Ilil.ILil.p003il;

import I1I.IL1Iii;
import I1I.Ilil.Ilil.ILil.lLi1LL;
import android.graphics.Rect;
import com.google.android.flexbox.BuildConfig;
import java.util.Locale;

/* compiled from: BoundsFilter.java */
/* loaded from: classes.dex */
public class ILil extends iILLL1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Rect f2662IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f2663ILil;

    public ILil(Rect rect, int i) {
        this.f2662IL1Iii = rect;
        this.f2663ILil = i;
    }

    @Override // I1I.Ilil.Ilil.ILil.p003il.iILLL1
    public boolean ILil(lLi1LL lli1ll) {
        if (this.f2663ILil == 2) {
            return I1I.Ilil.Ilil.IL1Iii.lLi1LL.ILil(lli1ll.m589iILLl()).contains(this.f2662IL1Iii);
        }
        Rect rectILil = I1I.Ilil.Ilil.IL1Iii.lLi1LL.ILil(lli1ll.m589iILLl());
        return this.f2663ILil == 0 ? rectILil.equals(this.f2662IL1Iii) : this.f2662IL1Iii.contains(rectILil);
    }

    public String toString() {
        Locale locale = Locale.getDefault();
        String strIL1Iii = IL1Iii.IL1Iii(new byte[]{1, 93, 66, 10, 87, 16, 70, 65, 31, 65, 87, 79, 67, 23, 83, 72, 19, 70, 7, 30, 23, 65, 87, 74}, IL1Iii.IL1Iii(new byte[]{81, 4, 14, 82, 10, 2}, IL1Iii.IL1Iii(new byte[]{86, 5, 91, 82, 12, 5}, "d3bd5d")));
        Object[] objArr = new Object[5];
        int i = this.f2663ILil;
        objArr[0] = i == 0 ? BuildConfig.FLAVOR : i == 1 ? IL1Iii.IL1Iii(new byte[]{113, 93, 74, 92, 87, 84}, IL1Iii.IL1Iii(new byte[]{1, 86, 11, 80, 1, 84}, IL1Iii.IL1Iii(new byte[]{9, 1, 0, 1, 80, 0}, "0d2dbe"))) : IL1Iii.IL1Iii(new byte[]{115, 95, 11, 71, 82, 15, 94, 67}, IL1Iii.IL1Iii(new byte[]{6, 0, 93, 85, 3, 80}, IL1Iii.IL1Iii(new byte[]{82, 82, 0, 80, 81, 14}, "db86a8")));
        objArr[1] = Integer.valueOf(this.f2662IL1Iii.left);
        objArr[2] = Integer.valueOf(this.f2662IL1Iii.top);
        objArr[3] = Integer.valueOf(this.f2662IL1Iii.right);
        objArr[4] = Integer.valueOf(this.f2662IL1Iii.bottom);
        return String.format(locale, strIL1Iii, objArr);
    }
}
