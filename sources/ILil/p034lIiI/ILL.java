package ILil.p034lIiI;

import androidx.lifecycle.CompositeGeneratedAdaptersObserver;
import androidx.lifecycle.FullLifecycleObserverAdapter;
import androidx.lifecycle.ReflectiveGenericLifecycleObserver;
import androidx.lifecycle.SingleGeneratedAdapterObserver;
import com.google.android.flexbox.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Lifecycling.java */
/* loaded from: classes.dex */
public class ILL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static Map<Class, Integer> f3447IL1Iii = new HashMap();

    /* renamed from: ILil, reason: collision with root package name */
    public static Map<Class, List<Constructor<? extends I1I>>> f3448ILil = new HashMap();

    public static String I1I(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    public static I1I IL1Iii(Constructor<? extends I1I> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static Constructor<? extends I1I> ILil(Class<?> cls) throws NoSuchMethodException, SecurityException {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : BuildConfig.FLAVOR;
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String strI1I = I1I(canonicalName);
            if (!name.isEmpty()) {
                strI1I = name + "." + strI1I;
            }
            Constructor declaredConstructor = Class.forName(strI1I).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean Ilil(Class<?> cls) {
        return cls != null && iILLL1.class.isAssignableFrom(cls);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m1694IL(Class<?> cls) throws NoSuchMethodException, SecurityException {
        Integer num = f3447IL1Iii.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iM1695iILLL1 = m1695iILLL1(cls);
        f3447IL1Iii.put(cls, Integer.valueOf(iM1695iILLL1));
        return iM1695iILLL1;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m1695iILLL1(Class<?> cls) throws NoSuchMethodException, SecurityException {
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends I1I> constructorILil = ILil(cls);
        if (constructorILil != null) {
            f3448ILil.put(cls, Collections.singletonList(constructorILil));
            return 2;
        }
        if (IL1Iii.f3440I1I.m1693IL(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        ArrayList arrayList = null;
        if (Ilil(superclass)) {
            if (m1694IL(superclass) == 1) {
                return 1;
            }
            arrayList = new ArrayList(f3448ILil.get(superclass));
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (Ilil(cls2)) {
                if (m1694IL(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.addAll(f3448ILil.get(cls2));
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f3448ILil.put(cls, arrayList);
        return 2;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static lLi1LL m1696lLi1LL(Object obj) {
        boolean z = obj instanceof lLi1LL;
        boolean z2 = obj instanceof ILil;
        if (z && z2) {
            return new FullLifecycleObserverAdapter((ILil) obj, (lLi1LL) obj);
        }
        if (z2) {
            return new FullLifecycleObserverAdapter((ILil) obj, null);
        }
        if (z) {
            return (lLi1LL) obj;
        }
        Class<?> cls = obj.getClass();
        if (m1694IL(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends I1I>> list = f3448ILil.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(IL1Iii(list.get(0), obj));
        }
        I1I[] i1iArr = new I1I[list.size()];
        for (int i = 0; i < list.size(); i++) {
            i1iArr[i] = IL1Iii(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(i1iArr);
    }
}
