package io.mimi.sdk.core.model.tests;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestConfiguration;", "", "testType", "Lio/mimi/sdk/core/model/tests/MimiTestType;", "(Lio/mimi/sdk/core/model/tests/MimiTestType;)V", "getTestType", "()Lio/mimi/sdk/core/model/tests/MimiTestType;", "Mt", "Ptt", "Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Mt;", "Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Ptt;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MimiTestConfiguration {
    private final MimiTestType testType;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Mt;", "Lio/mimi/sdk/core/model/tests/MimiTestConfiguration;", "metadata", "Lio/mimi/sdk/core/model/tests/MimiMtMetadata;", "(Lio/mimi/sdk/core/model/tests/MimiMtMetadata;)V", "getMetadata", "()Lio/mimi/sdk/core/model/tests/MimiMtMetadata;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Mt extends MimiTestConfiguration {
        private final MimiMtMetadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Mt(MimiMtMetadata metadata) {
            super(MimiTestType.MT, null);
            h.g(metadata, "metadata");
            this.metadata = metadata;
        }

        public static /* synthetic */ Mt copy$default(Mt mt, MimiMtMetadata mimiMtMetadata, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mimiMtMetadata = mt.metadata;
            }
            return mt.copy(mimiMtMetadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MimiMtMetadata getMetadata() {
            return this.metadata;
        }

        public final Mt copy(MimiMtMetadata metadata) {
            h.g(metadata, "metadata");
            return new Mt(metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Mt) && h.b(this.metadata, ((Mt) other).metadata);
        }

        public final MimiMtMetadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return this.metadata.hashCode();
        }

        public String toString() {
            return "Mt(metadata=" + this.metadata + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestConfiguration$Ptt;", "Lio/mimi/sdk/core/model/tests/MimiTestConfiguration;", "metadata", "Lio/mimi/sdk/core/model/tests/MimiPttMetadata;", "(Lio/mimi/sdk/core/model/tests/MimiPttMetadata;)V", "getMetadata", "()Lio/mimi/sdk/core/model/tests/MimiPttMetadata;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Ptt extends MimiTestConfiguration {
        private final MimiPttMetadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ptt(MimiPttMetadata metadata) {
            super(MimiTestType.PTT, null);
            h.g(metadata, "metadata");
            this.metadata = metadata;
        }

        public static /* synthetic */ Ptt copy$default(Ptt ptt, MimiPttMetadata mimiPttMetadata, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mimiPttMetadata = ptt.metadata;
            }
            return ptt.copy(mimiPttMetadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MimiPttMetadata getMetadata() {
            return this.metadata;
        }

        public final Ptt copy(MimiPttMetadata metadata) {
            h.g(metadata, "metadata");
            return new Ptt(metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ptt) && h.b(this.metadata, ((Ptt) other).metadata);
        }

        public final MimiPttMetadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return this.metadata.hashCode();
        }

        public String toString() {
            return "Ptt(metadata=" + this.metadata + ')';
        }
    }

    public /* synthetic */ MimiTestConfiguration(MimiTestType mimiTestType, DefaultConstructorMarker defaultConstructorMarker) {
        this(mimiTestType);
    }

    public final MimiTestType getTestType() {
        return this.testType;
    }

    private MimiTestConfiguration(MimiTestType mimiTestType) {
        this.testType = mimiTestType;
    }
}
