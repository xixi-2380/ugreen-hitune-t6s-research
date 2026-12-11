package io.netty.channel.unix;

import D0.c;
import io.netty.util.internal.EmptyArrays;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Errors {
    public static final int ERRNO_ENOENT_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoENOENT();
    public static final int ERRNO_ENOTCONN_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoENOTCONN();
    public static final int ERRNO_EBADF_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEBADF();
    public static final int ERRNO_EPIPE_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEPIPE();
    public static final int ERRNO_ECONNRESET_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoECONNRESET();
    public static final int ERRNO_EAGAIN_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEAGAIN();
    public static final int ERRNO_EWOULDBLOCK_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEWOULDBLOCK();
    public static final int ERRNO_EINPROGRESS_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEINPROGRESS();
    public static final int ERROR_ECONNREFUSED_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorECONNREFUSED();
    public static final int ERROR_EISCONN_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorEISCONN();
    public static final int ERROR_EALREADY_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorEALREADY();
    public static final int ERROR_ENETUNREACH_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorENETUNREACH();
    private static final String[] ERRORS = new String[512];

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class NativeConnectException extends ConnectException {
        private static final long serialVersionUID = -5532328671712318161L;
        private final int expectedErr;

        /* JADX WARN: Illegal instructions before constructor call */
        public NativeConnectException(String str, int i3) {
            StringBuilder sbR = c.r(str, "(..) failed: ");
            sbR.append(Errors.ERRORS[-i3]);
            super(sbR.toString());
            this.expectedErr = i3;
        }

        public int expectedErr() {
            return this.expectedErr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class NativeIoException extends IOException {
        private static final long serialVersionUID = 8222160204268655526L;
        private final int expectedErr;

        /* JADX WARN: Illegal instructions before constructor call */
        public NativeIoException(String str, int i3) {
            StringBuilder sbR = c.r(str, "(..) failed: ");
            sbR.append(Errors.ERRORS[-i3]);
            super(sbR.toString());
            this.expectedErr = i3;
        }

        public int expectedErr() {
            return this.expectedErr;
        }
    }

    static {
        int i3 = 0;
        while (true) {
            String[] strArr = ERRORS;
            if (i3 >= strArr.length) {
                return;
            }
            strArr[i3] = ErrorsStaticallyReferencedJniMethods.strError(i3);
            i3++;
        }
    }

    private Errors() {
    }

    public static int ioResult(String str, int i3, NativeIoException nativeIoException, ClosedChannelException closedChannelException) throws IOException {
        if (i3 == ERRNO_EAGAIN_NEGATIVE || i3 == ERRNO_EWOULDBLOCK_NEGATIVE) {
            return 0;
        }
        if (i3 == nativeIoException.expectedErr()) {
            throw nativeIoException;
        }
        if (i3 == ERRNO_EBADF_NEGATIVE) {
            throw closedChannelException;
        }
        if (i3 == ERRNO_ENOTCONN_NEGATIVE) {
            throw new NotYetConnectedException();
        }
        if (i3 == ERRNO_ENOENT_NEGATIVE) {
            throw new FileNotFoundException();
        }
        throw newIOException(str, i3);
    }

    public static NativeIoException newConnectionResetException(String str, int i3) {
        NativeIoException nativeIoExceptionNewIOException = newIOException(str, i3);
        nativeIoExceptionNewIOException.setStackTrace(EmptyArrays.EMPTY_STACK_TRACE);
        return nativeIoExceptionNewIOException;
    }

    public static NativeIoException newIOException(String str, int i3) {
        return new NativeIoException(str, i3);
    }

    public static void throwConnectException(String str, NativeConnectException nativeConnectException, int i3) throws IOException {
        if (i3 == nativeConnectException.expectedErr()) {
            throw nativeConnectException;
        }
        if (i3 == ERROR_EALREADY_NEGATIVE) {
            throw new ConnectionPendingException();
        }
        if (i3 == ERROR_ENETUNREACH_NEGATIVE) {
            throw new NoRouteToHostException();
        }
        if (i3 == ERROR_EISCONN_NEGATIVE) {
            throw new AlreadyConnectedException();
        }
        if (i3 == ERRNO_ENOENT_NEGATIVE) {
            throw new FileNotFoundException();
        }
        StringBuilder sbR = c.r(str, "(..) failed: ");
        sbR.append(ERRORS[-i3]);
        throw new ConnectException(sbR.toString());
    }
}
