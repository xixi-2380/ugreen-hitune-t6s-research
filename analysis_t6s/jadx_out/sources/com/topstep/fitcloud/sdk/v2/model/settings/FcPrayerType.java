package com.topstep.fitcloud.sdk.v2.model.settings;

import B8.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/model/settings/FcPrayerType;", "", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", az.av, "I", "getValue", "()I", "Companion", "B8/d", "TYPE_TOTAL", "TYPE_FAJR", "TYPE_DHUHR", "TYPE_ASR", "TYPE_MAGHRIB", "TYPE_ISHA", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcPrayerType {
    TYPE_TOTAL(0),
    TYPE_FAJR(1),
    TYPE_DHUHR(2),
    TYPE_ASR(3),
    TYPE_MAGHRIB(4),
    TYPE_ISHA(5);

    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int value;

    FcPrayerType(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }
}
