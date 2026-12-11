package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import Nb.AbstractC0241a;
import Ne.d;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bumptech.glide.c;
import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;
import p161m8.a;
import p256u8.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SpeechAigcFeature$f$a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpeechAigcFeature f26882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26883b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechAigcFeature$f$a(SpeechAigcFeature speechAigcFeature, int i3, int i10) {
        super(1);
        this.f26882a = speechAigcFeature;
        this.f26883b = i3;
        this.c = i10;
    }

    public static final void a() {
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
        a((List) obj);
        return m.f33901a;
    }

    public final void a(List<Pair<String, String>> list) throws IOException {
        h.g(list, "list");
        AbstractC0241a abstractC0241aSendGenerateImageResult = this.f26882a.sendGenerateImageResult((byte) 0);
        a aVar = new a(6);
        f fVar = f.f37829b;
        abstractC0241aSendGenerateImageResult.getClass();
        abstractC0241aSendGenerateImageResult.g(new CallbackCompletableObserver(fVar, aVar));
        if (!this.f26882a.autoSendDevice) {
            SpeechAigcFeature.access$getAiCallback$p(this.f26882a);
            return;
        }
        String second = list.get(0).getSecond();
        Ne.b bVar = d.f3853a;
        bVar.o("SpeechAigcFeature");
        bVar.e("originFilePath == " + second, new Object[0]);
        this.f26882a.targetBitmap = BitmapFactory.decodeFile(second);
        Bitmap bitmap = this.f26882a.targetBitmap;
        h.d(bitmap);
        this.f26882a.startOta(c.l(this.f26882a.context, new File(p000a.a.r0(this.f26882a.context, p000a.a.s0(bitmap, this.f26883b, this.c), 30)), this.f26882a.connector.f14165h.f37667d.c(534)), true);
    }
}
