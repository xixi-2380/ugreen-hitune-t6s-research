package com.topstep.fitcloud.sdk.exception;

import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import p021b8.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/topstep/fitcloud/sdk/exception/FcTemperatureRealTimeException;", "Lcom/topstep/fitcloud/sdk/exception/FcException;", "", "reason", "<init>", "(I)V", az.av, "I", "getReason", "()I", "Companion", "b8/f", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class FcTemperatureRealTimeException extends FcException {
    public static final f Companion = new f();
    public static final int REASON_HYPERTHERMIA = 3;
    public static final int REASON_HYPOTHERMIA = 4;
    public static final int REASON_NOT_WORN = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int reason;

    public FcTemperatureRealTimeException(int i3) {
        this.reason = i3;
    }

    public final int getReason() {
        return this.reason;
    }
}
