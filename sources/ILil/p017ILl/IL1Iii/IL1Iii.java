package ILil.p017ILl.IL1Iii;

import ILil.p034lIiI.IiL;
import ILil.p034lIiI.iIi1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: LoaderManager.java */
/* loaded from: classes.dex */
public abstract class IL1Iii {
    public static <T extends IiL & iIi1> IL1Iii ILil(T t) {
        return new ILil(t, t.getViewModelStore());
    }

    public abstract void I1I();

    @Deprecated
    public abstract void IL1Iii(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);
}
