package p043lLi1LL.p052IL.p053lLi1LL;

import java.io.ObjectStreamException;
import java.io.Serializable;
import p043lLi1LL.p052IL.I1I;
import p043lLi1LL.p052IL.ILil;

/* compiled from: NamedLoggerBase.java */
/* renamed from: l丨Li1LL.I丨L.l丨Li1LL.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class IL implements ILil, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    public String name;

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void debug(String str);

    public abstract /* synthetic */ void debug(String str, Object obj);

    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void debug(String str, Throwable th);

    public abstract /* synthetic */ void debug(String str, Object... objArr);

    public abstract /* synthetic */ void debug(p043lLi1LL.p052IL.IL il, String str);

    public abstract /* synthetic */ void debug(p043lLi1LL.p052IL.IL il, String str, Object obj);

    public abstract /* synthetic */ void debug(p043lLi1LL.p052IL.IL il, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void debug(p043lLi1LL.p052IL.IL il, String str, Throwable th);

    public abstract /* synthetic */ void debug(p043lLi1LL.p052IL.IL il, String str, Object... objArr);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void error(String str);

    public abstract /* synthetic */ void error(String str, Object obj);

    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void error(String str, Throwable th);

    public abstract /* synthetic */ void error(String str, Object... objArr);

    public abstract /* synthetic */ void error(p043lLi1LL.p052IL.IL il, String str);

    public abstract /* synthetic */ void error(p043lLi1LL.p052IL.IL il, String str, Object obj);

    public abstract /* synthetic */ void error(p043lLi1LL.p052IL.IL il, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void error(p043lLi1LL.p052IL.IL il, String str, Throwable th);

    public abstract /* synthetic */ void error(p043lLi1LL.p052IL.IL il, String str, Object... objArr);

    @Override // p043lLi1LL.p052IL.ILil
    public String getName() {
        return this.name;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void info(String str);

    public abstract /* synthetic */ void info(String str, Object obj);

    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void info(String str, Throwable th);

    public abstract /* synthetic */ void info(String str, Object... objArr);

    public abstract /* synthetic */ void info(p043lLi1LL.p052IL.IL il, String str);

    public abstract /* synthetic */ void info(p043lLi1LL.p052IL.IL il, String str, Object obj);

    public abstract /* synthetic */ void info(p043lLi1LL.p052IL.IL il, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void info(p043lLi1LL.p052IL.IL il, String str, Throwable th);

    public abstract /* synthetic */ void info(p043lLi1LL.p052IL.IL il, String str, Object... objArr);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ boolean isDebugEnabled();

    public abstract /* synthetic */ boolean isDebugEnabled(p043lLi1LL.p052IL.IL il);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ boolean isErrorEnabled();

    public abstract /* synthetic */ boolean isErrorEnabled(p043lLi1LL.p052IL.IL il);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ boolean isInfoEnabled();

    public abstract /* synthetic */ boolean isInfoEnabled(p043lLi1LL.p052IL.IL il);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ boolean isTraceEnabled();

    public abstract /* synthetic */ boolean isTraceEnabled(p043lLi1LL.p052IL.IL il);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ boolean isWarnEnabled();

    public abstract /* synthetic */ boolean isWarnEnabled(p043lLi1LL.p052IL.IL il);

    public Object readResolve() throws ObjectStreamException {
        return I1I.m2913il(getName());
    }

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void trace(String str);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void trace(String str, Throwable th);

    public abstract /* synthetic */ void trace(String str, Object... objArr);

    public abstract /* synthetic */ void trace(p043lLi1LL.p052IL.IL il, String str);

    public abstract /* synthetic */ void trace(p043lLi1LL.p052IL.IL il, String str, Object obj);

    public abstract /* synthetic */ void trace(p043lLi1LL.p052IL.IL il, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void trace(p043lLi1LL.p052IL.IL il, String str, Throwable th);

    public abstract /* synthetic */ void trace(p043lLi1LL.p052IL.IL il, String str, Object... objArr);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void warn(String str);

    public abstract /* synthetic */ void warn(String str, Object obj);

    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // p043lLi1LL.p052IL.ILil
    public abstract /* synthetic */ void warn(String str, Throwable th);

    public abstract /* synthetic */ void warn(String str, Object... objArr);

    public abstract /* synthetic */ void warn(p043lLi1LL.p052IL.IL il, String str);

    public abstract /* synthetic */ void warn(p043lLi1LL.p052IL.IL il, String str, Object obj);

    public abstract /* synthetic */ void warn(p043lLi1LL.p052IL.IL il, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void warn(p043lLi1LL.p052IL.IL il, String str, Throwable th);

    public abstract /* synthetic */ void warn(p043lLi1LL.p052IL.IL il, String str, Object... objArr);
}
