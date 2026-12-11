package com.topstep.fitcloud.sdk.v2.model.config;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"com/topstep/fitcloud/sdk/v2/model/config/FcIsolateMonitorConfig$Type", "", "Lcom/topstep/fitcloud/sdk/v2/model/config/FcIsolateMonitorConfig$Type;", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;IB)V", az.av, "B", "getValue", "()B", "HEART_RATE", "BLOOD_OXYGEN", "BLOOD_PRESSURE", "TEMPERATURE", "PRESSURE", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcIsolateMonitorConfig$Type {
    HEART_RATE((byte) -1),
    BLOOD_OXYGEN((byte) -2),
    BLOOD_PRESSURE((byte) -3),
    TEMPERATURE((byte) -4),
    PRESSURE((byte) -5);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final byte value;

    FcIsolateMonitorConfig$Type(byte b10) {
        this.value = b10;
    }

    public final byte getValue() {
        return this.value;
    }
}
