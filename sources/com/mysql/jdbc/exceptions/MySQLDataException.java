package com.mysql.jdbc.exceptions;

/* loaded from: classes.dex */
public class MySQLDataException extends MySQLNonTransientException {
    public static final long serialVersionUID = 4317904269797988676L;

    public MySQLDataException() {
    }

    public MySQLDataException(String str, String str2, int i) {
        super(str, str2, i);
    }

    public MySQLDataException(String str, String str2) {
        super(str, str2);
    }

    public MySQLDataException(String str) {
        super(str);
    }
}
