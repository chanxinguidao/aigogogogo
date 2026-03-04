package ILil.p020IiL.p027lLi1LL.I1I;

import ILil.p020IiL.p026lIiI.L11I;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;

/* compiled from: ResourcesCompat.java */
/* renamed from: ILil.I丨iL.l丨Li1LL.I1I.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public final class iILLL1 {

    /* compiled from: ResourcesCompat.java */
    /* renamed from: ILil.I丨iL.l丨Li1LL.I1I.iI丨LLL1$IL1Iii */
    public static abstract class IL1Iii {

        /* compiled from: ResourcesCompat.java */
        /* renamed from: ILil.I丨iL.l丨Li1LL.I1I.iI丨LLL1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0055IL1Iii implements Runnable {

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ Typeface f3320ILil;

            public RunnableC0055IL1Iii(Typeface typeface) {
                this.f3320ILil = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                IL1Iii.this.onFontRetrieved(this.f3320ILil);
            }
        }

        /* compiled from: ResourcesCompat.java */
        /* renamed from: ILil.I丨iL.l丨Li1LL.I1I.iI丨LLL1$IL1Iii$ILil */
        public class ILil implements Runnable {

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ int f3322ILil;

            public ILil(int i) {
                this.f3322ILil = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                IL1Iii.this.onFontRetrievalFailed(this.f3322ILil);
            }
        }

        public final void callbackFailAsync(int i, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new ILil(i));
        }

        public final void callbackSuccessAsync(Typeface typeface, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0055IL1Iii(typeface));
        }

        public abstract void onFontRetrievalFailed(int i);

        public abstract void onFontRetrieved(Typeface typeface);
    }

    public static Typeface I1I(Context context, int i, TypedValue typedValue, int i2, IL1Iii iL1Iii) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return Ilil(context, i, typedValue, i2, iL1Iii, null, true);
    }

    public static Drawable IL1Iii(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }

    public static Typeface ILil(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return Ilil(context, i, new TypedValue(), 0, null, null, false);
    }

    public static Typeface Ilil(Context context, int i, TypedValue typedValue, int i2, IL1Iii iL1Iii, Handler handler, boolean z) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceM1517lLi1LL = m1517lLi1LL(context, resources, typedValue, i, i2, iL1Iii, handler, z);
        if (typefaceM1517lLi1LL != null || iL1Iii != null) {
            return typefaceM1517lLi1LL;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1516IL(Context context, int i, IL1Iii iL1Iii, Handler handler) throws Resources.NotFoundException {
        L11I.m1492IL(iL1Iii);
        if (context.isRestricted()) {
            iL1Iii.callbackFailAsync(-4, handler);
        } else {
            Ilil(context, i, new TypedValue(), 0, iL1Iii, handler, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface m1517lLi1LL(android.content.Context r15, android.content.res.Resources r16, android.util.TypedValue r17, int r18, int r19, ILil.p020IiL.p027lLi1LL.I1I.iILLL1.IL1Iii r20, android.os.Handler r21, boolean r22) {
        /*
            r0 = r16
            r1 = r17
            r4 = r18
            r5 = r19
            r9 = r20
            r10 = r21
            java.lang.String r11 = "ResourcesCompat"
            java.lang.CharSequence r2 = r1.string
            if (r2 == 0) goto La7
            java.lang.String r12 = r2.toString()
            java.lang.String r1 = "res/"
            boolean r1 = r12.startsWith(r1)
            r13 = 0
            r14 = -3
            if (r1 != 0) goto L26
            if (r9 == 0) goto L25
            r9.callbackFailAsync(r14, r10)
        L25:
            return r13
        L26:
            android.graphics.Typeface r1 = ILil.p020IiL.p025iILLL1.I1I.m1444lLi1LL(r0, r4, r5)
            if (r1 == 0) goto L32
            if (r9 == 0) goto L31
            r9.callbackSuccessAsync(r1, r10)
        L31:
            return r1
        L32:
            java.lang.String r1 = r12.toLowerCase()     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            if (r1 == 0) goto L65
            android.content.res.XmlResourceParser r1 = r0.getXml(r4)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            ILil.I丨iL.l丨Li1LL.I1I.I1I$IL1Iii r2 = ILil.p020IiL.p027lLi1LL.I1I.I1I.ILil(r1, r0)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            if (r2 != 0) goto L53
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r11, r0)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            if (r9 == 0) goto L52
            r9.callbackFailAsync(r14, r10)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
        L52:
            return r13
        L53:
            r1 = r15
            r3 = r16
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            android.graphics.Typeface r0 = ILil.p020IiL.p025iILLL1.I1I.I1I(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            return r0
        L65:
            r1 = r15
            android.graphics.Typeface r0 = ILil.p020IiL.p025iILLL1.I1I.m1442IL(r15, r0, r4, r12, r5)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            if (r9 == 0) goto L75
            if (r0 == 0) goto L72
            r9.callbackSuccessAsync(r0, r10)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
            goto L75
        L72:
            r9.callbackFailAsync(r14, r10)     // Catch: java.io.IOException -> L76 org.xmlpull.v1.XmlPullParserException -> L8c
        L75:
            return r0
        L76:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to read xml resource "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r11, r1, r0)
            goto La1
        L8c:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to parse xml resource "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r11, r1, r0)
        La1:
            if (r9 == 0) goto La6
            r9.callbackFailAsync(r14, r10)
        La6:
            return r13
        La7:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Resource \""
            r3.append(r5)
            java.lang.String r0 = r0.getResourceName(r4)
            r3.append(r0)
            java.lang.String r0 = "\" ("
            r3.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r18)
            r3.append(r0)
            java.lang.String r0 = ") is not a Font: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p020IiL.p027lLi1LL.I1I.iILLL1.m1517lLi1LL(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, ILil.I丨iL.l丨Li1LL.I1I.iI丨LLL1$IL1Iii, android.os.Handler, boolean):android.graphics.Typeface");
    }
}
