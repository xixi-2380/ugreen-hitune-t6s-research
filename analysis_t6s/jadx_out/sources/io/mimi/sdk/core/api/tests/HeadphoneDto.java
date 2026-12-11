package io.mimi.sdk.core.api.tests;

import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/mimi/sdk/core/api/tests/HeadphoneDto;", "", "id", "", "connectionType", "(Ljava/lang/String;Ljava/lang/String;)V", "getConnectionType", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HeadphoneDto {
    private final String connectionType;
    private final String id;

    public HeadphoneDto(String id2, String str) {
        h.g(id2, "id");
        this.id = id2;
        this.connectionType = str;
    }

    public static /* synthetic */ HeadphoneDto copy$default(HeadphoneDto headphoneDto, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = headphoneDto.id;
        }
        if ((i3 & 2) != 0) {
            str2 = headphoneDto.connectionType;
        }
        return headphoneDto.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    public final HeadphoneDto copy(String id2, String connectionType) {
        h.g(id2, "id");
        return new HeadphoneDto(id2, connectionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeadphoneDto)) {
            return false;
        }
        HeadphoneDto headphoneDto = (HeadphoneDto) other;
        return h.b(this.id, headphoneDto.id) && h.b(this.connectionType, headphoneDto.connectionType);
    }

    public final String getConnectionType() {
        return this.connectionType;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.connectionType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HeadphoneDto(id=");
        sb2.append(this.id);
        sb2.append(", connectionType=");
        return o.t(sb2, this.connectionType, ')');
    }
}
