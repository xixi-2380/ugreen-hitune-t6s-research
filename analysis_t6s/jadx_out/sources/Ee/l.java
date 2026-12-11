package Ee;

import B4.RunnableC0163c;
import android.media.AudioRecord;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {
    public static final int j = AudioRecord.getMinBufferSize(16000, 16, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioRecord f1489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Thread f1490b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p070f1.a f1491d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FileOutputStream f1494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public File f1495h;
    public boolean c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SimpleDateFormat f1492e = new SimpleDateFormat("yyyy-MM-dd_HH-mm");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1493f = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f1496i = 0.0d;

    public l() {
        new B6.a(this, 3);
    }

    public final void a(p070f1.a aVar) {
        if (this.c) {
            return;
        }
        this.c = true;
        this.f1496i = 7680.0d;
        this.f1491d = aVar;
        this.f1489a = new AudioRecord(7, 16000, 16, 2, j);
        this.f1493f = AiAgentSdk.getInstance().getSdkPath() + "cache/app_" + androidx.compose.foundation.text.o.m(this.f1492e.format(new Date(System.currentTimeMillis())), ".pcm");
        File file = new File(this.f1493f);
        this.f1495h = file;
        if (!file.exists()) {
            this.f1495h.getParentFile().mkdirs();
        }
        try {
            this.f1494g = new FileOutputStream(this.f1495h);
            Thread thread = new Thread(new RunnableC0163c(this, 2));
            this.f1490b = thread;
            thread.start();
        } catch (FileNotFoundException e10) {
            throw new RuntimeException(e10);
        }
    }
}
