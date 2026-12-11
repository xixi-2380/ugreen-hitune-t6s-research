package p103hb;

import io.mimi.sdk.core.api.personalization.PersonalizationLevelsItemDto;
import io.mimi.sdk.core.api.personalization.PersonalizationVisualizationDto;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static PersonalizationVisualization a(PersonalizationVisualizationDto input) {
        kotlin.jvm.internal.h.g(input, "input");
        List<PersonalizationLevelsItemDto> levels = input.getLevels();
        ArrayList arrayList = new ArrayList(u.h0(levels));
        for (PersonalizationLevelsItemDto personalizationLevelsItemDto : levels) {
            arrayList.add(new PersonalizationLevelsItem(personalizationLevelsItemDto.getNonPersonalized(), personalizationLevelsItemDto.getPersonalized(), personalizationLevelsItemDto.getOptimal()));
        }
        return new PersonalizationVisualization(arrayList);
    }
}
