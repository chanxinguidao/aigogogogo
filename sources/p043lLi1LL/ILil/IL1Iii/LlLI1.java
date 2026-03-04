package p043lLi1LL.ILil.IL1Iii;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: SubscriberMethod.java */
/* loaded from: classes.dex */
public class LlLI1 {

    /* renamed from: I1I, reason: collision with root package name */
    public final Class<?> f4668I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Method f4669IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final ThreadMode f4670ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final boolean f4671Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f2162IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f2163lLi1LL;

    public LlLI1(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f4669IL1Iii = method;
        this.f4670ILil = threadMode;
        this.f4668I1I = cls;
        this.f2162IL = i;
        this.f4671Ilil = z;
    }

    public final synchronized void IL1Iii() {
        if (this.f2163lLi1LL == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f4669IL1Iii.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f4669IL1Iii.getName());
            sb.append('(');
            sb.append(this.f4668I1I.getName());
            this.f2163lLi1LL = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LlLI1)) {
            return false;
        }
        IL1Iii();
        LlLI1 llLI1 = (LlLI1) obj;
        llLI1.IL1Iii();
        return this.f2163lLi1LL.equals(llLI1.f2163lLi1LL);
    }

    public int hashCode() {
        return this.f4669IL1Iii.hashCode();
    }
}
