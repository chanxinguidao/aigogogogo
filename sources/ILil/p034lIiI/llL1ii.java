package ILil.p034lIiI;

/* compiled from: ViewModelProvider.java */
/* renamed from: ILil.lIi丨I.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public class llL1ii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f3460IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final lIlii f3461ILil;

    /* compiled from: ViewModelProvider.java */
    /* renamed from: ILil.lIi丨I.ll丨L1ii$IL1Iii */
    public interface IL1Iii {
        <T extends LlLI1> T IL1Iii(Class<T> cls);
    }

    /* compiled from: ViewModelProvider.java */
    /* renamed from: ILil.lIi丨I.ll丨L1ii$ILil */
    public static abstract class ILil implements IL1Iii {
        @Override // ILil.p034lIiI.llL1ii.IL1Iii
        public <T extends LlLI1> T IL1Iii(Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        public abstract <T extends LlLI1> T ILil(String str, Class<T> cls);
    }

    public llL1ii(lIlii lilii, IL1Iii iL1Iii) {
        this.f3460IL1Iii = iL1Iii;
        this.f3461ILil = lilii;
    }

    public <T extends LlLI1> T IL1Iii(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) ILil("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public <T extends LlLI1> T ILil(String str, Class<T> cls) {
        T t = (T) this.f3461ILil.ILil(str);
        if (cls.isInstance(t)) {
            return t;
        }
        IL1Iii iL1Iii = this.f3460IL1Iii;
        T t2 = iL1Iii instanceof ILil ? (T) ((ILil) iL1Iii).ILil(str, cls) : (T) iL1Iii.IL1Iii(cls);
        this.f3461ILil.I1I(str, t2);
        return t2;
    }
}
