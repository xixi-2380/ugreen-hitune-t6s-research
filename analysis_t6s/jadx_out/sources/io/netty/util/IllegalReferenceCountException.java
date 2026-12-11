package io.netty.util;

import D0.c;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class IllegalReferenceCountException extends IllegalStateException {
    private static final long serialVersionUID = -2507492394288153468L;

    public IllegalReferenceCountException() {
    }

    public IllegalReferenceCountException(int i3) {
        this(B.b(i3, "refCnt: "));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalReferenceCountException(int i3, int i10) {
        String strB;
        StringBuilder sbP = c.p(i3, "refCnt: ", ", ");
        if (i10 > 0) {
            strB = B.b(i10, "increment: ");
        } else {
            strB = "decrement: " + (-i10);
        }
        sbP.append(strB);
        this(sbP.toString());
    }

    public IllegalReferenceCountException(String str) {
        super(str);
    }

    public IllegalReferenceCountException(String str, Throwable th) {
        super(str, th);
    }

    public IllegalReferenceCountException(Throwable th) {
        super(th);
    }
}
