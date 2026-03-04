package I1I.I1I.ILil;

import I1I.I1I.ILil.L111;
import I1I.Ilil.Ilil.ILil.lLi1LL;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: UiObjectProxy.java */
/* renamed from: I1I.I1I.ILil.丨i1丨1i, reason: invalid class name */
/* loaded from: classes.dex */
public class i11i extends L111.IL1Iii {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final i11i f128lLi1LL = new i11i();

    /* renamed from: I1I, reason: collision with root package name */
    public Object f2406I1I = new Object();

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Map<Long, lLi1LL> f129IL = new ConcurrentHashMap();

    /* renamed from: Ilil, reason: collision with root package name */
    public long f2407Ilil = 0;

    public static i11i ILL() {
        return f128lLi1LL;
    }

    public void Ilil() {
        synchronized (this.f2406I1I) {
            Iterator<Map.Entry<Long, lLi1LL>> it = this.f129IL.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().m563LIl();
                it.remove();
            }
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public long m210Ll1(lLi1LL lli1ll) {
        long jLongValue;
        if (lli1ll == null) {
            return 0L;
        }
        synchronized (this.f2406I1I) {
            Long lValueOf = Long.valueOf(this.f2407Ilil + 1);
            if (lValueOf.longValue() == RecyclerView.FOREVER_NS) {
                lValueOf = 1L;
            }
            this.f129IL.put(lValueOf, lli1ll);
            this.f2407Ilil = lValueOf.longValue();
            jLongValue = lValueOf.longValue();
        }
        return jLongValue;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean accessibilityFocus(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.IL1Iii();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public Rect bounds(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.I1I();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public Rect boundsInParent(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m559IL();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public int childCount(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m560IiL();
        }
        return 0;
    }

    @Override // I1I.I1I.ILil.L111
    public long[] childs(long j) {
        lLi1LL[] lli1llArrM550iILLL1;
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll == null || (lli1llArrM550iILLL1 = lli1ll.m569L11I().m550iILLL1()) == null || lli1llArrM550iILLL1.length <= 0) {
            return null;
        }
        long[] jArr = new long[lli1llArrM550iILLL1.length];
        for (int i = 0; i < lli1llArrM550iILLL1.length; i++) {
            jArr[i] = m210Ll1(lli1llArrM550iILLL1[i]);
        }
        return jArr;
    }

    @Override // I1I.I1I.ILil.L111
    public String className(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m590il();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean clearAccessibilityFocus(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.ILL();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean clearFocus(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m567Ll1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean click(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m580lIiI();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean collapse(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.Lil();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean contextClick(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.iIi1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean copy(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.iIlLiL();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean cut(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.llliI();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public int depth(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m591l();
        }
        return 0;
    }

    @Override // I1I.I1I.ILil.L111
    public String desc(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m5941();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean dismiss(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m570LlLLL();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public int drawingOrder(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m581lIII();
        }
        return 0;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean expand(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m562L111();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean focus(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m593LLlI1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean gc(long j) throws RemoteException {
        synchronized (this.f2406I1I) {
            lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
            if (lli1ll != null) {
                this.f129IL.remove(Long.valueOf(j));
                lli1ll.m563LIl();
            }
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public String getText(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m558IIi().toString();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public String id(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m564LIll();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public int index(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m577ill();
        }
        return 0;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean longClick(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m585lliiI1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public String packageName(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m571iI1iI();
        }
        return null;
    }

    @Override // I1I.I1I.ILil.L111
    public long parent(long j) {
        lLi1LL lli1llM553I1L11L;
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll == null || (lli1llM553I1L11L = lli1ll.m553I1L11L()) == null) {
            return 0L;
        }
        return m210Ll1(lli1llM553I1L11L);
    }

    @Override // I1I.I1I.ILil.L111
    public boolean paste(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m586li11();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean performAction(long j, int i) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.iIilII1(i);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean performActionEx(long j, int i, Bundle bundle) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.i1(i, bundle);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollBackward(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m575iiIIi11();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollDown(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m574iILilI();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollForward(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.I1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollLeft(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m587i11i();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollRight(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.L1iI1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollTo(long j, int i, int i2) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.lL(i, i2);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean scrollUp(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.l1Lll();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean select(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.ill1LI1l();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean setProgress(long j, float f) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m588i11LL(f);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean setSelection(long j, int i, int i2) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.m572iIl1il(i, i2);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean setText(long j, String str) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.LI11(str);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public boolean show(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.LiL1();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.L111
    public String text(long j) throws RemoteException {
        lLi1LL lli1ll = this.f129IL.get(Long.valueOf(j));
        if (lli1ll != null) {
            return lli1ll.Liil1L1l();
        }
        return null;
    }
}
