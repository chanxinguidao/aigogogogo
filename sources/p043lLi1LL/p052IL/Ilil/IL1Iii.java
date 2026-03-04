package p043lLi1LL.p052IL.Ilil;

import java.util.Queue;
import p043lLi1LL.p052IL.IL;
import p043lLi1LL.p052IL.ILil;
import p043lLi1LL.p052IL.p053lLi1LL.lLi1LL;

/* compiled from: EventRecodingLogger.java */
/* loaded from: classes.dex */
public class IL1Iii implements ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public lLi1LL f4696I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public String f4697ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Queue<IL> f2171IL;

    public IL1Iii(lLi1LL lli1ll, Queue<IL> queue) {
        this.f4696I1I = lli1ll;
        this.f4697ILil = lli1ll.getName();
        this.f2171IL = queue;
    }

    public final void IL1Iii(ILil iLil, String str, Object[] objArr, Throwable th) {
        ILil(iLil, null, str, objArr, th);
    }

    public final void ILil(ILil iLil, IL il, String str, Object[] objArr, Throwable th) {
        IL il2 = new IL();
        il2.m2919il(System.currentTimeMillis());
        il2.I1I(iLil);
        il2.m2914IL(this.f4696I1I);
        il2.Ilil(this.f4697ILil);
        il2.m2918lLi1LL(il);
        il2.m2917iILLL1(str);
        il2.ILil(objArr);
        il2.m2916L11I(th);
        il2.m2915IiL(Thread.currentThread().getName());
        this.f2171IL.add(il2);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void debug(String str) {
        IL1Iii(ILil.TRACE, str, null, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void error(String str) {
        IL1Iii(ILil.ERROR, str, null, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public String getName() {
        return this.f4697ILil;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void info(String str) {
        IL1Iii(ILil.INFO, str, null, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str) {
        IL1Iii(ILil.TRACE, str, null, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void warn(String str) {
        IL1Iii(ILil.WARN, str, null, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void debug(String str, Throwable th) {
        IL1Iii(ILil.DEBUG, str, null, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void error(String str, Throwable th) {
        IL1Iii(ILil.ERROR, str, null, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void info(String str, Throwable th) {
        IL1Iii(ILil.INFO, str, null, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str, Object obj) {
        IL1Iii(ILil.TRACE, str, new Object[]{obj}, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void warn(String str, Throwable th) {
        IL1Iii(ILil.WARN, str, null, th);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str, Object obj, Object obj2) {
        IL1Iii(ILil.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // p043lLi1LL.p052IL.ILil
    public void trace(String str, Throwable th) {
        IL1Iii(ILil.TRACE, str, null, th);
    }
}
