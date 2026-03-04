package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.sun.mail.pop3.POP3Message;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: 丨il, reason: contains not printable characters */
    public static final PorterDuff.Mode f1660il = PorterDuff.Mode.SRC_IN;

    /* renamed from: ILil, reason: collision with root package name */
    public Object f4081ILil;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f4080IL1Iii = -1;

    /* renamed from: I1I, reason: collision with root package name */
    public byte[] f4079I1I = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Parcelable f1661IL = null;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4082Ilil = 0;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1665lLi1LL = 0;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public ColorStateList f1664iILLL1 = null;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public PorterDuff.Mode f1662IiL = f1660il;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f1663L11I = null;

    public static int ILil(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static String m2379IL(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m2380iILLL1(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? POP3Message.UNKNOWN : "BITMAP_MASKABLE" : "URI" : "DATA" : "RESOURCE" : "BITMAP";
    }

    public String I1I() {
        int i = this.f4080IL1Iii;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return m2379IL((Icon) this.f4081ILil);
        }
        if (i == 2) {
            return ((String) this.f4081ILil).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int IL1Iii() {
        int i = this.f4080IL1Iii;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return ILil((Icon) this.f4081ILil);
        }
        if (i == 2) {
            return this.f4082Ilil;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public void Ilil() {
        this.f1662IiL = PorterDuff.Mode.valueOf(this.f1663L11I);
        int i = this.f4080IL1Iii;
        if (i == -1) {
            Parcelable parcelable = this.f1661IL;
            if (parcelable == null) {
                throw new IllegalArgumentException("Invalid icon");
            }
            this.f4081ILil = parcelable;
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.f4081ILil = this.f4079I1I;
                    return;
                } else if (i != 4) {
                    if (i != 5) {
                        return;
                    }
                }
            }
            this.f4081ILil = new String(this.f4079I1I, Charset.forName("UTF-16"));
            return;
        }
        Parcelable parcelable2 = this.f1661IL;
        if (parcelable2 != null) {
            this.f4081ILil = parcelable2;
            return;
        }
        byte[] bArr = this.f4079I1I;
        this.f4081ILil = bArr;
        this.f4080IL1Iii = 3;
        this.f4082Ilil = 0;
        this.f1665lLi1LL = bArr.length;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2381lLi1LL(boolean z) {
        this.f1663L11I = this.f1662IiL.name();
        int i = this.f4080IL1Iii;
        if (i == -1) {
            if (z) {
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            }
            this.f1661IL = (Parcelable) this.f4081ILil;
            return;
        }
        if (i != 1) {
            if (i == 2) {
                this.f4079I1I = ((String) this.f4081ILil).getBytes(Charset.forName("UTF-16"));
                return;
            }
            if (i == 3) {
                this.f4079I1I = (byte[]) this.f4081ILil;
                return;
            } else if (i == 4) {
                this.f4079I1I = this.f4081ILil.toString().getBytes(Charset.forName("UTF-16"));
                return;
            } else if (i != 5) {
                return;
            }
        }
        if (!z) {
            this.f1661IL = (Parcelable) this.f4081ILil;
            return;
        }
        Bitmap bitmap = (Bitmap) this.f4081ILil;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
        this.f4079I1I = byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r4 = this;
            int r0 = r4.f4080IL1Iii
            r1 = -1
            if (r0 != r1) goto Lc
            java.lang.Object r0 = r4.f4081ILil
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Icon(typ="
            r0.<init>(r1)
            int r1 = r4.f4080IL1Iii
            java.lang.String r1 = m2380iILLL1(r1)
            r0.append(r1)
            int r1 = r4.f4080IL1Iii
            r2 = 1
            if (r1 == r2) goto L7a
            r3 = 2
            if (r1 == r3) goto L52
            r2 = 3
            if (r1 == r2) goto L39
            r2 = 4
            if (r1 == r2) goto L2e
            r2 = 5
            if (r1 == r2) goto L7a
            goto L9a
        L2e:
            java.lang.String r1 = " uri="
            r0.append(r1)
            java.lang.Object r1 = r4.f4081ILil
            r0.append(r1)
            goto L9a
        L39:
            java.lang.String r1 = " len="
            r0.append(r1)
            int r1 = r4.f4082Ilil
            r0.append(r1)
            int r1 = r4.f1665lLi1LL
            if (r1 == 0) goto L9a
            java.lang.String r1 = " off="
            r0.append(r1)
            int r1 = r4.f1665lLi1LL
            r0.append(r1)
            goto L9a
        L52:
            java.lang.String r1 = " pkg="
            r0.append(r1)
            java.lang.String r1 = r4.I1I()
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r2 = 0
            int r3 = r4.IL1Iii()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1[r2] = r3
            java.lang.String r2 = "0x%08x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.append(r1)
            goto L9a
        L7a:
            java.lang.String r1 = " size="
            r0.append(r1)
            java.lang.Object r1 = r4.f4081ILil
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getWidth()
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            java.lang.Object r1 = r4.f4081ILil
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getHeight()
            r0.append(r1)
        L9a:
            android.content.res.ColorStateList r1 = r4.f1664iILLL1
            if (r1 == 0) goto La8
            java.lang.String r1 = " tint="
            r0.append(r1)
            android.content.res.ColorStateList r1 = r4.f1664iILLL1
            r0.append(r1)
        La8:
            android.graphics.PorterDuff$Mode r1 = r4.f1662IiL
            android.graphics.PorterDuff$Mode r2 = androidx.core.graphics.drawable.IconCompat.f1660il
            if (r1 == r2) goto Lb8
            java.lang.String r1 = " mode="
            r0.append(r1)
            android.graphics.PorterDuff$Mode r1 = r4.f1662IiL
            r0.append(r1)
        Lb8:
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.toString():java.lang.String");
    }
}
