package io.mimi.sdk.core.api.personalization;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/api/personalization/PersonalizationDto;", "", "preset", "Lio/mimi/sdk/core/api/personalization/PersonalizationDto$PersonalizationPresetDto;", "(Lio/mimi/sdk/core/api/personalization/PersonalizationDto$PersonalizationPresetDto;)V", "getPreset", "()Lio/mimi/sdk/core/api/personalization/PersonalizationDto$PersonalizationPresetDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PersonalizationPresetDto", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PersonalizationDto {
    private final PersonalizationPresetDto preset;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lio/mimi/sdk/core/api/personalization/PersonalizationDto$PersonalizationPresetDto;", "", "payload", "", "(Ljava/lang/String;)V", "getPayload", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class PersonalizationPresetDto {
        private final String payload;

        public PersonalizationPresetDto(@h(name = "payload") String payload) {
            kotlin.jvm.internal.h.g(payload, "payload");
            this.payload = payload;
        }

        public static /* synthetic */ PersonalizationPresetDto copy$default(PersonalizationPresetDto personalizationPresetDto, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = personalizationPresetDto.payload;
            }
            return personalizationPresetDto.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public final PersonalizationPresetDto copy(@h(name = "payload") String payload) {
            kotlin.jvm.internal.h.g(payload, "payload");
            return new PersonalizationPresetDto(payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PersonalizationPresetDto) && kotlin.jvm.internal.h.b(this.payload, ((PersonalizationPresetDto) other).payload);
        }

        public final String getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        public String toString() {
            return o.t(new StringBuilder("PersonalizationPresetDto(payload="), this.payload, ')');
        }
    }

    public PersonalizationDto(@h(name = "preset") PersonalizationPresetDto preset) {
        kotlin.jvm.internal.h.g(preset, "preset");
        this.preset = preset;
    }

    public static /* synthetic */ PersonalizationDto copy$default(PersonalizationDto personalizationDto, PersonalizationPresetDto personalizationPresetDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            personalizationPresetDto = personalizationDto.preset;
        }
        return personalizationDto.copy(personalizationPresetDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PersonalizationPresetDto getPreset() {
        return this.preset;
    }

    public final PersonalizationDto copy(@h(name = "preset") PersonalizationPresetDto preset) {
        kotlin.jvm.internal.h.g(preset, "preset");
        return new PersonalizationDto(preset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PersonalizationDto) && kotlin.jvm.internal.h.b(this.preset, ((PersonalizationDto) other).preset);
    }

    public final PersonalizationPresetDto getPreset() {
        return this.preset;
    }

    public int hashCode() {
        return this.preset.hashCode();
    }

    public String toString() {
        return "PersonalizationDto(preset=" + this.preset + ')';
    }
}
