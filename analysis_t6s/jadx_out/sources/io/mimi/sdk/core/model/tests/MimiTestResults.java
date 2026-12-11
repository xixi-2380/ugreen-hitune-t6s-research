package io.mimi.sdk.core.model.tests;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.j;
import io.mimi.sdk.core.model.config.TestParadigm;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u0017\u0018\u0019\u001a\u001b\u001c\u001dB\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001e"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults;", "", "mt", "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiMTTestResult;", "ptt", "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiMTTestResult;Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;)V", "getMt", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiMTTestResult;", "getPtt", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "latestTakenTestType", "Lio/mimi/sdk/core/model/config/TestParadigm;", "toString", "", "EarType", "MTDataPoint", "MimiMTTestResult", "MimiMTTestResultData", "MimiPTTTestResult", "MimiPTTTestResultData", "PTTDataPoint", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiTestResults {
    private final MimiMTTestResult mt;
    private final MimiPTTTestResult ptt;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "", "(Ljava/lang/String;I)V", "BOTH", "LEFT", "RIGHT", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EarType {
        BOTH,
        LEFT,
        RIGHT
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$MTDataPoint;", "", "frequency", "", MapBundleKey.MapObjKey.OBJ_LEVEL, "", "(ID)V", "getFrequency", "()I", "getLevel", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MTDataPoint {
        private final int frequency;
        private final double level;

        public MTDataPoint(int i3, double d10) {
            this.frequency = i3;
            this.level = d10;
        }

        public static /* synthetic */ MTDataPoint copy$default(MTDataPoint mTDataPoint, int i3, double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = mTDataPoint.frequency;
            }
            if ((i10 & 2) != 0) {
                d10 = mTDataPoint.level;
            }
            return mTDataPoint.copy(i3, d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFrequency() {
            return this.frequency;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLevel() {
            return this.level;
        }

        public final MTDataPoint copy(int frequency, double level) {
            return new MTDataPoint(frequency, level);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MTDataPoint)) {
                return false;
            }
            MTDataPoint mTDataPoint = (MTDataPoint) other;
            return this.frequency == mTDataPoint.frequency && Double.compare(this.level, mTDataPoint.level) == 0;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final double getLevel() {
            return this.level;
        }

        public int hashCode() {
            return Double.hashCode(this.level) + (Integer.hashCode(this.frequency) * 31);
        }

        public String toString() {
            return "MTDataPoint(frequency=" + this.frequency + ", level=" + this.level + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003JU\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiMTTestResult;", "Lio/mimi/sdk/core/model/tests/MimiTestResult;", "id", "", "timestamp", "", "hearingGrade", "Lio/mimi/sdk/core/model/tests/HearingGrade;", "hearingGradeWho2021", "Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "earSymmetry", "Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;", "results", "", "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiMTTestResultData;", "(Ljava/lang/String;JLio/mimi/sdk/core/model/tests/HearingGrade;Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;Ljava/util/List;)V", "getEarSymmetry", "()Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;", "getHearingGrade", "()Lio/mimi/sdk/core/model/tests/HearingGrade;", "getHearingGradeWho2021", "()Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "getId", "()Ljava/lang/String;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "getResults", "()Ljava/util/List;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MimiMTTestResult implements MimiTestResult {
        private final MimiTestResultEarSymmetry earSymmetry;
        private final HearingGrade hearingGrade;
        private final HearingGradeWho2021 hearingGradeWho2021;
        private final String id;
        private final HearingTest.Metadata metadata;
        private final List<MimiMTTestResultData> results;
        private final long timestamp;

        public MimiMTTestResult(String id2, long j, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, HearingTest.Metadata metadata, MimiTestResultEarSymmetry earSymmetry, List<MimiMTTestResultData> results) {
            h.g(id2, "id");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(metadata, "metadata");
            h.g(earSymmetry, "earSymmetry");
            h.g(results, "results");
            this.id = id2;
            this.timestamp = j;
            this.hearingGrade = hearingGrade;
            this.hearingGradeWho2021 = hearingGradeWho2021;
            this.metadata = metadata;
            this.earSymmetry = earSymmetry;
            this.results = results;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MimiMTTestResult copy$default(MimiMTTestResult mimiMTTestResult, String str, long j, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, HearingTest.Metadata metadata, MimiTestResultEarSymmetry mimiTestResultEarSymmetry, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = mimiMTTestResult.id;
            }
            if ((i3 & 2) != 0) {
                j = mimiMTTestResult.timestamp;
            }
            if ((i3 & 4) != 0) {
                hearingGrade = mimiMTTestResult.hearingGrade;
            }
            if ((i3 & 8) != 0) {
                hearingGradeWho2021 = mimiMTTestResult.hearingGradeWho2021;
            }
            if ((i3 & 16) != 0) {
                metadata = mimiMTTestResult.metadata;
            }
            if ((i3 & 32) != 0) {
                mimiTestResultEarSymmetry = mimiMTTestResult.earSymmetry;
            }
            if ((i3 & 64) != 0) {
                list = mimiMTTestResult.results;
            }
            List list2 = list;
            HearingTest.Metadata metadata2 = metadata;
            HearingGrade hearingGrade2 = hearingGrade;
            return mimiMTTestResult.copy(str, j, hearingGrade2, hearingGradeWho2021, metadata2, mimiTestResultEarSymmetry, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final HearingTest.Metadata getMetadata() {
            return this.metadata;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MimiTestResultEarSymmetry getEarSymmetry() {
            return this.earSymmetry;
        }

        public final List<MimiMTTestResultData> component7() {
            return this.results;
        }

        public final MimiMTTestResult copy(String id2, long timestamp, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, HearingTest.Metadata metadata, MimiTestResultEarSymmetry earSymmetry, List<MimiMTTestResultData> results) {
            h.g(id2, "id");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(metadata, "metadata");
            h.g(earSymmetry, "earSymmetry");
            h.g(results, "results");
            return new MimiMTTestResult(id2, timestamp, hearingGrade, hearingGradeWho2021, metadata, earSymmetry, results);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MimiMTTestResult)) {
                return false;
            }
            MimiMTTestResult mimiMTTestResult = (MimiMTTestResult) other;
            return h.b(this.id, mimiMTTestResult.id) && this.timestamp == mimiMTTestResult.timestamp && this.hearingGrade == mimiMTTestResult.hearingGrade && this.hearingGradeWho2021 == mimiMTTestResult.hearingGradeWho2021 && h.b(this.metadata, mimiMTTestResult.metadata) && this.earSymmetry == mimiMTTestResult.earSymmetry && h.b(this.results, mimiMTTestResult.results);
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public MimiTestResultEarSymmetry getEarSymmetry() {
            return this.earSymmetry;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public String getId() {
            return this.id;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public HearingTest.Metadata getMetadata() {
            return this.metadata;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public List<MimiMTTestResultData> getResults() {
            return this.results;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return this.results.hashCode() + ((this.earSymmetry.hashCode() + ((this.metadata.hashCode() + ((this.hearingGradeWho2021.hashCode() + ((this.hearingGrade.hashCode() + d1.d(this.id.hashCode() * 31, 31, this.timestamp)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MimiMTTestResult(id=");
            sb2.append(this.id);
            sb2.append(", timestamp=");
            sb2.append(this.timestamp);
            sb2.append(", hearingGrade=");
            sb2.append(this.hearingGrade);
            sb2.append(", hearingGradeWho2021=");
            sb2.append(this.hearingGradeWho2021);
            sb2.append(", metadata=");
            sb2.append(this.metadata);
            sb2.append(", earSymmetry=");
            sb2.append(this.earSymmetry);
            sb2.append(", results=");
            return c.o(sb2, this.results, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiMTTestResultData;", "Lio/mimi/sdk/core/model/tests/MimiTestResultData;", "ear", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "hearingGrade", "Lio/mimi/sdk/core/model/tests/HearingGrade;", "hearingGradeWho2021", "Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", j.ai, "Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "warnings", "", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Lio/mimi/sdk/core/model/tests/HearingGrade;Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)V", "getEar", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "getError", "()Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "getHearingGrade", "()Lio/mimi/sdk/core/model/tests/HearingGrade;", "getHearingGradeWho2021", "()Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "getWarnings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MimiMTTestResultData implements MimiTestResultData {
        private final EarType ear;
        private final MimiTestResultIssue error;
        private final HearingGrade hearingGrade;
        private final HearingGradeWho2021 hearingGradeWho2021;
        private final List<MimiTestResultIssue> warnings;

        public MimiMTTestResultData(EarType ear, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, MimiTestResultIssue mimiTestResultIssue, List<MimiTestResultIssue> warnings) {
            h.g(ear, "ear");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(warnings, "warnings");
            this.ear = ear;
            this.hearingGrade = hearingGrade;
            this.hearingGradeWho2021 = hearingGradeWho2021;
            this.error = mimiTestResultIssue;
            this.warnings = warnings;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MimiMTTestResultData copy$default(MimiMTTestResultData mimiMTTestResultData, EarType earType, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, MimiTestResultIssue mimiTestResultIssue, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                earType = mimiMTTestResultData.ear;
            }
            if ((i3 & 2) != 0) {
                hearingGrade = mimiMTTestResultData.hearingGrade;
            }
            if ((i3 & 4) != 0) {
                hearingGradeWho2021 = mimiMTTestResultData.hearingGradeWho2021;
            }
            if ((i3 & 8) != 0) {
                mimiTestResultIssue = mimiMTTestResultData.error;
            }
            if ((i3 & 16) != 0) {
                list = mimiMTTestResultData.warnings;
            }
            List list2 = list;
            HearingGradeWho2021 hearingGradeWho2022 = hearingGradeWho2021;
            return mimiMTTestResultData.copy(earType, hearingGrade, hearingGradeWho2022, mimiTestResultIssue, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EarType getEar() {
            return this.ear;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MimiTestResultIssue getError() {
            return this.error;
        }

        public final List<MimiTestResultIssue> component5() {
            return this.warnings;
        }

        public final MimiMTTestResultData copy(EarType ear, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, MimiTestResultIssue error, List<MimiTestResultIssue> warnings) {
            h.g(ear, "ear");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(warnings, "warnings");
            return new MimiMTTestResultData(ear, hearingGrade, hearingGradeWho2021, error, warnings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MimiMTTestResultData)) {
                return false;
            }
            MimiMTTestResultData mimiMTTestResultData = (MimiMTTestResultData) other;
            return this.ear == mimiMTTestResultData.ear && this.hearingGrade == mimiMTTestResultData.hearingGrade && this.hearingGradeWho2021 == mimiMTTestResultData.hearingGradeWho2021 && h.b(this.error, mimiMTTestResultData.error) && h.b(this.warnings, mimiMTTestResultData.warnings);
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public EarType getEar() {
            return this.ear;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public MimiTestResultIssue getError() {
            return this.error;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public List<MimiTestResultIssue> getWarnings() {
            return this.warnings;
        }

        public int hashCode() {
            int iHashCode = (this.hearingGradeWho2021.hashCode() + ((this.hearingGrade.hashCode() + (this.ear.hashCode() * 31)) * 31)) * 31;
            MimiTestResultIssue mimiTestResultIssue = this.error;
            return this.warnings.hashCode() + ((iHashCode + (mimiTestResultIssue == null ? 0 : mimiTestResultIssue.hashCode())) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MimiMTTestResultData(ear=");
            sb2.append(this.ear);
            sb2.append(", hearingGrade=");
            sb2.append(this.hearingGrade);
            sb2.append(", hearingGradeWho2021=");
            sb2.append(this.hearingGradeWho2021);
            sb2.append(", error=");
            sb2.append(this.error);
            sb2.append(", warnings=");
            return c.o(sb2, this.warnings, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003JU\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;", "Lio/mimi/sdk/core/model/tests/MimiTestResult;", "id", "", "timestamp", "", "hearingGrade", "Lio/mimi/sdk/core/model/tests/HearingGrade;", "hearingGradeWho2021", "Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "earSymmetry", "Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;", "results", "", "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResultData;", "(Ljava/lang/String;JLio/mimi/sdk/core/model/tests/HearingGrade;Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;Ljava/util/List;)V", "getEarSymmetry", "()Lio/mimi/sdk/core/model/tests/MimiTestResultEarSymmetry;", "getHearingGrade", "()Lio/mimi/sdk/core/model/tests/HearingGrade;", "getHearingGradeWho2021", "()Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "getId", "()Ljava/lang/String;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "getResults", "()Ljava/util/List;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MimiPTTTestResult implements MimiTestResult {
        private final MimiTestResultEarSymmetry earSymmetry;
        private final HearingGrade hearingGrade;
        private final HearingGradeWho2021 hearingGradeWho2021;
        private final String id;
        private final HearingTest.Metadata metadata;
        private final List<MimiPTTTestResultData> results;
        private final long timestamp;

        public MimiPTTTestResult(String id2, long j, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, HearingTest.Metadata metadata, MimiTestResultEarSymmetry earSymmetry, List<MimiPTTTestResultData> results) {
            h.g(id2, "id");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(metadata, "metadata");
            h.g(earSymmetry, "earSymmetry");
            h.g(results, "results");
            this.id = id2;
            this.timestamp = j;
            this.hearingGrade = hearingGrade;
            this.hearingGradeWho2021 = hearingGradeWho2021;
            this.metadata = metadata;
            this.earSymmetry = earSymmetry;
            this.results = results;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MimiPTTTestResult copy$default(MimiPTTTestResult mimiPTTTestResult, String str, long j, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, HearingTest.Metadata metadata, MimiTestResultEarSymmetry mimiTestResultEarSymmetry, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = mimiPTTTestResult.id;
            }
            if ((i3 & 2) != 0) {
                j = mimiPTTTestResult.timestamp;
            }
            if ((i3 & 4) != 0) {
                hearingGrade = mimiPTTTestResult.hearingGrade;
            }
            if ((i3 & 8) != 0) {
                hearingGradeWho2021 = mimiPTTTestResult.hearingGradeWho2021;
            }
            if ((i3 & 16) != 0) {
                metadata = mimiPTTTestResult.metadata;
            }
            if ((i3 & 32) != 0) {
                mimiTestResultEarSymmetry = mimiPTTTestResult.earSymmetry;
            }
            if ((i3 & 64) != 0) {
                list = mimiPTTTestResult.results;
            }
            List list2 = list;
            HearingTest.Metadata metadata2 = metadata;
            HearingGrade hearingGrade2 = hearingGrade;
            return mimiPTTTestResult.copy(str, j, hearingGrade2, hearingGradeWho2021, metadata2, mimiTestResultEarSymmetry, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final HearingTest.Metadata getMetadata() {
            return this.metadata;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MimiTestResultEarSymmetry getEarSymmetry() {
            return this.earSymmetry;
        }

        public final List<MimiPTTTestResultData> component7() {
            return this.results;
        }

        public final MimiPTTTestResult copy(String id2, long timestamp, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, HearingTest.Metadata metadata, MimiTestResultEarSymmetry earSymmetry, List<MimiPTTTestResultData> results) {
            h.g(id2, "id");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(metadata, "metadata");
            h.g(earSymmetry, "earSymmetry");
            h.g(results, "results");
            return new MimiPTTTestResult(id2, timestamp, hearingGrade, hearingGradeWho2021, metadata, earSymmetry, results);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MimiPTTTestResult)) {
                return false;
            }
            MimiPTTTestResult mimiPTTTestResult = (MimiPTTTestResult) other;
            return h.b(this.id, mimiPTTTestResult.id) && this.timestamp == mimiPTTTestResult.timestamp && this.hearingGrade == mimiPTTTestResult.hearingGrade && this.hearingGradeWho2021 == mimiPTTTestResult.hearingGradeWho2021 && h.b(this.metadata, mimiPTTTestResult.metadata) && this.earSymmetry == mimiPTTTestResult.earSymmetry && h.b(this.results, mimiPTTTestResult.results);
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public MimiTestResultEarSymmetry getEarSymmetry() {
            return this.earSymmetry;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public String getId() {
            return this.id;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public HearingTest.Metadata getMetadata() {
            return this.metadata;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public List<MimiPTTTestResultData> getResults() {
            return this.results;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResult
        public long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return this.results.hashCode() + ((this.earSymmetry.hashCode() + ((this.metadata.hashCode() + ((this.hearingGradeWho2021.hashCode() + ((this.hearingGrade.hashCode() + d1.d(this.id.hashCode() * 31, 31, this.timestamp)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MimiPTTTestResult(id=");
            sb2.append(this.id);
            sb2.append(", timestamp=");
            sb2.append(this.timestamp);
            sb2.append(", hearingGrade=");
            sb2.append(this.hearingGrade);
            sb2.append(", hearingGradeWho2021=");
            sb2.append(this.hearingGradeWho2021);
            sb2.append(", metadata=");
            sb2.append(this.metadata);
            sb2.append(", earSymmetry=");
            sb2.append(this.earSymmetry);
            sb2.append(", results=");
            return c.o(sb2, this.results, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0003Jp\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00062"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResultData;", "Lio/mimi/sdk/core/model/tests/MimiTestResultData;", "hearingPercentage", "", "dbHearingLoss", "audiogram", "", "Lio/mimi/sdk/core/model/tests/MimiTestResults$PTTDataPoint;", "ear", "Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "hearingGrade", "Lio/mimi/sdk/core/model/tests/HearingGrade;", "hearingGradeWho2021", "Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", j.ai, "Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "warnings", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Lio/mimi/sdk/core/model/tests/HearingGrade;Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)V", "getAudiogram", "()Ljava/util/List;", "getDbHearingLoss", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEar", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;", "getError", "()Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "getHearingGrade", "()Lio/mimi/sdk/core/model/tests/HearingGrade;", "getHearingGradeWho2021", "()Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;", "getHearingPercentage", "getWarnings", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lio/mimi/sdk/core/model/tests/MimiTestResults$EarType;Lio/mimi/sdk/core/model/tests/HearingGrade;Lio/mimi/sdk/core/model/tests/HearingGradeWho2021;Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;Ljava/util/List;)Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResultData;", "equals", "", "other", "", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MimiPTTTestResultData implements MimiTestResultData {
        private final List<PTTDataPoint> audiogram;
        private final Integer dbHearingLoss;
        private final EarType ear;
        private final MimiTestResultIssue error;
        private final HearingGrade hearingGrade;
        private final HearingGradeWho2021 hearingGradeWho2021;
        private final Integer hearingPercentage;
        private final List<MimiTestResultIssue> warnings;

        public MimiPTTTestResultData(Integer num, Integer num2, List<PTTDataPoint> audiogram, EarType ear, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, MimiTestResultIssue mimiTestResultIssue, List<MimiTestResultIssue> warnings) {
            h.g(audiogram, "audiogram");
            h.g(ear, "ear");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(warnings, "warnings");
            this.hearingPercentage = num;
            this.dbHearingLoss = num2;
            this.audiogram = audiogram;
            this.ear = ear;
            this.hearingGrade = hearingGrade;
            this.hearingGradeWho2021 = hearingGradeWho2021;
            this.error = mimiTestResultIssue;
            this.warnings = warnings;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MimiPTTTestResultData copy$default(MimiPTTTestResultData mimiPTTTestResultData, Integer num, Integer num2, List list, EarType earType, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, MimiTestResultIssue mimiTestResultIssue, List list2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                num = mimiPTTTestResultData.hearingPercentage;
            }
            if ((i3 & 2) != 0) {
                num2 = mimiPTTTestResultData.dbHearingLoss;
            }
            if ((i3 & 4) != 0) {
                list = mimiPTTTestResultData.audiogram;
            }
            if ((i3 & 8) != 0) {
                earType = mimiPTTTestResultData.ear;
            }
            if ((i3 & 16) != 0) {
                hearingGrade = mimiPTTTestResultData.hearingGrade;
            }
            if ((i3 & 32) != 0) {
                hearingGradeWho2021 = mimiPTTTestResultData.hearingGradeWho2021;
            }
            if ((i3 & 64) != 0) {
                mimiTestResultIssue = mimiPTTTestResultData.error;
            }
            if ((i3 & 128) != 0) {
                list2 = mimiPTTTestResultData.warnings;
            }
            MimiTestResultIssue mimiTestResultIssue2 = mimiTestResultIssue;
            List list3 = list2;
            HearingGrade hearingGrade2 = hearingGrade;
            HearingGradeWho2021 hearingGradeWho2022 = hearingGradeWho2021;
            return mimiPTTTestResultData.copy(num, num2, list, earType, hearingGrade2, hearingGradeWho2022, mimiTestResultIssue2, list3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getHearingPercentage() {
            return this.hearingPercentage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getDbHearingLoss() {
            return this.dbHearingLoss;
        }

        public final List<PTTDataPoint> component3() {
            return this.audiogram;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final EarType getEar() {
            return this.ear;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MimiTestResultIssue getError() {
            return this.error;
        }

        public final List<MimiTestResultIssue> component8() {
            return this.warnings;
        }

        public final MimiPTTTestResultData copy(Integer hearingPercentage, Integer dbHearingLoss, List<PTTDataPoint> audiogram, EarType ear, HearingGrade hearingGrade, HearingGradeWho2021 hearingGradeWho2021, MimiTestResultIssue error, List<MimiTestResultIssue> warnings) {
            h.g(audiogram, "audiogram");
            h.g(ear, "ear");
            h.g(hearingGrade, "hearingGrade");
            h.g(hearingGradeWho2021, "hearingGradeWho2021");
            h.g(warnings, "warnings");
            return new MimiPTTTestResultData(hearingPercentage, dbHearingLoss, audiogram, ear, hearingGrade, hearingGradeWho2021, error, warnings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MimiPTTTestResultData)) {
                return false;
            }
            MimiPTTTestResultData mimiPTTTestResultData = (MimiPTTTestResultData) other;
            return h.b(this.hearingPercentage, mimiPTTTestResultData.hearingPercentage) && h.b(this.dbHearingLoss, mimiPTTTestResultData.dbHearingLoss) && h.b(this.audiogram, mimiPTTTestResultData.audiogram) && this.ear == mimiPTTTestResultData.ear && this.hearingGrade == mimiPTTTestResultData.hearingGrade && this.hearingGradeWho2021 == mimiPTTTestResultData.hearingGradeWho2021 && h.b(this.error, mimiPTTTestResultData.error) && h.b(this.warnings, mimiPTTTestResultData.warnings);
        }

        public final List<PTTDataPoint> getAudiogram() {
            return this.audiogram;
        }

        public final Integer getDbHearingLoss() {
            return this.dbHearingLoss;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public EarType getEar() {
            return this.ear;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public MimiTestResultIssue getError() {
            return this.error;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public HearingGrade getHearingGrade() {
            return this.hearingGrade;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public HearingGradeWho2021 getHearingGradeWho2021() {
            return this.hearingGradeWho2021;
        }

        public final Integer getHearingPercentage() {
            return this.hearingPercentage;
        }

        @Override // io.mimi.sdk.core.model.tests.MimiTestResultData
        public List<MimiTestResultIssue> getWarnings() {
            return this.warnings;
        }

        public int hashCode() {
            Integer num = this.hearingPercentage;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.dbHearingLoss;
            int iHashCode2 = (this.hearingGradeWho2021.hashCode() + ((this.hearingGrade.hashCode() + ((this.ear.hashCode() + o.e(this.audiogram, (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31, 31)) * 31)) * 31)) * 31;
            MimiTestResultIssue mimiTestResultIssue = this.error;
            return this.warnings.hashCode() + ((iHashCode2 + (mimiTestResultIssue != null ? mimiTestResultIssue.hashCode() : 0)) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MimiPTTTestResultData(hearingPercentage=");
            sb2.append(this.hearingPercentage);
            sb2.append(", dbHearingLoss=");
            sb2.append(this.dbHearingLoss);
            sb2.append(", audiogram=");
            sb2.append(this.audiogram);
            sb2.append(", ear=");
            sb2.append(this.ear);
            sb2.append(", hearingGrade=");
            sb2.append(this.hearingGrade);
            sb2.append(", hearingGradeWho2021=");
            sb2.append(this.hearingGradeWho2021);
            sb2.append(", error=");
            sb2.append(this.error);
            sb2.append(", warnings=");
            return c.o(sb2, this.warnings, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResults$PTTDataPoint;", "", "frequency", "", "threshold", "", "(ID)V", "getFrequency", "()I", "getThreshold", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class PTTDataPoint {
        private final int frequency;
        private final double threshold;

        public PTTDataPoint(int i3, double d10) {
            this.frequency = i3;
            this.threshold = d10;
        }

        public static /* synthetic */ PTTDataPoint copy$default(PTTDataPoint pTTDataPoint, int i3, double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = pTTDataPoint.frequency;
            }
            if ((i10 & 2) != 0) {
                d10 = pTTDataPoint.threshold;
            }
            return pTTDataPoint.copy(i3, d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFrequency() {
            return this.frequency;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getThreshold() {
            return this.threshold;
        }

        public final PTTDataPoint copy(int frequency, double threshold) {
            return new PTTDataPoint(frequency, threshold);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PTTDataPoint)) {
                return false;
            }
            PTTDataPoint pTTDataPoint = (PTTDataPoint) other;
            return this.frequency == pTTDataPoint.frequency && Double.compare(this.threshold, pTTDataPoint.threshold) == 0;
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
            return "PTTDataPoint(frequency=" + this.frequency + ", threshold=" + this.threshold + ')';
        }
    }

    public MimiTestResults(MimiMTTestResult mimiMTTestResult, MimiPTTTestResult mimiPTTTestResult) {
        this.mt = mimiMTTestResult;
        this.ptt = mimiPTTTestResult;
    }

    public static /* synthetic */ MimiTestResults copy$default(MimiTestResults mimiTestResults, MimiMTTestResult mimiMTTestResult, MimiPTTTestResult mimiPTTTestResult, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mimiMTTestResult = mimiTestResults.mt;
        }
        if ((i3 & 2) != 0) {
            mimiPTTTestResult = mimiTestResults.ptt;
        }
        return mimiTestResults.copy(mimiMTTestResult, mimiPTTTestResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiMTTestResult getMt() {
        return this.mt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MimiPTTTestResult getPtt() {
        return this.ptt;
    }

    public final MimiTestResults copy(MimiMTTestResult mt, MimiPTTTestResult ptt) {
        return new MimiTestResults(mt, ptt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiTestResults)) {
            return false;
        }
        MimiTestResults mimiTestResults = (MimiTestResults) other;
        return h.b(this.mt, mimiTestResults.mt) && h.b(this.ptt, mimiTestResults.ptt);
    }

    public final MimiMTTestResult getMt() {
        return this.mt;
    }

    public final MimiPTTTestResult getPtt() {
        return this.ptt;
    }

    public int hashCode() {
        MimiMTTestResult mimiMTTestResult = this.mt;
        int iHashCode = (mimiMTTestResult == null ? 0 : mimiMTTestResult.hashCode()) * 31;
        MimiPTTTestResult mimiPTTTestResult = this.ptt;
        return iHashCode + (mimiPTTTestResult != null ? mimiPTTTestResult.hashCode() : 0);
    }

    public final TestParadigm latestTakenTestType() {
        MimiPTTTestResult mimiPTTTestResult = this.ptt;
        long timestamp = mimiPTTTestResult != null ? mimiPTTTestResult.getTimestamp() : 0L;
        MimiMTTestResult mimiMTTestResult = this.mt;
        if (timestamp > (mimiMTTestResult != null ? mimiMTTestResult.getTimestamp() : 0L)) {
            return TestParadigm.PTT;
        }
        MimiPTTTestResult mimiPTTTestResult2 = this.ptt;
        long timestamp2 = mimiPTTTestResult2 != null ? mimiPTTTestResult2.getTimestamp() : 0L;
        MimiMTTestResult mimiMTTestResult2 = this.mt;
        return timestamp2 < (mimiMTTestResult2 != null ? mimiMTTestResult2.getTimestamp() : 0L) ? TestParadigm.MT : TestParadigm.NONE;
    }

    public String toString() {
        return "MimiTestResults(mt=" + this.mt + ", ptt=" + this.ptt + ')';
    }
}
