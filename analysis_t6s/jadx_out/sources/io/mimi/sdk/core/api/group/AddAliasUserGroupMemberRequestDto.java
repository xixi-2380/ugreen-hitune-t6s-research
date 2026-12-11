package io.mimi.sdk.core.api.group;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import io.mimi.sdk.core.model.group.MimiGroupMemberType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0010J\t\u0010\u0011\u001a\u00020\u0007HÂ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lio/mimi/sdk/core/api/group/AddAliasUserGroupMemberRequestDto;", "", "name", "", "yearOfBirth", "", "type", "Lio/mimi/sdk/core/model/group/MimiGroupMemberType;", "(Ljava/lang/String;ILio/mimi/sdk/core/model/group/MimiGroupMemberType;)V", "getName$libcore_release", "()Ljava/lang/String;", "getYearOfBirth$libcore_release", "()I", "component1", "component1$libcore_release", "component2", "component2$libcore_release", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AddAliasUserGroupMemberRequestDto {
    private final String name;
    private final MimiGroupMemberType type;
    private final int yearOfBirth;

    public AddAliasUserGroupMemberRequestDto(@h(name = "name") String name, @h(name = "yearOfBirth") int i3, @h(name = "type") MimiGroupMemberType type) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(type, "type");
        this.name = name;
        this.yearOfBirth = i3;
        this.type = type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final MimiGroupMemberType getType() {
        return this.type;
    }

    public static /* synthetic */ AddAliasUserGroupMemberRequestDto copy$default(AddAliasUserGroupMemberRequestDto addAliasUserGroupMemberRequestDto, String str, int i3, MimiGroupMemberType mimiGroupMemberType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = addAliasUserGroupMemberRequestDto.name;
        }
        if ((i10 & 2) != 0) {
            i3 = addAliasUserGroupMemberRequestDto.yearOfBirth;
        }
        if ((i10 & 4) != 0) {
            mimiGroupMemberType = addAliasUserGroupMemberRequestDto.type;
        }
        return addAliasUserGroupMemberRequestDto.copy(str, i3, mimiGroupMemberType);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final int getYearOfBirth() {
        return this.yearOfBirth;
    }

    public final AddAliasUserGroupMemberRequestDto copy(@h(name = "name") String name, @h(name = "yearOfBirth") int yearOfBirth, @h(name = "type") MimiGroupMemberType type) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(type, "type");
        return new AddAliasUserGroupMemberRequestDto(name, yearOfBirth, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddAliasUserGroupMemberRequestDto)) {
            return false;
        }
        AddAliasUserGroupMemberRequestDto addAliasUserGroupMemberRequestDto = (AddAliasUserGroupMemberRequestDto) other;
        return kotlin.jvm.internal.h.b(this.name, addAliasUserGroupMemberRequestDto.name) && this.yearOfBirth == addAliasUserGroupMemberRequestDto.yearOfBirth && this.type == addAliasUserGroupMemberRequestDto.type;
    }

    public final String getName$libcore_release() {
        return this.name;
    }

    public final int getYearOfBirth$libcore_release() {
        return this.yearOfBirth;
    }

    public int hashCode() {
        return this.type.hashCode() + o.c(this.yearOfBirth, this.name.hashCode() * 31, 31);
    }

    public String toString() {
        return "AddAliasUserGroupMemberRequestDto(name=" + this.name + ", yearOfBirth=" + this.yearOfBirth + ", type=" + this.type + ')';
    }

    public /* synthetic */ AddAliasUserGroupMemberRequestDto(String str, int i3, MimiGroupMemberType mimiGroupMemberType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i3, (i10 & 4) != 0 ? MimiGroupMemberType.ALIAS_USER : mimiGroupMemberType);
    }
}
