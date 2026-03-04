package javax.mail.internet;

import com.sun.mail.util.ASCIIUtility;
import com.sun.mail.util.LineOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.activation.DataSource;
import javax.mail.BodyPart;
import javax.mail.MessageAware;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.MultipartDataSource;

/* loaded from: classes.dex */
public class MimeMultipart extends Multipart {
    private static boolean bmparse = true;
    private static boolean ignoreMissingBoundaryParameter = true;
    private static boolean ignoreMissingEndBoundary = true;
    private boolean complete;
    public DataSource ds;
    public boolean parsed;
    private String preamble;

    static {
        try {
            String property = System.getProperty("mail.mime.multipart.ignoremissingendboundary");
            boolean z = false;
            ignoreMissingEndBoundary = property == null || !property.equalsIgnoreCase("false");
            String property2 = System.getProperty("mail.mime.multipart.ignoremissingboundaryparameter");
            ignoreMissingBoundaryParameter = property2 == null || !property2.equalsIgnoreCase("false");
            String property3 = System.getProperty("mail.mime.multipart.bmparse");
            if (property3 == null || !property3.equalsIgnoreCase("false")) {
                z = true;
            }
            bmparse = z;
        } catch (SecurityException unused) {
        }
    }

    public MimeMultipart() {
        this("mixed");
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x01c1, code lost:
    
        r7 = r17;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0178 A[Catch: all -> 0x032f, IOException -> 0x0331, TryCatch #2 {IOException -> 0x0331, blocks: (B:27:0x004f, B:28:0x0056, B:48:0x0093, B:49:0x0099, B:51:0x00a5, B:53:0x00aa, B:57:0x00b9, B:58:0x00bd, B:60:0x00c3, B:63:0x00cb, B:65:0x00cf, B:70:0x00d8, B:71:0x00df, B:74:0x00ec, B:77:0x00f4, B:79:0x0101, B:80:0x0108, B:82:0x0115, B:85:0x011b, B:86:0x011f, B:138:0x01c5, B:148:0x01f7, B:139:0x01d4, B:141:0x01dc, B:143:0x01e5, B:146:0x01eb, B:147:0x01ef, B:87:0x012e, B:88:0x0135, B:97:0x014b, B:106:0x015d, B:153:0x0224, B:158:0x023b, B:159:0x0241, B:161:0x024c, B:162:0x0259, B:166:0x0265, B:168:0x026b, B:116:0x0178, B:118:0x0189, B:120:0x0191, B:122:0x0199, B:133:0x01b4, B:135:0x01be, B:151:0x0212, B:92:0x013d, B:170:0x0284, B:78:0x00fc, B:171:0x0291, B:172:0x0298, B:73:0x00e4, B:173:0x0299, B:181:0x02bc, B:177:0x02a8, B:178:0x02ad, B:180:0x02b5, B:182:0x02cd, B:183:0x02e8, B:184:0x02ef, B:31:0x0063, B:37:0x0073, B:39:0x007b, B:185:0x02f0, B:188:0x02f8, B:193:0x0306, B:194:0x0312, B:43:0x0086, B:34:0x006b), top: B:218:0x004f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0191 A[Catch: all -> 0x032f, IOException -> 0x0331, TryCatch #2 {IOException -> 0x0331, blocks: (B:27:0x004f, B:28:0x0056, B:48:0x0093, B:49:0x0099, B:51:0x00a5, B:53:0x00aa, B:57:0x00b9, B:58:0x00bd, B:60:0x00c3, B:63:0x00cb, B:65:0x00cf, B:70:0x00d8, B:71:0x00df, B:74:0x00ec, B:77:0x00f4, B:79:0x0101, B:80:0x0108, B:82:0x0115, B:85:0x011b, B:86:0x011f, B:138:0x01c5, B:148:0x01f7, B:139:0x01d4, B:141:0x01dc, B:143:0x01e5, B:146:0x01eb, B:147:0x01ef, B:87:0x012e, B:88:0x0135, B:97:0x014b, B:106:0x015d, B:153:0x0224, B:158:0x023b, B:159:0x0241, B:161:0x024c, B:162:0x0259, B:166:0x0265, B:168:0x026b, B:116:0x0178, B:118:0x0189, B:120:0x0191, B:122:0x0199, B:133:0x01b4, B:135:0x01be, B:151:0x0212, B:92:0x013d, B:170:0x0284, B:78:0x00fc, B:171:0x0291, B:172:0x0298, B:73:0x00e4, B:173:0x0299, B:181:0x02bc, B:177:0x02a8, B:178:0x02ad, B:180:0x02b5, B:182:0x02cd, B:183:0x02e8, B:184:0x02ef, B:31:0x0063, B:37:0x0073, B:39:0x007b, B:185:0x02f0, B:188:0x02f8, B:193:0x0306, B:194:0x0312, B:43:0x0086, B:34:0x006b), top: B:218:0x004f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x01af A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void parsebm() throws javax.mail.MessagingException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.MimeMultipart.parsebm():void");
    }

    private static int readFully(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i2 > 0) {
            int i4 = inputStream.read(bArr, i, i2);
            if (i4 <= 0) {
                break;
            }
            i += i4;
            i3 += i4;
            i2 -= i4;
        }
        if (i3 > 0) {
            return i3;
        }
        return -1;
    }

    private void skipFully(InputStream inputStream, long j) throws IOException {
        while (j > 0) {
            long jSkip = inputStream.skip(j);
            if (jSkip <= 0) {
                throw new EOFException("can't skip");
            }
            j -= jSkip;
        }
    }

    @Override // javax.mail.Multipart
    public synchronized void addBodyPart(BodyPart bodyPart) throws MessagingException {
        parse();
        super.addBodyPart(bodyPart);
    }

    public InternetHeaders createInternetHeaders(InputStream inputStream) throws MessagingException {
        return new InternetHeaders(inputStream);
    }

    public MimeBodyPart createMimeBodyPart(InternetHeaders internetHeaders, byte[] bArr) throws MessagingException {
        return new MimeBodyPart(internetHeaders, bArr);
    }

    @Override // javax.mail.Multipart
    public synchronized BodyPart getBodyPart(int i) throws MessagingException {
        parse();
        return super.getBodyPart(i);
    }

    @Override // javax.mail.Multipart
    public synchronized int getCount() throws MessagingException {
        parse();
        return super.getCount();
    }

    public synchronized String getPreamble() throws MessagingException {
        parse();
        return this.preamble;
    }

    public synchronized boolean isComplete() throws MessagingException {
        parse();
        return this.complete;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x022c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0186 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void parse() throws javax.mail.MessagingException {
        /*
            Method dump skipped, instructions count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.MimeMultipart.parse():void");
    }

    @Override // javax.mail.Multipart
    public boolean removeBodyPart(BodyPart bodyPart) throws MessagingException {
        parse();
        return super.removeBodyPart(bodyPart);
    }

    public synchronized void setPreamble(String str) throws MessagingException {
        this.preamble = str;
    }

    public synchronized void setSubType(String str) throws MessagingException {
        ContentType contentType = new ContentType(this.contentType);
        contentType.setSubType(str);
        this.contentType = contentType.toString();
    }

    public void updateHeaders() throws MessagingException {
        for (int i = 0; i < this.parts.size(); i++) {
            ((MimeBodyPart) this.parts.elementAt(i)).updateHeaders();
        }
    }

    @Override // javax.mail.Multipart
    public synchronized void writeTo(OutputStream outputStream) throws MessagingException, IOException {
        parse();
        String str = "--" + new ContentType(this.contentType).getParameter("boundary");
        LineOutputStream lineOutputStream = new LineOutputStream(outputStream);
        String str2 = this.preamble;
        if (str2 != null) {
            byte[] bytes = ASCIIUtility.getBytes(str2);
            lineOutputStream.write(bytes);
            if (bytes.length > 0 && bytes[bytes.length - 1] != 13 && bytes[bytes.length - 1] != 10) {
                lineOutputStream.writeln();
            }
        }
        for (int i = 0; i < this.parts.size(); i++) {
            lineOutputStream.writeln(str);
            ((MimeBodyPart) this.parts.elementAt(i)).writeTo(outputStream);
            lineOutputStream.writeln();
        }
        lineOutputStream.writeln(String.valueOf(str) + "--");
    }

    public MimeMultipart(String str) {
        this.ds = null;
        this.parsed = true;
        this.complete = true;
        this.preamble = null;
        String uniqueBoundaryValue = UniqueValue.getUniqueBoundaryValue();
        ContentType contentType = new ContentType("multipart", str, null);
        contentType.setParameter("boundary", uniqueBoundaryValue);
        this.contentType = contentType.toString();
    }

    public MimeBodyPart createMimeBodyPart(InputStream inputStream) throws MessagingException {
        return new MimeBodyPart(inputStream);
    }

    public synchronized BodyPart getBodyPart(String str) throws MessagingException {
        parse();
        int count = getCount();
        for (int i = 0; i < count; i++) {
            MimeBodyPart mimeBodyPart = (MimeBodyPart) getBodyPart(i);
            String contentID = mimeBodyPart.getContentID();
            if (contentID != null && contentID.equals(str)) {
                return mimeBodyPart;
            }
        }
        return null;
    }

    @Override // javax.mail.Multipart
    public void removeBodyPart(int i) throws MessagingException {
        parse();
        super.removeBodyPart(i);
    }

    @Override // javax.mail.Multipart
    public synchronized void addBodyPart(BodyPart bodyPart, int i) throws MessagingException {
        parse();
        super.addBodyPart(bodyPart, i);
    }

    public MimeMultipart(DataSource dataSource) throws MessagingException {
        this.ds = null;
        this.parsed = true;
        this.complete = true;
        this.preamble = null;
        if (dataSource instanceof MessageAware) {
            setParent(((MessageAware) dataSource).getMessageContext().getPart());
        }
        if (dataSource instanceof MultipartDataSource) {
            setMultipartDataSource((MultipartDataSource) dataSource);
            return;
        }
        this.parsed = false;
        this.ds = dataSource;
        this.contentType = dataSource.getContentType();
    }
}
