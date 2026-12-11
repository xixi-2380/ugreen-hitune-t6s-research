package io.mimi.sdk.core.api.personalization.updownpreset;

import D0.c;
import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/api/personalization/updownpreset/MetadataDto;", "", "name", "", "techLevel", "", "version", "(Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getTechLevel", "()I", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MetadataDto {
    private final String name;
    private final int techLevel;
    private final int version;

    public MetadataDto(@h(name = "name") String name, @h(name = "techLevel") int i3, @h(name = "version") int i10) {
        kotlin.jvm.internal.h.g(name, "name");
        this.name = name;
        this.techLevel = i3;
        this.version = i10;
    }

    public static /* synthetic */ MetadataDto copy$default(MetadataDto metadataDto, String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = metadataDto.name;
        }
        if ((i11 & 2) != 0) {
            i3 = metadataDto.techLevel;
        }
        if ((i11 & 4) != 0) {
            i10 = metadataDto.version;
        }
        return metadataDto.copy(str, i3, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTechLevel() {
        return this.techLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final MetadataDto copy(@h(name = "name") String name, @h(name = "techLevel") int techLevel, @h(name = "version") int version) {
        kotlin.jvm.internal.h.g(name, "name");
        return new MetadataDto(name, techLevel, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataDto)) {
            return false;
        }
        MetadataDto metadataDto = (MetadataDto) other;
        return kotlin.jvm.internal.h.b(this.name, metadataDto.name) && this.techLevel == metadataDto.techLevel && this.version == metadataDto.version;
    }

    public final String getName() {
        return this.name;
    }

    public final int getTechLevel() {
        return this.techLevel;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Integer.hashCode(this.version) + o.c(this.techLevel, this.name.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MetadataDto(name=");
        sb2.append(this.name);
        sb2.append(", techLevel=");
        sb2.append(this.techLevel);
        sb2.append(", version=");
        return c.m(sb2, this.version, ')');
    }
}
