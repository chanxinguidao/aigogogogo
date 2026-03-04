package ILil.ILL.IL1Iii;

import ILil.p034lIiI.IL;
import androidx.fragment.app.Fragment;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: FragmentTransaction.java */
/* loaded from: classes.dex */
public abstract class ILL {

    /* renamed from: I1I, reason: collision with root package name */
    public int f2724I1I;
    public CharSequence ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f2726ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ArrayList<String> f284ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2727Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f285IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f286IiL;
    public ArrayList<String> Lil;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f287Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f288L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f289iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public CharSequence f290lIiI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public ArrayList<Runnable> f291llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f292lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f293il;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ArrayList<IL1Iii> f2725IL1Iii = new ArrayList<>();
    public boolean LlLI1 = false;

    /* compiled from: FragmentTransaction.java */
    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public int f2728I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f2729IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public Fragment f2730ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f2731Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f294IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public IL.ILil f295IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL.ILil f296iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f297lLi1LL;

        public IL1Iii() {
        }

        public IL1Iii(int i, Fragment fragment) {
            this.f2729IL1Iii = i;
            this.f2730ILil = fragment;
            IL.ILil iLil = IL.ILil.RESUMED;
            this.f296iILLL1 = iLil;
            this.f295IiL = iLil;
        }
    }

    public ILL I1I(Fragment fragment, String str) {
        ILL(0, fragment, str, 1);
        return this;
    }

    public void ILL(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        m640IL(new IL1Iii(i2, fragment));
    }

    public ILL ILil(int i, Fragment fragment, String str) {
        ILL(i, fragment, str, 1);
        return this;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ILL m639ILl(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        ILL(i, fragment, str, 2);
        return this;
    }

    public ILL Ilil(Fragment fragment) {
        m640IL(new IL1Iii(7, fragment));
        return this;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m640IL(IL1Iii iL1Iii) {
        this.f2725IL1Iii.add(iL1Iii);
        iL1Iii.f2728I1I = this.f2726ILil;
        iL1Iii.f294IL = this.f2724I1I;
        iL1Iii.f2731Ilil = this.f285IL;
        iL1Iii.f297lLi1LL = this.f2727Ilil;
    }

    /* renamed from: I丨iL */
    public abstract void mo628IiL();

    /* renamed from: Ll丨1 */
    public ILL mo629Ll1(Fragment fragment) {
        m640IL(new IL1Iii(3, fragment));
        return this;
    }

    /* renamed from: L丨1丨1丨I */
    public ILL mo630L11I(Fragment fragment) {
        m640IL(new IL1Iii(6, fragment));
        return this;
    }

    /* renamed from: iI丨LLL1 */
    public abstract int mo632iILLL1();

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public ILL m641lIiI(int i, Fragment fragment) {
        m639ILl(i, fragment, null);
        return this;
    }

    /* renamed from: l丨Li1LL */
    public abstract int mo636lLi1LL();

    /* renamed from: 丨il, reason: contains not printable characters */
    public ILL m642il() {
        if (this.f286IiL) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        return this;
    }
}
