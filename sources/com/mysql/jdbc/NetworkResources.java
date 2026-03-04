package com.mysql.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* loaded from: classes.dex */
public class NetworkResources {
    private final Socket mysqlConnection;
    private final InputStream mysqlInput;
    private final OutputStream mysqlOutput;

    public NetworkResources(Socket socket, InputStream inputStream, OutputStream outputStream) {
        this.mysqlConnection = socket;
        this.mysqlInput = inputStream;
        this.mysqlOutput = outputStream;
    }

    public final void forceClose() throws IOException {
        Socket socket;
        Socket socket2;
        boolean zIsClosed;
        boolean zIsOutputShutdown;
        boolean zIsClosed2;
        boolean zIsInputShutdown;
        try {
            try {
                InputStream inputStream = this.mysqlInput;
                if (inputStream != null) {
                    inputStream.close();
                }
                if (socket != null) {
                    if (!zIsClosed2) {
                        if (!zIsInputShutdown) {
                            this.mysqlConnection.shutdownInput();
                        }
                    }
                }
            } finally {
                socket = this.mysqlConnection;
                if (socket != null && !socket.isClosed() && !this.mysqlConnection.isInputShutdown()) {
                    try {
                        this.mysqlConnection.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                    }
                }
            }
        } catch (IOException | UnsupportedOperationException unused2) {
        }
        try {
            try {
                OutputStream outputStream = this.mysqlOutput;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (socket2 != null) {
                    if (!zIsClosed) {
                        if (!zIsOutputShutdown) {
                            this.mysqlConnection.shutdownOutput();
                        }
                    }
                }
            } finally {
                socket2 = this.mysqlConnection;
                if (socket2 != null && !socket2.isClosed() && !this.mysqlConnection.isOutputShutdown()) {
                    try {
                        this.mysqlConnection.shutdownOutput();
                    } catch (UnsupportedOperationException unused3) {
                    }
                }
            }
        } catch (IOException | UnsupportedOperationException unused4) {
        }
        try {
            Socket socket3 = this.mysqlConnection;
            if (socket3 != null) {
                socket3.close();
            }
        } catch (IOException unused5) {
        }
    }
}
