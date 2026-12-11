package io.mimi.sdk.core.model.personalization;

import D0.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "", "levels", "", "Lio/mimi/sdk/core/model/personalization/PersonalizationLevelsItem;", "(Ljava/util/List;)V", "getLevels", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PersonalizationVisualization {
    private final List<PersonalizationLevelsItem> levels;

    public PersonalizationVisualization(List<PersonalizationLevelsItem> levels) {
        h.g(levels, "levels");
        this.levels = levels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalizationVisualization copy$default(PersonalizationVisualization personalizationVisualization, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = personalizationVisualization.levels;
        }
        return personalizationVisualization.copy(list);
    }

    public final List<PersonalizationLevelsItem> component1() {
        return this.levels;
    }

    public final PersonalizationVisualization copy(List<PersonalizationLevelsItem> levels) {
        h.g(levels, "levels");
        return new PersonalizationVisualization(levels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PersonalizationVisualization) && h.b(this.levels, ((PersonalizationVisualization) other).levels);
    }

    public final List<PersonalizationLevelsItem> getLevels() {
        return this.levels;
    }

    public int hashCode() {
        return this.levels.hashCode();
    }

    public String toString() {
        return c.o(new StringBuilder("PersonalizationVisualization(levels="), this.levels, ')');
    }
}
