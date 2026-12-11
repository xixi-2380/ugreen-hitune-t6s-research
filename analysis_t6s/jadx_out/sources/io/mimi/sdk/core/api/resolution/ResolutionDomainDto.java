package io.mimi.sdk.core.api.resolution;

import androidx.appcompat.widget.d1;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/api/resolution/ResolutionDomainDto;", "", "url", "", RtspHeaders.Values.TTL, "", "(Ljava/lang/String;J)V", "getTtl", "()J", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ResolutionDomainDto {
    private final long ttl;
    private final String url;

    public ResolutionDomainDto(String url, long j) {
        h.g(url, "url");
        this.url = url;
        this.ttl = j;
    }

    public static /* synthetic */ ResolutionDomainDto copy$default(ResolutionDomainDto resolutionDomainDto, String str, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = resolutionDomainDto.url;
        }
        if ((i3 & 2) != 0) {
            j = resolutionDomainDto.ttl;
        }
        return resolutionDomainDto.copy(str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTtl() {
        return this.ttl;
    }

    public final ResolutionDomainDto copy(String url, long ttl) {
        h.g(url, "url");
        return new ResolutionDomainDto(url, ttl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolutionDomainDto)) {
            return false;
        }
        ResolutionDomainDto resolutionDomainDto = (ResolutionDomainDto) other;
        return h.b(this.url, resolutionDomainDto.url) && this.ttl == resolutionDomainDto.ttl;
    }

    public final long getTtl() {
        return this.ttl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Long.hashCode(this.ttl) + (this.url.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResolutionDomainDto(url=");
        sb2.append(this.url);
        sb2.append(", ttl=");
        return d1.s(sb2, this.ttl, ')');
    }
}
