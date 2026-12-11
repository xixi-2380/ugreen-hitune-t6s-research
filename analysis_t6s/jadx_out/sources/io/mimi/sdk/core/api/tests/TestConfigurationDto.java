package io.mimi.sdk.core.api.tests;

import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestConfigurationDto;", "", "testType", "", "metadata", "Lio/mimi/sdk/core/api/tests/TestTypeMetadataDto;", "(Ljava/lang/String;Lio/mimi/sdk/core/api/tests/TestTypeMetadataDto;)V", "getMetadata", "()Lio/mimi/sdk/core/api/tests/TestTypeMetadataDto;", "getTestType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TestConfigurationDto {
    private final TestTypeMetadataDto metadata;
    private final String testType;

    public TestConfigurationDto(String testType, TestTypeMetadataDto testTypeMetadataDto) {
        h.g(testType, "testType");
        this.testType = testType;
        this.metadata = testTypeMetadataDto;
    }

    public static /* synthetic */ TestConfigurationDto copy$default(TestConfigurationDto testConfigurationDto, String str, TestTypeMetadataDto testTypeMetadataDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = testConfigurationDto.testType;
        }
        if ((i3 & 2) != 0) {
            testTypeMetadataDto = testConfigurationDto.metadata;
        }
        return testConfigurationDto.copy(str, testTypeMetadataDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTestType() {
        return this.testType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TestTypeMetadataDto getMetadata() {
        return this.metadata;
    }

    public final TestConfigurationDto copy(String testType, TestTypeMetadataDto metadata) {
        h.g(testType, "testType");
        return new TestConfigurationDto(testType, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestConfigurationDto)) {
            return false;
        }
        TestConfigurationDto testConfigurationDto = (TestConfigurationDto) other;
        return h.b(this.testType, testConfigurationDto.testType) && h.b(this.metadata, testConfigurationDto.metadata);
    }

    public final TestTypeMetadataDto getMetadata() {
        return this.metadata;
    }

    public final String getTestType() {
        return this.testType;
    }

    public int hashCode() {
        int iHashCode = this.testType.hashCode() * 31;
        TestTypeMetadataDto testTypeMetadataDto = this.metadata;
        return iHashCode + (testTypeMetadataDto == null ? 0 : testTypeMetadataDto.hashCode());
    }

    public String toString() {
        return "TestConfigurationDto(testType=" + this.testType + ", metadata=" + this.metadata + ')';
    }
}
