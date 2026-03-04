package p043lLi1LL.ILil.IL1Iii;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p043lLi1LL.ILil.IL1Iii.iIlLiL.ILil;

/* compiled from: SubscriberMethodFinder.java */
/* renamed from: l丨Li1LL.ILil.IL1Iii.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public class llL1ii {

    /* renamed from: I1I, reason: collision with root package name */
    public final boolean f4684I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public List<ILil> f4685IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final boolean f4686ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final Map<Class<?>, List<LlLI1>> f2165IL = new ConcurrentHashMap();

    /* renamed from: Ilil, reason: collision with root package name */
    public static final IL1Iii[] f4683Ilil = new IL1Iii[4];

    /* compiled from: SubscriberMethodFinder.java */
    /* renamed from: l丨Li1LL.ILil.IL1Iii.ll丨L1ii$IL1Iii */
    public static class IL1Iii {

        /* renamed from: Ilil, reason: collision with root package name */
        public Class<?> f4690Ilil;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public p043lLi1LL.ILil.IL1Iii.iIlLiL.IL1Iii f2167iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f2168lLi1LL;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final List<LlLI1> f4688IL1Iii = new ArrayList();

        /* renamed from: ILil, reason: collision with root package name */
        public final Map<Class, Object> f4689ILil = new HashMap();

        /* renamed from: I1I, reason: collision with root package name */
        public final Map<String, Class> f4687I1I = new HashMap();

        /* renamed from: I丨L, reason: contains not printable characters */
        public final StringBuilder f2166IL = new StringBuilder(128);

        public void I1I(Class<?> cls) {
            this.f4690Ilil = cls;
            this.f2168lLi1LL = false;
            this.f2167iILLL1 = null;
        }

        public boolean IL1Iii(Method method, Class<?> cls) {
            Object objPut = this.f4689ILil.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!ILil((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f4689ILil.put(cls, this);
            }
            return ILil(method, cls);
        }

        public final boolean ILil(Method method, Class<?> cls) {
            this.f2166IL.setLength(0);
            this.f2166IL.append(method.getName());
            StringBuilder sb = this.f2166IL;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.f2166IL.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.f4687I1I.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f4687I1I.put(string, clsPut);
            return false;
        }

        public void Ilil() {
            this.f4688IL1Iii.clear();
            this.f4689ILil.clear();
            this.f4687I1I.clear();
            this.f2166IL.setLength(0);
            this.f4690Ilil = null;
            this.f2168lLi1LL = false;
            this.f2167iILLL1 = null;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2902IL() {
            if (this.f2168lLi1LL) {
                this.f4690Ilil = null;
                return;
            }
            Class<? super Object> superclass = this.f4690Ilil.getSuperclass();
            this.f4690Ilil = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f4690Ilil = null;
            }
        }
    }

    public llL1ii(List<ILil> list, boolean z, boolean z2) {
        this.f4685IL1Iii = list;
        this.f4686ILil = z;
        this.f4684I1I = z2;
    }

    public final List<LlLI1> I1I(Class<?> cls) throws SecurityException {
        IL1Iii iL1IiiM2900iILLL1 = m2900iILLL1();
        iL1IiiM2900iILLL1.I1I(cls);
        while (iL1IiiM2900iILLL1.f4690Ilil != null) {
            m2899IL(iL1IiiM2900iILLL1);
            iL1IiiM2900iILLL1.m2902IL();
        }
        return Ilil(iL1IiiM2900iILLL1);
    }

    public List<LlLI1> IL1Iii(Class<?> cls) {
        Map<Class<?>, List<LlLI1>> map = f2165IL;
        List<LlLI1> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<LlLI1> listI1I = this.f4684I1I ? I1I(cls) : ILil(cls);
        if (!listI1I.isEmpty()) {
            map.put(cls, listI1I);
            return listI1I;
        }
        throw new lLi1LL("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    public final List<LlLI1> ILil(Class<?> cls) throws SecurityException {
        IL1Iii iL1IiiM2900iILLL1 = m2900iILLL1();
        iL1IiiM2900iILLL1.I1I(cls);
        while (iL1IiiM2900iILLL1.f4690Ilil != null) {
            p043lLi1LL.ILil.IL1Iii.iIlLiL.IL1Iii iL1IiiM2901lLi1LL = m2901lLi1LL(iL1IiiM2900iILLL1);
            iL1IiiM2900iILLL1.f2167iILLL1 = iL1IiiM2901lLi1LL;
            if (iL1IiiM2901lLi1LL != null) {
                for (LlLI1 llLI1 : iL1IiiM2901lLi1LL.IL1Iii()) {
                    if (iL1IiiM2900iILLL1.IL1Iii(llLI1.f4669IL1Iii, llLI1.f4668I1I)) {
                        iL1IiiM2900iILLL1.f4688IL1Iii.add(llLI1);
                    }
                }
            } else {
                m2899IL(iL1IiiM2900iILLL1);
            }
            iL1IiiM2900iILLL1.m2902IL();
        }
        return Ilil(iL1IiiM2900iILLL1);
    }

    public final List<LlLI1> Ilil(IL1Iii iL1Iii) {
        ArrayList arrayList = new ArrayList(iL1Iii.f4688IL1Iii);
        iL1Iii.Ilil();
        synchronized (f4683Ilil) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                IL1Iii[] iL1IiiArr = f4683Ilil;
                if (iL1IiiArr[i] == null) {
                    iL1IiiArr[i] = iL1Iii;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m2899IL(IL1Iii iL1Iii) throws SecurityException {
        Method[] methods;
        try {
            try {
                methods = iL1Iii.f4690Ilil.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = iL1Iii.f4690Ilil.getMethods();
                iL1Iii.f2168lLi1LL = true;
            }
            for (Method method : methods) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        InterfaceC0166ILl interfaceC0166ILl = (InterfaceC0166ILl) method.getAnnotation(InterfaceC0166ILl.class);
                        if (interfaceC0166ILl != null) {
                            Class<?> cls = parameterTypes[0];
                            if (iL1Iii.IL1Iii(method, cls)) {
                                iL1Iii.f4688IL1Iii.add(new LlLI1(method, cls, interfaceC0166ILl.threadMode(), interfaceC0166ILl.priority(), interfaceC0166ILl.sticky()));
                            }
                        }
                    } else if (this.f4686ILil && method.isAnnotationPresent(InterfaceC0166ILl.class)) {
                        throw new lLi1LL("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f4686ILil && method.isAnnotationPresent(InterfaceC0166ILl.class)) {
                    throw new lLi1LL((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e) {
            String str = "Could not inspect methods of " + iL1Iii.f4690Ilil.getName();
            throw new lLi1LL(this.f4684I1I ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e);
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii m2900iILLL1() {
        synchronized (f4683Ilil) {
            for (int i = 0; i < 4; i++) {
                IL1Iii[] iL1IiiArr = f4683Ilil;
                IL1Iii iL1Iii = iL1IiiArr[i];
                if (iL1Iii != null) {
                    iL1IiiArr[i] = null;
                    return iL1Iii;
                }
            }
            return new IL1Iii();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p043lLi1LL.ILil.IL1Iii.iIlLiL.IL1Iii m2901lLi1LL(IL1Iii iL1Iii) {
        p043lLi1LL.ILil.IL1Iii.iIlLiL.IL1Iii iL1Iii2 = iL1Iii.f2167iILLL1;
        if (iL1Iii2 != null && iL1Iii2.ILil() != null) {
            p043lLi1LL.ILil.IL1Iii.iIlLiL.IL1Iii iL1IiiILil = iL1Iii.f2167iILLL1.ILil();
            if (iL1Iii.f4690Ilil == iL1IiiILil.I1I()) {
                return iL1IiiILil;
            }
        }
        List<ILil> list = this.f4685IL1Iii;
        if (list == null) {
            return null;
        }
        Iterator<ILil> it = list.iterator();
        while (it.hasNext()) {
            p043lLi1LL.ILil.IL1Iii.iIlLiL.IL1Iii IL1Iii2 = it.next().IL1Iii(iL1Iii.f4690Ilil);
            if (IL1Iii2 != null) {
                return IL1Iii2;
            }
        }
        return null;
    }
}
