package ILil.iIi1;

import ILil.Ilil.Ll1;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: VersionedParcel.java */
/* loaded from: classes.dex */
public abstract class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public final Ll1<String, Class> f3429I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Ll1<String, Method> f3430IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final Ll1<String, Method> f3431ILil;

    public IL1Iii(Ll1<String, Method> ll1, Ll1<String, Method> ll12, Ll1<String, Class> ll13) {
        this.f3430IL1Iii = ll1;
        this.f3431ILil = ll12;
        this.f3429I1I = ll13;
    }

    public abstract void I11L(int i);

    public <T extends I1I> T I11li1() {
        String strIIi1 = iIi1();
        if (strIIi1 == null) {
            return null;
        }
        return (T) m1652ILl(strIIi1, ILil());
    }

    public final Class I1I(Class<? extends I1I> cls) throws ClassNotFoundException {
        Class cls2 = this.f3429I1I.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f3429I1I.put(cls.getName(), cls3);
        return cls3;
    }

    public abstract void IL1Iii();

    public abstract CharSequence ILL();

    public abstract IL1Iii ILil();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public <T extends I1I> T m1652ILl(String str, IL1Iii iL1Iii) {
        try {
            return (T) m1654IL(str).invoke(null, iL1Iii);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method Ilil(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method = this.f3431ILil.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsI1I = I1I(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsI1I.getDeclaredMethod("write", cls, IL1Iii.class);
        this.f3431ILil.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public <T extends I1I> void m1653IIi(T t, IL1Iii iL1Iii) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Ilil(t.getClass()).invoke(null, t, iL1Iii);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Method m1654IL(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        Method method = this.f3430IL1Iii.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, IL1Iii.class.getClassLoader()).getDeclaredMethod("read", IL1Iii.class);
        this.f3430IL1Iii.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean m1655IiL(boolean z, int i) {
        return !mo1665lIiI(i) ? z : mo1662iILLL1();
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m1656L111(CharSequence charSequence, int i) {
        I11L(i);
        LL1IL(charSequence);
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m1657LIll(I1I i1i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (i1i == null) {
            mo1659L1l(null);
            return;
        }
        m1677(i1i);
        IL1Iii iL1IiiILil = ILil();
        m1653IIi(i1i, iL1IiiILil);
        iL1IiiILil.IL1Iii();
    }

    public abstract void LL1IL(CharSequence charSequence);

    public abstract int Lil();

    public int LlLI1(int i, int i2) {
        return !mo1665lIiI(i2) ? i : Lil();
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public CharSequence m1658Ll1(CharSequence charSequence, int i) {
        return !mo1665lIiI(i) ? charSequence : ILL();
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public abstract void mo1659L1l(String str);

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract byte[] mo1660L11I();

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public abstract void mo1661LlLLL(byte[] bArr);

    public abstract String iIi1();

    public String iIlLiL(String str, int i) {
        return !mo1665lIiI(i) ? str : iIi1();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract boolean mo1662iILLL1();

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public void m1663ill(I1I i1i, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        I11L(i);
        m1657LIll(i1i);
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m1664l1IIi1(Parcelable parcelable, int i) {
        I11L(i);
        llI(parcelable);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public abstract boolean mo1665lIiI(int i);

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m1666lIII(byte[] bArr, int i) {
        I11L(i);
        mo1661LlLLL(bArr);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public <T extends Parcelable> T m1667lIlii(T t, int i) {
        return !mo1665lIiI(i) ? t : (T) mo1668llL1ii();
    }

    public abstract void llI(Parcelable parcelable);

    public void llliI(boolean z, boolean z2) {
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract <T extends Parcelable> T mo1668llL1ii();

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1669lLi1LL() {
        return false;
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m1670iILLl(String str, int i) {
        I11L(i);
        mo1659L1l(str);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public byte[] m1671il(byte[] bArr, int i) {
        return !mo1665lIiI(i) ? bArr : mo1660L11I();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public <T extends I1I> T m1672lL(T t, int i) {
        return !mo1665lIiI(i) ? t : (T) I11li1();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public abstract void mo1673l(boolean z);

    /* renamed from: 丨丨, reason: contains not printable characters */
    public void m1674(int i, int i2) {
        I11L(i2);
        mo1675LLlI1(i);
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public abstract void mo1675LLlI1(int i);

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m16761(boolean z, int i) {
        I11L(i);
        mo1673l(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m1677(I1I i1i) {
        try {
            mo1659L1l(I1I(i1i.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(i1i.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }
}
