package ILil.I1I.IL1Iii.IL1Iii;

/* compiled from: ArchTaskExecutor.java */
/* loaded from: classes.dex */
public class IL1Iii extends I1I {

    /* renamed from: I1I, reason: collision with root package name */
    public static volatile IL1Iii f2706I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public I1I f2707IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public I1I f2708ILil;

    public IL1Iii() {
        ILil iLil = new ILil();
        this.f2708ILil = iLil;
        this.f2707IL1Iii = iLil;
    }

    public static IL1Iii ILil() {
        if (f2706I1I != null) {
            return f2706I1I;
        }
        synchronized (IL1Iii.class) {
            if (f2706I1I == null) {
                f2706I1I = new IL1Iii();
            }
        }
        return f2706I1I;
    }

    @Override // ILil.I1I.IL1Iii.IL1Iii.I1I
    public boolean IL1Iii() {
        return this.f2707IL1Iii.IL1Iii();
    }
}
