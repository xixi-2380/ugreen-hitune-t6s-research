package com.topstep.fitcloud.sdk.v2.ota;

import com.quick.qt.analytics.pro.az;
import com.topstep.fitcloud.sdk.exception.FcException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/ota/FcOtaAckException;", "Lcom/topstep/fitcloud/sdk/exception/FcException;", "Lcom/topstep/fitcloud/sdk/v2/ota/FcACKTypeInfo;", az.av, "Lcom/topstep/fitcloud/sdk/v2/ota/FcACKTypeInfo;", "getAckType", "()Lcom/topstep/fitcloud/sdk/v2/ota/FcACKTypeInfo;", "ackType", "<init>", "(Lcom/topstep/fitcloud/sdk/v2/ota/FcACKTypeInfo;)V", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class FcOtaAckException extends FcException {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final FcACKTypeInfo ackType;

    public FcOtaAckException(FcACKTypeInfo ackType) {
        h.g(ackType, "ackType");
        this.ackType = ackType;
    }

    public final FcACKTypeInfo getAckType() {
        return this.ackType;
    }
}
