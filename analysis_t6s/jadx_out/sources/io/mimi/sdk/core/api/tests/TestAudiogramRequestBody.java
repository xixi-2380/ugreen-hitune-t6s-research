package io.mimi.sdk.core.api.tests;

import D0.c;
import com.squareup.moshi.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestAudiogramRequestBody;", "", "metadata", "Lio/mimi/sdk/core/api/tests/TestAudiogramMetadataDto;", "runs", "", "Lio/mimi/sdk/core/api/tests/TestAudiogramDto;", "(Lio/mimi/sdk/core/api/tests/TestAudiogramMetadataDto;Ljava/util/List;)V", "getMetadata", "()Lio/mimi/sdk/core/api/tests/TestAudiogramMetadataDto;", "getRuns", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@l(generateAdapter = true)
public final /* data */ class TestAudiogramRequestBody {
    private final TestAudiogramMetadataDto metadata;
    private final List<TestAudiogramDto> runs;

    public TestAudiogramRequestBody(TestAudiogramMetadataDto metadata, List<TestAudiogramDto> runs) {
        h.g(metadata, "metadata");
        h.g(runs, "runs");
        this.metadata = metadata;
        this.runs = runs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TestAudiogramRequestBody copy$default(TestAudiogramRequestBody testAudiogramRequestBody, TestAudiogramMetadataDto testAudiogramMetadataDto, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            testAudiogramMetadataDto = testAudiogramRequestBody.metadata;
        }
        if ((i3 & 2) != 0) {
            list = testAudiogramRequestBody.runs;
        }
        return testAudiogramRequestBody.copy(testAudiogramMetadataDto, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TestAudiogramMetadataDto getMetadata() {
        return this.metadata;
    }

    public final List<TestAudiogramDto> component2() {
        return this.runs;
    }

    public final TestAudiogramRequestBody copy(TestAudiogramMetadataDto metadata, List<TestAudiogramDto> runs) {
        h.g(metadata, "metadata");
        h.g(runs, "runs");
        return new TestAudiogramRequestBody(metadata, runs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestAudiogramRequestBody)) {
            return false;
        }
        TestAudiogramRequestBody testAudiogramRequestBody = (TestAudiogramRequestBody) other;
        return h.b(this.metadata, testAudiogramRequestBody.metadata) && h.b(this.runs, testAudiogramRequestBody.runs);
    }

    public final TestAudiogramMetadataDto getMetadata() {
        return this.metadata;
    }

    public final List<TestAudiogramDto> getRuns() {
        return this.runs;
    }

    public int hashCode() {
        return this.runs.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TestAudiogramRequestBody(metadata=");
        sb2.append(this.metadata);
        sb2.append(", runs=");
        return c.o(sb2, this.runs, ')');
    }
}
