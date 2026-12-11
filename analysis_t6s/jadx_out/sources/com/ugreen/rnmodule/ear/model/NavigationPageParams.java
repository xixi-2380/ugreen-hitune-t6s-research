package com.ugreen.rnmodule.ear.model;

import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/NavigationPageParams;", "", "pageType", "", "data", "Lcom/facebook/react/bridge/ReadableMap;", "<init>", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "getPageType", "()Ljava/lang/String;", "getData", "()Lcom/facebook/react/bridge/ReadableMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NavigationPageParams {
    private final ReadableMap data;
    private final String pageType;

    public NavigationPageParams(String pageType, ReadableMap readableMap) {
        h.g(pageType, "pageType");
        this.pageType = pageType;
        this.data = readableMap;
    }

    public static /* synthetic */ NavigationPageParams copy$default(NavigationPageParams navigationPageParams, String str, ReadableMap readableMap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = navigationPageParams.pageType;
        }
        if ((i3 & 2) != 0) {
            readableMap = navigationPageParams.data;
        }
        return navigationPageParams.copy(str, readableMap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageType() {
        return this.pageType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReadableMap getData() {
        return this.data;
    }

    public final NavigationPageParams copy(String pageType, ReadableMap data) {
        h.g(pageType, "pageType");
        return new NavigationPageParams(pageType, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationPageParams)) {
            return false;
        }
        NavigationPageParams navigationPageParams = (NavigationPageParams) other;
        return h.b(this.pageType, navigationPageParams.pageType) && h.b(this.data, navigationPageParams.data);
    }

    public final ReadableMap getData() {
        return this.data;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public int hashCode() {
        int iHashCode = this.pageType.hashCode() * 31;
        ReadableMap readableMap = this.data;
        return iHashCode + (readableMap == null ? 0 : readableMap.hashCode());
    }

    public String toString() {
        return "NavigationPageParams(pageType=" + this.pageType + ", data=" + this.data + ")";
    }

    public /* synthetic */ NavigationPageParams(String str, ReadableMap readableMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : readableMap);
    }
}
