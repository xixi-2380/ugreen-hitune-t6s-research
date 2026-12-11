package io.mimi.sdk.core.api.tests;

import D0.c;
import com.squareup.moshi.l;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestAudiogramDto;", "", "ear", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "audiogram", "", "Lio/mimi/sdk/core/api/tests/TestAudiogramDataPointDto;", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Ljava/util/List;)V", "getAudiogram", "()Ljava/util/List;", "getEar", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@l(generateAdapter = true)
public final /* data */ class TestAudiogramDto {
    private final List<TestAudiogramDataPointDto> audiogram;
    private final MimiTestResults.EarType ear;

    public TestAudiogramDto(MimiTestResults.EarType ear, List<TestAudiogramDataPointDto> audiogram) {
        h.g(ear, "ear");
        h.g(audiogram, "audiogram");
        this.ear = ear;
        this.audiogram = audiogram;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TestAudiogramDto copy$default(TestAudiogramDto testAudiogramDto, MimiTestResults.EarType earType, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            earType = testAudiogramDto.ear;
        }
        if ((i3 & 2) != 0) {
            list = testAudiogramDto.audiogram;
        }
        return testAudiogramDto.copy(earType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiTestResults.EarType getEar() {
        return this.ear;
    }

    public final List<TestAudiogramDataPointDto> component2() {
        return this.audiogram;
    }

    public final TestAudiogramDto copy(MimiTestResults.EarType ear, List<TestAudiogramDataPointDto> audiogram) {
        h.g(ear, "ear");
        h.g(audiogram, "audiogram");
        return new TestAudiogramDto(ear, audiogram);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestAudiogramDto)) {
            return false;
        }
        TestAudiogramDto testAudiogramDto = (TestAudiogramDto) other;
        return this.ear == testAudiogramDto.ear && h.b(this.audiogram, testAudiogramDto.audiogram);
    }

    public final List<TestAudiogramDataPointDto> getAudiogram() {
        return this.audiogram;
    }

    public final MimiTestResults.EarType getEar() {
        return this.ear;
    }

    public int hashCode() {
        return this.audiogram.hashCode() + (this.ear.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TestAudiogramDto(ear=");
        sb2.append(this.ear);
        sb2.append(", audiogram=");
        return c.o(sb2, this.audiogram, ')');
    }
}
