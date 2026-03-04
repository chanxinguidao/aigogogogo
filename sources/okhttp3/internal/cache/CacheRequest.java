package okhttp3.internal.cache;

import Ilil.iIlLiL;
import java.io.IOException;

/* loaded from: classes.dex */
public interface CacheRequest {
    void abort();

    iIlLiL body() throws IOException;
}
