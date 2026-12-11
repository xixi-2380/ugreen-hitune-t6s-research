package com.ugreen.care.domain.model;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import p022b9.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/ugreen/care/domain/model/EarphonesDeviceState;", "", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "b9/d", "Connecting", "Connected", "Disconnected", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum EarphonesDeviceState {
    Connecting(-1),
    Connected(1),
    Disconnected(0);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final d Companion = new d();

    EarphonesDeviceState(int i3) {
        this.value = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
