package io.mimi.sdk.core.api.tests;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestAudiogramDataPointDto;", "", "frequency", "", "threshold", "", "(ID)V", "getFrequency", "()I", "getThreshold", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TestAudiogramDataPointDto {
    private final int frequency;
    private final double threshold;

    public TestAudiogramDataPointDto(int i3, double d10) {
        this.frequency = i3;
        this.threshold = d10;
    }

    public static /* synthetic */ TestAudiogramDataPointDto copy$default(TestAudiogramDataPointDto testAudiogramDataPointDto, int i3, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = testAudiogramDataPointDto.frequency;
        }
        if ((i10 & 2) != 0) {
            d10 = testAudiogramDataPointDto.threshold;
        }
        return testAudiogramDataPointDto.copy(i3, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getThreshold() {
        return this.threshold;
    }

    public final TestAudiogramDataPointDto copy(int frequency, double threshold) {
        return new TestAudiogramDataPointDto(frequency, threshold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestAudiogramDataPointDto)) {
            return false;
        }
        TestAudiogramDataPointDto testAudiogramDataPointDto = (TestAudiogramDataPointDto) other;
        return this.frequency == testAudiogramDataPointDto.frequency && Double.compare(this.threshold, testAudiogramDataPointDto.threshold) == 0;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final double getThreshold() {
        return this.threshold;
    }

    public int hashCode() {
        return Double.hashCode(this.threshold) + (Integer.hashCode(this.frequency) * 31);
    }

    public String toString() {
        return "TestAudiogramDataPointDto(frequency=" + this.frequency + ", threshold=" + this.threshold + ')';
    }
}
