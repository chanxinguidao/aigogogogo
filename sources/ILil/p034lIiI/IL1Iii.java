package ILil.p034lIiI;

import ILil.p034lIiI.IL;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ClassesInfoCache.java */
/* loaded from: classes.dex */
public class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public static IL1Iii f3440I1I = new IL1Iii();

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Map<Class, C0061IL1Iii> f3441IL1Iii = new HashMap();

    /* renamed from: ILil, reason: collision with root package name */
    public final Map<Class, Boolean> f3442ILil = new HashMap();

    /* compiled from: ClassesInfoCache.java */
    /* renamed from: ILil.lIi丨I.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0061IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Map<IL.IL1Iii, List<ILil>> f3443IL1Iii = new HashMap();

        /* renamed from: ILil, reason: collision with root package name */
        public final Map<ILil, IL.IL1Iii> f3444ILil;

        public C0061IL1Iii(Map<ILil, IL.IL1Iii> map) {
            this.f3444ILil = map;
            for (Map.Entry<ILil, IL.IL1Iii> entry : map.entrySet()) {
                IL.IL1Iii value = entry.getValue();
                List<ILil> arrayList = this.f3443IL1Iii.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f3443IL1Iii.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void ILil(List<ILil> list, IiL iiL, IL.IL1Iii iL1Iii, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).IL1Iii(iiL, iL1Iii, obj);
                }
            }
        }

        public void IL1Iii(IiL iiL, IL.IL1Iii iL1Iii, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            ILil(this.f3443IL1Iii.get(iL1Iii), iiL, iL1Iii, obj);
            ILil(this.f3443IL1Iii.get(IL.IL1Iii.ON_ANY), iiL, iL1Iii, obj);
        }
    }

    /* compiled from: ClassesInfoCache.java */
    public static class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final int f3445IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Method f3446ILil;

        public ILil(int i, Method method) {
            this.f3445IL1Iii = i;
            this.f3446ILil = method;
            method.setAccessible(true);
        }

        public void IL1Iii(IiL iiL, IL.IL1Iii iL1Iii, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i = this.f3445IL1Iii;
                if (i == 0) {
                    this.f3446ILil.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f3446ILil.invoke(obj, iiL);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f3446ILil.invoke(obj, iiL, iL1Iii);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ILil.class != obj.getClass()) {
                return false;
            }
            ILil iLil = (ILil) obj;
            return this.f3445IL1Iii == iLil.f3445IL1Iii && this.f3446ILil.getName().equals(iLil.f3446ILil.getName());
        }

        public int hashCode() {
            return (this.f3445IL1Iii * 31) + this.f3446ILil.getName().hashCode();
        }
    }

    public C0061IL1Iii I1I(Class cls) {
        C0061IL1Iii c0061IL1Iii = this.f3441IL1Iii.get(cls);
        return c0061IL1Iii != null ? c0061IL1Iii : IL1Iii(cls, null);
    }

    public final C0061IL1Iii IL1Iii(Class cls, Method[] methodArr) {
        int i;
        C0061IL1Iii c0061IL1IiiI1I;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0061IL1IiiI1I = I1I(superclass)) != null) {
            map.putAll(c0061IL1IiiI1I.f3444ILil);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<ILil, IL.IL1Iii> entry : I1I(cls2).f3444ILil.entrySet()) {
                Ilil(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = ILil(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            Lil lil = (Lil) method.getAnnotation(Lil.class);
            if (lil != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(IiL.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                IL.IL1Iii iL1IiiValue = lil.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(IL.IL1Iii.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (iL1IiiValue != IL.IL1Iii.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                Ilil(map, new ILil(i, method), iL1IiiValue, cls);
                z = true;
            }
        }
        C0061IL1Iii c0061IL1Iii = new C0061IL1Iii(map);
        this.f3441IL1Iii.put(cls, c0061IL1Iii);
        this.f3442ILil.put(cls, Boolean.valueOf(z));
        return c0061IL1Iii;
    }

    public final Method[] ILil(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    public final void Ilil(Map<ILil, IL.IL1Iii> map, ILil iLil, IL.IL1Iii iL1Iii, Class cls) {
        IL.IL1Iii iL1Iii2 = map.get(iLil);
        if (iL1Iii2 == null || iL1Iii == iL1Iii2) {
            if (iL1Iii2 == null) {
                map.put(iLil, iL1Iii);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + iLil.f3446ILil.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + iL1Iii2 + ", new value " + iL1Iii);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1693IL(Class cls) {
        Boolean bool = this.f3442ILil.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrILil = ILil(cls);
        for (Method method : methodArrILil) {
            if (((Lil) method.getAnnotation(Lil.class)) != null) {
                IL1Iii(cls, methodArrILil);
                return true;
            }
        }
        this.f3442ILil.put(cls, Boolean.FALSE);
        return false;
    }
}
