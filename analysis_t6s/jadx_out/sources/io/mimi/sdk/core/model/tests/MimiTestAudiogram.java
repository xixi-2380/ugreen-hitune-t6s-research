package io.mimi.sdk.core.model.tests;

import D0.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestAudiogram;", "", "dataPoints", "", "Lio/mimi/sdk/core/model/tests/MimiTestAudiogram$DataPoint;", "(Ljava/util/List;)V", "getDataPoints", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DataPoint", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiTestAudiogram {
    private final List<DataPoint> dataPoints;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestAudiogram$DataPoint;", "", "frequency", "", "threshold", "", "(ID)V", "getFrequency", "()I", "getThreshold", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class DataPoint {
        private final int frequency;
        private final double threshold;

        public DataPoint(int i3, double d10) {
            this.frequency = i3;
            this.threshold = d10;
        }

        public static /* synthetic */ DataPoint copy$default(DataPoint dataPoint, int i3, double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = dataPoint.frequency;
            }
            if ((i10 & 2) != 0) {
                d10 = dataPoint.threshold;
            }
            return dataPoint.copy(i3, d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFrequency() {
            return this.frequency;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getThreshold() {
            return this.threshold;
        }

        public final DataPoint copy(int frequency, double threshold) {
            return new DataPoint(frequency, threshold);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataPoint)) {
                return false;
            }
            DataPoint dataPoint = (DataPoint) other;
            return this.frequency == dataPoint.frequency && Double.compare(this.threshold, dataPoint.threshold) == 0;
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
            return "DataPoint(frequency=" + this.frequency + ", threshold=" + this.threshold + ')';
        }
    }

    public MimiTestAudiogram(List<DataPoint> dataPoints) {
        h.g(dataPoints, "dataPoints");
        this.dataPoints = dataPoints;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiTestAudiogram copy$default(MimiTestAudiogram mimiTestAudiogram, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = mimiTestAudiogram.dataPoints;
        }
        return mimiTestAudiogram.copy(list);
    }

    public final List<DataPoint> component1() {
        return this.dataPoints;
    }

    public final MimiTestAudiogram copy(List<DataPoint> dataPoints) {
        h.g(dataPoints, "dataPoints");
        return new MimiTestAudiogram(dataPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MimiTestAudiogram) && h.b(this.dataPoints, ((MimiTestAudiogram) other).dataPoints);
    }

    public final List<DataPoint> getDataPoints() {
        return this.dataPoints;
    }

    public int hashCode() {
        return this.dataPoints.hashCode();
    }

    public String toString() {
        return c.o(new StringBuilder("MimiTestAudiogram(dataPoints="), this.dataPoints, ')');
    }
}
