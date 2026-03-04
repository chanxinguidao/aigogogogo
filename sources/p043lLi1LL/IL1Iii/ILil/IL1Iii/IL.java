package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* compiled from: ExtraFieldUtils.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final Map<l, Class<?>> f4597IL1Iii = new ConcurrentHashMap();

    /* compiled from: ExtraFieldUtils.java */
    /* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.I丨L$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: ILil, reason: collision with root package name */
        public static final IL1Iii f4598ILil = new IL1Iii(2);

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final int f4599IL1Iii;

        public IL1Iii(int i) {
            this.f4599IL1Iii = i;
        }

        public int IL1Iii() {
            return this.f4599IL1Iii;
        }
    }

    static {
        Ilil(ILil.class);
        Ilil(IiL.class);
        Ilil(Ll1.class);
        Ilil(ILL.class);
        Ilil(LlLI1.class);
    }

    public static byte[] I1I(I11li1[] i11li1Arr) {
        boolean z = i11li1Arr.length > 0 && (i11li1Arr[i11li1Arr.length - 1] instanceof lIiI);
        int length = i11li1Arr.length;
        if (z) {
            length--;
        }
        int iI1I = length * 4;
        for (I11li1 i11li1 : i11li1Arr) {
            iI1I += i11li1.ILil().I1I();
        }
        byte[] bArr = new byte[iI1I];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(i11li1Arr[i].IL1Iii().IL1Iii(), 0, bArr, length2, 2);
            System.arraycopy(i11li1Arr[i].ILil().IL1Iii(), 0, bArr, length2 + 2, 2);
            byte[] bArrMo2834IL = i11li1Arr[i].mo2834IL();
            System.arraycopy(bArrMo2834IL, 0, bArr, length2 + 4, bArrMo2834IL.length);
            length2 += bArrMo2834IL.length + 4;
        }
        if (z) {
            byte[] bArrMo2834IL2 = i11li1Arr[i11li1Arr.length - 1].mo2834IL();
            System.arraycopy(bArrMo2834IL2, 0, bArr, length2, bArrMo2834IL2.length);
        }
        return bArr;
    }

    public static I11li1 IL1Iii(l lVar) throws IllegalAccessException, InstantiationException {
        Class<?> cls = f4597IL1Iii.get(lVar);
        if (cls != null) {
            return (I11li1) cls.newInstance();
        }
        C0164ILl c0164ILl = new C0164ILl();
        c0164ILl.m2847L11I(lVar);
        return c0164ILl;
    }

    public static byte[] ILil(I11li1[] i11li1Arr) {
        boolean z = i11li1Arr.length > 0 && (i11li1Arr[i11li1Arr.length - 1] instanceof lIiI);
        int length = i11li1Arr.length;
        if (z) {
            length--;
        }
        int iI1I = length * 4;
        for (I11li1 i11li1 : i11li1Arr) {
            iI1I += i11li1.mo2835lLi1LL().I1I();
        }
        byte[] bArr = new byte[iI1I];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(i11li1Arr[i].IL1Iii().IL1Iii(), 0, bArr, length2, 2);
            System.arraycopy(i11li1Arr[i].mo2835lLi1LL().IL1Iii(), 0, bArr, length2 + 2, 2);
            byte[] bArrIlil = i11li1Arr[i].Ilil();
            System.arraycopy(bArrIlil, 0, bArr, length2 + 4, bArrIlil.length);
            length2 += bArrIlil.length + 4;
        }
        if (z) {
            byte[] bArrIlil2 = i11li1Arr[i11li1Arr.length - 1].Ilil();
            System.arraycopy(bArrIlil2, 0, bArr, length2, bArrIlil2.length);
        }
        return bArr;
    }

    public static void Ilil(Class<?> cls) {
        try {
            f4597IL1Iii.put(((I11li1) cls.newInstance()).IL1Iii(), cls);
        } catch (ClassCastException unused) {
            throw new RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (InstantiationException unused3) {
            throw new RuntimeException(cls + " is not a concrete class");
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static I11li1[] m2849IL(byte[] bArr, boolean z, IL1Iii iL1Iii) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i > bArr.length - 4) {
                break;
            }
            l lVar = new l(bArr, i);
            int iI1I = new l(bArr, i + 2).I1I();
            int i2 = i + 4;
            if (i2 + iI1I > bArr.length) {
                int iIL1Iii = iL1Iii.IL1Iii();
                if (iIL1Iii == 0) {
                    StringBuilder sb = new StringBuilder("bad extra field starting at ");
                    sb.append(i);
                    sb.append(".  Block length of ");
                    sb.append(iI1I);
                    sb.append(" bytes exceeds remaining");
                    sb.append(" data of ");
                    sb.append((bArr.length - i) - 4);
                    sb.append(" bytes.");
                    throw new ZipException(sb.toString());
                }
                if (iIL1Iii != 1) {
                    if (iIL1Iii != 2) {
                        throw new ZipException("unknown UnparseableExtraField key: " + iL1Iii.IL1Iii());
                    }
                    lIiI liii = new lIiI();
                    if (z) {
                        liii.I1I(bArr, i, bArr.length - i);
                    } else {
                        liii.mo2836iILLL1(bArr, i, bArr.length - i);
                    }
                    arrayList.add(liii);
                }
            } else {
                try {
                    I11li1 i11li1IL1Iii = IL1Iii(lVar);
                    if (z || !(i11li1IL1Iii instanceof I1I)) {
                        i11li1IL1Iii.I1I(bArr, i2, iI1I);
                    } else {
                        ((I1I) i11li1IL1Iii).mo2836iILLL1(bArr, i2, iI1I);
                    }
                    arrayList.add(i11li1IL1Iii);
                    i += iI1I + 4;
                } catch (IllegalAccessException e) {
                    throw new ZipException(e.getMessage());
                } catch (InstantiationException e2) {
                    throw new ZipException(e2.getMessage());
                }
            }
        }
        return (I11li1[]) arrayList.toArray(new I11li1[arrayList.size()]);
    }
}
