package com.ugreen.aiaudio.platform.android;

import android.media.AudioDeviceInfo;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27261b;
    public final AudioDeviceInfo c;

    public m(int i3, boolean z10, AudioDeviceInfo audioDeviceInfo) {
        this.f27260a = i3;
        this.f27261b = z10;
        this.c = audioDeviceInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f27260a == mVar.f27260a && this.f27261b == mVar.f27261b && kotlin.jvm.internal.h.b(this.c, mVar.c);
    }

    public final int hashCode() {
        int iE = d1.e(Integer.hashCode(this.f27260a) * 31, 31, this.f27261b);
        AudioDeviceInfo audioDeviceInfo = this.c;
        return iE + (audioDeviceInfo == null ? 0 : audioDeviceInfo.hashCode());
    }

    public final String toString() {
        return "Snapshot(mode=" + this.f27260a + ", speakerphone=" + this.f27261b + ", communicationDevice=" + this.c + ")";
    }
}
