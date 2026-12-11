package com.baidu.vi;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AudioRecorder f19190a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AudioRecorder audioRecorder, String str) {
        super(str);
        this.f19190a = audioRecorder;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(-19);
        this.f19190a.f19164a.startRecording();
        int i3 = 0;
        while (this.f19190a.f19170h) {
            byte[] bArr = new byte[this.f19190a.f19168f];
            if (this.f19190a.f19164a != null) {
                i3 = this.f19190a.f19164a.read(bArr, 0, this.f19190a.f19168f);
            }
            if (i3 == -3 || i3 == -2 || i3 == -1 || i3 == 0) {
                this.f19190a.a();
            } else {
                this.f19190a.a(bArr, i3);
            }
        }
    }
}
