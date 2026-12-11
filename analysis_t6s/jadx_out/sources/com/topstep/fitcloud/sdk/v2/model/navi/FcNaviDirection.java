package com.topstep.fitcloud.sdk.v2.model.navi;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0005\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/model/navi/FcNaviDirection;", "", "", az.av, "B", "getValue", "()B", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;IB)V", "START", "GO_STRAIGHT", "TURN_RIGHT_AHEAD", "TURN_RIGHT", "TURN_RIGHT_REAR", "TURN_LEFT_REAR", "TURN_LEFT", "TURN_LEFT_AHEAD", "TURN_LEFT_AROUND", "TURN_RIGHT_AROUND", "ARRIVE", "STAIRS", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcNaviDirection {
    START((byte) 1),
    GO_STRAIGHT((byte) 2),
    TURN_RIGHT_AHEAD((byte) 3),
    TURN_RIGHT((byte) 4),
    TURN_RIGHT_REAR((byte) 5),
    TURN_LEFT_REAR((byte) 6),
    TURN_LEFT((byte) 7),
    TURN_LEFT_AHEAD((byte) 8),
    TURN_LEFT_AROUND((byte) 9),
    TURN_RIGHT_AROUND((byte) 10),
    ARRIVE((byte) 11),
    STAIRS((byte) 12);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final byte value;

    FcNaviDirection(byte b10) {
        this.value = b10;
    }

    public final byte getValue() {
        return this.value;
    }
}
