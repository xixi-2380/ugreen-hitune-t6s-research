package com.topstep.fitcloud.sdk.exception;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import p021b8.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/topstep/fitcloud/sdk/exception/FcGpsHotStartException;", "Lcom/topstep/fitcloud/sdk/exception/FcException;", "", AUserTrack.UTKEY_ERROR_CODE, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", az.av, "I", "getErrorCode", "()I", "Companion", "b8/d", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class FcGpsHotStartException extends FcException {
    public static final d Companion = new d();
    public static final int ERROR_DISCONNECTED = 0;
    public static final int ERROR_EPO_FILE = 7;
    public static final int ERROR_NOT_NECESSARY = 3;
    public static final int ERROR_NOT_READY = 4;
    public static final int ERROR_NOT_SUPPORT = 2;
    public static final int ERROR_NO_EPO_INFO = 6;
    public static final int ERROR_REFRESH_FAIL = 8;
    public static final int ERROR_REFRESH_TIMEOUT = 9;
    public static final int ERROR_UPDATING = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int errorCode;

    public FcGpsHotStartException(int i3) {
        this.errorCode = i3;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "errorCode:" + this.errorCode;
    }
}
