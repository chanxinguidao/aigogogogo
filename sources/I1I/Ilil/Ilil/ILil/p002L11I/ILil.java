package I1I.Ilil.Ilil.ILil.p002L11I;

/* compiled from: ScriptInterruptedException.java */
/* loaded from: classes.dex */
public class ILil extends IL1Iii {
    public ILil() {
    }

    public static boolean causedByInterrupted(Throwable th) {
        while (th != null) {
            if ((th instanceof ILil) || (th instanceof InterruptedException)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public ILil(Throwable th) {
        super(th);
    }
}
