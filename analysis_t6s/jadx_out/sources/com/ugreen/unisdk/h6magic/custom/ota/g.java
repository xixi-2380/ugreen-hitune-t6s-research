package com.ugreen.unisdk.h6magic.custom.ota;

import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.resource.bitmap.y;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public volatile int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f29890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f29891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f29892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile FileInputStream f29893g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f29888a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f29889b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f29894h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f29895i = D.c(L.f35055b);

    public static void c(String str) {
        boolean z10 = l.f27667a;
        Log.e(a.class.getSimpleName(), str);
    }

    public final void a(y yVar) {
        this.f29892f = false;
        try {
            FileInputStream fileInputStream = this.f29893g;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (IOException e10) {
            if (yVar != null) {
                yVar.y(WebSocketProtocol.CLOSE_NO_STATUS_CODE, "Resource cleanup failed: " + e10.getMessage());
            }
        } finally {
            this.f29893g = null;
        }
    }

    public final void b(p212qa.d dVar, boolean z10, byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02X ", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
        }
        String string = sb2.toString();
        h.f(string, "toString(...)");
        c("发送命令：isNoResponse = " + z10 + " " + string);
        com.ugreen.unisdk.h6magic.utlis.a aVar = p212qa.b.f37472a;
        p212qa.b.a(new p056e1.h(25, this, dVar), z10, bArr);
    }
}
