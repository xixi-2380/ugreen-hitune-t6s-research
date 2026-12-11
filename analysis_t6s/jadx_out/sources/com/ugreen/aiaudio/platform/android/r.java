package com.ugreen.aiaudio.platform.android;

import android.media.AudioDeviceInfo;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27268b;
    public final AudioDeviceInfo c;

    public r(int i3, boolean z10, AudioDeviceInfo audioDeviceInfo) {
        this.f27267a = i3;
        this.f27268b = z10;
        this.c = audioDeviceInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f27267a == rVar.f27267a && this.f27268b == rVar.f27268b && kotlin.jvm.internal.h.b(this.c, rVar.c);
    }

    public final int hashCode() {
        int iE = d1.e(Integer.hashCode(this.f27267a) * 31, 31, this.f27268b);
        AudioDeviceInfo audioDeviceInfo = this.c;
        return iE + (audioDeviceInfo == null ? 0 : audioDeviceInfo.hashCode());
    }

    public final String toString() {
        return "Snapshot(mode=" + this.f27267a + ", bluetoothScoOn=" + this.f27268b + ", communicationDevice=" + this.c + ")";
    }
}
