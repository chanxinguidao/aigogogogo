package I1I.Ilil.IL1Iii.I1I;

import android.util.Log;
import com.google.android.flexbox.BuildConfig;
import com.nx.assist.lua.LuaNative;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: LuaInvocationHandler.java */
/* loaded from: classes.dex */
public class IL1Iii implements InvocationHandler {

    /* renamed from: I1I, reason: collision with root package name */
    public int f2540I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ILil f2541IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public long f2542ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public String f179IL;

    public IL1Iii(ILil iLil, String str) {
        this.f179IL = BuildConfig.FLAVOR;
        this.f2541IL1Iii = iLil;
        this.f2542ILil = LuaNative.newthread(iLil.f2544ILil);
        this.f2540I1I = LuaNative.Lref(iLil.f2544ILil, LuaNative.LUA_REGISTRYINDEX);
        iLil.f2544ILil = this.f2542ILil;
        this.f179IL = str;
        LuaNative.addInvokeHandleRef(this);
    }

    public void IL1Iii() {
        synchronized (this) {
            ILil iLil = this.f2541IL1Iii;
            if (iLil != null) {
                iLil.finalize();
                this.f2541IL1Iii = null;
                LuaNative.LunRef(this.f2542ILil, LuaNative.LUA_REGISTRYINDEX, this.f2540I1I);
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Exception {
        Object objConvertLuaNumber;
        synchronized (this) {
            if (this.f2541IL1Iii == null) {
                return null;
            }
            String name = method.getName();
            if (name.compareTo(I1I.IL1Iii.IL1Iii(new byte[]{11, 84, 68, 95, 119, 87, 7, 80}, I1I.IL1Iii.IL1Iii(new byte[]{81, 4, 86, 7, 4, 90}, I1I.IL1Iii.IL1Iii(new byte[]{3, 84, 89, 85, 1, 84}, "1e8e16")))) == 0) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if (name.compareTo(I1I.IL1Iii.IL1Iii(new byte[]{76, 87, 102, 68, 16, 13, 86, 95}, I1I.IL1Iii.IL1Iii(new byte[]{12, 94, 86, 7, 7, 82}, I1I.IL1Iii.IL1Iii(new byte[]{7, 4, 6, 86, 7, 7}, "3beab1")))) == 0) {
                return this.f179IL + I1I.IL1Iii.IL1Iii(new byte[]{36}, I1I.IL1Iii.IL1Iii(new byte[]{83, 0, 83, 84, 86, 83}, I1I.IL1Iii.IL1Iii(new byte[]{81, 84, 6, 80, 3, 15}, "f74539"))) + System.identityHashCode(obj);
            }
            ILil iLilM414lLi1LL = this.f2541IL1Iii.m414lLi1LL(name);
            if (iLilM414lLi1LL.m405ILl()) {
                return null;
            }
            Object objIL1Iii = null;
            Class<?> returnType = method.getReturnType();
            try {
            } catch (Exception e) {
                Log.i(I1I.IL1Iii.IL1Iii(new byte[]{44, 58}, I1I.IL1Iii.IL1Iii(new byte[]{87, 4, 86, 80, 80, 83}, I1I.IL1Iii.IL1Iii(new byte[]{83, 0, 83, 86, 4, 6}, "ff50ee"))), name + " " + e.getMessage());
            }
            if (!returnType.equals(Void.class) && !returnType.equals(Void.TYPE)) {
                objIL1Iii = iLilM414lLi1LL.IL1Iii(objArr);
                if (objIL1Iii != null && (objIL1Iii instanceof Double)) {
                    objConvertLuaNumber = LuaNative.convertLuaNumber((Double) objIL1Iii, returnType);
                }
                iLilM414lLi1LL.finalize();
                if (objConvertLuaNumber == null || !(returnType.equals(Boolean.TYPE) || returnType.equals(Boolean.class))) {
                    return objConvertLuaNumber;
                }
                return Boolean.FALSE;
            }
            iLilM414lLi1LL.IL1Iii(objArr);
            objConvertLuaNumber = objIL1Iii;
            iLilM414lLi1LL.finalize();
            if (objConvertLuaNumber == null) {
            }
            return objConvertLuaNumber;
        }
    }
}
