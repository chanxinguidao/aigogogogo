package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import com.mysql.jdbc.MysqlDefs;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* compiled from: ZipFile.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.丨lL, reason: invalid class name */
/* loaded from: classes.dex */
public class lL {

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static final long f2131Ll1 = I11L.m2833IL(llliI.f4622I1I);

    /* renamed from: I1I, reason: collision with root package name */
    public final lIlii f4630I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Map<iIlLiL, IL> f4631IL1Iii;
    public final byte[] ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final Map<String, iIlLiL> f4632ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final RandomAccessFile f4633Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final String f2132IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final byte[] f2133IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final byte[] f2134L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f2135iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f2136lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final byte[] f2137il;

    /* compiled from: ZipFile.java */
    /* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.丨lL$IL1Iii */
    public class IL1Iii extends InflaterInputStream {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Inflater f4636I1I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(InputStream inputStream, Inflater inflater, Inflater inflater2) {
            super(inputStream, inflater);
            this.f4636I1I = inflater2;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f4636I1I.end();
        }
    }

    public lL(String str) throws IOException {
        this(new File(str), (String) null);
    }

    public Enumeration<iIlLiL> I1I() {
        return Collections.enumeration(this.f4631IL1Iii.keySet());
    }

    public final void ILL(Map<iIlLiL, I1I> map) throws IOException, RuntimeException {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f4631IL1Iii);
        this.f4631IL1Iii.clear();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            iIlLiL iillil = (iIlLiL) entry.getKey();
            IL il = (IL) entry.getValue();
            long j = il.f4641IL1Iii + 26;
            this.f4633Ilil.seek(j);
            this.f4633Ilil.readFully(this.ILL);
            int iM2883IL = l.m2883IL(this.ILL);
            this.f4633Ilil.readFully(this.ILL);
            int iM2883IL2 = l.m2883IL(this.ILL);
            int i = iM2883IL;
            while (i > 0) {
                int iSkipBytes = this.f4633Ilil.skipBytes(i);
                if (iSkipBytes <= 0) {
                    throw new IOException("failed to skip file name in local file header");
                }
                i -= iSkipBytes;
            }
            byte[] bArr = new byte[iM2883IL2];
            this.f4633Ilil.readFully(bArr);
            iillil.setExtra(bArr);
            il.f4642ILil = j + 2 + 2 + iM2883IL + iM2883IL2;
            if (map.containsKey(iillil)) {
                String name = iillil.getName();
                I1I i1i = map.get(iillil);
                C1.Ilil(iillil, i1i.f4634IL1Iii, i1i.f4635ILil);
                if (!name.equals(iillil.getName())) {
                    this.f4632ILil.remove(name);
                    this.f4632ILil.put(iillil.getName(), iillil);
                }
            }
            this.f4631IL1Iii.put(iillil, il);
        }
    }

    public void ILil() throws IOException {
        this.f2135iILLL1 = true;
        this.f4633Ilil.close();
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m2872ILl() throws IOException {
        this.f4633Ilil.seek(0L);
        this.f4633Ilil.readFully(this.f2134L11I);
        return Arrays.equals(this.f2134L11I, llliI.f4623ILil);
    }

    public final Map<iIlLiL, I1I> Ilil() throws IOException {
        HashMap map = new HashMap();
        m2879lLi1LL();
        this.f4633Ilil.readFully(this.f2134L11I);
        long jM2833IL = I11L.m2833IL(this.f2134L11I);
        if (jM2833IL != f2131Ll1 && m2872ILl()) {
            throw new IOException("central directory is empty, can't expand corrupt archive.");
        }
        while (jM2833IL == f2131Ll1) {
            m2880il(map);
            this.f4633Ilil.readFully(this.f2134L11I);
            jM2833IL = I11L.m2833IL(this.f2134L11I);
        }
        return map;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public InputStream m2873IL(iIlLiL iillil) throws IOException {
        IL il = this.f4631IL1Iii.get(iillil);
        if (il == null) {
            return null;
        }
        C1.IL1Iii(iillil);
        ILil iLil = new ILil(il.f4642ILil, iillil.getCompressedSize());
        int method = iillil.getMethod();
        if (method == 0) {
            return iLil;
        }
        if (method == 8) {
            iLil.m2881IiL();
            Inflater inflater = new Inflater(true);
            return new IL1Iii(iLil, inflater, inflater);
        }
        throw new ZipException("Found unsupported compression method " + iillil.getMethod());
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2874IiL() throws IOException {
        m2878lIiI(4);
        this.f4633Ilil.readFully(this.f2133IiL);
        this.f4633Ilil.seek(llL1ii.m2869IL(this.f2133IiL));
        this.f4633Ilil.readFully(this.f2134L11I);
        if (!Arrays.equals(this.f2134L11I, llliI.f4624Ilil)) {
            throw new ZipException("archive's ZIP64 end of central directory locator is corrupt.");
        }
        m2878lIiI(44);
        this.f4633Ilil.readFully(this.f2133IiL);
        this.f4633Ilil.seek(llL1ii.m2869IL(this.f2133IiL));
    }

    public final boolean Lil(long j, long j2, byte[] bArr) throws IOException {
        long length = this.f4633Ilil.length() - j;
        long jMax = Math.max(0L, this.f4633Ilil.length() - j2);
        boolean z = true;
        if (length >= 0) {
            while (length >= jMax) {
                this.f4633Ilil.seek(length);
                int i = this.f4633Ilil.read();
                if (i != -1) {
                    if (i == bArr[0] && this.f4633Ilil.read() == bArr[1] && this.f4633Ilil.read() == bArr[2] && this.f4633Ilil.read() == bArr[3]) {
                        break;
                    }
                    length--;
                } else {
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (z) {
            this.f4633Ilil.seek(length);
        }
        return z;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2875Ll1(iIlLiL iillil, IL il, int i) throws IOException {
        LlLI1 llLI1 = (LlLI1) iillil.m2857IL(LlLI1.f2118iILLL1);
        if (llLI1 != null) {
            boolean z = iillil.getSize() == MysqlDefs.LENGTH_LONGBLOB;
            boolean z2 = iillil.getCompressedSize() == MysqlDefs.LENGTH_LONGBLOB;
            boolean z3 = il.f4641IL1Iii == MysqlDefs.LENGTH_LONGBLOB;
            llLI1.m2852Ll1(z, z2, z3, i == 65535);
            if (z) {
                iillil.setSize(llLI1.ILL().I1I());
            } else if (z2) {
                llLI1.m2850ILl(new llL1ii(iillil.getSize()));
            }
            if (z2) {
                iillil.setCompressedSize(llLI1.m2853L11I().I1I());
            } else if (z) {
                llLI1.m2854lIiI(new llL1ii(iillil.getCompressedSize()));
            }
            if (z3) {
                il.f4641IL1Iii = llLI1.m2855il().I1I();
            }
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2876L11I() throws IOException {
        if (!Lil(22L, 65557L, llliI.f2129IL)) {
            throw new ZipException("archive is not a ZIP archive");
        }
    }

    public void finalize() throws Throwable {
        try {
            if (!this.f2135iILLL1) {
                System.err.println("Cleaning up unclosed ZipFile for archive " + this.f2132IL);
                ILil();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2877iILLL1() throws IOException {
        m2878lIiI(16);
        this.f4633Ilil.readFully(this.f2134L11I);
        this.f4633Ilil.seek(I11L.m2833IL(this.f2134L11I));
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final void m2878lIiI(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int iSkipBytes = this.f4633Ilil.skipBytes(i - i2);
            if (iSkipBytes <= 0) {
                throw new EOFException();
            }
            i2 += iSkipBytes;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2879lLi1LL() throws IOException {
        m2876L11I();
        boolean zEquals = false;
        boolean z = this.f4633Ilil.getFilePointer() > 20;
        if (z) {
            RandomAccessFile randomAccessFile = this.f4633Ilil;
            randomAccessFile.seek(randomAccessFile.getFilePointer() - 20);
            this.f4633Ilil.readFully(this.f2134L11I);
            zEquals = Arrays.equals(llliI.f2130lLi1LL, this.f2134L11I);
        }
        if (zEquals) {
            m2874IiL();
            return;
        }
        if (z) {
            m2878lIiI(16);
        }
        m2877iILLL1();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m2880il(Map<iIlLiL, I1I> map) throws IOException {
        this.f4633Ilil.readFully(this.f2137il);
        iIlLiL iillil = new iIlLiL();
        iillil.iIlLiL((l.Ilil(this.f2137il, 0) >> 8) & 15);
        iILLL1 iilll1IL1Iii = iILLL1.IL1Iii(this.f2137il, 4);
        boolean zM2867iILLL1 = iilll1IL1Iii.m2867iILLL1();
        lIlii lilii = zM2867iILLL1 ? iIi1.f4611ILil : this.f4630I1I;
        iillil.LlLI1(iilll1IL1Iii);
        iillil.setMethod(l.Ilil(this.f2137il, 6));
        iillil.setTime(C1.I1I(I11L.Ilil(this.f2137il, 8)));
        iillil.setCrc(I11L.Ilil(this.f2137il, 12));
        iillil.setCompressedSize(I11L.Ilil(this.f2137il, 16));
        iillil.setSize(I11L.Ilil(this.f2137il, 20));
        int iIlil = l.Ilil(this.f2137il, 24);
        int iIlil2 = l.Ilil(this.f2137il, 26);
        int iIlil3 = l.Ilil(this.f2137il, 28);
        int iIlil4 = l.Ilil(this.f2137il, 30);
        iillil.m2863llL1ii(l.Ilil(this.f2137il, 32));
        iillil.m2861lIiI(I11L.Ilil(this.f2137il, 34));
        byte[] bArr = new byte[iIlil];
        this.f4633Ilil.readFully(bArr);
        iillil.iIi1(lilii.IL1Iii(bArr), bArr);
        byte b = 0;
        IL il = new IL(null);
        il.f4641IL1Iii = I11L.Ilil(this.f2137il, 38);
        this.f4631IL1Iii.put(iillil, il);
        this.f4632ILil.put(iillil.getName(), iillil);
        byte[] bArr2 = new byte[iIlil2];
        this.f4633Ilil.readFully(bArr2);
        iillil.m2858Ll1(bArr2);
        m2875Ll1(iillil, il, iIlil4);
        byte[] bArr3 = new byte[iIlil3];
        this.f4633Ilil.readFully(bArr3);
        iillil.setComment(lilii.IL1Iii(bArr3));
        if (zM2867iILLL1 || !this.f2136lLi1LL) {
            return;
        }
        map.put(iillil, new I1I(bArr, bArr3, b == true ? 1 : 0));
    }

    public lL(String str, String str2) throws IOException {
        this(new File(str), str2, true);
    }

    /* compiled from: ZipFile.java */
    /* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.丨lL$I1I */
    public static final class I1I {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final byte[] f4634IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final byte[] f4635ILil;

        public I1I(byte[] bArr, byte[] bArr2) {
            this.f4634IL1Iii = bArr;
            this.f4635ILil = bArr2;
        }

        public /* synthetic */ I1I(byte[] bArr, byte[] bArr2, I1I i1i) {
            this(bArr, bArr2);
        }
    }

    /* compiled from: ZipFile.java */
    /* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.丨lL$I丨L, reason: invalid class name */
    public static final class IL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public long f4641IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public long f4642ILil;

        public IL() {
            this.f4641IL1Iii = -1L;
            this.f4642ILil = -1L;
        }

        public /* synthetic */ IL(IL il) {
            this();
        }
    }

    public lL(File file, String str) throws IOException {
        this(file, str, true);
    }

    public lL(File file, String str, boolean z) throws IOException {
        this.f4631IL1Iii = new LinkedHashMap(509);
        this.f4632ILil = new HashMap(509);
        this.f2133IiL = new byte[8];
        this.f2134L11I = new byte[4];
        this.f2137il = new byte[42];
        this.ILL = new byte[2];
        this.f2132IL = file.getAbsolutePath();
        this.f4630I1I = iIi1.IL1Iii(str);
        this.f2136lLi1LL = z;
        this.f4633Ilil = new RandomAccessFile(file, "r");
        try {
            ILL(Ilil());
        } catch (Throwable th) {
            try {
                this.f2135iILLL1 = true;
                this.f4633Ilil.close();
            } catch (IOException unused) {
            }
            throw th;
        }
    }

    /* compiled from: ZipFile.java */
    /* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.丨lL$ILil */
    public class ILil extends InputStream {

        /* renamed from: I1I, reason: collision with root package name */
        public long f4638I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public long f4639ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f2138IL = false;

        public ILil(long j, long j2) {
            this.f4639ILil = j2;
            this.f4638I1I = j;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m2881IiL() {
            this.f2138IL = true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i;
            long j = this.f4639ILil;
            this.f4639ILil = j - 1;
            if (j <= 0) {
                if (!this.f2138IL) {
                    return -1;
                }
                this.f2138IL = false;
                return 0;
            }
            synchronized (lL.this.f4633Ilil) {
                RandomAccessFile randomAccessFile = lL.this.f4633Ilil;
                long j2 = this.f4638I1I;
                this.f4638I1I = 1 + j2;
                randomAccessFile.seek(j2);
                i = lL.this.f4633Ilil.read();
            }
            return i;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            long j = this.f4639ILil;
            if (j <= 0) {
                if (!this.f2138IL) {
                    return -1;
                }
                this.f2138IL = false;
                bArr[i] = 0;
                return 1;
            }
            if (i2 <= 0) {
                return 0;
            }
            if (i2 > j) {
                i2 = (int) j;
            }
            synchronized (lL.this.f4633Ilil) {
                lL.this.f4633Ilil.seek(this.f4638I1I);
                i3 = lL.this.f4633Ilil.read(bArr, i, i2);
            }
            if (i3 > 0) {
                long j2 = i3;
                this.f4638I1I += j2;
                this.f4639ILil -= j2;
            }
            return i3;
        }
    }
}
