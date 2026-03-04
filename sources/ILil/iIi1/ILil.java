package ILil.iIi1;

import ILil.Ilil.Ll1;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.google.android.flexbox.BuildConfig;
import java.lang.reflect.Method;

/* compiled from: VersionedParcelParcel.java */
/* loaded from: classes.dex */
public class ILil extends IL1Iii {
    public int ILL;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Parcel f3432Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final SparseIntArray f871IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final String f872IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f873L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f874iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f875lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f876il;

    public ILil(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), BuildConfig.FLAVOR, new Ll1(), new Ll1(), new Ll1());
    }

    @Override // ILil.iIi1.IL1Iii
    public void I11L(int i) {
        IL1Iii();
        this.f873L11I = i;
        this.f871IL.put(i, this.f3432Ilil.dataPosition());
        mo1675LLlI1(0);
        mo1675LLlI1(i);
    }

    @Override // ILil.iIi1.IL1Iii
    public void IL1Iii() {
        int i = this.f873L11I;
        if (i >= 0) {
            int i2 = this.f871IL.get(i);
            int iDataPosition = this.f3432Ilil.dataPosition();
            this.f3432Ilil.setDataPosition(i2);
            this.f3432Ilil.writeInt(iDataPosition - i2);
            this.f3432Ilil.setDataPosition(iDataPosition);
        }
    }

    @Override // ILil.iIi1.IL1Iii
    public CharSequence ILL() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f3432Ilil);
    }

    @Override // ILil.iIi1.IL1Iii
    public IL1Iii ILil() {
        Parcel parcel = this.f3432Ilil;
        int iDataPosition = parcel.dataPosition();
        int i = this.f876il;
        if (i == this.f875lLi1LL) {
            i = this.f874iILLL1;
        }
        return new ILil(parcel, iDataPosition, i, this.f872IiL + "  ", this.f3430IL1Iii, this.f3431ILil, this.f3429I1I);
    }

    @Override // ILil.iIi1.IL1Iii
    public void LL1IL(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f3432Ilil, 0);
    }

    @Override // ILil.iIi1.IL1Iii
    public int Lil() {
        return this.f3432Ilil.readInt();
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: L丨1l */
    public void mo1659L1l(String str) {
        this.f3432Ilil.writeString(str);
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: L丨1丨1丨I */
    public byte[] mo1660L11I() {
        int i = this.f3432Ilil.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.f3432Ilil.readByteArray(bArr);
        return bArr;
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: L丨lLLL */
    public void mo1661LlLLL(byte[] bArr) {
        if (bArr == null) {
            this.f3432Ilil.writeInt(-1);
        } else {
            this.f3432Ilil.writeInt(bArr.length);
            this.f3432Ilil.writeByteArray(bArr);
        }
    }

    @Override // ILil.iIi1.IL1Iii
    public String iIi1() {
        return this.f3432Ilil.readString();
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: iI丨LLL1 */
    public boolean mo1662iILLL1() {
        return this.f3432Ilil.readInt() != 0;
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: lIi丨I */
    public boolean mo1665lIiI(int i) {
        while (this.f876il < this.f874iILLL1) {
            int i2 = this.ILL;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f3432Ilil.setDataPosition(this.f876il);
            int i3 = this.f3432Ilil.readInt();
            this.ILL = this.f3432Ilil.readInt();
            this.f876il += i3;
        }
        return this.ILL == i;
    }

    @Override // ILil.iIi1.IL1Iii
    public void llI(Parcelable parcelable) {
        this.f3432Ilil.writeParcelable(parcelable, 0);
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: ll丨L1ii */
    public <T extends Parcelable> T mo1668llL1ii() {
        return (T) this.f3432Ilil.readParcelable(ILil.class.getClassLoader());
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: 丨l丨 */
    public void mo1673l(boolean z) {
        this.f3432Ilil.writeInt(z ? 1 : 0);
    }

    @Override // ILil.iIi1.IL1Iii
    /* renamed from: 丨丨LLlI1 */
    public void mo1675LLlI1(int i) {
        this.f3432Ilil.writeInt(i);
    }

    public ILil(Parcel parcel, int i, int i2, String str, Ll1<String, Method> ll1, Ll1<String, Method> ll12, Ll1<String, Class> ll13) {
        super(ll1, ll12, ll13);
        this.f871IL = new SparseIntArray();
        this.f873L11I = -1;
        this.f876il = 0;
        this.ILL = -1;
        this.f3432Ilil = parcel;
        this.f875lLi1LL = i;
        this.f874iILLL1 = i2;
        this.f876il = i;
        this.f872IiL = str;
    }
}
