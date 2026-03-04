package p043lLi1LL.I1I.p046Ll1;

import com.mysql.jdbc.MysqlErrorNumbers;
import p043lLi1LL.I1I.p047L11I.I1I;

/* compiled from: TextFrame.java */
/* loaded from: classes.dex */
public class ILL extends lLi1LL {
    public ILL() {
        super(I1I.TEXT);
    }

    @Override // p043lLi1LL.I1I.p046Ll1.lLi1LL, p043lLi1LL.I1I.p046Ll1.IiL
    /* renamed from: I丨iL, reason: contains not printable characters */
    public void mo2809IiL() throws p043lLi1LL.I1I.p050il.I1I {
        super.mo2809IiL();
        if (!p043lLi1LL.I1I.LlLI1.I1I.ILil(mo2812lLi1LL())) {
            throw new p043lLi1LL.I1I.p050il.I1I(MysqlErrorNumbers.ER_DB_CREATE_EXISTS, "Received text is no valid utf8 string!");
        }
    }
}
