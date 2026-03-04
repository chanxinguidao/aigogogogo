package ILil.p020IiL.p026lIiI;

import android.util.Log;
import java.io.Writer;

/* compiled from: LogWriter.java */
/* loaded from: classes.dex */
public class ILil extends Writer {

    /* renamed from: I1I, reason: collision with root package name */
    public StringBuilder f3299I1I = new StringBuilder(128);

    /* renamed from: ILil, reason: collision with root package name */
    public final String f3300ILil;

    public ILil(String str) {
        this.f3300ILil = str;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m1491IiL() {
        if (this.f3299I1I.length() > 0) {
            Log.d(this.f3300ILil, this.f3299I1I.toString());
            StringBuilder sb = this.f3299I1I;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m1491IiL();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m1491IiL();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m1491IiL();
            } else {
                this.f3299I1I.append(c);
            }
        }
    }
}
