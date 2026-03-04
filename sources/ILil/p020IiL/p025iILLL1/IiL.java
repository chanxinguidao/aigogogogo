package ILil.p020IiL.p025iILLL1;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: TypefaceCompatApi28Impl.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL extends iILLL1 {
    @Override // ILil.p020IiL.p025iILLL1.iILLL1
    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Typeface mo1470Ll1(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f803iILLL1, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f804lIiI.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // ILil.p020IiL.p025iILLL1.iILLL1
    public Method llliI(Class cls) throws NoSuchMethodException, SecurityException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
