package com.baidu.vi;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class a extends Handler {
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        AudioRecorder audioRecorder = ((AudioRecorder.a) message.obj).f19172a;
        int i3 = message.what;
        if (i3 != 1) {
            if (i3 == 2 && audioRecorder.f19170h) {
                audioRecorder.onReadError();
                return;
            }
            return;
        }
        if (audioRecorder.f19170h) {
            Object obj = message.obj;
            audioRecorder.onReadData(((AudioRecorder.a) obj).f19173b, ((AudioRecorder.a) obj).c);
        }
    }
}
