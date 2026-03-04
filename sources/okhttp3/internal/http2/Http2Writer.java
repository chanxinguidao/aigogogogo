package okhttp3.internal.http2;

import Ilil.I1I;
import Ilil.IL;
import com.mysql.jdbc.StatementImpl;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;

/* loaded from: classes.dex */
public final class Http2Writer implements Closeable {
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;
    private final I1I hpackBuffer;
    public final Hpack.Writer hpackWriter;
    private int maxFrameSize;
    private final IL sink;

    public Http2Writer(IL il, boolean z) {
        this.sink = il;
        this.client = z;
        I1I i1i = new I1I();
        this.hpackBuffer = i1i;
        this.hpackWriter = new Hpack.Writer(i1i);
        this.maxFrameSize = 16384;
    }

    private void writeContinuationFrames(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.maxFrameSize, j);
            long j2 = iMin;
            j -= j2;
            frameHeader(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.sink.write(this.hpackBuffer, j2);
        }
    }

    private static void writeMedium(IL il, int i) throws IOException {
        il.mo1989Ll1((i >>> 16) & 255);
        il.mo1989Ll1((i >>> 8) & 255);
        il.mo1989Ll1(i & 255);
    }

    public synchronized void applyAndAckSettings(Settings settings) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.maxFrameSize = settings.getMaxFrameSize(this.maxFrameSize);
        if (settings.getHeaderTableSize() != -1) {
            this.hpackWriter.setHeaderTableSizeSetting(settings.getHeaderTableSize());
        }
        frameHeader(0, 0, (byte) 4, (byte) 1);
        this.sink.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public synchronized void connectionPreface() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (this.client) {
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Util.format(">> CONNECTION %s", Http2.CONNECTION_PREFACE.hex()));
            }
            this.sink.mo2004lIII(Http2.CONNECTION_PREFACE.toByteArray());
            this.sink.flush();
        }
    }

    public synchronized void data(boolean z, int i, I1I i1i, int i2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        dataFrame(i, z ? (byte) 1 : (byte) 0, i1i, i2);
    }

    public void dataFrame(int i, byte b, I1I i1i, int i2) throws IOException {
        frameHeader(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.sink.write(i1i, i2);
        }
    }

    public synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public void frameHeader(int i, int i2, byte b, byte b2) throws IOException {
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Http2.frameLog(false, i, i2, b, b2));
        }
        int i3 = this.maxFrameSize;
        if (i2 > i3) {
            throw Http2.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw Http2.illegalArgument("reserved bit set: %s", Integer.valueOf(i));
        }
        writeMedium(this.sink, i2);
        this.sink.mo1989Ll1(b & StatementImpl.USES_VARIABLES_UNKNOWN);
        this.sink.mo1989Ll1(b2 & StatementImpl.USES_VARIABLES_UNKNOWN);
        this.sink.mo2007lLi1LL(i & Integer.MAX_VALUE);
    }

    public synchronized void goAway(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
        }
        frameHeader(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.sink.mo2007lLi1LL(i);
        this.sink.mo2007lLi1LL(errorCode.httpCode);
        if (bArr.length > 0) {
            this.sink.mo2004lIII(bArr);
        }
        this.sink.flush();
    }

    public synchronized void headers(boolean z, int i, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(list);
        long jM1980I = this.hpackBuffer.m1980I();
        int iMin = (int) Math.min(this.maxFrameSize, jM1980I);
        long j = iMin;
        byte b = jM1980I == j ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        frameHeader(i, iMin, (byte) 1, b);
        this.sink.write(this.hpackBuffer, j);
        if (jM1980I > j) {
            writeContinuationFrames(i, jM1980I - j);
        }
    }

    public int maxDataLength() {
        return this.maxFrameSize;
    }

    public synchronized void ping(boolean z, int i, int i2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.sink.mo2007lLi1LL(i);
        this.sink.mo2007lLi1LL(i2);
        this.sink.flush();
    }

    public synchronized void pushPromise(int i, int i2, List<Header> list) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(list);
        long jM1980I = this.hpackBuffer.m1980I();
        int iMin = (int) Math.min(this.maxFrameSize - 4, jM1980I);
        long j = iMin;
        frameHeader(i, iMin + 4, (byte) 5, jM1980I == j ? (byte) 4 : (byte) 0);
        this.sink.mo2007lLi1LL(i2 & Integer.MAX_VALUE);
        this.sink.write(this.hpackBuffer, j);
        if (jM1980I > j) {
            writeContinuationFrames(i, jM1980I - j);
        }
    }

    public synchronized void rstStream(int i, ErrorCode errorCode) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        frameHeader(i, 4, (byte) 3, (byte) 0);
        this.sink.mo2007lLi1LL(errorCode.httpCode);
        this.sink.flush();
    }

    public synchronized void settings(Settings settings) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        int i = 0;
        frameHeader(0, settings.size() * 6, (byte) 4, (byte) 0);
        while (i < 10) {
            if (settings.isSet(i)) {
                this.sink.mo1982IL(i == 4 ? 3 : i == 7 ? 4 : i);
                this.sink.mo2007lLi1LL(settings.get(i));
            }
            i++;
        }
        this.sink.flush();
    }

    public synchronized void windowUpdate(int i, long j) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        frameHeader(i, 4, (byte) 8, (byte) 0);
        this.sink.mo2007lLi1LL((int) j);
        this.sink.flush();
    }
}
