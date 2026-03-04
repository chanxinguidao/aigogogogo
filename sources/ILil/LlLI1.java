package Ilil;

import androidx.recyclerview.widget.RecyclerView;
import com.mysql.jdbc.StatementImpl;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* compiled from: RealBufferedSource.java */
/* loaded from: classes.dex */
public final class LlLI1 implements lLi1LL {

    /* renamed from: I1I, reason: collision with root package name */
    public final I11li1 f3685I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final I1I f3686ILil = new I1I();

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f1155IL;

    public LlLI1(I11li1 i11li1) {
        Objects.requireNonNull(i11li1, "source == null");
        this.f3685I1I = i11li1;
    }

    @Override // Ilil.lLi1LL
    public void I11L(long j) throws IOException {
        if (this.f1155IL) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            I1I i1i = this.f3686ILil;
            if (i1i.f3664I1I == 0 && this.f3685I1I.read(i1i, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f3686ILil.m1980I());
            this.f3686ILil.I11L(jMin);
            j -= jMin;
        }
    }

    @Override // Ilil.lLi1LL, Ilil.IL
    public I1I IL1Iii() {
        return this.f3686ILil;
    }

    @Override // Ilil.lLi1LL
    public boolean ILL() throws IOException {
        if (this.f1155IL) {
            throw new IllegalStateException("closed");
        }
        return this.f3686ILil.ILL() && this.f3685I1I.read(this.f3686ILil, 8192L) == -1;
    }

    @Override // Ilil.lLi1LL
    public iILLL1 ILil(long j) throws IOException {
        llI(j);
        return this.f3686ILil.ILil(j);
    }

    @Override // Ilil.lLi1LL
    public int Ilil() throws IOException {
        llI(4L);
        return this.f3686ILil.Ilil();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: I丨Ii */
    public long mo1981IIi() throws IOException {
        byte bLLL;
        llI(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!m2029(i2)) {
                break;
            }
            bLLL = this.f3686ILil.LLL(i);
            if ((bLLL < 48 || bLLL > 57) && ((bLLL < 97 || bLLL > 102) && (bLLL < 65 || bLLL > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bLLL)));
        }
        return this.f3686ILil.mo1981IIi();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public long m2028IiL(byte b, long j, long j2) throws IOException {
        if (this.f1155IL) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jM1993iI1iI = this.f3686ILil.m1993iI1iI(b, j, j2);
            if (jM1993iI1iI != -1) {
                return jM1993iI1iI;
            }
            I1I i1i = this.f3686ILil;
            long j3 = i1i.f3664I1I;
            if (j3 >= j2 || this.f3685I1I.read(i1i, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: L11丨丨丨1 */
    public short mo1984L111() throws IOException {
        llI(2L);
        return this.f3686ILil.mo1984L111();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: LI丨丨l丨l */
    public InputStream mo1986LIll() {
        return new IL1Iii();
    }

    @Override // Ilil.lLi1LL
    public String Lil(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == RecyclerView.FOREVER_NS ? Long.MAX_VALUE : j + 1;
        long jM2028IiL = m2028IiL((byte) 10, 0L, j2);
        if (jM2028IiL != -1) {
            return this.f3686ILil.iI(jM2028IiL);
        }
        if (j2 < RecyclerView.FOREVER_NS && m2029(j2) && this.f3686ILil.LLL(j2 - 1) == 13 && m2029(1 + j2) && this.f3686ILil.LLL(j2) == 10) {
            return this.f3686ILil.iI(j2);
        }
        I1I i1i = new I1I();
        I1I i1i2 = this.f3686ILil;
        i1i2.m1977IIiI(i1i, 0L, Math.min(32L, i1i2.m1980I()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f3686ILil.m1980I(), j) + " content=" + i1i.i1().hex() + (char) 8230);
    }

    @Override // Ilil.lLi1LL
    /* renamed from: L丨1丨1丨I */
    public byte[] mo1991L11I() throws IOException {
        this.f3686ILil.I11li1(this.f3685I1I);
        return this.f3686ILil.mo1991L11I();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: L丨lLLL */
    public String mo1992LlLLL() throws IOException {
        this.f3686ILil.I11li1(this.f3685I1I);
        return this.f3686ILil.mo1992LlLLL();
    }

    @Override // Ilil.I11li1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f1155IL) {
            return;
        }
        this.f1155IL = true;
        this.f3685I1I.close();
        this.f3686ILil.m2019();
    }

    @Override // Ilil.lLi1LL
    public void iIlLiL(byte[] bArr) throws IOException {
        try {
            llI(bArr.length);
            this.f3686ILil.iIlLiL(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                I1I i1i = this.f3686ILil;
                long j = i1i.f3664I1I;
                if (j <= 0) {
                    throw e;
                }
                int iM2009li11 = i1i.m2009li11(bArr, i, (int) j);
                if (iM2009li11 == -1) {
                    throw new AssertionError();
                }
                i += iM2009li11;
            }
        }
    }

    @Override // Ilil.lLi1LL
    /* renamed from: iI丨LLL1 */
    public long mo1995iILLL1() throws IOException {
        llI(8L);
        return this.f3686ILil.mo1995iILLL1();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: il丨l丨 */
    public int mo1999ill(C0140ILl c0140ILl) throws IOException {
        if (this.f1155IL) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM1988LlLiLL = this.f3686ILil.m1988LlLiLL(c0140ILl, true);
            if (iM1988LlLiLL == -1) {
                return -1;
            }
            if (iM1988LlLiLL != -2) {
                this.f3686ILil.I11L(c0140ILl.f3681ILil[iM1988LlLiLL].size());
                return iM1988LlLiLL;
            }
        } while (this.f3685I1I.read(this.f3686ILil, 8192L) != -1);
        return -1;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f1155IL;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: lIi丨I */
    public void mo2003lIiI(I1I i1i, long j) throws IOException {
        try {
            llI(j);
            this.f3686ILil.mo2003lIiI(i1i, j);
        } catch (EOFException e) {
            i1i.I11li1(this.f3686ILil);
            throw e;
        }
    }

    @Override // Ilil.lLi1LL
    /* renamed from: lI丨lii */
    public byte mo2005lIlii() throws IOException {
        llI(1L);
        return this.f3686ILil.mo2005lIlii();
    }

    @Override // Ilil.lLi1LL
    public void llI(long j) throws IOException {
        if (!m2029(j)) {
            throw new EOFException();
        }
    }

    @Override // Ilil.lLi1LL
    public String llliI() throws IOException {
        return Lil(RecyclerView.FOREVER_NS);
    }

    @Override // Ilil.lLi1LL
    /* renamed from: ll丨L1ii */
    public String mo2006llL1ii(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.f3686ILil.I11li1(this.f3685I1I);
        return this.f3686ILil.mo2006llL1ii(charset);
    }

    @Override // Ilil.I11li1
    public long read(I1I i1i, long j) throws IOException {
        if (i1i == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f1155IL) {
            throw new IllegalStateException("closed");
        }
        I1I i1i2 = this.f3686ILil;
        if (i1i2.f3664I1I == 0 && this.f3685I1I.read(i1i2, 8192L) == -1) {
            return -1L;
        }
        return this.f3686ILil.read(i1i, Math.min(j, this.f3686ILil.f3664I1I));
    }

    @Override // Ilil.I11li1, Ilil.iIlLiL
    public lL timeout() {
        return this.f3685I1I.timeout();
    }

    public String toString() {
        return "buffer(" + this.f3685I1I + ")";
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨iI丨丨LLl */
    public long mo2012iILLl(byte b) throws IOException {
        return m2028IiL(b, 0L, RecyclerView.FOREVER_NS);
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨il */
    public I1I mo2013il() {
        return this.f3686ILil;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨l丨 */
    public int mo2015l() throws IOException {
        llI(4L);
        return this.f3686ILil.mo2015l();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨丨 */
    public short mo2016() throws IOException {
        llI(2L);
        return this.f3686ILil.mo2016();
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨丨LLlI1 */
    public long mo2017LLlI1(iIlLiL iillil) throws IOException {
        if (iillil == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.f3685I1I.read(this.f3686ILil, 8192L) != -1) {
            long jM1987LlIl = this.f3686ILil.m1987LlIl();
            if (jM1987LlIl > 0) {
                j += jM1987LlIl;
                iillil.write(this.f3686ILil, jM1987LlIl);
            }
        }
        if (this.f3686ILil.m1980I() <= 0) {
            return j;
        }
        long jM1980I = j + this.f3686ILil.m1980I();
        I1I i1i = this.f3686ILil;
        iillil.write(i1i, i1i.m1980I());
        return jM1980I;
    }

    @Override // Ilil.lLi1LL
    /* renamed from: 丨丨丨1丨 */
    public byte[] mo20181(long j) throws IOException {
        llI(j);
        return this.f3686ILil.mo20181(j);
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean m2029(long j) throws IOException {
        I1I i1i;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f1155IL) {
            throw new IllegalStateException("closed");
        }
        do {
            i1i = this.f3686ILil;
            if (i1i.f3664I1I >= j) {
                return true;
            }
        } while (this.f3685I1I.read(i1i, 8192L) != -1);
        return false;
    }

    /* compiled from: RealBufferedSource.java */
    public class IL1Iii extends InputStream {
        public IL1Iii() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            LlLI1 llLI1 = LlLI1.this;
            if (llLI1.f1155IL) {
                throw new IOException("closed");
            }
            return (int) Math.min(llLI1.f3686ILil.f3664I1I, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            LlLI1.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            LlLI1 llLI1 = LlLI1.this;
            if (llLI1.f1155IL) {
                throw new IOException("closed");
            }
            I1I i1i = llLI1.f3686ILil;
            if (i1i.f3664I1I == 0 && llLI1.f3685I1I.read(i1i, 8192L) == -1) {
                return -1;
            }
            return LlLI1.this.f3686ILil.mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN;
        }

        public String toString() {
            return LlLI1.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!LlLI1.this.f1155IL) {
                I11L.ILil(bArr.length, i, i2);
                LlLI1 llLI1 = LlLI1.this;
                I1I i1i = llLI1.f3686ILil;
                if (i1i.f3664I1I == 0 && llLI1.f3685I1I.read(i1i, 8192L) == -1) {
                    return -1;
                }
                return LlLI1.this.f3686ILil.m2009li11(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        I1I i1i = this.f3686ILil;
        if (i1i.f3664I1I == 0 && this.f3685I1I.read(i1i, 8192L) == -1) {
            return -1;
        }
        return this.f3686ILil.read(byteBuffer);
    }
}
