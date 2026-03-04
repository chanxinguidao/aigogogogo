package p043lLi1LL.p052IL.p053lLi1LL;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import p043lLi1LL.p052IL.ILil;
import p043lLi1LL.p052IL.Ilil.I1I;
import p043lLi1LL.p052IL.Ilil.IL;
import p043lLi1LL.p052IL.Ilil.IL1Iii;

/* compiled from: SubstituteLogger.java */
/* renamed from: l丨Li1LL.I丨L.l丨Li1LL.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL implements ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public volatile ILil f4707I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final String f4708ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public Method f4709Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Boolean f2172IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f2173IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Queue<IL> f2174iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii f2175lLi1LL;

    public lLi1LL(String str, Queue<IL> queue, boolean z) {
        this.f4708ILil = str;
        this.f2174iILLL1 = queue;
        this.f2173IiL = z;
    }

    public boolean I1I() {
        Boolean bool = this.f2172IL;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f4709Ilil = this.f4707I1I.getClass().getMethod("log", I1I.class);
            this.f2172IL = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f2172IL = Boolean.FALSE;
        }
        return this.f2172IL.booleanValue();
    }

    public ILil IL1Iii() {
        return this.f4707I1I != null ? this.f4707I1I : this.f2173IiL ? ILil.NOP_LOGGER : ILil();
    }

    public final ILil ILil() {
        if (this.f2175lLi1LL == null) {
            this.f2175lLi1LL = new IL1Iii(this, this.f2174iILLL1);
        }
        return this.f2175lLi1LL;
    }

    public boolean Ilil() {
        return this.f4707I1I == null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m2924IL() {
        return this.f4707I1I instanceof ILil;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void debug(String str) {
        IL1Iii().debug(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && lLi1LL.class == obj.getClass() && this.f4708ILil.equals(((lLi1LL) obj).f4708ILil);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void error(String str) {
        IL1Iii().error(str);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public String getName() {
        return this.f4708ILil;
    }

    public int hashCode() {
        return this.f4708ILil.hashCode();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2925iILLL1(ILil iLil) {
        this.f4707I1I = iLil;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void info(String str) {
        IL1Iii().info(str);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isDebugEnabled() {
        return IL1Iii().isDebugEnabled();
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isErrorEnabled() {
        return IL1Iii().isErrorEnabled();
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isInfoEnabled() {
        return IL1Iii().isInfoEnabled();
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isTraceEnabled() {
        return IL1Iii().isTraceEnabled();
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isWarnEnabled() {
        return IL1Iii().isWarnEnabled();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2926lLi1LL(I1I i1i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (I1I()) {
            try {
                this.f4709Ilil.invoke(this.f4707I1I, i1i);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str) {
        IL1Iii().trace(str);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void warn(String str) {
        IL1Iii().warn(str);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void debug(String str, Throwable th) {
        IL1Iii().debug(str, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void error(String str, Throwable th) {
        IL1Iii().error(str, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void info(String str, Throwable th) {
        IL1Iii().info(str, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str, Object obj) {
        IL1Iii().trace(str, obj);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void warn(String str, Throwable th) {
        IL1Iii().warn(str, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str, Object obj, Object obj2) {
        IL1Iii().trace(str, obj, obj2);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str, Throwable th) {
        IL1Iii().trace(str, th);
    }
}
