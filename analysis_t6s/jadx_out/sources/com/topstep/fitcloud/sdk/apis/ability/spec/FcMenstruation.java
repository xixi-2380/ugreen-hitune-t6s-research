package com.topstep.fitcloud.sdk.apis.ability.spec;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcMenstruation;", "", "", az.av, "I", "getValue", "()I", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", "MENSTRUAL_PERIOD", "OVULATION_PERIOD", "OVULATION", "MENSTRUAL_SAFELY", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcMenstruation {
    MENSTRUAL_PERIOD(1),
    OVULATION_PERIOD(2),
    OVULATION(3),
    MENSTRUAL_SAFELY(4);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int value;

    FcMenstruation(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }
}
