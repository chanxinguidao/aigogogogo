package Ilil;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* compiled from: BufferedSink.java */
/* renamed from: Ilil.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public interface IL extends iIlLiL, WritableByteChannel {
    long I11li1(I11li1 i11li1) throws IOException;

    IL I1I() throws IOException;

    I1I IL1Iii();

    /* renamed from: IL丨丨l */
    IL mo1979ILl() throws IOException;

    /* renamed from: I丨L */
    IL mo1982IL(int i) throws IOException;

    IL LL1IL(iILLL1 iilll1) throws IOException;

    IL LlLI1(String str) throws IOException;

    /* renamed from: Ll丨1 */
    IL mo1989Ll1(int i) throws IOException;

    /* renamed from: L丨1l */
    OutputStream mo1990L1l();

    @Override // Ilil.iIlLiL, java.io.Flushable
    void flush() throws IOException;

    IL iIi1(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: l1IIi1丨 */
    IL mo2001l1IIi1(long j) throws IOException;

    /* renamed from: lI丨II */
    IL mo2004lIII(byte[] bArr) throws IOException;

    /* renamed from: l丨Li1LL */
    IL mo2007lLi1LL(int i) throws IOException;

    /* renamed from: 丨lL */
    IL mo2014lL(long j) throws IOException;
}
