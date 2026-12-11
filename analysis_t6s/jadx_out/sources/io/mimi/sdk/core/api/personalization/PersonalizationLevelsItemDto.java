package io.mimi.sdk.core.api.personalization;

import androidx.appcompat.widget.d1;
import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/api/personalization/PersonalizationLevelsItemDto;", "", "nonPersonalized", "", "personalized", "optimal", "(FFF)V", "getNonPersonalized", "()F", "getOptimal", "getPersonalized", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PersonalizationLevelsItemDto {
    private final float nonPersonalized;
    private final float optimal;
    private final float personalized;

    public PersonalizationLevelsItemDto(@h(name = "nonPersonalized") float f10, @h(name = "personalized") float f11, @h(name = "optimal") float f12) {
        this.nonPersonalized = f10;
        this.personalized = f11;
        this.optimal = f12;
    }

    public static /* synthetic */ PersonalizationLevelsItemDto copy$default(PersonalizationLevelsItemDto personalizationLevelsItemDto, float f10, float f11, float f12, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f10 = personalizationLevelsItemDto.nonPersonalized;
        }
        if ((i3 & 2) != 0) {
            f11 = personalizationLevelsItemDto.personalized;
        }
        if ((i3 & 4) != 0) {
            f12 = personalizationLevelsItemDto.optimal;
        }
        return personalizationLevelsItemDto.copy(f10, f11, f12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getNonPersonalized() {
        return this.nonPersonalized;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPersonalized() {
        return this.personalized;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getOptimal() {
        return this.optimal;
    }

    public final PersonalizationLevelsItemDto copy(@h(name = "nonPersonalized") float nonPersonalized, @h(name = "personalized") float personalized, @h(name = "optimal") float optimal) {
        return new PersonalizationLevelsItemDto(nonPersonalized, personalized, optimal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalizationLevelsItemDto)) {
            return false;
        }
        PersonalizationLevelsItemDto personalizationLevelsItemDto = (PersonalizationLevelsItemDto) other;
        return Float.compare(this.nonPersonalized, personalizationLevelsItemDto.nonPersonalized) == 0 && Float.compare(this.personalized, personalizationLevelsItemDto.personalized) == 0 && Float.compare(this.optimal, personalizationLevelsItemDto.optimal) == 0;
    }

    public final float getNonPersonalized() {
        return this.nonPersonalized;
    }

    public final float getOptimal() {
        return this.optimal;
    }

    public final float getPersonalized() {
        return this.personalized;
    }

    public int hashCode() {
        return Float.hashCode(this.optimal) + d1.b(Float.hashCode(this.nonPersonalized) * 31, this.personalized, 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PersonalizationLevelsItemDto(nonPersonalized=");
        sb2.append(this.nonPersonalized);
        sb2.append(", personalized=");
        sb2.append(this.personalized);
        sb2.append(", optimal=");
        return d1.q(sb2, this.optimal, ')');
    }
}
