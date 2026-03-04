package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import java.io.IOException;

/* compiled from: FallbackZipEncoding.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL implements lIlii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f4626IL1Iii;

    public lLi1LL() {
        this.f4626IL1Iii = null;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.lIlii
    public String IL1Iii(byte[] bArr) throws IOException {
        return this.f4626IL1Iii == null ? new String(bArr) : new String(bArr, this.f4626IL1Iii);
    }

    public lLi1LL(String str) {
        this.f4626IL1Iii = str;
    }
}
