package p043lLi1LL.ILil.IL1Iii;

/* compiled from: Subscription.java */
/* renamed from: l丨Li1LL.ILil.IL1Iii.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIlii {

    /* renamed from: I1I, reason: collision with root package name */
    public volatile boolean f4680I1I = true;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object f4681IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final LlLI1 f4682ILil;

    public lIlii(Object obj, LlLI1 llLI1) {
        this.f4681IL1Iii = obj;
        this.f4682ILil = llLI1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof lIlii)) {
            return false;
        }
        lIlii lilii = (lIlii) obj;
        return this.f4681IL1Iii == lilii.f4681IL1Iii && this.f4682ILil.equals(lilii.f4682ILil);
    }

    public int hashCode() {
        return this.f4681IL1Iii.hashCode() + this.f4682ILil.f2163lLi1LL.hashCode();
    }
}
