package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import p043lLi1LL.IL1Iii.ILil.IL1Iii.IL;

/* compiled from: ZipEntry.java */
/* loaded from: classes.dex */
public class iIlLiL extends ZipEntry implements Cloneable {
    public static final byte[] ILL = new byte[0];

    /* renamed from: I1I, reason: collision with root package name */
    public long f4614I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public int f4615ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4616Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f2121IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public lIiI f2122IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f2123L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public LinkedHashMap<l, I11li1> f2124iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f2125lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public iILLL1 f2126il;

    public iIlLiL(String str) {
        super(str);
        this.f4615ILil = -1;
        this.f4614I1I = -1L;
        this.f2121IL = 0;
        this.f4616Ilil = 0;
        this.f2125lLi1LL = 0L;
        this.f2124iILLL1 = null;
        this.f2122IiL = null;
        this.f2123L11I = null;
        this.f2126il = new iILLL1();
        m2862lIlii(str);
    }

    public long I1I() {
        return this.f2125lLi1LL;
    }

    public void IL1Iii(I11li1 i11li1) {
        if (i11li1 instanceof lIiI) {
            this.f2122IiL = (lIiI) i11li1;
        } else {
            if (this.f2124iILLL1 == null) {
                this.f2124iILLL1 = new LinkedHashMap<>();
            }
            this.f2124iILLL1.put(i11li1.IL1Iii(), i11li1);
        }
        m2856ILl();
    }

    public final void ILL(I11li1[] i11li1Arr, boolean z) throws ZipException {
        if (this.f2124iILLL1 == null) {
            Lil(i11li1Arr);
            return;
        }
        for (I11li1 i11li1 : i11li1Arr) {
            I11li1 i11li1M2857IL = i11li1 instanceof lIiI ? this.f2122IiL : m2857IL(i11li1.IL1Iii());
            if (i11li1M2857IL == null) {
                IL1Iii(i11li1);
            } else if (z || !(i11li1M2857IL instanceof I1I)) {
                byte[] bArrMo2834IL = i11li1.mo2834IL();
                i11li1M2857IL.I1I(bArrMo2834IL, 0, bArrMo2834IL.length);
            } else {
                byte[] bArrIlil = i11li1.Ilil();
                ((I1I) i11li1M2857IL).mo2836iILLL1(bArrIlil, 0, bArrIlil.length);
            }
        }
        m2856ILl();
    }

    public byte[] ILil() {
        return IL.ILil(Ilil(true));
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2856ILl() {
        super.setExtra(IL.I1I(Ilil(true)));
    }

    public I11li1[] Ilil(boolean z) {
        lIiI liii;
        lIiI liii2;
        if (this.f2124iILLL1 == null) {
            return (!z || (liii2 = this.f2122IiL) == null) ? new I11li1[0] : new I11li1[]{liii2};
        }
        ArrayList arrayList = new ArrayList(this.f2124iILLL1.values());
        if (z && (liii = this.f2122IiL) != null) {
            arrayList.add(liii);
        }
        return (I11li1[]) arrayList.toArray(new I11li1[0]);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public I11li1 m2857IL(l lVar) {
        LinkedHashMap<l, I11li1> linkedHashMap = this.f2124iILLL1;
        if (linkedHashMap != null) {
            return linkedHashMap.get(lVar);
        }
        return null;
    }

    public void Lil(I11li1[] i11li1Arr) {
        this.f2124iILLL1 = new LinkedHashMap<>();
        for (I11li1 i11li1 : i11li1Arr) {
            if (i11li1 instanceof lIiI) {
                this.f2122IiL = (lIiI) i11li1;
            } else {
                this.f2124iILLL1.put(i11li1.IL1Iii(), i11li1);
            }
        }
        m2856ILl();
    }

    public void LlLI1(iILLL1 iilll1) {
        this.f2126il = iilll1;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m2858Ll1(byte[] bArr) {
        try {
            ILL(IL.m2849IL(bArr, false, IL.IL1Iii.f4598ILil), false);
        } catch (ZipException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public byte[] m2859L11I() {
        byte[] extra = getExtra();
        return extra != null ? extra : ILL;
    }

    @Override // java.util.zip.ZipEntry
    public Object clone() {
        iIlLiL iillil = (iIlLiL) super.clone();
        iillil.m2863llL1ii(m2860iILLL1());
        iillil.m2861lIiI(I1I());
        iillil.Lil(Ilil(true));
        return iillil;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iIlLiL.class == obj.getClass()) {
            iIlLiL iillil = (iIlLiL) obj;
            String name = getName();
            String name2 = iillil.getName();
            if (name == null) {
                if (name2 != null) {
                    return false;
                }
            } else if (!name.equals(name2)) {
                return false;
            }
            String comment = getComment();
            String comment2 = iillil.getComment();
            if (comment == null) {
                comment = BuildConfig.FLAVOR;
            }
            if (comment2 == null) {
                comment2 = BuildConfig.FLAVOR;
            }
            if (getTime() == iillil.getTime() && comment.equals(comment2) && m2860iILLL1() == iillil.m2860iILLL1() && m2865il() == iillil.m2865il() && I1I() == iillil.I1I() && getMethod() == iillil.getMethod() && getSize() == iillil.getSize() && getCrc() == iillil.getCrc() && getCompressedSize() == iillil.getCompressedSize() && Arrays.equals(ILil(), iillil.ILil()) && Arrays.equals(m2859L11I(), iillil.m2859L11I()) && this.f2126il.equals(iillil.f2126il)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.zip.ZipEntry
    public int getMethod() {
        return this.f4615ILil;
    }

    @Override // java.util.zip.ZipEntry
    public String getName() {
        String str = this.f2123L11I;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry
    public long getSize() {
        return this.f4614I1I;
    }

    @Override // java.util.zip.ZipEntry
    public int hashCode() {
        return getName().hashCode();
    }

    public void iIi1(String str, byte[] bArr) {
        m2862lIlii(str);
    }

    public void iIlLiL(int i) {
        this.f4616Ilil = i;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m2860iILLL1() {
        return this.f2121IL;
    }

    @Override // java.util.zip.ZipEntry
    public boolean isDirectory() {
        return getName().endsWith("/");
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2861lIiI(long j) {
        this.f2125lLi1LL = j;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m2862lIlii(String str) {
        if (str != null && m2865il() == 0 && str.indexOf("/") == -1) {
            str = str.replace(StringUtils.WILDCARD_ESCAPE, '/');
        }
        this.f2123L11I = str;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2863llL1ii(int i) {
        this.f2121IL = i;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLL1 m2864lLi1LL() {
        return this.f2126il;
    }

    @Override // java.util.zip.ZipEntry
    public void setExtra(byte[] bArr) throws RuntimeException {
        try {
            ILL(IL.m2849IL(bArr, true, IL.IL1Iii.f4598ILil), true);
        } catch (ZipException e) {
            throw new RuntimeException("Error parsing extra fields for entry: " + getName() + " - " + e.getMessage(), e);
        }
    }

    @Override // java.util.zip.ZipEntry
    public void setMethod(int i) {
        if (i >= 0) {
            this.f4615ILil = i;
        } else {
            throw new IllegalArgumentException("ZIP compression method can not be negative: " + i);
        }
    }

    @Override // java.util.zip.ZipEntry
    public void setSize(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("invalid entry size");
        }
        this.f4614I1I = j;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public int m2865il() {
        return this.f4616Ilil;
    }

    public iIlLiL() {
        this(BuildConfig.FLAVOR);
    }
}
