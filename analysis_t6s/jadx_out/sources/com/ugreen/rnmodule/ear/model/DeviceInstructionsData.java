package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/DeviceInstructionsData;", "", "", "url", "", "contentType", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lcom/ugreen/rnmodule/ear/model/DeviceInstructionsData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "I", "getContentType", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceInstructionsData {
    private final int contentType;
    private final String url;

    public DeviceInstructionsData(String url, int i3) {
        h.g(url, "url");
        this.url = url;
        this.contentType = i3;
    }

    public static /* synthetic */ DeviceInstructionsData copy$default(DeviceInstructionsData deviceInstructionsData, String str, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceInstructionsData.url;
        }
        if ((i10 & 2) != 0) {
            i3 = deviceInstructionsData.contentType;
        }
        return deviceInstructionsData.copy(str, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContentType() {
        return this.contentType;
    }

    public final DeviceInstructionsData copy(String url, int contentType) {
        h.g(url, "url");
        return new DeviceInstructionsData(url, contentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInstructionsData)) {
            return false;
        }
        DeviceInstructionsData deviceInstructionsData = (DeviceInstructionsData) other;
        return h.b(this.url, deviceInstructionsData.url) && this.contentType == deviceInstructionsData.contentType;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.contentType) + (this.url.hashCode() * 31);
    }

    public String toString() {
        return "DeviceInstructionsData(url=" + this.url + ", contentType=" + this.contentType + ")";
    }
}
