package io.mimi.sdk.processing.model;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.common.internal.crypto.Algorithm;
import io.mimi.sdk.common.internal.crypto.a;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/processing/model/Personalization;", "", "preset", "Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", "(Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;)V", "getPreset", "()Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PersonalizationPreset", "libprocessing_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Personalization {
    private final PersonalizationPreset preset;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", "", "payload", "", "(Ljava/lang/String;)V", "id", "getId", "()Ljava/lang/String;", "getPayload", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libprocessing_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class PersonalizationPreset {
        private final String id;
        private final String payload;

        public PersonalizationPreset(String payload) {
            h.g(payload, "payload");
            this.payload = payload;
            this.id = a.a(payload, Algorithm.MD5);
        }

        public static /* synthetic */ PersonalizationPreset copy$default(PersonalizationPreset personalizationPreset, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = personalizationPreset.payload;
            }
            return personalizationPreset.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public final PersonalizationPreset copy(String payload) {
            h.g(payload, "payload");
            return new PersonalizationPreset(payload);
        }

        public boolean equals(Object other) {
            return (other instanceof PersonalizationPreset) && h.b(this.id, ((PersonalizationPreset) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public final String getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.id.hashCode() + 1369;
        }

        public String toString() {
            return o.t(new StringBuilder("PersonalizationPreset(payload="), this.payload, ')');
        }
    }

    public Personalization(PersonalizationPreset preset) {
        h.g(preset, "preset");
        this.preset = preset;
    }

    public static /* synthetic */ Personalization copy$default(Personalization personalization, PersonalizationPreset personalizationPreset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            personalizationPreset = personalization.preset;
        }
        return personalization.copy(personalizationPreset);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PersonalizationPreset getPreset() {
        return this.preset;
    }

    public final Personalization copy(PersonalizationPreset preset) {
        h.g(preset, "preset");
        return new Personalization(preset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Personalization) && h.b(this.preset, ((Personalization) other).preset);
    }

    public final PersonalizationPreset getPreset() {
        return this.preset;
    }

    public int hashCode() {
        return this.preset.hashCode();
    }

    public String toString() {
        return "Personalization(preset=" + this.preset + ')';
    }
}
