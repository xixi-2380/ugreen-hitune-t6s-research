package p088gb;

import io.mimi.sdk.core.api.tests.TestAudiogramDataPointDto;
import io.mimi.sdk.core.api.tests.TestAudiogramDto;
import io.mimi.sdk.core.model.tests.MimiTestAudiogram;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final TestAudiogramDto a(MimiTestAudiogram mimiTestAudiogram, MimiTestResults.EarType ear) {
        h.g(mimiTestAudiogram, "<this>");
        h.g(ear, "ear");
        List<MimiTestAudiogram.DataPoint> dataPoints = mimiTestAudiogram.getDataPoints();
        ArrayList arrayList = new ArrayList(u.h0(dataPoints));
        for (MimiTestAudiogram.DataPoint dataPoint : dataPoints) {
            arrayList.add(new TestAudiogramDataPointDto(dataPoint.getFrequency(), dataPoint.getThreshold()));
        }
        return new TestAudiogramDto(ear, arrayList);
    }
}
