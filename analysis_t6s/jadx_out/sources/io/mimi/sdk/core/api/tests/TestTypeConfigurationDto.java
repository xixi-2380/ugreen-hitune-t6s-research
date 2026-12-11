package io.mimi.sdk.core.api.tests;

import D0.c;
import androidx.compose.foundation.text.o;
import com.squareup.moshi.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestTypeConfigurationDto;", "", "configurations", "", "Lio/mimi/sdk/core/api/tests/TestConfigurationDto;", "selected", "", "supported", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getConfigurations", "()Ljava/util/List;", "getSelected", "getSupported", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@l(generateAdapter = true)
public final /* data */ class TestTypeConfigurationDto {
    private final List<TestConfigurationDto> configurations;
    private final List<String> selected;
    private final List<String> supported;

    public TestTypeConfigurationDto(List<TestConfigurationDto> configurations, List<String> selected, List<String> supported) {
        h.g(configurations, "configurations");
        h.g(selected, "selected");
        h.g(supported, "supported");
        this.configurations = configurations;
        this.selected = selected;
        this.supported = supported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TestTypeConfigurationDto copy$default(TestTypeConfigurationDto testTypeConfigurationDto, List list, List list2, List list3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = testTypeConfigurationDto.configurations;
        }
        if ((i3 & 2) != 0) {
            list2 = testTypeConfigurationDto.selected;
        }
        if ((i3 & 4) != 0) {
            list3 = testTypeConfigurationDto.supported;
        }
        return testTypeConfigurationDto.copy(list, list2, list3);
    }

    public final List<TestConfigurationDto> component1() {
        return this.configurations;
    }

    public final List<String> component2() {
        return this.selected;
    }

    public final List<String> component3() {
        return this.supported;
    }

    public final TestTypeConfigurationDto copy(List<TestConfigurationDto> configurations, List<String> selected, List<String> supported) {
        h.g(configurations, "configurations");
        h.g(selected, "selected");
        h.g(supported, "supported");
        return new TestTypeConfigurationDto(configurations, selected, supported);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestTypeConfigurationDto)) {
            return false;
        }
        TestTypeConfigurationDto testTypeConfigurationDto = (TestTypeConfigurationDto) other;
        return h.b(this.configurations, testTypeConfigurationDto.configurations) && h.b(this.selected, testTypeConfigurationDto.selected) && h.b(this.supported, testTypeConfigurationDto.supported);
    }

    public final List<TestConfigurationDto> getConfigurations() {
        return this.configurations;
    }

    public final List<String> getSelected() {
        return this.selected;
    }

    public final List<String> getSupported() {
        return this.supported;
    }

    public int hashCode() {
        return this.supported.hashCode() + o.e(this.selected, this.configurations.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TestTypeConfigurationDto(configurations=");
        sb2.append(this.configurations);
        sb2.append(", selected=");
        sb2.append(this.selected);
        sb2.append(", supported=");
        return c.o(sb2, this.supported, ')');
    }
}
