package com.jieli.bmp_convert;

import com.bumptech.glide.load.resource.bitmap.y;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.unisdk.h6magic.custom.ota.c;
import com.ugreen.unisdk.h6magic.custom.ota.g;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22705a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22706b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f22709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f22710g;

    public /* synthetic */ a(BmpConvert bmpConvert, OnConvertListener onConvertListener, String str, ConvertParam convertParam, int i3, String str2) {
        this.f22707d = bmpConvert;
        this.f22708e = onConvertListener;
        this.c = str;
        this.f22710g = convertParam;
        this.f22706b = i3;
        this.f22709f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22705a) {
            case 0:
                ((BmpConvert) this.f22707d).a((OnConvertListener) this.f22708e, this.c, (ConvertParam) this.f22710g, this.f22706b, (String) this.f22709f);
                break;
            default:
                g gVar = (g) this.f22707d;
                Ref$LongRef ref$LongRef = (Ref$LongRef) this.f22708e;
                y yVar = (y) this.f22709f;
                File file = (File) this.f22710g;
                int i3 = this.f22706b;
                String str = this.c;
                String str2 = "发送文件头 success...... delayTime: " + ref$LongRef.element;
                gVar.getClass();
                g.c(str2);
                String log = "OTA开始 文件大小：" + gVar.f29890d;
                h.g(log, "log");
                boolean z10 = l.f27667a;
                Log.e("FatFileHelper", log);
                gVar.f29893g = new FileInputStream(file);
                gVar.f29892f = true;
                gVar.f29889b.execute(new c(gVar, i3, yVar, str));
                break;
        }
    }

    public /* synthetic */ a(g gVar, Ref$LongRef ref$LongRef, y yVar, File file, int i3, String str) {
        this.f22707d = gVar;
        this.f22708e = ref$LongRef;
        this.f22709f = yVar;
        this.f22710g = file;
        this.f22706b = i3;
        this.c = str;
    }
}
