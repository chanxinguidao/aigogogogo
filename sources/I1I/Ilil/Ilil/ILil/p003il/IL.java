package I1I.Ilil.Ilil.ILil.p003il;

import I1I.Ilil.Ilil.ILil.lLi1LL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: DFS.java */
/* renamed from: I1I.Ilil.Ilil.ILil.丨il.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {
    public boolean IL1Iii(lLi1LL lli1ll, Queue<ILL> queue) {
        Iterator<ILL> it = queue.iterator();
        while (it.hasNext()) {
            if (!it.next().IL1Iii(lli1ll)) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<lLi1LL> ILil(lLi1LL lli1ll, Queue<ILL> queue, int i) {
        ArrayList<lLi1LL> arrayList = new ArrayList<>();
        LinkedList linkedList = new LinkedList();
        linkedList.push(lli1ll);
        while (!linkedList.isEmpty()) {
            lLi1LL lli1ll2 = (lLi1LL) linkedList.pop();
            for (int iM560IiL = lli1ll2.m560IiL() - 1; iM560IiL >= 0; iM560IiL--) {
                lLi1LL lli1llM573iILLL1 = lli1ll2.m573iILLL1(iM560IiL);
                if (lli1llM573iILLL1 != null) {
                    linkedList.push(lli1llM573iILLL1);
                }
            }
            if (IL1Iii(lli1ll2, queue)) {
                arrayList.add(lli1ll2);
                if (arrayList.size() >= i) {
                    break;
                }
            } else if (lli1ll2 != lli1ll) {
                lli1ll2.m563LIl();
            }
        }
        return arrayList;
    }
}
