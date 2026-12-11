package io.mimi.sdk.core.api.tests;

import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestTypeMetadataDto;", "", "headphone", "Lio/mimi/sdk/core/api/tests/HeadphoneDto;", "host", "Lio/mimi/sdk/core/api/tests/HostDto;", "(Lio/mimi/sdk/core/api/tests/HeadphoneDto;Lio/mimi/sdk/core/api/tests/HostDto;)V", "getHeadphone", "()Lio/mimi/sdk/core/api/tests/HeadphoneDto;", "getHost", "()Lio/mimi/sdk/core/api/tests/HostDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TestTypeMetadataDto {
    private final HeadphoneDto headphone;
    private final HostDto host;

    public TestTypeMetadataDto(HeadphoneDto headphoneDto, HostDto hostDto) {
        this.headphone = headphoneDto;
        this.host = hostDto;
    }

    public static /* synthetic */ TestTypeMetadataDto copy$default(TestTypeMetadataDto testTypeMetadataDto, HeadphoneDto headphoneDto, HostDto hostDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            headphoneDto = testTypeMetadataDto.headphone;
        }
        if ((i3 & 2) != 0) {
            hostDto = testTypeMetadataDto.host;
        }
        return testTypeMetadataDto.copy(headphoneDto, hostDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeadphoneDto getHeadphone() {
        return this.headphone;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HostDto getHost() {
        return this.host;
    }

    public final TestTypeMetadataDto copy(HeadphoneDto headphone, HostDto host) {
        return new TestTypeMetadataDto(headphone, host);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestTypeMetadataDto)) {
            return false;
        }
        TestTypeMetadataDto testTypeMetadataDto = (TestTypeMetadataDto) other;
        return h.b(this.headphone, testTypeMetadataDto.headphone) && h.b(this.host, testTypeMetadataDto.host);
    }

    public final HeadphoneDto getHeadphone() {
        return this.headphone;
    }

    public final HostDto getHost() {
        return this.host;
    }

    public int hashCode() {
        HeadphoneDto headphoneDto = this.headphone;
        int iHashCode = (headphoneDto == null ? 0 : headphoneDto.hashCode()) * 31;
        HostDto hostDto = this.host;
        return iHashCode + (hostDto != null ? hostDto.hashCode() : 0);
    }

    public String toString() {
        return "TestTypeMetadataDto(headphone=" + this.headphone + ", host=" + this.host + ')';
    }
}
