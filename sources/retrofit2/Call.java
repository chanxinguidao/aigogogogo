package retrofit2;

import Ilil.lL;
import java.io.IOException;
import p039IL.L1l;

/* loaded from: classes.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    /* renamed from: clone */
    Call<T> mo2938clone();

    void enqueue(Callback<T> callback);

    Response<T> execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    L1l request();

    lL timeout();
}
