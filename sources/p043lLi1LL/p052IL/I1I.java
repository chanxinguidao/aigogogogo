package p043lLi1LL.p052IL;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.impl.StaticLoggerBinder;
import p043lLi1LL.p052IL.Ilil.IL;
import p043lLi1LL.p052IL.p053lLi1LL.IiL;
import p043lLi1LL.p052IL.p053lLi1LL.iILLL1;
import p043lLi1LL.p052IL.p053lLi1LL.lLi1LL;

/* compiled from: LoggerFactory.java */
/* loaded from: classes.dex */
public final class I1I {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static volatile int f4693IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final iILLL1 f4694ILil = new iILLL1();

    /* renamed from: I1I, reason: collision with root package name */
    public static final p043lLi1LL.p052IL.p053lLi1LL.I1I f4692I1I = new p043lLi1LL.p052IL.p053lLi1LL.I1I();

    /* renamed from: I丨L, reason: contains not printable characters */
    public static boolean f2169IL = IiL.m2922lLi1LL("slf4j.detectLoggerNameMismatch");

    /* renamed from: Ilil, reason: collision with root package name */
    public static final String[] f4695Ilil = {"1.6", "1.7"};

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String f2170lLi1LL = "org/slf4j/impl/StaticLoggerBinder.class";

    public static void I1I(int i) {
        IiL.I1I("A number (" + i + ") of logging calls during the initialization phase have been intercepted and are");
        IiL.I1I("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        IiL.I1I("See also http://www.slf4j.org/codes.html#replay");
    }

    public static final void IL1Iii() {
        Set<URL> setM2912lLi1LL = null;
        try {
            if (!m2906Ll1()) {
                setM2912lLi1LL = m2912lLi1LL();
                iIi1(setM2912lLi1LL);
            }
            StaticLoggerBinder.getSingleton();
            f4693IL1Iii = 3;
            m2910lIlii(setM2912lLi1LL);
            m2908iILLL1();
            LlLI1();
            f4694ILil.ILil();
        } catch (Exception e) {
            Ilil(e);
            throw new IllegalStateException("Unexpected initialization failure", e);
        } catch (NoClassDefFoundError e2) {
            if (!m2909lIiI(e2.getMessage())) {
                Ilil(e2);
                throw e2;
            }
            f4693IL1Iii = 4;
            IiL.I1I("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            IiL.I1I("Defaulting to no-operation (NOP) logger implementation");
            IiL.I1I("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e3) {
            String message = e3.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f4693IL1Iii = 2;
                IiL.I1I("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                IiL.I1I("Your binding is version 1.5.5 or earlier.");
                IiL.I1I("Upgrade your binding to version 1.6.x.");
            }
            throw e3;
        }
    }

    public static boolean ILL(Set<URL> set) {
        return set.size() > 1;
    }

    public static void ILil(IL il, int i) {
        if (il.IL1Iii().I1I()) {
            I1I(i);
        } else {
            if (il.IL1Iii().m2924IL()) {
                return;
            }
            m2904IL();
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m2903ILl(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    public static void Ilil(Throwable th) {
        f4693IL1Iii = 2;
        IiL.m2920IL("Failed to instantiate SLF4J LoggerFactory", th);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m2904IL() {
        IiL.I1I("The following set of substitute loggers may have been accessed");
        IiL.I1I("during the initialization phase. Logging calls during this");
        IiL.I1I("phase were not honored. However, subsequent logging calls to these");
        IiL.I1I("loggers will work as normally expected.");
        IiL.I1I("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static IL1Iii m2905IiL() {
        if (f4693IL1Iii == 0) {
            synchronized (I1I.class) {
                if (f4693IL1Iii == 0) {
                    f4693IL1Iii = 1;
                    Lil();
                }
            }
        }
        int i = f4693IL1Iii;
        if (i == 1) {
            return f4694ILil;
        }
        if (i == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i == 4) {
            return f4692I1I;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static final void Lil() {
        IL1Iii();
        if (f4693IL1Iii == 3) {
            iIlLiL();
        }
    }

    public static void LlLI1() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        LinkedBlockingQueue<IL> linkedBlockingQueueI1I = f4694ILil.I1I();
        int size = linkedBlockingQueueI1I.size();
        ArrayList<IL> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueueI1I.drainTo(arrayList, 128) != 0) {
            for (IL il : arrayList) {
                m2911llL1ii(il);
                int i2 = i + 1;
                if (i == 0) {
                    ILil(il, size);
                }
                i = i2;
            }
            arrayList.clear();
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m2906Ll1() {
        String strM2921iILLL1 = IiL.m2921iILLL1("java.vendor.url");
        if (strM2921iILLL1 == null) {
            return false;
        }
        return strM2921iILLL1.toLowerCase().contains("android");
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static ILil m2907L11I(Class<?> cls) {
        Class<?> clsIL1Iii;
        ILil iLilM2913il = m2913il(cls.getName());
        if (f2169IL && (clsIL1Iii = IiL.IL1Iii()) != null && m2903ILl(cls, clsIL1Iii)) {
            IiL.I1I(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", iLilM2913il.getName(), clsIL1Iii.getName()));
            IiL.I1I("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return iLilM2913il;
    }

    public static void iIi1(Set<URL> set) {
        if (ILL(set)) {
            IiL.I1I("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                IiL.I1I("Found binding in [" + it.next() + "]");
            }
            IiL.I1I("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static final void iIlLiL() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z = false;
            for (String str2 : f4695Ilil) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            IiL.I1I("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f4695Ilil).toString());
            IiL.I1I("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            IiL.m2920IL("Unexpected problem occured during version sanity check", th);
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m2908iILLL1() {
        iILLL1 iilll1 = f4694ILil;
        synchronized (iilll1) {
            iilll1.Ilil();
            for (lLi1LL lli1ll : iilll1.m2923IL()) {
                lli1ll.m2925iILLL1(m2913il(lli1ll.getName()));
            }
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m2909lIiI(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public static void m2910lIlii(Set<URL> set) {
        if (set == null || !ILL(set)) {
            return;
        }
        IiL.I1I("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m2911llL1ii(IL il) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (il == null) {
            return;
        }
        lLi1LL lli1llIL1Iii = il.IL1Iii();
        String name = lli1llIL1Iii.getName();
        if (lli1llIL1Iii.Ilil()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (lli1llIL1Iii.m2924IL()) {
            return;
        }
        if (lli1llIL1Iii.I1I()) {
            lli1llIL1Iii.m2926lLi1LL(il);
        } else {
            IiL.I1I(name);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Set<URL> m2912lLi1LL() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = I1I.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f2170lLi1LL) : classLoader.getResources(f2170lLi1LL);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e) {
            IiL.m2920IL("Error getting resources from path", e);
        }
        return linkedHashSet;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static ILil m2913il(String str) {
        return m2905IiL().IL1Iii(str);
    }
}
