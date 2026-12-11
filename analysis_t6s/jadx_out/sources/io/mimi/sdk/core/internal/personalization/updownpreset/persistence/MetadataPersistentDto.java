package io.mimi.sdk.core.internal.personalization.updownpreset.persistence;

import D0.c;
import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/MetadataPersistentDto;", "", "name", "", "techLevel", "", "version", "(Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getTechLevel", "()I", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MetadataPersistentDto {
    private final String name;
    private final int techLevel;
    private final int version;

    public MetadataPersistentDto(String name, int i3, int i10) {
        h.g(name, "name");
        this.name = name;
        this.techLevel = i3;
        this.version = i10;
    }

    public static /* synthetic */ MetadataPersistentDto copy$default(MetadataPersistentDto metadataPersistentDto, String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = metadataPersistentDto.name;
        }
        if ((i11 & 2) != 0) {
            i3 = metadataPersistentDto.techLevel;
        }
        if ((i11 & 4) != 0) {
            i10 = metadataPersistentDto.version;
        }
        return metadataPersistentDto.copy(str, i3, i10);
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

    public final MetadataPersistentDto copy(String name, int techLevel, int version) {
        h.g(name, "name");
        return new MetadataPersistentDto(name, techLevel, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataPersistentDto)) {
            return false;
        }
        MetadataPersistentDto metadataPersistentDto = (MetadataPersistentDto) other;
        return h.b(this.name, metadataPersistentDto.name) && this.techLevel == metadataPersistentDto.techLevel && this.version == metadataPersistentDto.version;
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
        StringBuilder sb2 = new StringBuilder("MetadataPersistentDto(name=");
        sb2.append(this.name);
        sb2.append(", techLevel=");
        sb2.append(this.techLevel);
        sb2.append(", version=");
        return c.m(sb2, this.version, ')');
    }
}
