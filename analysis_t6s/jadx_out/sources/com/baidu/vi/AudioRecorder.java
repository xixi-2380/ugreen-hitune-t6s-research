package com.baidu.vi;

import android.media.AudioRecord;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioRecorder {
    private static Handler j = new com.baidu.vi.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile AudioRecord f19164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19165b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f19170h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f19171i = new Object();
    private Thread k = new b(this, "AudioRecorder-Record");

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AudioRecorder f19172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte[] f19173b;
        int c;

        public a(AudioRecorder audioRecorder, byte[] bArr, int i3) {
            this.f19172a = audioRecorder;
            this.f19173b = bArr;
            this.c = i3;
        }
    }

    public AudioRecorder(int i3, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f19167e = true;
        if (i11 == 8) {
            this.f19166d = 3;
        } else {
            this.f19166d = 2;
        }
        if (i12 == 2) {
            this.c = 3;
        } else {
            this.c = 2;
        }
        this.f19167e = i15 == 1;
        this.f19165b = i10;
        this.f19169g = i13;
        this.f19168f = i14;
    }

    public native void onReadData(byte[] bArr, int i3);

    public native void onReadError();

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f19167e) {
            a aVar = new a(this, null, 0);
            Handler handler = j;
            handler.sendMessage(handler.obtainMessage(2, aVar));
        } else if (this.f19170h) {
            onReadError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr, int i3) {
        if (this.f19167e) {
            a aVar = new a(this, bArr, i3);
            Handler handler = j;
            handler.sendMessage(handler.obtainMessage(1, aVar));
        } else if (this.f19170h) {
            onReadData(bArr, i3);
        }
    }
}
