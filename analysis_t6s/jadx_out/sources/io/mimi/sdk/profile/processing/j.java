package io.mimi.sdk.profile.processing;

import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UpDownPreset f31888a;

    public j(UpDownPreset upDownPreset) {
        this.f31888a = upDownPreset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && kotlin.jvm.internal.h.b(this.f31888a, ((j) obj).f31888a);
    }

    public final int hashCode() {
        UpDownPreset upDownPreset = this.f31888a;
        if (upDownPreset == null) {
            return 0;
        }
        return upDownPreset.hashCode();
    }

    public final String toString() {
        return "UpDownPresetChanged(upDownPreset=" + this.f31888a + ')';
    }
}
