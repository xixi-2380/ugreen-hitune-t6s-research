package com.ugreen.unisdk.h6magic.jl.operate;

import android.content.Context;
import com.alibaba.fastjson.asm.Opcodes;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static void a(B scope, Context context, String gifPath, String targetPath, com.ugreen.unisdk.h6magic.utlis.d dVar) {
        h.g(scope, "scope");
        h.g(context, "context");
        h.g(gifPath, "gifPath");
        h.g(targetPath, "targetPath");
        Zc.e eVar = L.f35054a;
        D.A(scope, m.f35302a, null, new AdvancedGifProcessor$processFirstFrame$1(dVar, context, gifPath, targetPath, Opcodes.ARETURN, 90, null), 2);
    }
}
