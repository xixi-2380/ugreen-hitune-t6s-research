package com.topstep.fitcloud.sdk.exception;

import L8.j;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import p021b8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\n\u0018\u0000 \u000b2\u00020\u00012\u00020\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/topstep/fitcloud/sdk/exception/FcAuthException;", "Lcom/topstep/fitcloud/sdk/exception/FcException;", "LL8/j;", "", "reason", "<init>", "(B)V", az.av, "B", "getReason", "()B", "Companion", "b8/a", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class FcAuthException extends FcException implements j {
    public static final a Companion = new a();
    public static final byte REASON_BIND_CANCEL = 2;
    public static final byte REASON_BIND_TIMEOUT = 3;
    public static final byte REASON_FAILED = 1;
    public static final byte REASON_SHOULD_RESET = 5;
    public static final byte REASON_UNKNOWN = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final byte reason;

    public FcAuthException(byte b10) {
        this.reason = b10;
    }

    public final byte getReason() {
        return this.reason;
    }
}
