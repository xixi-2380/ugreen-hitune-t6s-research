package Ra;

import com.squareup.moshi.k;
import com.squareup.moshi.n;
import com.squareup.moshi.r;
import io.mimi.sdk.core.api.personalization.PersonalizationLevelsItemDto;
import io.mimi.sdk.core.api.personalization.PersonalizationVisualizationDto;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f4587b;

    public /* synthetic */ c(k kVar, int i3) {
        this.f4586a = i3;
        this.f4587b = kVar;
    }

    @Override // com.squareup.moshi.k
    public final Object a(n reader) {
        switch (this.f4586a) {
            case 0:
                h.g(reader, "reader");
                PersonalizationVisualizationDto personalizationVisualizationDto = (PersonalizationVisualizationDto) this.f4587b.a(reader);
                if (personalizationVisualizationDto == null) {
                    return null;
                }
                List<PersonalizationLevelsItemDto> levels = personalizationVisualizationDto.getLevels();
                ArrayList arrayList = new ArrayList(u.h0(levels));
                for (PersonalizationLevelsItemDto personalizationLevelsItemDto : levels) {
                    arrayList.add(new PersonalizationLevelsItem(personalizationLevelsItemDto.getNonPersonalized(), personalizationLevelsItemDto.getPersonalized(), personalizationLevelsItemDto.getOptimal()));
                }
                return new PersonalizationVisualization(arrayList);
            case 1:
                return this.f4587b.a(reader);
            default:
                boolean z10 = reader.f25996f;
                reader.f25996f = true;
                try {
                    return this.f4587b.a(reader);
                } finally {
                    reader.f25996f = z10;
                }
        }
    }

    @Override // com.squareup.moshi.k
    public boolean c() {
        switch (this.f4586a) {
            case 1:
                return this.f4587b.c();
            case 2:
                return this.f4587b.c();
            default:
                return super.c();
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r writer, Object obj) {
        PersonalizationVisualizationDto personalizationVisualizationDto;
        switch (this.f4586a) {
            case 0:
                PersonalizationVisualization personalizationVisualization = (PersonalizationVisualization) obj;
                h.g(writer, "writer");
                if (personalizationVisualization != null) {
                    List<PersonalizationLevelsItem> levels = personalizationVisualization.getLevels();
                    ArrayList arrayList = new ArrayList(u.h0(levels));
                    for (PersonalizationLevelsItem personalizationLevelsItem : levels) {
                        arrayList.add(new PersonalizationLevelsItemDto(personalizationLevelsItem.getNonPersonalized(), personalizationLevelsItem.getPersonalized(), personalizationLevelsItem.getOptimal()));
                    }
                    personalizationVisualizationDto = new PersonalizationVisualizationDto(arrayList);
                } else {
                    personalizationVisualizationDto = null;
                }
                this.f4587b.f(writer, personalizationVisualizationDto);
                return;
            case 1:
                boolean z10 = writer.f26012f;
                writer.f26012f = true;
                try {
                    this.f4587b.f(writer, obj);
                    return;
                } finally {
                    writer.f26012f = z10;
                }
            default:
                this.f4587b.f(writer, obj);
                return;
        }
    }

    public String toString() {
        switch (this.f4586a) {
            case 1:
                return this.f4587b + ".serializeNulls()";
            case 2:
                return this.f4587b + ".failOnUnknown()";
            default:
                return super.toString();
        }
    }
}
