package p043lLi1LL.I1I.Lil;

import com.google.android.flexbox.BuildConfig;
import java.util.regex.Pattern;

/* compiled from: Protocol.java */
/* loaded from: classes.dex */
public class ILil implements IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f4553IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final Pattern f4552ILil = Pattern.compile(" ");

    /* renamed from: I1I, reason: collision with root package name */
    public static final Pattern f4551I1I = Pattern.compile(",");

    public ILil(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.f4553IL1Iii = str;
    }

    @Override // p043lLi1LL.I1I.Lil.IL1Iii
    public boolean I1I(String str) {
        for (String str2 : f4551I1I.split(f4552ILil.matcher(str).replaceAll(BuildConfig.FLAVOR))) {
            if (this.f4553IL1Iii.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // p043lLi1LL.I1I.Lil.IL1Iii
    public IL1Iii IL1Iii() {
        return new ILil(ILil());
    }

    @Override // p043lLi1LL.I1I.Lil.IL1Iii
    public String ILil() {
        return this.f4553IL1Iii;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ILil.class != obj.getClass()) {
            return false;
        }
        return this.f4553IL1Iii.equals(((ILil) obj).f4553IL1Iii);
    }

    public int hashCode() {
        return this.f4553IL1Iii.hashCode();
    }

    @Override // p043lLi1LL.I1I.Lil.IL1Iii
    public String toString() {
        return ILil();
    }
}
