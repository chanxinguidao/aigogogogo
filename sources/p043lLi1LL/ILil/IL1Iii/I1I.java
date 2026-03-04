package p043lLi1LL.ILil.IL1Iii;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: EventBus.java */
/* loaded from: classes.dex */
public class I1I {
    public static volatile I1I iIi1;

    /* renamed from: I1I, reason: collision with root package name */
    public final Map<Class<?>, Object> f4645I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Map<Class<?>, CopyOnWriteArrayList<lIlii>> f4646IL1Iii;
    public final boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final Map<Object, List<Class<?>>> f4647ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean f2139ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final L11I f4648Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final ThreadLocal<C0084I1I> f2140IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final p043lLi1LL.ILil.IL1Iii.IL1Iii f2141IiL;
    public final boolean Lil;
    public final boolean LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f2142Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final llL1ii f2143L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final p043lLi1LL.ILil.IL1Iii.ILil f2144iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean f2145lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final IiL f2146lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int f2147llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lIiI f2148lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final ExecutorService f2149il;
    public static final IL iIlLiL = new IL();
    public static final Map<Class<?>, List<Class<?>>> I11li1 = new HashMap();

    /* compiled from: EventBus.java */
    /* renamed from: l丨Li1LL.ILil.IL1Iii.I1I$I1I, reason: collision with other inner class name */
    public static final class C0084I1I {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f4649I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final List<Object> f4650IL1Iii = new ArrayList();

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f4651ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public Object f4652Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public lIlii f2150IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f2151lLi1LL;
    }

    /* compiled from: EventBus.java */
    public class IL1Iii extends ThreadLocal<C0084I1I> {
        public IL1Iii(I1I i1i) {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public C0084I1I initialValue() {
            return new C0084I1I();
        }
    }

    /* compiled from: EventBus.java */
    public static /* synthetic */ class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f4653IL1Iii;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f4653IL1Iii = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4653IL1Iii[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4653IL1Iii[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4653IL1Iii[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4653IL1Iii[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public I1I() {
        this(iIlLiL);
    }

    public static I1I I1I() {
        I1I i1i = iIi1;
        if (i1i == null) {
            synchronized (I1I.class) {
                i1i = iIi1;
                if (i1i == null) {
                    i1i = new I1I();
                    iIi1 = i1i;
                }
            }
        }
        return i1i;
    }

    public static void IL1Iii(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                IL1Iii(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static List<Class<?>> m2887il(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = I11li1;
        synchronized (map) {
            arrayList = map.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.add(superclass);
                    IL1Iii(arrayList, superclass.getInterfaces());
                }
                I11li1.put(cls, arrayList);
            }
        }
        return arrayList;
    }

    public void ILL(Object obj) {
        C0084I1I c0084i1i = this.f2140IL.get();
        List<Object> list = c0084i1i.f4650IL1Iii;
        list.add(obj);
        if (c0084i1i.f4651ILil) {
            return;
        }
        c0084i1i.f4649I1I = m2892L11I();
        c0084i1i.f4651ILil = true;
        if (c0084i1i.f2151lLi1LL) {
            throw new lLi1LL("Internal error. Abort state was not reset");
        }
        while (true) {
            try {
                if (list.isEmpty()) {
                    return;
                } else {
                    m2891Ll1(list.remove(0), c0084i1i);
                }
            } finally {
                c0084i1i.f4651ILil = false;
                c0084i1i.f4649I1I = false;
            }
        }
    }

    public final void ILil(lIlii lilii, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (obj != null) {
            m2888ILl(lilii, obj, m2892L11I());
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m2888ILl(lIlii lilii, Object obj, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i = ILil.f4653IL1Iii[lilii.f4682ILil.f4670ILil.ordinal()];
        if (i == 1) {
            m2890IiL(lilii, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                m2890IiL(lilii, obj);
                return;
            } else {
                this.f2148lLi1LL.IL1Iii(lilii, obj);
                return;
            }
        }
        if (i == 3) {
            lIiI liii = this.f2148lLi1LL;
            if (liii != null) {
                liii.IL1Iii(lilii, obj);
                return;
            } else {
                m2890IiL(lilii, obj);
                return;
            }
        }
        if (i == 4) {
            if (z) {
                this.f2144iILLL1.IL1Iii(lilii, obj);
                return;
            } else {
                m2890IiL(lilii, obj);
                return;
            }
        }
        if (i == 5) {
            this.f2141IiL.IL1Iii(lilii, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + lilii.f4682ILil.f4670ILil);
    }

    public IiL Ilil() {
        return this.f2146lIlii;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public ExecutorService m2889IL() {
        return this.f2149il;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m2890IiL(lIlii lilii, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            lilii.f4682ILil.f4669IL1Iii.invoke(lilii.f4681IL1Iii, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m2897lLi1LL(lilii, obj, e2.getCause());
        }
    }

    public void Lil(Object obj) {
        List<LlLI1> listIL1Iii = this.f2143L11I.IL1Iii(obj.getClass());
        synchronized (this) {
            Iterator<LlLI1> it = listIL1Iii.iterator();
            while (it.hasNext()) {
                LlLI1(obj, it.next());
            }
        }
    }

    public final void LlLI1(Object obj, LlLI1 llLI1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = llLI1.f4668I1I;
        lIlii lilii = new lIlii(obj, llLI1);
        CopyOnWriteArrayList<lIlii> copyOnWriteArrayList = this.f4646IL1Iii.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f4646IL1Iii.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(lilii)) {
            throw new lLi1LL("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || llLI1.f2162IL > copyOnWriteArrayList.get(i).f4682ILil.f2162IL) {
                copyOnWriteArrayList.add(i, lilii);
                break;
            }
        }
        List<Class<?>> arrayList = this.f4647ILil.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f4647ILil.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (llLI1.f4671Ilil) {
            if (!this.LlLI1) {
                ILil(lilii, this.f4645I1I.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f4645I1I.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    ILil(lilii, entry.getValue());
                }
            }
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2891Ll1(Object obj, C0084I1I c0084i1i) throws Error {
        boolean zM2894lIiI;
        Class<?> cls = obj.getClass();
        if (this.LlLI1) {
            List<Class<?>> listM2887il = m2887il(cls);
            int size = listM2887il.size();
            zM2894lIiI = false;
            for (int i = 0; i < size; i++) {
                zM2894lIiI |= m2894lIiI(obj, c0084i1i, listM2887il.get(i));
            }
        } else {
            zM2894lIiI = m2894lIiI(obj, c0084i1i, cls);
        }
        if (zM2894lIiI) {
            return;
        }
        if (this.f2145lIiI) {
            this.f2146lIlii.IL1Iii(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.Lil || cls == C0167il.class || cls == Lil.class) {
            return;
        }
        ILL(new C0167il(this, obj));
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m2892L11I() {
        L11I l11i = this.f4648Ilil;
        return l11i == null || l11i.ILil();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2893iILLL1(ILL ill) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = ill.f4657IL1Iii;
        lIlii lilii = ill.f4658ILil;
        ILL.ILil(ill);
        if (lilii.f4680I1I) {
            m2890IiL(lilii, obj);
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m2894lIiI(Object obj, C0084I1I c0084i1i, Class<?> cls) {
        CopyOnWriteArrayList<lIlii> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f4646IL1Iii.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<lIlii> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            lIlii next = it.next();
            c0084i1i.f4652Ilil = obj;
            c0084i1i.f2150IL = next;
            try {
                m2888ILl(next, obj, c0084i1i.f4649I1I);
                if (c0084i1i.f2151lLi1LL) {
                    return true;
                }
            } finally {
                c0084i1i.f4652Ilil = null;
                c0084i1i.f2150IL = null;
                c0084i1i.f2151lLi1LL = false;
            }
        }
        return true;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final void m2895lIlii(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<lIlii> copyOnWriteArrayList = this.f4646IL1Iii.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                lIlii lilii = copyOnWriteArrayList.get(i);
                if (lilii.f4681IL1Iii == obj) {
                    lilii.f4680I1I = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public synchronized void m2896llL1ii(Object obj) {
        List<Class<?>> list = this.f4647ILil.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                m2895lIlii(obj, it.next());
            }
            this.f4647ILil.remove(obj);
        } else {
            this.f2146lIlii.IL1Iii(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2897lLi1LL(lIlii lilii, Object obj, Throwable th) {
        if (!(obj instanceof Lil)) {
            if (this.ILL) {
                throw new lLi1LL("Invoking subscriber failed", th);
            }
            if (this.f2142Ll1) {
                this.f2146lIlii.ILil(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + lilii.f4681IL1Iii.getClass(), th);
            }
            if (this.f2139ILl) {
                ILL(new Lil(this, th, obj, lilii.f4681IL1Iii));
                return;
            }
            return;
        }
        if (this.f2142Ll1) {
            IiL iiL = this.f2146lIlii;
            Level level = Level.SEVERE;
            iiL.ILil(level, "SubscriberExceptionEvent subscriber " + lilii.f4681IL1Iii.getClass() + " threw an exception", th);
            Lil lil = (Lil) obj;
            this.f2146lIlii.ILil(level, "Initial event " + lil.f4667ILil + " caused exception in " + lil.f4665I1I, lil.f4666IL1Iii);
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f2147llL1ii + ", eventInheritance=" + this.LlLI1 + "]";
    }

    public I1I(IL il) {
        this.f2140IL = new IL1Iii(this);
        this.f2146lIlii = il.ILil();
        this.f4646IL1Iii = new HashMap();
        this.f4647ILil = new HashMap();
        this.f4645I1I = new ConcurrentHashMap();
        L11I l11iI1I = il.I1I();
        this.f4648Ilil = l11iI1I;
        this.f2148lLi1LL = l11iI1I != null ? l11iI1I.IL1Iii(this) : null;
        this.f2144iILLL1 = new p043lLi1LL.ILil.IL1Iii.ILil(this);
        this.f2141IiL = new p043lLi1LL.ILil.IL1Iii.IL1Iii(this);
        List<p043lLi1LL.ILil.IL1Iii.iIlLiL.ILil> list = il.f2161il;
        this.f2147llL1ii = list != null ? list.size() : 0;
        this.f2143L11I = new llL1ii(il.f2161il, il.f2156IiL, il.f2159iILLL1);
        this.f2142Ll1 = il.f4662IL1Iii;
        this.f2145lIiI = il.f4663ILil;
        this.f2139ILl = il.f4661I1I;
        this.Lil = il.f2155IL;
        this.ILL = il.f4664Ilil;
        this.LlLI1 = il.f2160lLi1LL;
        this.f2149il = il.f2158L11I;
    }
}
