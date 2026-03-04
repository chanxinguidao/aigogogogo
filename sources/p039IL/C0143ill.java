package p039IL;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: Route.java */
/* renamed from: I丨L.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143ill {

    /* renamed from: I1I, reason: collision with root package name */
    public final InetSocketAddress f3757I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f3758IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final Proxy f3759ILil;

    public C0143ill(lLi1LL lli1ll, Proxy proxy, InetSocketAddress inetSocketAddress) {
        Objects.requireNonNull(lli1ll, "address == null");
        Objects.requireNonNull(proxy, "proxy == null");
        Objects.requireNonNull(inetSocketAddress, "inetSocketAddress == null");
        this.f3758IL1Iii = lli1ll;
        this.f3759ILil = proxy;
        this.f3757I1I = inetSocketAddress;
    }

    public boolean I1I() {
        return this.f3758IL1Iii.f1226L11I != null && this.f3759ILil.type() == Proxy.Type.HTTP;
    }

    public lLi1LL IL1Iii() {
        return this.f3758IL1Iii;
    }

    public Proxy ILil() {
        return this.f3759ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public InetSocketAddress m2105IL() {
        return this.f3757I1I;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof C0143ill) {
            C0143ill c0143ill = (C0143ill) obj;
            if (c0143ill.f3758IL1Iii.equals(this.f3758IL1Iii) && c0143ill.f3759ILil.equals(this.f3759ILil) && c0143ill.f3757I1I.equals(this.f3757I1I)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f3758IL1Iii.hashCode()) * 31) + this.f3759ILil.hashCode()) * 31) + this.f3757I1I.hashCode();
    }

    public String toString() {
        return "Route{" + this.f3757I1I + "}";
    }
}
