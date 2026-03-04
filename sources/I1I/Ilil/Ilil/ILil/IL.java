package I1I.Ilil.Ilil.ILil;

import I1I.Ilil.Ilil.ILil.p003il.ILL;
import I1I.Ilil.Ilil.ILil.p003il.IiL;
import I1I.Ilil.Ilil.ILil.p003il.L11I;
import I1I.Ilil.Ilil.ILil.p003il.Ll1;
import I1I.Ilil.Ilil.ILil.p003il.iILLL1;
import I1I.Ilil.Ilil.ILil.p003il.lIlii;
import I1I.Ilil.Ilil.ILil.p003il.lLi1LL;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: UiGlobalSelector.java */
/* renamed from: I1I.Ilil.Ilil.ILil.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public I1I.Ilil.Ilil.ILil.p003il.IL f2644IL1Iii = new I1I.Ilil.Ilil.ILil.p003il.IL();

    /* renamed from: ILil, reason: collision with root package name */
    public Queue<ILL> f2645ILil = new LinkedList();

    /* compiled from: UiGlobalSelector.java */
    /* renamed from: I1I.Ilil.Ilil.ILil.I丨L$IL1Iii */
    public class IL1Iii extends iILLL1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f2646IL1Iii;

        public IL1Iii(IL il, int i) {
            this.f2646IL1Iii = i;
        }

        @Override // I1I.Ilil.Ilil.ILil.p003il.iILLL1
        public boolean ILil(lLi1LL lli1ll) {
            return Build.VERSION.SDK_INT >= 24 ? lli1ll.m581lIII() == this.f2646IL1Iii : this.f2646IL1Iii == 0;
        }

        public String toString() {
            return I1I.IL1Iii.IL1Iii(new byte[]{84, 66, 84, 20, 80, 12, 87, 127, 71, 7, 92, 16, 24}, I1I.IL1Iii.IL1Iii(new byte[]{82, 0, 87, 1, 91, 83}, I1I.IL1Iii.IL1Iii(new byte[]{85, 7, 91, 81, 83, 9}, "779318"))) + this.f2646IL1Iii + I1I.IL1Iii.IL1Iii(new byte[]{31}, I1I.IL1Iii.IL1Iii(new byte[]{2, 8, 87, 81, 81, 86}, I1I.IL1Iii.IL1Iii(new byte[]{0, 6, 82, 83, 0, 2}, "46a720")));
        }
    }

    public IL I11L(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f243lLi1LL, z));
        return this;
    }

    public ArrayList<lLi1LL> I11li1(lLi1LL lli1ll, int i) {
        return this.f2644IL1Iii.ILil(lli1ll, this.f2645ILil, i);
    }

    public IL I1I(int i, int i2, int i3, int i4) {
        this.f2645ILil.add(new I1I.Ilil.Ilil.ILil.p003il.ILil(new Rect(i, i2, i3, i4), 2));
        return this;
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL mo498IIiI(String str) {
        this.f2645ILil.add(lIlii.Ilil(str));
        return this;
    }

    public IL IL1Iii(ILL ill) {
        this.f2645ILil.add(ill);
        return this;
    }

    public IL ILL(String str) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.I1I.Ilil(str));
        return this;
    }

    public IL ILil(int i, int i2, int i3, int i4) {
        this.f2645ILil.add(new I1I.Ilil.Ilil.ILil.p003il.ILil(new Rect(i, i2, i3, i4), 0));
        return this;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public IL m499ILl(String str) {
        this.f2645ILil.add(lLi1LL.I1I(str));
        return this;
    }

    public IL Ilil(boolean z) {
        Log.i(I1I.IL1Iii.IL1Iii(new byte[]{127, 58}, I1I.IL1Iii.IL1Iii(new byte[]{7, 84, 85, 80, 84, 87}, I1I.IL1Iii.IL1Iii(new byte[]{84, 1, 89, 0, 4, 80}, "b78d5c"))), I1I.IL1Iii.IL1Iii(new byte[]{85, 11, 4, 83, 15, 84, 84, 15, 4, 13, 89, 8, 11, 94, 95}, I1I.IL1Iii.IL1Iii(new byte[]{82, 87, 81, 85, 87, 13}, I1I.IL1Iii.IL1Iii(new byte[]{87, 87, 86, 80, 80, 8}, "3cf5c0"))) + z);
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f237IL, z));
        return this;
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public IL m500IIi(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f242lIiI, z));
        return this;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public IL m501IL(int i, int i2, int i3, int i4) {
        this.f2645ILil.add(new I1I.Ilil.Ilil.ILil.p003il.ILil(new Rect(i, i2, i3, i4), 1));
        return this;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public IL m502IiL(String str) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.I1I.IL1Iii(str));
        return this;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public IL m503L11(String str) {
        this.f2645ILil.add(lIlii.ILil(str));
        return this;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public IL m504L111(int i) {
        this.f2645ILil.add(new L11I(L11I.f245IL, i));
        return this;
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public IL m505LIll(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f236ILl, z));
        return this;
    }

    public IL LL1IL(String str) {
        this.f2645ILil.add(IiL.m598lLi1LL(str));
        return this;
    }

    public IL LLL(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f238IiL, z));
        return this;
    }

    public IL Lil(String str) {
        this.f2645ILil.add(lLi1LL.IL1Iii(str));
        return this;
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public IL m506LlIl(String str) {
        this.f2645ILil.add(lIlii.I1I(str));
        return this;
    }

    public IL LlLI1(String str) {
        this.f2645ILil.add(lLi1LL.ILil(str));
        return this;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public IL m507Ll1(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f244il, z));
        return this;
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public IL mo508L1l(String str) {
        this.f2645ILil.add(Ll1.m599IL(str));
        return this;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL m509L11I(String str) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.I1I.ILil(str));
        return this;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public IL m510LlLLL(String str) {
        this.f2645ILil.add(IiL.I1I(str));
        return this;
    }

    public IL iIi1(int i) {
        this.f2645ILil.add(new IL1Iii(this, i));
        return this;
    }

    public IL iIlLiL(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f239Ll1, z));
        return this;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL m511iILLL1(String str) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.I1I.I1I(str));
        return this;
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public IL m512ill(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f240L11I, z));
        return this;
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public IL m513l1IIi1(String str) {
        this.f2645ILil.add(Ll1.ILil(str));
        return this;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public IL m514lIiI(int i) {
        this.f2645ILil.add(new L11I(L11I.f2672I1I, i));
        return this;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public IL mo515lIII(String str) {
        this.f2645ILil.add(IiL.Ilil(str));
        return this;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public IL m516lIlii(String str) {
        this.f2645ILil.add(lLi1LL.Ilil(str));
        return this;
    }

    public IL llI(String str) {
        this.f2645ILil.add(Ll1.IL1Iii(str));
        return this;
    }

    public IL llliI(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f241iILLL1, z));
        return this;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL mo517llL1ii(String str) {
        this.f2645ILil.add(lLi1LL.m602IL(str));
        return this;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL m518lLi1LL(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.f2659Ilil, z));
        return this;
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public IL m519lliiI1(String str) {
        this.f2645ILil.add(lIlii.m601lLi1LL(str));
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<ILL> it = this.f2645ILil.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append(I1I.IL1Iii.IL1Iii(new byte[]{26}, I1I.IL1Iii.IL1Iii(new byte[]{12, 4, 4, 83, 85, 80}, I1I.IL1Iii.IL1Iii(new byte[]{0, 84, 82, 90, 84, 92}, "8cc9e9"))));
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public IL m520iILLl(String str) {
        this.f2645ILil.add(Ll1.Ilil(str));
        return this;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public IL mo521il(String str) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.I1I.m596IL(str));
        return this;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public iILLL1 m522lL(lLi1LL lli1ll, int i) {
        return iILLL1.m549IL(I11li1(lli1ll, i));
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public IL m523l(String str) {
        this.f2645ILil.add(IiL.m597IL(str));
        return this;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public IL m524(String str) {
        this.f2645ILil.add(Ll1.I1I(str));
        return this;
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public IL m525LLlI1(boolean z) {
        this.f2645ILil.add(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.I1I(I1I.Ilil.Ilil.ILil.p003il.IL1Iii.ILL, z));
        return this;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public IL m5261(String str) {
        this.f2645ILil.add(IiL.ILil(str));
        return this;
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IL m527(String str) {
        this.f2645ILil.add(lIlii.m600IL(str));
        return this;
    }
}
