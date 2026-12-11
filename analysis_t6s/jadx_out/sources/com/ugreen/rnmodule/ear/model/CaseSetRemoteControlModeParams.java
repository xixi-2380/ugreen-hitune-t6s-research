package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/CaseSetRemoteControlModeParams;", "", RtspHeaders.Values.MODE, "", "<init>", "(I)V", "getMode", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CaseSetRemoteControlModeParams {
    private final int mode;

    public CaseSetRemoteControlModeParams(int i3) {
        this.mode = i3;
    }

    public static /* synthetic */ CaseSetRemoteControlModeParams copy$default(CaseSetRemoteControlModeParams caseSetRemoteControlModeParams, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = caseSetRemoteControlModeParams.mode;
        }
        return caseSetRemoteControlModeParams.copy(i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    public final CaseSetRemoteControlModeParams copy(int mode) {
        return new CaseSetRemoteControlModeParams(mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CaseSetRemoteControlModeParams) && this.mode == ((CaseSetRemoteControlModeParams) other).mode;
    }

    public final int getMode() {
        return this.mode;
    }

    public int hashCode() {
        return Integer.hashCode(this.mode);
    }

    public String toString() {
        return d1.m(this.mode, "CaseSetRemoteControlModeParams(mode=", ")");
    }
}
