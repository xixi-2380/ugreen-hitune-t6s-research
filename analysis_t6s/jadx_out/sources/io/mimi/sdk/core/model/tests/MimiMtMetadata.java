package io.mimi.sdk.core.model.tests;

import androidx.compose.foundation.text.o;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiMtMetadata;", "", ReactTextInputShadowNode.PROP_PLACEHOLDER, "", "(Ljava/lang/String;)V", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiMtMetadata {
    private final transient String placeholder;

    /* JADX WARN: Multi-variable type inference failed */
    public MimiMtMetadata() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getPlaceholder() {
        return this.placeholder;
    }

    public static /* synthetic */ MimiMtMetadata copy$default(MimiMtMetadata mimiMtMetadata, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiMtMetadata.placeholder;
        }
        return mimiMtMetadata.copy(str);
    }

    public final MimiMtMetadata copy(String placeholder) {
        return new MimiMtMetadata(placeholder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MimiMtMetadata) && h.b(this.placeholder, ((MimiMtMetadata) other).placeholder);
    }

    public int hashCode() {
        String str = this.placeholder;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return o.t(new StringBuilder("MimiMtMetadata(placeholder="), this.placeholder, ')');
    }

    public MimiMtMetadata(String str) {
        this.placeholder = str;
    }

    public /* synthetic */ MimiMtMetadata(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str);
    }
}
