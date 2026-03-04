package okhttp3.internal.http;

import Ilil.lLi1LL;
import javax.annotation.Nullable;
import p039IL.L111;
import p039IL.LIll;

/* loaded from: classes.dex */
public final class RealResponseBody extends LIll {
    private final long contentLength;

    @Nullable
    private final String contentTypeString;
    private final lLi1LL source;

    public RealResponseBody(@Nullable String str, long j, lLi1LL lli1ll) {
        this.contentTypeString = str;
        this.contentLength = j;
        this.source = lli1ll;
    }

    @Override // p039IL.LIll
    public long contentLength() {
        return this.contentLength;
    }

    @Override // p039IL.LIll
    public L111 contentType() {
        String str = this.contentTypeString;
        if (str != null) {
            return L111.m2074IL(str);
        }
        return null;
    }

    @Override // p039IL.LIll
    public lLi1LL source() {
        return this.source;
    }
}
