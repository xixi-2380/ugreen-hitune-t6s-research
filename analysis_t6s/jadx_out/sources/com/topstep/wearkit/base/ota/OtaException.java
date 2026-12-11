package com.topstep.wearkit.base.ota;

import N8.a;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u000b2\u00060\u0001j\u0002`\u0002:\u0001\fB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/topstep/wearkit/base/ota/OtaException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", AUserTrack.UTKEY_ERROR_CODE, "<init>", "(I)V", az.av, "I", "getErrorCode", "()I", "Companion", "N8/a", "sdk-base_release"}, k = 1, mv = {1, 8, 0})
public final class OtaException extends Exception {
    public static final a Companion = new a();
    public static final int ERROR_ABORT = 4;
    public static final int ERROR_DISCONNECT = 5;
    public static final int ERROR_FILE_EXCEPTION = 1;
    public static final int ERROR_FILE_FORMAT = 2;
    public static final int ERROR_LOW_BATTERY = 3;
    public static final int ERROR_UNKNOWN = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int errorCode;

    public OtaException(int i3) {
        super(B.b(i3, "errorCode="));
        this.errorCode = i3;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
