package Ilil;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* compiled from: Okio.java */
/* renamed from: Ilil.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIiI {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final Logger f3691IL1Iii = Logger.getLogger(lIiI.class.getName());

    /* compiled from: Okio.java */
    /* renamed from: Ilil.lIi丨I$I1I */
    public class I1I implements iIlLiL {
        @Override // Ilil.iIlLiL, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // Ilil.iIlLiL, java.io.Flushable
        public void flush() throws IOException {
        }

        @Override // Ilil.iIlLiL
        public lL timeout() {
            return lL.NONE;
        }

        @Override // Ilil.iIlLiL
        public void write(Ilil.I1I i1i, long j) throws IOException {
            i1i.I11L(j);
        }
    }

    /* compiled from: Okio.java */
    /* renamed from: Ilil.lIi丨I$IL1Iii */
    public class IL1Iii implements iIlLiL {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ OutputStream f3692I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lL f3693ILil;

        public IL1Iii(lL lLVar, OutputStream outputStream) {
            this.f3693ILil = lLVar;
            this.f3692I1I = outputStream;
        }

        @Override // Ilil.iIlLiL, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3692I1I.close();
        }

        @Override // Ilil.iIlLiL, java.io.Flushable
        public void flush() throws IOException {
            this.f3692I1I.flush();
        }

        @Override // Ilil.iIlLiL
        public lL timeout() {
            return this.f3693ILil;
        }

        public String toString() {
            return "sink(" + this.f3692I1I + ")";
        }

        @Override // Ilil.iIlLiL
        public void write(Ilil.I1I i1i, long j) throws IOException {
            I11L.ILil(i1i.f3664I1I, 0L, j);
            while (j > 0) {
                this.f3693ILil.throwIfReached();
                llL1ii lll1ii = i1i.f3665ILil;
                int iMin = (int) Math.min(j, lll1ii.f3699I1I - lll1ii.f3701ILil);
                this.f3692I1I.write(lll1ii.f3700IL1Iii, lll1ii.f3701ILil, iMin);
                int i = lll1ii.f3701ILil + iMin;
                lll1ii.f3701ILil = i;
                long j2 = iMin;
                j -= j2;
                i1i.f3664I1I -= j2;
                if (i == lll1ii.f3699I1I) {
                    i1i.f3665ILil = lll1ii.ILil();
                    lIlii.IL1Iii(lll1ii);
                }
            }
        }
    }

    /* compiled from: Okio.java */
    /* renamed from: Ilil.lIi丨I$ILil */
    public class ILil implements I11li1 {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ InputStream f3694I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lL f3695ILil;

        public ILil(lL lLVar, InputStream inputStream) {
            this.f3695ILil = lLVar;
            this.f3694I1I = inputStream;
        }

        @Override // Ilil.I11li1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f3694I1I.close();
        }

        @Override // Ilil.I11li1
        public long read(Ilil.I1I i1i, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.f3695ILil.throwIfReached();
                llL1ii lll1iiI1 = i1i.I1(1);
                int i = this.f3694I1I.read(lll1iiI1.f3700IL1Iii, lll1iiI1.f3699I1I, (int) Math.min(j, 8192 - lll1iiI1.f3699I1I));
                if (i == -1) {
                    return -1L;
                }
                lll1iiI1.f3699I1I += i;
                long j2 = i;
                i1i.f3664I1I += j2;
                return j2;
            } catch (AssertionError e) {
                if (lIiI.Ilil(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // Ilil.I11li1, Ilil.iIlLiL
        public lL timeout() {
            return this.f3695ILil;
        }

        public String toString() {
            return "source(" + this.f3694I1I + ")";
        }
    }

    /* compiled from: Okio.java */
    /* renamed from: Ilil.lIi丨I$I丨L, reason: invalid class name */
    public class IL extends Ilil.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Socket f3696IL1Iii;

        public IL(Socket socket) {
            this.f3696IL1Iii = socket;
        }

        @Override // Ilil.IL1Iii
        public IOException newTimeoutException(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // Ilil.IL1Iii
        public void timedOut() throws IOException {
            try {
                this.f3696IL1Iii.close();
            } catch (AssertionError e) {
                if (!lIiI.Ilil(e)) {
                    throw e;
                }
                lIiI.f3691IL1Iii.log(Level.WARNING, "Failed to close timed out socket " + this.f3696IL1Iii, (Throwable) e);
            } catch (Exception e2) {
                lIiI.f3691IL1Iii.log(Level.WARNING, "Failed to close timed out socket " + this.f3696IL1Iii, (Throwable) e2);
            }
        }
    }

    public static Ilil.IL I1I(iIlLiL iillil) {
        return new Lil(iillil);
    }

    public static iIlLiL IL1Iii(File file) throws FileNotFoundException {
        if (file != null) {
            return m2038iILLL1(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static I11li1 ILL(InputStream inputStream) {
        return m2036Ll1(inputStream, new lL());
    }

    public static iIlLiL ILil() {
        return new I1I();
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static Ilil.IL1Iii m2033ILl(Socket socket) {
        return new IL(socket);
    }

    public static boolean Ilil(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static lLi1LL m2034IL(I11li1 i11li1) {
        return new LlLI1(i11li1);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static iIlLiL m2035IiL(OutputStream outputStream, lL lLVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (lLVar != null) {
            return new IL1Iii(lLVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static I11li1 m2036Ll1(InputStream inputStream, lL lLVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (lLVar != null) {
            return new ILil(lLVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static iIlLiL m2037L11I(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        Ilil.IL1Iii iL1IiiM2033ILl = m2033ILl(socket);
        return iL1IiiM2033ILl.sink(m2035IiL(socket.getOutputStream(), iL1IiiM2033ILl));
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static iIlLiL m2038iILLL1(OutputStream outputStream) {
        return m2035IiL(outputStream, new lL());
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static I11li1 m2039lIiI(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        Ilil.IL1Iii iL1IiiM2033ILl = m2033ILl(socket);
        return iL1IiiM2033ILl.source(m2036Ll1(socket.getInputStream(), iL1IiiM2033ILl));
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static iIlLiL m2040lLi1LL(File file) throws FileNotFoundException {
        if (file != null) {
            return m2038iILLL1(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static I11li1 m2041il(File file) throws FileNotFoundException {
        if (file != null) {
            return ILL(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }
}
