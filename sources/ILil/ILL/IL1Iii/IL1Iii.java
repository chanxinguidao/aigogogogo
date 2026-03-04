package ILil.ILL.IL1Iii;

import ILil.ILL.IL1Iii.ILL;
import ILil.ILL.IL1Iii.L11I;
import android.content.res.Resources;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.io.PrintWriter;
import java.util.ArrayList;

/* compiled from: BackStackRecord.java */
/* loaded from: classes.dex */
public final class IL1Iii extends ILL implements L11I.Ll1 {
    public boolean iIi1;
    public int iIlLiL = -1;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final L11I f283lIlii;

    public IL1Iii(L11I l11i) {
        this.f283lIlii = l11i;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m627l(ILL.IL1Iii iL1Iii) {
        Fragment fragment = iL1Iii.f2730ILil;
        return (fragment == null || !fragment.mAdded || fragment.mView == null || fragment.mDetached || fragment.mHidden || !fragment.isPostponed()) ? false : true;
    }

    public boolean I11L(int i) {
        int size = this.f2725IL1Iii.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f2725IL1Iii.get(i2).f2730ILil;
            int i3 = fragment != null ? fragment.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.fragment.app.Fragment I11li1(java.util.ArrayList<androidx.fragment.app.Fragment> r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r5 = r0.f2725IL1Iii
            int r5 = r5.size()
            if (r4 >= r5) goto Lba
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r5 = r0.f2725IL1Iii
            java.lang.Object r5 = r5.get(r4)
            ILil.ILL.IL1Iii.ILL$IL1Iii r5 = (ILil.ILL.IL1Iii.ILL.IL1Iii) r5
            int r6 = r5.f2729IL1Iii
            r7 = 0
            r8 = 1
            if (r6 == r8) goto Lb2
            r9 = 2
            r10 = 3
            r11 = 9
            if (r6 == r9) goto L58
            if (r6 == r10) goto L41
            r9 = 6
            if (r6 == r9) goto L41
            r7 = 7
            if (r6 == r7) goto Lb2
            r7 = 8
            if (r6 == r7) goto L31
            goto Lb7
        L31:
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r6 = r0.f2725IL1Iii
            ILil.ILL.IL1Iii.ILL$IL1Iii r7 = new ILil.ILL.IL1Iii.ILL$IL1Iii
            r7.<init>(r11, r3)
            r6.add(r4, r7)
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f2730ILil
            goto Lb7
        L41:
            androidx.fragment.app.Fragment r6 = r5.f2730ILil
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f2730ILil
            if (r5 != r3) goto Lb7
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r3 = r0.f2725IL1Iii
            ILil.ILL.IL1Iii.ILL$IL1Iii r6 = new ILil.ILL.IL1Iii.ILL$IL1Iii
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r7
            goto Lb7
        L58:
            androidx.fragment.app.Fragment r6 = r5.f2730ILil
            int r9 = r6.mContainerId
            int r12 = r17.size()
            int r12 = r12 - r8
            r13 = 0
        L62:
            if (r12 < 0) goto La2
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.mContainerId
            if (r15 != r9) goto L9f
            if (r14 != r6) goto L72
            r13 = 1
            goto L9f
        L72:
            if (r14 != r3) goto L81
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r3 = r0.f2725IL1Iii
            ILil.ILL.IL1Iii.ILL$IL1Iii r15 = new ILil.ILL.IL1Iii.ILL$IL1Iii
            r15.<init>(r11, r14)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r7
        L81:
            ILil.ILL.IL1Iii.ILL$IL1Iii r15 = new ILil.ILL.IL1Iii.ILL$IL1Iii
            r15.<init>(r10, r14)
            int r2 = r5.f2728I1I
            r15.f2728I1I = r2
            int r2 = r5.f2731Ilil
            r15.f2731Ilil = r2
            int r2 = r5.f294IL
            r15.f294IL = r2
            int r2 = r5.f297lLi1LL
            r15.f297lLi1LL = r2
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r2 = r0.f2725IL1Iii
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r8
        L9f:
            int r12 = r12 + (-1)
            goto L62
        La2:
            if (r13 == 0) goto Lac
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r2 = r0.f2725IL1Iii
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lb7
        Lac:
            r5.f2729IL1Iii = r8
            r1.add(r6)
            goto Lb7
        Lb2:
            androidx.fragment.app.Fragment r2 = r5.f2730ILil
            r1.add(r2)
        Lb7:
            int r4 = r4 + r8
            goto L7
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILL.IL1Iii.IL1Iii.I11li1(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // ILil.ILL.IL1Iii.L11I.Ll1
    public boolean IL1Iii(ArrayList<IL1Iii> arrayList, ArrayList<Boolean> arrayList2) {
        if (L11I.f320L1l) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f286IiL) {
            return true;
        }
        this.f283lIlii.ILL(this);
        return true;
    }

    @Override // ILil.ILL.IL1Iii.ILL
    public void ILL(int i, Fragment fragment, String str, int i2) {
        super.ILL(i, fragment, str, i2);
        fragment.mFragmentManager = this.f283lIlii;
    }

    @Override // ILil.ILL.IL1Iii.ILL
    /* renamed from: I丨iL, reason: contains not printable characters */
    public void mo628IiL() throws Resources.NotFoundException {
        m642il();
        this.f283lIlii.ill1LI1l(this, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.fragment.app.Fragment LL1IL(java.util.ArrayList<androidx.fragment.app.Fragment> r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r0 = r5.f2725IL1Iii
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList<ILil.ILL.IL1Iii.ILL$IL1Iii> r2 = r5.f2725IL1Iii
            java.lang.Object r2 = r2.get(r0)
            ILil.ILL.IL1Iii.ILL$IL1Iii r2 = (ILil.ILL.IL1Iii.ILL.IL1Iii) r2
            int r3 = r2.f2729IL1Iii
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            ILil.lIi丨I.I丨L$ILil r3 = r2.f296iILLL1
            r2.f295IiL = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f2730ILil
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f2730ILil
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f2730ILil
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILL.IL1Iii.IL1Iii.LL1IL(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    public void Lil(int i) {
        if (this.f286IiL) {
            if (L11I.f320L1l) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f2725IL1Iii.size();
            for (int i2 = 0; i2 < size; i2++) {
                ILL.IL1Iii iL1Iii = this.f2725IL1Iii.get(i2);
                Fragment fragment = iL1Iii.f2730ILil;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                    if (L11I.f320L1l) {
                        Log.v("FragmentManager", "Bump nesting of " + iL1Iii.f2730ILil + " to " + iL1Iii.f2730ILil.mBackStackNesting);
                    }
                }
            }
        }
    }

    public int LlLI1(boolean z) {
        if (this.iIi1) {
            throw new IllegalStateException("commit already called");
        }
        if (L11I.f320L1l) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new ILil.p020IiL.p026lIiI.ILil("FragmentManager"));
            m635llL1ii("  ", printWriter);
            printWriter.close();
        }
        this.iIi1 = true;
        if (this.f286IiL) {
            this.iIlLiL = this.f283lIlii.m711ILl(this);
        } else {
            this.iIlLiL = -1;
        }
        this.f283lIlii.L1iI1(this, z);
        return this.iIlLiL;
    }

    @Override // ILil.ILL.IL1Iii.ILL
    /* renamed from: Ll丨1, reason: contains not printable characters */
    public ILL mo629Ll1(Fragment fragment) {
        L11I l11i = fragment.mFragmentManager;
        if (l11i == null || l11i == this.f283lIlii) {
            super.mo629Ll1(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // ILil.ILL.IL1Iii.ILL
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ILL mo630L11I(Fragment fragment) {
        L11I l11i = fragment.mFragmentManager;
        if (l11i == null || l11i == this.f283lIlii) {
            super.mo630L11I(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m631LlLLL() {
        if (this.f291llL1ii != null) {
            for (int i = 0; i < this.f291llL1ii.size(); i++) {
                this.f291llL1ii.get(i).run();
            }
            this.f291llL1ii = null;
        }
    }

    public void iIi1() {
        int size = this.f2725IL1Iii.size();
        for (int i = 0; i < size; i++) {
            ILL.IL1Iii iL1Iii = this.f2725IL1Iii.get(i);
            Fragment fragment = iL1Iii.f2730ILil;
            if (fragment != null) {
                fragment.setNextTransition(this.f292lLi1LL, this.f289iILLL1);
            }
            switch (iL1Iii.f2729IL1Iii) {
                case 1:
                    fragment.setNextAnim(iL1Iii.f2728I1I);
                    this.f283lIlii.m724Ll1(fragment, false);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + iL1Iii.f2729IL1Iii);
                case 3:
                    fragment.setNextAnim(iL1Iii.f294IL);
                    this.f283lIlii.m764li1Ii1i(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(iL1Iii.f294IL);
                    this.f283lIlii.lI1I1(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(iL1Iii.f2728I1I);
                    this.f283lIlii.m752IiIi(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(iL1Iii.f294IL);
                    this.f283lIlii.llliI(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(iL1Iii.f2728I1I);
                    this.f283lIlii.m744llL1ii(fragment);
                    break;
                case 8:
                    this.f283lIlii.Lli(fragment);
                    break;
                case 9:
                    this.f283lIlii.Lli(null);
                    break;
                case 10:
                    this.f283lIlii.m754IlL1ll1(fragment, iL1Iii.f295IiL);
                    break;
            }
            if (!this.LlLI1 && iL1Iii.f2729IL1Iii != 1 && fragment != null) {
                this.f283lIlii.IIi1II(fragment);
            }
        }
        if (this.LlLI1) {
            return;
        }
        L11I l11i = this.f283lIlii;
        l11i.m756i(l11i.f334llL1ii, true);
    }

    public void iIlLiL(boolean z) {
        for (int size = this.f2725IL1Iii.size() - 1; size >= 0; size--) {
            ILL.IL1Iii iL1Iii = this.f2725IL1Iii.get(size);
            Fragment fragment = iL1Iii.f2730ILil;
            if (fragment != null) {
                fragment.setNextTransition(L11I.Ll1(this.f292lLi1LL), this.f289iILLL1);
            }
            switch (iL1Iii.f2729IL1Iii) {
                case 1:
                    fragment.setNextAnim(iL1Iii.f297lLi1LL);
                    this.f283lIlii.m764li1Ii1i(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + iL1Iii.f2729IL1Iii);
                case 3:
                    fragment.setNextAnim(iL1Iii.f2731Ilil);
                    this.f283lIlii.m724Ll1(fragment, false);
                    break;
                case 4:
                    fragment.setNextAnim(iL1Iii.f2731Ilil);
                    this.f283lIlii.m752IiIi(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(iL1Iii.f297lLi1LL);
                    this.f283lIlii.lI1I1(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(iL1Iii.f2731Ilil);
                    this.f283lIlii.m744llL1ii(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(iL1Iii.f297lLi1LL);
                    this.f283lIlii.llliI(fragment);
                    break;
                case 8:
                    this.f283lIlii.Lli(null);
                    break;
                case 9:
                    this.f283lIlii.Lli(fragment);
                    break;
                case 10:
                    this.f283lIlii.m754IlL1ll1(fragment, iL1Iii.f296iILLL1);
                    break;
            }
            if (!this.LlLI1 && iL1Iii.f2729IL1Iii != 3 && fragment != null) {
                this.f283lIlii.IIi1II(fragment);
            }
        }
        if (this.LlLI1 || !z) {
            return;
        }
        L11I l11i = this.f283lIlii;
        l11i.m756i(l11i.f334llL1ii, true);
    }

    @Override // ILil.ILL.IL1Iii.ILL
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int mo632iILLL1() {
        return LlLI1(true);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m633lIII(Fragment.iILLL1 iilll1) {
        for (int i = 0; i < this.f2725IL1Iii.size(); i++) {
            ILL.IL1Iii iL1Iii = this.f2725IL1Iii.get(i);
            if (m627l(iL1Iii)) {
                iL1Iii.f2730ILil.setOnStartEnterTransitionListener(iilll1);
            }
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m634lIlii(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f288L11I);
            printWriter.print(" mIndex=");
            printWriter.print(this.iIlLiL);
            printWriter.print(" mCommitted=");
            printWriter.println(this.iIi1);
            if (this.f292lLi1LL != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f292lLi1LL));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.f289iILLL1));
            }
            if (this.f2726ILil != 0 || this.f2724I1I != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2726ILil));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2724I1I));
            }
            if (this.f285IL != 0 || this.f2727Ilil != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f285IL));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2727Ilil));
            }
            if (this.f293il != 0 || this.ILL != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f293il));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.ILL);
            }
            if (this.f287Ll1 != 0 || this.f290lIiI != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f287Ll1));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f290lIiI);
            }
        }
        if (this.f2725IL1Iii.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f2725IL1Iii.size();
        for (int i = 0; i < size; i++) {
            ILL.IL1Iii iL1Iii = this.f2725IL1Iii.get(i);
            switch (iL1Iii.f2729IL1Iii) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + iL1Iii.f2729IL1Iii;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(iL1Iii.f2730ILil);
            if (z) {
                if (iL1Iii.f2728I1I != 0 || iL1Iii.f294IL != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(iL1Iii.f2728I1I));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(iL1Iii.f294IL));
                }
                if (iL1Iii.f2731Ilil != 0 || iL1Iii.f297lLi1LL != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(iL1Iii.f2731Ilil));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(iL1Iii.f297lLi1LL));
                }
            }
        }
    }

    public boolean llliI(ArrayList<IL1Iii> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f2725IL1Iii.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f2725IL1Iii.get(i4).f2730ILil;
            int i5 = fragment != null ? fragment.mContainerId : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    IL1Iii iL1Iii = arrayList.get(i6);
                    int size2 = iL1Iii.f2725IL1Iii.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = iL1Iii.f2725IL1Iii.get(i7).f2730ILil;
                        if ((fragment2 != null ? fragment2.mContainerId : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m635llL1ii(String str, PrintWriter printWriter) {
        m634lIlii(str, printWriter, true);
    }

    @Override // ILil.ILL.IL1Iii.ILL
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int mo636lLi1LL() {
        return LlLI1(false);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.iIlLiL >= 0) {
            sb.append(" #");
            sb.append(this.iIlLiL);
        }
        if (this.f288L11I != null) {
            sb.append(" ");
            sb.append(this.f288L11I);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public String m637lL() {
        return this.f288L11I;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m6381() {
        for (int i = 0; i < this.f2725IL1Iii.size(); i++) {
            if (m627l(this.f2725IL1Iii.get(i))) {
                return true;
            }
        }
        return false;
    }
}
