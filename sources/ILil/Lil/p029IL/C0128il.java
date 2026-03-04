package ILil.Lil.p029IL;

import ILil.Lil.p029IL.IL1Iii;
import java.util.List;

/* compiled from: OpReorderer.java */
/* renamed from: ILil.Lil.I丨L.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0128il {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f3415IL1Iii;

    /* compiled from: OpReorderer.java */
    /* renamed from: ILil.Lil.I丨L.丨il$IL1Iii */
    public interface IL1Iii {
        void IL1Iii(IL1Iii.ILil iLil);

        IL1Iii.ILil ILil(int i, int i2, int i3, Object obj);
    }

    public C0128il(IL1Iii iL1Iii) {
        this.f3415IL1Iii = iL1Iii;
    }

    public final void I1I(List<IL1Iii.ILil> list, int i, IL1Iii.ILil iLil, int i2, IL1Iii.ILil iLil2) {
        int i3 = iLil.f830IL;
        int i4 = iLil2.f3361ILil;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = iLil.f3361ILil;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            iLil.f3361ILil = i6 + iLil2.f830IL;
        }
        int i7 = iLil2.f3361ILil;
        if (i7 <= i3) {
            iLil.f830IL = i3 + iLil2.f830IL;
        }
        iLil2.f3361ILil = i7 + i5;
        list.set(i, iLil2);
        list.set(i2, iLil);
    }

    public final int IL1Iii(List<IL1Iii.ILil> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f3360IL1Iii != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    public void ILil(List<IL1Iii.ILil> list) {
        while (true) {
            int iIL1Iii = IL1Iii(list);
            if (iIL1Iii == -1) {
                return;
            } else {
                m1645IL(list, iIL1Iii, iIL1Iii + 1);
            }
        }
    }

    public void Ilil(List<IL1Iii.ILil> list, int i, IL1Iii.ILil iLil, int i2, IL1Iii.ILil iLil2) {
        boolean z;
        int i3 = iLil.f3361ILil;
        int i4 = iLil.f830IL;
        boolean z2 = false;
        if (i3 < i4) {
            if (iLil2.f3361ILil == i3 && iLil2.f830IL == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (iLil2.f3361ILil == i4 + 1 && iLil2.f830IL == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = iLil2.f3361ILil;
        if (i4 < i5) {
            iLil2.f3361ILil = i5 - 1;
        } else {
            int i6 = iLil2.f830IL;
            if (i4 < i5 + i6) {
                iLil2.f830IL = i6 - 1;
                iLil.f3360IL1Iii = 2;
                iLil.f830IL = 1;
                if (iLil2.f830IL == 0) {
                    list.remove(i2);
                    this.f3415IL1Iii.IL1Iii(iLil2);
                    return;
                }
                return;
            }
        }
        int i7 = iLil.f3361ILil;
        int i8 = iLil2.f3361ILil;
        IL1Iii.ILil ILil2 = null;
        if (i7 <= i8) {
            iLil2.f3361ILil = i8 + 1;
        } else {
            int i9 = iLil2.f830IL;
            if (i7 < i8 + i9) {
                ILil2 = this.f3415IL1Iii.ILil(2, i7 + 1, (i8 + i9) - i7, null);
                iLil2.f830IL = iLil.f3361ILil - iLil2.f3361ILil;
            }
        }
        if (z2) {
            list.set(i, iLil2);
            list.remove(i2);
            this.f3415IL1Iii.IL1Iii(iLil);
            return;
        }
        if (z) {
            if (ILil2 != null) {
                int i10 = iLil.f3361ILil;
                if (i10 > ILil2.f3361ILil) {
                    iLil.f3361ILil = i10 - ILil2.f830IL;
                }
                int i11 = iLil.f830IL;
                if (i11 > ILil2.f3361ILil) {
                    iLil.f830IL = i11 - ILil2.f830IL;
                }
            }
            int i12 = iLil.f3361ILil;
            if (i12 > iLil2.f3361ILil) {
                iLil.f3361ILil = i12 - iLil2.f830IL;
            }
            int i13 = iLil.f830IL;
            if (i13 > iLil2.f3361ILil) {
                iLil.f830IL = i13 - iLil2.f830IL;
            }
        } else {
            if (ILil2 != null) {
                int i14 = iLil.f3361ILil;
                if (i14 >= ILil2.f3361ILil) {
                    iLil.f3361ILil = i14 - ILil2.f830IL;
                }
                int i15 = iLil.f830IL;
                if (i15 >= ILil2.f3361ILil) {
                    iLil.f830IL = i15 - ILil2.f830IL;
                }
            }
            int i16 = iLil.f3361ILil;
            if (i16 >= iLil2.f3361ILil) {
                iLil.f3361ILil = i16 - iLil2.f830IL;
            }
            int i17 = iLil.f830IL;
            if (i17 >= iLil2.f3361ILil) {
                iLil.f830IL = i17 - iLil2.f830IL;
            }
        }
        list.set(i, iLil2);
        if (iLil.f3361ILil != iLil.f830IL) {
            list.set(i2, iLil);
        } else {
            list.remove(i2);
        }
        if (ILil2 != null) {
            list.add(i, ILil2);
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1645IL(List<IL1Iii.ILil> list, int i, int i2) {
        IL1Iii.ILil iLil = list.get(i);
        IL1Iii.ILil iLil2 = list.get(i2);
        int i3 = iLil2.f3360IL1Iii;
        if (i3 == 1) {
            I1I(list, i, iLil, i2, iLil2);
        } else if (i3 == 2) {
            Ilil(list, i, iLil, i2, iLil2);
        } else {
            if (i3 != 4) {
                return;
            }
            m1646lLi1LL(list, i, iLil, i2, iLil2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1646lLi1LL(java.util.List<ILil.Lil.I丨L.IL1Iii.ILil> r9, int r10, ILil.Lil.I丨L.IL1Iii.ILil r11, int r12, ILil.Lil.I丨L.IL1Iii.ILil r13) {
        /*
            r8 = this;
            int r0 = r11.f830IL
            int r1 = r13.f3361ILil
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto Ld
            int r1 = r1 - r4
            r13.f3361ILil = r1
            goto L20
        Ld:
            int r5 = r13.f830IL
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r4
            r13.f830IL = r5
            ILil.Lil.I丨L.丨il$IL1Iii r0 = r8.f3415IL1Iii
            int r1 = r11.f3361ILil
            java.lang.Object r5 = r13.f3359I1I
            ILil.Lil.I丨L.IL1Iii$ILil r0 = r0.ILil(r2, r1, r4, r5)
            goto L21
        L20:
            r0 = r3
        L21:
            int r1 = r11.f3361ILil
            int r5 = r13.f3361ILil
            if (r1 > r5) goto L2b
            int r5 = r5 + r4
            r13.f3361ILil = r5
            goto L41
        L2b:
            int r6 = r13.f830IL
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            ILil.Lil.I丨L.丨il$IL1Iii r3 = r8.f3415IL1Iii
            int r1 = r1 + r4
            java.lang.Object r4 = r13.f3359I1I
            ILil.Lil.I丨L.IL1Iii$ILil r3 = r3.ILil(r2, r1, r5, r4)
            int r1 = r13.f830IL
            int r1 = r1 - r5
            r13.f830IL = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f830IL
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            ILil.Lil.I丨L.丨il$IL1Iii r11 = r8.f3415IL1Iii
            r11.IL1Iii(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r3 == 0) goto L5e
            r9.add(r10, r3)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.Lil.p029IL.C0128il.m1646lLi1LL(java.util.List, int, ILil.Lil.I丨L.IL1Iii$ILil, int, ILil.Lil.I丨L.IL1Iii$ILil):void");
    }
}
