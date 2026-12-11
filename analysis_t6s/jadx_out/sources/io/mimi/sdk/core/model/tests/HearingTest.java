package io.mimi.sdk.core.model.tests;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.az;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import io.mimi.sdk.core.model.tests.response.MimiTestResultResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.s;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import kotlin.sequences.m;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0004\"#$%B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\r\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010 J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest;", "", "id", "", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "runs", "", "Lio/mimi/sdk/core/model/tests/HearingTest$TestRun;", "embedded", "Lio/mimi/sdk/core/model/tests/HearingTest$Embedded;", "(Ljava/lang/String;Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;Ljava/util/List;Lio/mimi/sdk/core/model/tests/HearingTest$Embedded;)V", "getEmbedded", "()Lio/mimi/sdk/core/model/tests/HearingTest$Embedded;", "getId", "()Ljava/lang/String;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "getRuns", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "timestamp", "", "()Ljava/lang/Long;", "toString", "Companion", "Embedded", "Metadata", "TestRun", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HearingTest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Embedded embedded;
    private final String id;
    private final Metadata metadata;
    private final List<TestRun> runs;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$Companion;", "", "()V", "fromRuns", "Lio/mimi/sdk/core/model/tests/HearingTest;", "runs", "", "Lio/mimi/sdk/core/model/tests/HearingTest$TestRun;", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HearingTest fromRuns(Collection<TestRun> runs, Metadata metadata) {
            h.g(runs, "runs");
            h.g(metadata, "metadata");
            return new HearingTest(null, metadata, s.e1(runs), null, 8, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$Embedded;", "", "resultsV2", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultResponse;", "visualizationLevels", "Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "(Lio/mimi/sdk/core/model/tests/response/MimiTestResultResponse;Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;)V", "getResultsV2", "()Lio/mimi/sdk/core/model/tests/response/MimiTestResultResponse;", "getVisualizationLevels", "()Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Embedded {
        private final MimiTestResultResponse resultsV2;
        private final PersonalizationVisualization visualizationLevels;

        /* JADX WARN: Multi-variable type inference failed */
        public Embedded() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Embedded copy$default(Embedded embedded, MimiTestResultResponse mimiTestResultResponse, PersonalizationVisualization personalizationVisualization, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mimiTestResultResponse = embedded.resultsV2;
            }
            if ((i3 & 2) != 0) {
                personalizationVisualization = embedded.visualizationLevels;
            }
            return embedded.copy(mimiTestResultResponse, personalizationVisualization);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MimiTestResultResponse getResultsV2() {
            return this.resultsV2;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PersonalizationVisualization getVisualizationLevels() {
            return this.visualizationLevels;
        }

        public final Embedded copy(MimiTestResultResponse resultsV2, PersonalizationVisualization visualizationLevels) {
            return new Embedded(resultsV2, visualizationLevels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Embedded)) {
                return false;
            }
            Embedded embedded = (Embedded) other;
            return h.b(this.resultsV2, embedded.resultsV2) && h.b(this.visualizationLevels, embedded.visualizationLevels);
        }

        public final MimiTestResultResponse getResultsV2() {
            return this.resultsV2;
        }

        public final PersonalizationVisualization getVisualizationLevels() {
            return this.visualizationLevels;
        }

        public int hashCode() {
            MimiTestResultResponse mimiTestResultResponse = this.resultsV2;
            int iHashCode = (mimiTestResultResponse == null ? 0 : mimiTestResultResponse.hashCode()) * 31;
            PersonalizationVisualization personalizationVisualization = this.visualizationLevels;
            return iHashCode + (personalizationVisualization != null ? personalizationVisualization.hashCode() : 0);
        }

        public String toString() {
            return "Embedded(resultsV2=" + this.resultsV2 + ", visualizationLevels=" + this.visualizationLevels + ')';
        }

        public Embedded(MimiTestResultResponse mimiTestResultResponse, PersonalizationVisualization personalizationVisualization) {
            this.resultsV2 = mimiTestResultResponse;
            this.visualizationLevels = personalizationVisualization;
        }

        public /* synthetic */ Embedded(MimiTestResultResponse mimiTestResultResponse, PersonalizationVisualization personalizationVisualization, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : mimiTestResultResponse, (i3 & 2) != 0 ? null : personalizationVisualization);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001e"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$Metadata;", "", "sdkVersion", "", "host", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Host;", "client", "Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Client;", "engineVersion", "(Ljava/lang/String;Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Host;Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Client;Ljava/lang/String;)V", "getClient", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Client;", "getEngineVersion", "()Ljava/lang/String;", "getHost", "()Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Host;", "getSdkVersion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Client", "Host", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Metadata {
        private final Client client;
        private final String engineVersion;
        private final Host host;
        private final String sdkVersion;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Client;", "", "id", "", "version", "name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Client {
            private final String id;
            private final String name;
            private final String version;

            public Client(String str, String str2, String str3) {
                this.id = str;
                this.version = str2;
                this.name = str3;
            }

            public static /* synthetic */ Client copy$default(Client client, String str, String str2, String str3, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = client.id;
                }
                if ((i3 & 2) != 0) {
                    str2 = client.version;
                }
                if ((i3 & 4) != 0) {
                    str3 = client.name;
                }
                return client.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVersion() {
                return this.version;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final Client copy(String id2, String version, String name) {
                return new Client(id2, version, name);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Client)) {
                    return false;
                }
                Client client = (Client) other;
                return h.b(this.id, client.id) && h.b(this.version, client.version) && h.b(this.name, client.name);
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getVersion() {
                return this.version;
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.version;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.name;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("Client(id=");
                sb2.append(this.id);
                sb2.append(", version=");
                sb2.append(this.version);
                sb2.append(", name=");
                return o.t(sb2, this.name, ')');
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Host;", "", "type", "", "version", "region", az.f24034N, "model", "volumeStepCount", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getLanguage", "()Ljava/lang/String;", "getModel", "getRegion", "getType", "getVersion", "getVolumeStepCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lio/mimi/sdk/core/model/tests/HearingTest$Metadata$Host;", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Host {
            private final String language;
            private final String model;
            private final String region;
            private final String type;
            private final String version;
            private final Integer volumeStepCount;

            public Host(String str, String str2, String str3, String str4, String str5, Integer num) {
                this.type = str;
                this.version = str2;
                this.region = str3;
                this.language = str4;
                this.model = str5;
                this.volumeStepCount = num;
            }

            public static /* synthetic */ Host copy$default(Host host, String str, String str2, String str3, String str4, String str5, Integer num, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = host.type;
                }
                if ((i3 & 2) != 0) {
                    str2 = host.version;
                }
                if ((i3 & 4) != 0) {
                    str3 = host.region;
                }
                if ((i3 & 8) != 0) {
                    str4 = host.language;
                }
                if ((i3 & 16) != 0) {
                    str5 = host.model;
                }
                if ((i3 & 32) != 0) {
                    num = host.volumeStepCount;
                }
                String str6 = str5;
                Integer num2 = num;
                return host.copy(str, str2, str3, str4, str6, num2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getType() {
                return this.type;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVersion() {
                return this.version;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getRegion() {
                return this.region;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getModel() {
                return this.model;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Integer getVolumeStepCount() {
                return this.volumeStepCount;
            }

            public final Host copy(String type, String version, String region, String language, String model, Integer volumeStepCount) {
                return new Host(type, version, region, language, model, volumeStepCount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Host)) {
                    return false;
                }
                Host host = (Host) other;
                return h.b(this.type, host.type) && h.b(this.version, host.version) && h.b(this.region, host.region) && h.b(this.language, host.language) && h.b(this.model, host.model) && h.b(this.volumeStepCount, host.volumeStepCount);
            }

            public final String getLanguage() {
                return this.language;
            }

            public final String getModel() {
                return this.model;
            }

            public final String getRegion() {
                return this.region;
            }

            public final String getType() {
                return this.type;
            }

            public final String getVersion() {
                return this.version;
            }

            public final Integer getVolumeStepCount() {
                return this.volumeStepCount;
            }

            public int hashCode() {
                String str = this.type;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.version;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.region;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.language;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.model;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                Integer num = this.volumeStepCount;
                return iHashCode5 + (num != null ? num.hashCode() : 0);
            }

            public String toString() {
                return "Host(type=" + this.type + ", version=" + this.version + ", region=" + this.region + ", language=" + this.language + ", model=" + this.model + ", volumeStepCount=" + this.volumeStepCount + ')';
            }
        }

        public Metadata(String str, Host host, Client client, String str2) {
            this.sdkVersion = str;
            this.host = host;
            this.client = client;
            this.engineVersion = str2;
        }

        public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, Host host, Client client, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = metadata.sdkVersion;
            }
            if ((i3 & 2) != 0) {
                host = metadata.host;
            }
            if ((i3 & 4) != 0) {
                client = metadata.client;
            }
            if ((i3 & 8) != 0) {
                str2 = metadata.engineVersion;
            }
            return metadata.copy(str, host, client, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSdkVersion() {
            return this.sdkVersion;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Host getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Client getClient() {
            return this.client;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEngineVersion() {
            return this.engineVersion;
        }

        public final Metadata copy(String sdkVersion, Host host, Client client, String engineVersion) {
            return new Metadata(sdkVersion, host, client, engineVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return h.b(this.sdkVersion, metadata.sdkVersion) && h.b(this.host, metadata.host) && h.b(this.client, metadata.client) && h.b(this.engineVersion, metadata.engineVersion);
        }

        public final Client getClient() {
            return this.client;
        }

        public final String getEngineVersion() {
            return this.engineVersion;
        }

        public final Host getHost() {
            return this.host;
        }

        public final String getSdkVersion() {
            return this.sdkVersion;
        }

        public int hashCode() {
            String str = this.sdkVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Host host = this.host;
            int iHashCode2 = (iHashCode + (host == null ? 0 : host.hashCode())) * 31;
            Client client = this.client;
            int iHashCode3 = (iHashCode2 + (client == null ? 0 : client.hashCode())) * 31;
            String str2 = this.engineVersion;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Metadata(sdkVersion=");
            sb2.append(this.sdkVersion);
            sb2.append(", host=");
            sb2.append(this.host);
            sb2.append(", client=");
            sb2.append(this.client);
            sb2.append(", engineVersion=");
            return o.t(sb2, this.engineVersion, ')');
        }
    }

    public HearingTest(String str, Metadata metadata, List<TestRun> runs, @com.squareup.moshi.h(name = "_embedded") Embedded embedded) {
        h.g(metadata, "metadata");
        h.g(runs, "runs");
        this.id = str;
        this.metadata = metadata;
        this.runs = runs;
        this.embedded = embedded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HearingTest copy$default(HearingTest hearingTest, String str, Metadata metadata, List list, Embedded embedded, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hearingTest.id;
        }
        if ((i3 & 2) != 0) {
            metadata = hearingTest.metadata;
        }
        if ((i3 & 4) != 0) {
            list = hearingTest.runs;
        }
        if ((i3 & 8) != 0) {
            embedded = hearingTest.embedded;
        }
        return hearingTest.copy(str, metadata, list, embedded);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final List<TestRun> component3() {
        return this.runs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Embedded getEmbedded() {
        return this.embedded;
    }

    public final HearingTest copy(String id2, Metadata metadata, List<TestRun> runs, @com.squareup.moshi.h(name = "_embedded") Embedded embedded) {
        h.g(metadata, "metadata");
        h.g(runs, "runs");
        return new HearingTest(id2, metadata, runs, embedded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HearingTest)) {
            return false;
        }
        HearingTest hearingTest = (HearingTest) other;
        return h.b(this.id, hearingTest.id) && h.b(this.metadata, hearingTest.metadata) && h.b(this.runs, hearingTest.runs) && h.b(this.embedded, hearingTest.embedded);
    }

    public final Embedded getEmbedded() {
        return this.embedded;
    }

    public final String getId() {
        return this.id;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final List<TestRun> getRuns() {
        return this.runs;
    }

    public int hashCode() {
        String str = this.id;
        int iE = o.e(this.runs, (this.metadata.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31);
        Embedded embedded = this.embedded;
        return iE + (embedded != null ? embedded.hashCode() : 0);
    }

    public final Long timestamp() {
        Object obj;
        kotlin.sequences.h hVarB0 = m.b0(s.u0(this.runs), new Function1() { // from class: io.mimi.sdk.core.model.tests.HearingTest.timestamp.1
            @Override // kotlin.jvm.functions.Function1
            public final Long invoke(TestRun it) {
                h.g(it, "it");
                Object obj2 = it.getResults().get("timestamp");
                Double d10 = obj2 instanceof Double ? (Double) obj2 : null;
                if (d10 != null) {
                    return Long.valueOf((long) d10.doubleValue());
                }
                return null;
            }
        });
        Comparator comparator = new Comparator() { // from class: io.mimi.sdk.core.model.tests.HearingTest$timestamp$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t3, T t8) {
                return R5.a.l(Long.valueOf(((Number) t3).longValue()), Long.valueOf(((Number) t8).longValue()));
            }
        };
        ArrayList arrayList = new ArrayList();
        Iterator it = hVarB0.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        x.k0(arrayList, comparator);
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = it2.next();
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Long) obj;
    }

    public String toString() {
        return "HearingTest(id=" + this.id + ", metadata=" + this.metadata + ", runs=" + this.runs + ", embedded=" + this.embedded + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cBE\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0016\b\u0003\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0003JM\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\u0016\b\u0003\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001d"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$TestRun;", "", "id", "", "metadata", "Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata;", "results", "", "noiseReport", "(Ljava/lang/String;Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata;Ljava/util/Map;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getMetadata", "()Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata;", "getNoiseReport", "()Ljava/util/Map;", "getResults", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Metadata", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class TestRun {
        private final String id;
        private final Metadata metadata;
        private final Map<String, Object> noiseReport;
        private final Map<String, Object> results;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata;", "", "headphone", "Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata$HeadphoneInfo;", "sampleRate", "", "(Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata$HeadphoneInfo;Ljava/lang/Double;)V", "getHeadphone", "()Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata$HeadphoneInfo;", "getSampleRate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "copy", "(Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata$HeadphoneInfo;Ljava/lang/Double;)Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata;", "equals", "", "other", "hashCode", "", "toString", "", "HeadphoneInfo", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Metadata {
            private final HeadphoneInfo headphone;
            private final Double sampleRate;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata$HeadphoneInfo;", "", "id", "", "connected", "", "connectionType", "Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "(Ljava/lang/String;Ljava/lang/Boolean;Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;)V", "getConnected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConnectionType", "()Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;)Lio/mimi/sdk/core/model/tests/HearingTest$TestRun$Metadata$HeadphoneInfo;", "equals", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final /* data */ class HeadphoneInfo {
                private final Boolean connected;
                private final Headphone.ConnectionType connectionType;
                private final String id;

                public HeadphoneInfo(String str, Boolean bool, Headphone.ConnectionType connectionType) {
                    this.id = str;
                    this.connected = bool;
                    this.connectionType = connectionType;
                }

                public static /* synthetic */ HeadphoneInfo copy$default(HeadphoneInfo headphoneInfo, String str, Boolean bool, Headphone.ConnectionType connectionType, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        str = headphoneInfo.id;
                    }
                    if ((i3 & 2) != 0) {
                        bool = headphoneInfo.connected;
                    }
                    if ((i3 & 4) != 0) {
                        connectionType = headphoneInfo.connectionType;
                    }
                    return headphoneInfo.copy(str, bool, connectionType);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final Boolean getConnected() {
                    return this.connected;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final Headphone.ConnectionType getConnectionType() {
                    return this.connectionType;
                }

                public final HeadphoneInfo copy(String id2, Boolean connected, Headphone.ConnectionType connectionType) {
                    return new HeadphoneInfo(id2, connected, connectionType);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof HeadphoneInfo)) {
                        return false;
                    }
                    HeadphoneInfo headphoneInfo = (HeadphoneInfo) other;
                    return h.b(this.id, headphoneInfo.id) && h.b(this.connected, headphoneInfo.connected) && this.connectionType == headphoneInfo.connectionType;
                }

                public final Boolean getConnected() {
                    return this.connected;
                }

                public final Headphone.ConnectionType getConnectionType() {
                    return this.connectionType;
                }

                public final String getId() {
                    return this.id;
                }

                public int hashCode() {
                    String str = this.id;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    Boolean bool = this.connected;
                    int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
                    Headphone.ConnectionType connectionType = this.connectionType;
                    return iHashCode2 + (connectionType != null ? connectionType.hashCode() : 0);
                }

                public String toString() {
                    return "HeadphoneInfo(id=" + this.id + ", connected=" + this.connected + ", connectionType=" + this.connectionType + ')';
                }
            }

            public Metadata(HeadphoneInfo headphoneInfo, Double d10) {
                this.headphone = headphoneInfo;
                this.sampleRate = d10;
            }

            public static /* synthetic */ Metadata copy$default(Metadata metadata, HeadphoneInfo headphoneInfo, Double d10, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    headphoneInfo = metadata.headphone;
                }
                if ((i3 & 2) != 0) {
                    d10 = metadata.sampleRate;
                }
                return metadata.copy(headphoneInfo, d10);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final HeadphoneInfo getHeadphone() {
                return this.headphone;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Double getSampleRate() {
                return this.sampleRate;
            }

            public final Metadata copy(HeadphoneInfo headphone, Double sampleRate) {
                return new Metadata(headphone, sampleRate);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Metadata)) {
                    return false;
                }
                Metadata metadata = (Metadata) other;
                return h.b(this.headphone, metadata.headphone) && h.b(this.sampleRate, metadata.sampleRate);
            }

            public final HeadphoneInfo getHeadphone() {
                return this.headphone;
            }

            public final Double getSampleRate() {
                return this.sampleRate;
            }

            public int hashCode() {
                HeadphoneInfo headphoneInfo = this.headphone;
                int iHashCode = (headphoneInfo == null ? 0 : headphoneInfo.hashCode()) * 31;
                Double d10 = this.sampleRate;
                return iHashCode + (d10 != null ? d10.hashCode() : 0);
            }

            public String toString() {
                return "Metadata(headphone=" + this.headphone + ", sampleRate=" + this.sampleRate + ')';
            }
        }

        public TestRun(String str, Metadata metadata, Map<String, ? extends Object> results, @com.squareup.moshi.h(name = "noise") Map<String, ? extends Object> map) {
            h.g(metadata, "metadata");
            h.g(results, "results");
            this.id = str;
            this.metadata = metadata;
            this.results = results;
            this.noiseReport = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TestRun copy$default(TestRun testRun, String str, Metadata metadata, Map map, Map map2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = testRun.id;
            }
            if ((i3 & 2) != 0) {
                metadata = testRun.metadata;
            }
            if ((i3 & 4) != 0) {
                map = testRun.results;
            }
            if ((i3 & 8) != 0) {
                map2 = testRun.noiseReport;
            }
            return testRun.copy(str, metadata, map, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Metadata getMetadata() {
            return this.metadata;
        }

        public final Map<String, Object> component3() {
            return this.results;
        }

        public final Map<String, Object> component4() {
            return this.noiseReport;
        }

        public final TestRun copy(String id2, Metadata metadata, Map<String, ? extends Object> results, @com.squareup.moshi.h(name = "noise") Map<String, ? extends Object> noiseReport) {
            h.g(metadata, "metadata");
            h.g(results, "results");
            return new TestRun(id2, metadata, results, noiseReport);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TestRun)) {
                return false;
            }
            TestRun testRun = (TestRun) other;
            return h.b(this.id, testRun.id) && h.b(this.metadata, testRun.metadata) && h.b(this.results, testRun.results) && h.b(this.noiseReport, testRun.noiseReport);
        }

        public final String getId() {
            return this.id;
        }

        public final Metadata getMetadata() {
            return this.metadata;
        }

        public final Map<String, Object> getNoiseReport() {
            return this.noiseReport;
        }

        public final Map<String, Object> getResults() {
            return this.results;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (this.results.hashCode() + ((this.metadata.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31;
            Map<String, Object> map = this.noiseReport;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("TestRun(id=");
            sb2.append(this.id);
            sb2.append(", metadata=");
            sb2.append(this.metadata);
            sb2.append(", results=");
            sb2.append(this.results);
            sb2.append(", noiseReport=");
            return d1.t(sb2, this.noiseReport, ')');
        }

        public /* synthetic */ TestRun(String str, Metadata metadata, Map map, Map map2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, metadata, map, (i3 & 8) != 0 ? null : map2);
        }
    }

    public /* synthetic */ HearingTest(String str, Metadata metadata, List list, Embedded embedded, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, metadata, list, (i3 & 8) != 0 ? null : embedded);
    }
}
