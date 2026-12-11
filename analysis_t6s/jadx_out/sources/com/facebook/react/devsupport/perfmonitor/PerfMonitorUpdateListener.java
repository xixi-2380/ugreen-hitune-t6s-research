package com.facebook.react.devsupport.perfmonitor;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.react.devsupport.interfaces.TracingState;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener;", "", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener$LongTaskEventData;", "data", "Lkotlin/m;", "onNewFocusedEvent", "(Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener$LongTaskEventData;)V", "Lcom/facebook/react/devsupport/interfaces/TracingState;", "state", "onRecordingStateChanged", "(Lcom/facebook/react/devsupport/interfaces/TracingState;)V", "LongTaskEventData", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PerfMonitorUpdateListener {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener$LongTaskEventData;", "", "durationMs", "", "responsivenessScore", RtspHeaders.Values.TTL, "<init>", "(III)V", "getDurationMs", "()I", "getResponsivenessScore", "getTtl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LongTaskEventData {
        private final int durationMs;
        private final int responsivenessScore;
        private final int ttl;

        public LongTaskEventData(int i3, int i10, int i11) {
            this.durationMs = i3;
            this.responsivenessScore = i10;
            this.ttl = i11;
        }

        public static /* synthetic */ LongTaskEventData copy$default(LongTaskEventData longTaskEventData, int i3, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i3 = longTaskEventData.durationMs;
            }
            if ((i12 & 2) != 0) {
                i10 = longTaskEventData.responsivenessScore;
            }
            if ((i12 & 4) != 0) {
                i11 = longTaskEventData.ttl;
            }
            return longTaskEventData.copy(i3, i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getResponsivenessScore() {
            return this.responsivenessScore;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTtl() {
            return this.ttl;
        }

        public final LongTaskEventData copy(int durationMs, int responsivenessScore, int ttl) {
            return new LongTaskEventData(durationMs, responsivenessScore, ttl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LongTaskEventData)) {
                return false;
            }
            LongTaskEventData longTaskEventData = (LongTaskEventData) other;
            return this.durationMs == longTaskEventData.durationMs && this.responsivenessScore == longTaskEventData.responsivenessScore && this.ttl == longTaskEventData.ttl;
        }

        public final int getDurationMs() {
            return this.durationMs;
        }

        public final int getResponsivenessScore() {
            return this.responsivenessScore;
        }

        public final int getTtl() {
            return this.ttl;
        }

        public int hashCode() {
            return Integer.hashCode(this.ttl) + o.c(this.responsivenessScore, Integer.hashCode(this.durationMs) * 31, 31);
        }

        public String toString() {
            int i3 = this.durationMs;
            int i10 = this.responsivenessScore;
            return o.p(d.l(i3, i10, "LongTaskEventData(durationMs=", ", responsivenessScore=", ", ttl="), this.ttl, ")");
        }
    }

    void onNewFocusedEvent(LongTaskEventData data);

    void onRecordingStateChanged(TracingState state);
}
