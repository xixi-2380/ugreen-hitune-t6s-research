package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/RemoteControlModeData;", "", "", RtspHeaders.Values.MODE, "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/ugreen/rnmodule/ear/model/RemoteControlModeData;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMode", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteControlModeData {
    private final int mode;

    public RemoteControlModeData(int i3) {
        this.mode = i3;
    }

    public static /* synthetic */ RemoteControlModeData copy$default(RemoteControlModeData remoteControlModeData, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = remoteControlModeData.mode;
        }
        return remoteControlModeData.copy(i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    public final RemoteControlModeData copy(int mode) {
        return new RemoteControlModeData(mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RemoteControlModeData) && this.mode == ((RemoteControlModeData) other).mode;
    }

    public final int getMode() {
        return this.mode;
    }

    public int hashCode() {
        return Integer.hashCode(this.mode);
    }

    public String toString() {
        return d1.m(this.mode, "RemoteControlModeData(mode=", ")");
    }
}
