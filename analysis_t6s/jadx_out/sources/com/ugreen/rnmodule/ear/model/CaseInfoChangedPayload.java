package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.facebook.react.uimanager.ViewProps;
import com.quick.qt.analytics.pro.az;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/CaseInfoChangedPayload;", "", "", "wallpaperId", az.f24045Z, "", ViewProps.COLOR, "preset", RtspHeaders.Values.MODE, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "()I", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)Lcom/ugreen/rnmodule/ear/model/CaseInfoChangedPayload;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getWallpaperId", "getBattery", "Ljava/lang/String;", "getColor", "I", "getPreset", "getMode", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CaseInfoChangedPayload {
    private final Integer battery;
    private final String color;
    private final String mode;
    private final int preset;
    private final Integer wallpaperId;

    public CaseInfoChangedPayload(Integer num, Integer num2, String color, int i3, String mode) {
        h.g(color, "color");
        h.g(mode, "mode");
        this.wallpaperId = num;
        this.battery = num2;
        this.color = color;
        this.preset = i3;
        this.mode = mode;
    }

    public static /* synthetic */ CaseInfoChangedPayload copy$default(CaseInfoChangedPayload caseInfoChangedPayload, Integer num, Integer num2, String str, int i3, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = caseInfoChangedPayload.wallpaperId;
        }
        if ((i10 & 2) != 0) {
            num2 = caseInfoChangedPayload.battery;
        }
        if ((i10 & 4) != 0) {
            str = caseInfoChangedPayload.color;
        }
        if ((i10 & 8) != 0) {
            i3 = caseInfoChangedPayload.preset;
        }
        if ((i10 & 16) != 0) {
            str2 = caseInfoChangedPayload.mode;
        }
        String str3 = str2;
        String str4 = str;
        return caseInfoChangedPayload.copy(num, num2, str4, i3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getWallpaperId() {
        return this.wallpaperId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBattery() {
        return this.battery;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPreset() {
        return this.preset;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final CaseInfoChangedPayload copy(Integer wallpaperId, Integer battery, String color, int preset, String mode) {
        h.g(color, "color");
        h.g(mode, "mode");
        return new CaseInfoChangedPayload(wallpaperId, battery, color, preset, mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaseInfoChangedPayload)) {
            return false;
        }
        CaseInfoChangedPayload caseInfoChangedPayload = (CaseInfoChangedPayload) other;
        return h.b(this.wallpaperId, caseInfoChangedPayload.wallpaperId) && h.b(this.battery, caseInfoChangedPayload.battery) && h.b(this.color, caseInfoChangedPayload.color) && this.preset == caseInfoChangedPayload.preset && h.b(this.mode, caseInfoChangedPayload.mode);
    }

    public final Integer getBattery() {
        return this.battery;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getMode() {
        return this.mode;
    }

    public final int getPreset() {
        return this.preset;
    }

    public final Integer getWallpaperId() {
        return this.wallpaperId;
    }

    public int hashCode() {
        Integer num = this.wallpaperId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.battery;
        return this.mode.hashCode() + o.c(this.preset, o.d((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.color), 31);
    }

    public String toString() {
        Integer num = this.wallpaperId;
        Integer num2 = this.battery;
        String str = this.color;
        int i3 = this.preset;
        String str2 = this.mode;
        StringBuilder sb2 = new StringBuilder("CaseInfoChangedPayload(wallpaperId=");
        sb2.append(num);
        sb2.append(", battery=");
        sb2.append(num2);
        sb2.append(", color=");
        c.v(i3, str, ", preset=", ", mode=", sb2);
        return d1.p(str2, ")", sb2);
    }

    public /* synthetic */ CaseInfoChangedPayload(Integer num, Integer num2, String str, int i3, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, str, i3, str2);
    }
}
