package com.facebook.react.runtime;

import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.react.bridge.Callback;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20349a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20350b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f20353f;

    public /* synthetic */ j(ReactHostImpl reactHostImpl, String str, int i3, String str2, Callback callback) {
        this.f20351d = reactHostImpl;
        this.c = str;
        this.f20350b = i3;
        this.f20352e = str2;
        this.f20353f = callback;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f20349a) {
            case 0:
                return ReactHostImpl.registerSegment$lambda$18((ReactHostImpl) this.f20351d, this.c, this.f20350b, (String) this.f20352e, (Callback) this.f20353f, (ReactInstance) obj);
            default:
                com.ugreen.unisdk.h6magic.custom.ota.g gVar = (com.ugreen.unisdk.h6magic.custom.ota.g) this.f20351d;
                y yVar = (y) this.f20352e;
                File file = (File) this.f20353f;
                int iIntValue = ((Integer) obj).intValue();
                Ref$LongRef ref$LongRef = new Ref$LongRef();
                if (iIntValue == 1) {
                    ref$LongRef.element = OkHttpUtils.DEFAULT_MILLISECONDS;
                }
                gVar.f29894h.postDelayed(new com.jieli.bmp_convert.a(gVar, ref$LongRef, yVar, file, this.f20350b, this.c), ref$LongRef.element);
                return kotlin.m.f33901a;
        }
    }

    public /* synthetic */ j(com.ugreen.unisdk.h6magic.custom.ota.g gVar, y yVar, File file, int i3, String str) {
        this.f20351d = gVar;
        this.f20352e = yVar;
        this.f20353f = file;
        this.f20350b = i3;
        this.c = str;
    }
}
