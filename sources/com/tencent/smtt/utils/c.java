package com.tencent.smtt.utils;

import com.mysql.jdbc.Buffer;
import com.mysql.jdbc.StatementImpl;
import com.tencent.smtt.sdk.WebView;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public class c implements Closeable {
    private final RandomAccessFile a;
    private final File b;
    private final byte[] c;
    private boolean d;

    public c(File file) throws FileNotFoundException {
        this.c = new byte[8];
        this.b = file;
        this.a = new RandomAccessFile(file, "r");
    }

    public c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    public final int a(byte[] bArr) throws IOException {
        return this.a.read(bArr);
    }

    public final int a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int i = this.a.read(bArr);
        for (int i2 = 0; i2 < cArr.length; i2++) {
            cArr[i2] = (char) bArr[i2];
        }
        return i;
    }

    public final short a() throws IOException {
        short s = this.a.readShort();
        if (!this.d) {
            return s;
        }
        return (short) (((s & 65280) >>> 8) | ((s & Buffer.TYPE_ID_ERROR) << 8));
    }

    public void a(long j) throws IOException {
        this.a.seek(j);
    }

    public void a(boolean z) {
        this.d = z;
    }

    public final int b() throws IOException {
        int i = this.a.readInt();
        if (!this.d) {
            return i;
        }
        return ((i & WebView.NIGHT_MODE_COLOR) >>> 24) | ((i & 255) << 24) | ((65280 & i) << 8) | ((16711680 & i) >>> 8);
    }

    public final long c() throws IOException {
        if (!this.d) {
            return this.a.readLong();
        }
        this.a.readFully(this.c, 0, 8);
        byte[] bArr = this.c;
        return (bArr[0] & StatementImpl.USES_VARIABLES_UNKNOWN) | (bArr[7] << 56) | ((bArr[6] & StatementImpl.USES_VARIABLES_UNKNOWN) << 48) | ((bArr[5] & StatementImpl.USES_VARIABLES_UNKNOWN) << 40) | ((bArr[4] & StatementImpl.USES_VARIABLES_UNKNOWN) << 32) | ((bArr[3] & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | ((bArr[2] & StatementImpl.USES_VARIABLES_UNKNOWN) << 16) | ((bArr[1] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
