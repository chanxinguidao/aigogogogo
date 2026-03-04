package com.sun.mail.imap.protocol;

import com.sun.mail.iap.ParsingException;
import com.sun.mail.iap.Protocol;
import com.sun.mail.iap.ProtocolException;
import java.io.IOException;
import java.util.Vector;

/* loaded from: classes.dex */
public class FetchResponse extends IMAPResponse {
    private static final char[] HEADER = {'.', 'H', 'E', 'A', 'D', 'E', 'R'};
    private static final char[] TEXT = {'.', 'T', 'E', 'X', 'T'};
    private Item[] items;

    public FetchResponse(Protocol protocol) throws ProtocolException, IOException {
        super(protocol);
        parse();
    }

    private boolean match(char[] cArr) {
        int length = cArr.length;
        int i = this.index;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + 1;
            int i4 = i2 + 1;
            if (Character.toUpperCase((char) this.buffer[i]) != cArr[i2]) {
                return false;
            }
            i2 = i4;
            i = i3;
        }
        return true;
    }

    private void parse() throws ParsingException {
        byte[] bArr;
        int i;
        skipSpaces();
        if (this.buffer[this.index] != 40) {
            throw new ParsingException("error in FETCH parsing, missing '(' at index " + this.index);
        }
        Vector vector = new Vector();
        Object bodystructure = null;
        do {
            int i2 = this.index + 1;
            this.index = i2;
            if (i2 >= this.size) {
                throw new ParsingException("error in FETCH parsing, ran off end of buffer, size " + this.size);
            }
            byte b = this.buffer[i2];
            if (b == 66) {
                char[] cArr = BODY.name;
                if (match(cArr)) {
                    byte[] bArr2 = this.buffer;
                    int i3 = this.index;
                    if (bArr2[i3 + 4] == 91) {
                        this.index = i3 + cArr.length;
                        bodystructure = new BODY(this);
                    } else {
                        char[] cArr2 = BODYSTRUCTURE.name;
                        if (match(cArr2)) {
                            this.index += cArr2.length;
                        } else {
                            this.index += cArr.length;
                        }
                        bodystructure = new BODYSTRUCTURE(this);
                    }
                }
            } else if (b == 73) {
                char[] cArr3 = INTERNALDATE.name;
                if (match(cArr3)) {
                    this.index += cArr3.length;
                    bodystructure = new INTERNALDATE(this);
                }
            } else if (b == 82) {
                char[] cArr4 = RFC822SIZE.name;
                if (match(cArr4)) {
                    this.index += cArr4.length;
                    bodystructure = new RFC822SIZE(this);
                } else {
                    char[] cArr5 = RFC822DATA.name;
                    if (match(cArr5)) {
                        this.index += cArr5.length;
                        char[] cArr6 = HEADER;
                        if (match(cArr6)) {
                            this.index += cArr6.length;
                        } else {
                            char[] cArr7 = TEXT;
                            if (match(cArr7)) {
                                this.index += cArr7.length;
                            }
                        }
                        bodystructure = new RFC822DATA(this);
                    }
                }
            } else if (b == 85) {
                char[] cArr8 = UID.name;
                if (match(cArr8)) {
                    this.index += cArr8.length;
                    bodystructure = new UID(this);
                }
            } else if (b == 69) {
                char[] cArr9 = ENVELOPE.name;
                if (match(cArr9)) {
                    this.index += cArr9.length;
                    bodystructure = new ENVELOPE(this);
                }
            } else if (b == 70) {
                char[] cArr10 = FLAGS.name;
                if (match(cArr10)) {
                    this.index += cArr10.length;
                    bodystructure = new FLAGS(this);
                }
            }
            if (bodystructure != null) {
                vector.addElement(bodystructure);
            }
            bArr = this.buffer;
            i = this.index;
        } while (bArr[i] != 41);
        this.index = i + 1;
        Item[] itemArr = new Item[vector.size()];
        this.items = itemArr;
        vector.copyInto(itemArr);
    }

    public Item getItem(int i) {
        return this.items[i];
    }

    public int getItemCount() {
        return this.items.length;
    }

    public Item getItem(Class cls) {
        int i = 0;
        while (true) {
            Item[] itemArr = this.items;
            if (i >= itemArr.length) {
                return null;
            }
            if (cls.isInstance(itemArr[i])) {
                return this.items[i];
            }
            i++;
        }
    }

    public FetchResponse(IMAPResponse iMAPResponse) throws ProtocolException, IOException {
        super(iMAPResponse);
        parse();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x003a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.sun.mail.imap.protocol.Item getItem(com.sun.mail.iap.Response[] r7, int r8, java.lang.Class r9) {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            r1 = 0
            r2 = 0
        L6:
            int r3 = r7.length
            if (r2 < r3) goto La
            return r0
        La:
            r3 = r7[r2]
            if (r3 == 0) goto L3a
            r3 = r7[r2]
            boolean r3 = r3 instanceof com.sun.mail.imap.protocol.FetchResponse
            if (r3 == 0) goto L3a
            r3 = r7[r2]
            com.sun.mail.imap.protocol.FetchResponse r3 = (com.sun.mail.imap.protocol.FetchResponse) r3
            int r3 = r3.getNumber()
            if (r3 == r8) goto L1f
            goto L3a
        L1f:
            r3 = r7[r2]
            com.sun.mail.imap.protocol.FetchResponse r3 = (com.sun.mail.imap.protocol.FetchResponse) r3
            r4 = 0
        L24:
            com.sun.mail.imap.protocol.Item[] r5 = r3.items
            int r6 = r5.length
            if (r4 < r6) goto L2a
            goto L3a
        L2a:
            r5 = r5[r4]
            boolean r5 = r9.isInstance(r5)
            if (r5 == 0) goto L37
            com.sun.mail.imap.protocol.Item[] r7 = r3.items
            r7 = r7[r4]
            return r7
        L37:
            int r4 = r4 + 1
            goto L24
        L3a:
            int r2 = r2 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.imap.protocol.FetchResponse.getItem(com.sun.mail.iap.Response[], int, java.lang.Class):com.sun.mail.imap.protocol.Item");
    }
}
