package io.mimi.sdk.core.internal.processing.basic.persistence;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto;", "", "()V", "Intensity", "IsEnabled", "Preset", "Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto$Intensity;", "Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto$IsEnabled;", "Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto$Preset;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ProcessingParameterPersistentDto {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto$Intensity;", "Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto;", TmpConstant.PROPERTY_VALUE, "", "(D)V", "getValue", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Intensity extends ProcessingParameterPersistentDto {
        private final double value;

        public Intensity(double d10) {
            super(null);
            this.value = d10;
        }

        public static /* synthetic */ Intensity copy$default(Intensity intensity, double d10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                d10 = intensity.value;
            }
            return intensity.copy(d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getValue() {
            return this.value;
        }

        public final Intensity copy(double value) {
            return new Intensity(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Intensity) && Double.compare(this.value, ((Intensity) other).value) == 0;
        }

        public final double getValue() {
            return this.value;
        }

        public int hashCode() {
            return Double.hashCode(this.value);
        }

        public String toString() {
            return "Intensity(value=" + this.value + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto$IsEnabled;", "Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto;", TmpConstant.PROPERTY_VALUE, "", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class IsEnabled extends ProcessingParameterPersistentDto {
        private final boolean value;

        public IsEnabled(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ IsEnabled copy$default(IsEnabled isEnabled, boolean z10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z10 = isEnabled.value;
            }
            return isEnabled.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final IsEnabled copy(boolean value) {
            return new IsEnabled(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsEnabled) && this.value == ((IsEnabled) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            boolean z10 = this.value;
            if (z10) {
                return 1;
            }
            return z10 ? 1 : 0;
        }

        public String toString() {
            return d1.u(new StringBuilder("IsEnabled(value="), this.value, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto$Preset;", "Lio/mimi/sdk/core/internal/processing/basic/persistence/ProcessingParameterPersistentDto;", TmpConstant.PROPERTY_VALUE, "Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", "(Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;)V", "getValue", "()Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Preset extends ProcessingParameterPersistentDto {
        private final Personalization.PersonalizationPreset value;

        public Preset(Personalization.PersonalizationPreset personalizationPreset) {
            super(null);
            this.value = personalizationPreset;
        }

        public static /* synthetic */ Preset copy$default(Preset preset, Personalization.PersonalizationPreset personalizationPreset, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                personalizationPreset = preset.value;
            }
            return preset.copy(personalizationPreset);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Personalization.PersonalizationPreset getValue() {
            return this.value;
        }

        public final Preset copy(Personalization.PersonalizationPreset value) {
            return new Preset(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Preset) && h.b(this.value, ((Preset) other).value);
        }

        public final Personalization.PersonalizationPreset getValue() {
            return this.value;
        }

        public int hashCode() {
            Personalization.PersonalizationPreset personalizationPreset = this.value;
            if (personalizationPreset == null) {
                return 0;
            }
            return personalizationPreset.hashCode();
        }

        public String toString() {
            return "Preset(value=" + this.value + ')';
        }
    }

    public /* synthetic */ ProcessingParameterPersistentDto(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProcessingParameterPersistentDto() {
    }
}
