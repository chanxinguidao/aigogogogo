package p043lLi1LL.IL1Iii.IL1Iii.IL1Iii;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.Objects;

/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public class ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public static final BigInteger f4582I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final BigInteger f4583IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final BigInteger f4584ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static final BigInteger f4585Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final BigInteger f2107IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final BigInteger f2108lLi1LL;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        f4583IL1Iii = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        f4584ILil = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        f4582I1I = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        f2107IL = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        f4585Ilil = bigIntegerMultiply4;
        bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        f2108lLi1LL = bigIntegerMultiply5;
        bigIntegerValueOf.multiply(bigIntegerMultiply5);
    }

    public static void I1I(File file, File file2, boolean z) throws IOException {
        IL1Iii(file, file2);
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException("Destination '" + parentFile + "' directory cannot be created");
        }
        if (!file2.exists() || file2.canWrite()) {
            m2827IL(file, file2, z);
            return;
        }
        throw new IOException("Destination '" + file2 + "' exists but is read-only");
    }

    public static void IL1Iii(File file, File file2) throws FileNotFoundException {
        Objects.requireNonNull(file, "Source must not be null");
        Objects.requireNonNull(file2, "Destination must not be null");
        if (file.exists()) {
            return;
        }
        throw new FileNotFoundException("Source '" + file + "' does not exist");
    }

    public static void ILL(File file, String str, Charset charset, boolean z) throws IOException {
        FileOutputStream fileOutputStreamM2831lLi1LL = m2831lLi1LL(file, z);
        try {
            I1I.m2826lLi1LL(str, fileOutputStreamM2831lLi1LL, charset);
            if (fileOutputStreamM2831lLi1LL != null) {
                fileOutputStreamM2831lLi1LL.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (fileOutputStreamM2831lLi1LL != null) {
                    try {
                        fileOutputStreamM2831lLi1LL.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public static void ILil(File file, File file2) throws IOException {
        I1I(file, file2, true);
    }

    public static FileInputStream Ilil(File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("File '" + file + "' exists but is a directory");
        }
        if (file.canRead()) {
            return new FileInputStream(file);
        }
        throw new IOException("File '" + file + "' cannot be read");
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m2827IL(File file, File file2, boolean z) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileOutputStream.getChannel();
                    try {
                        long size = channel.size();
                        long j = 0;
                        while (j < size) {
                            long j2 = size - j;
                            long jTransferFrom = channel2.transferFrom(channel, j, j2 > 31457280 ? 31457280L : j2);
                            if (jTransferFrom == 0) {
                                break;
                            } else {
                                j += jTransferFrom;
                            }
                        }
                        if (channel2 != null) {
                            channel2.close();
                        }
                        fileOutputStream.close();
                        if (channel != null) {
                            channel.close();
                        }
                        fileInputStream.close();
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            if (z) {
                                file2.setLastModified(file.lastModified());
                                return;
                            }
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static String m2828IiL(File file, String str) throws IOException {
        return m2829L11I(file, IL1Iii.IL1Iii(str));
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m2829L11I(File file, Charset charset) throws IOException {
        FileInputStream fileInputStreamIlil = Ilil(file);
        try {
            String strIlil = I1I.Ilil(fileInputStreamIlil, IL1Iii.ILil(charset));
            if (fileInputStreamIlil != null) {
                fileInputStreamIlil.close();
            }
            return strIlil;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (fileInputStreamIlil != null) {
                    try {
                        fileInputStreamIlil.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    @Deprecated
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m2830iILLL1(File file) throws IOException {
        return m2829L11I(file, Charset.defaultCharset());
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static FileOutputStream m2831lLi1LL(File file, boolean z) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                throw new IOException("Directory '" + parentFile + "' could not be created");
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, z);
    }

    @Deprecated
    /* renamed from: 丨il, reason: contains not printable characters */
    public static void m2832il(File file, String str) throws IOException {
        ILL(file, str, Charset.defaultCharset(), false);
    }
}
