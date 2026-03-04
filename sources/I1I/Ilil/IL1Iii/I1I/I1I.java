package I1I.Ilil.IL1Iii.I1I;

import android.os.AsyncTask;
import com.nx.assist.lua.IOnMailResult;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

/* compiled from: MailManager.java */
/* loaded from: classes.dex */
public class I1I {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final String f2533IL1Iii = I1I.IL1Iii.IL1Iii(new byte[]{8, 2, 15, 88, 25, 71, 8, 23, 22, 26, 95, 91, 22, 23}, I1I.IL1Iii.IL1Iii(new byte[]{82, 87, 80, 87, 2, 12}, I1I.IL1Iii.IL1Iii(new byte[]{83, 80, 80, 86, 3, 9}, "ddf561")));

    /* renamed from: ILil, reason: collision with root package name */
    public static final String f2534ILil = I1I.IL1Iii.IL1Iii(new byte[]{92, 86, 81, 8, 24, 17, 92, 67, 72, 74, 87, 23, 69, 95}, I1I.IL1Iii.IL1Iii(new byte[]{84, 3, 10, 87, 82, 90}, I1I.IL1Iii.IL1Iii(new byte[]{7, 4, 4, 80, 80, 11}, "b06c43")));

    /* compiled from: MailManager.java */
    /* renamed from: I1I.Ilil.IL1Iii.I1I.I1I$I1I, reason: collision with other inner class name */
    public class AsyncTaskC0015I1I extends AsyncTask<Void, Void, Boolean> {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public MimeMessage f2535IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public IOnMailResult f2536ILil;

        public AsyncTaskC0015I1I(I1I i1i, MimeMessage mimeMessage, IOnMailResult iOnMailResult) {
            this.f2536ILil = null;
            this.f2535IL1Iii = mimeMessage;
            this.f2536ILil = iOnMailResult;
        }

        @Override // android.os.AsyncTask
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            try {
                Transport.send(this.f2535IL1Iii);
                IOnMailResult iOnMailResult = this.f2536ILil;
                if (iOnMailResult != null) {
                    iOnMailResult.onSuccess();
                }
                return Boolean.TRUE;
            } catch (MessagingException e) {
                e.printStackTrace();
                IOnMailResult iOnMailResult2 = this.f2536ILil;
                if (iOnMailResult2 != null) {
                    iOnMailResult2.onFailed(e.toString());
                }
                return Boolean.FALSE;
            }
        }
    }

    /* compiled from: MailManager.java */
    public class IL1Iii extends Authenticator {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f2537IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2538ILil;

        public IL1Iii(I1I i1i, String str, String str2) {
            this.f2537IL1Iii = str;
            this.f2538ILil = str2;
        }

        @Override // javax.mail.Authenticator
        public PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(this.f2537IL1Iii, this.f2538ILil);
        }
    }

    /* compiled from: MailManager.java */
    public static class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static I1I f2539IL1Iii = new I1I(null);
    }

    public /* synthetic */ I1I(IL1Iii iL1Iii) {
        this();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static I1I m402IL() {
        return ILil.f2539IL1Iii;
    }

    public final MimeMessage I1I(String str, String str2, String str3, String str4, boolean z, String str5, String str6) {
        Properties properties = System.getProperties();
        properties.put(f2533IL1Iii, str4);
        properties.put(f2534ILil, String.valueOf(z));
        MimeMessage mimeMessage = new MimeMessage(Session.getInstance(properties, new IL1Iii(this, str, str2)));
        try {
            mimeMessage.setFrom(new InternetAddress(str));
            mimeMessage.setRecipients(Message.RecipientType.TO, new InternetAddress[]{new InternetAddress(str3)});
            mimeMessage.setSubject(str5);
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            mimeBodyPart.setContent(str6, I1I.IL1Iii.IL1Iii(new byte[]{16, 82, 76, 76, 24, 9, 16, 90, 88, 3, 84, 9, 5, 69, 71, 93, 67, 92, 17, 67, 82, 0}, I1I.IL1Iii.IL1Iii(new byte[]{80, 82, 1, 11, 81, 88}, I1I.IL1Iii.IL1Iii(new byte[]{86, 86, 6, 5, 82, 14}, "b33647"))));
            MimeMultipart mimeMultipart = new MimeMultipart();
            mimeMultipart.addBodyPart(mimeBodyPart);
            mimeMessage.setContent(mimeMultipart);
            mimeMessage.setSentDate(new Date());
        } catch (MessagingException e) {
            e.printStackTrace();
        }
        return mimeMessage;
    }

    public final void IL1Iii(MimeMessage mimeMessage, String str) {
        try {
            Multipart multipart = (Multipart) mimeMessage.getContent();
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            mimeBodyPart.attachFile(str);
            multipart.addBodyPart(mimeBodyPart);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (MessagingException e2) {
            e2.printStackTrace();
        }
    }

    public final void ILil(MimeMessage mimeMessage, List<String> list) {
        try {
            Multipart multipart = (Multipart) mimeMessage.getContent();
            for (String str : list) {
                MimeBodyPart mimeBodyPart = new MimeBodyPart();
                mimeBodyPart.attachFile(str);
                multipart.addBodyPart(mimeBodyPart);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (MessagingException e2) {
            e2.printStackTrace();
        }
    }

    public void Ilil(String str, String str2, String str3, String str4, boolean z, String str5, String str6, IOnMailResult iOnMailResult) {
        new AsyncTaskC0015I1I(this, I1I(str, str2, str3, str4, z, str5, str6), iOnMailResult).execute(new Void[0]);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m403iILLL1(String str, String str2, String str3, String str4, boolean z, String str5, String str6, List<String> list, IOnMailResult iOnMailResult) {
        MimeMessage mimeMessageI1I = I1I(str, str2, str3, str4, z, str5, str6);
        ILil(mimeMessageI1I, list);
        new AsyncTaskC0015I1I(this, mimeMessageI1I, iOnMailResult).execute(new Void[0]);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m404lLi1LL(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, IOnMailResult iOnMailResult) {
        MimeMessage mimeMessageI1I = I1I(str, str2, str3, str4, z, str5, str6);
        IL1Iii(mimeMessageI1I, str7);
        new AsyncTaskC0015I1I(this, mimeMessageI1I, iOnMailResult).execute(new Void[0]);
    }

    public I1I() {
    }
}
