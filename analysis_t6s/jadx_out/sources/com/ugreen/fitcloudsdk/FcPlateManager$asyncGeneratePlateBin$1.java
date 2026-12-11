package com.ugreen.fitcloudsdk;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$Position;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FcPlateManager$asyncGeneratePlateBin$1", f = "FcPlateManager.kt", l = {63}, m = "invokeSuspend")
final class FcPlateManager$asyncGeneratePlateBin$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $base64Str;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $dialId;
    final /* synthetic */ Function1 $fail;
    final /* synthetic */ Function1 $success;
    int label;

    /* JADX INFO: renamed from: com.ugreen.fitcloudsdk.FcPlateManager$asyncGeneratePlateBin$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
    @Wb.c(c = "com.ugreen.fitcloudsdk.FcPlateManager$asyncGeneratePlateBin$1$1", f = "FcPlateManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ File $file;
        final /* synthetic */ Function1 $success;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, File file, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$success = function1;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$success, this.$file, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            Function1 function1 = this.$success;
            File file = this.$file;
            kotlin.jvm.internal.h.f(file, "file");
            function1.invoke(Q3.l.U(new FileInputStream(file)));
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcPlateManager$asyncGeneratePlateBin$1(String str, Context context, int i3, Function1 function1, Function1 function2, Continuation<? super FcPlateManager$asyncGeneratePlateBin$1> continuation) {
        super(2, continuation);
        this.$base64Str = str;
        this.$context = context;
        this.$dialId = i3;
        this.$fail = function1;
        this.$success = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FcPlateManager$asyncGeneratePlateBin$1(this.$base64Str, this.$context, this.$dialId, this.$fail, this.$success, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Bitmap bitmapDecodeByteArray;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.internal.e eVar = c.f28206a;
            String strReplaceFirst = this.$base64Str;
            try {
                Matcher matcher = Pattern.compile("^data:.*?;base64,").matcher(strReplaceFirst);
                if (matcher.find()) {
                    strReplaceFirst = matcher.replaceFirst("");
                    kotlin.jvm.internal.h.f(strReplaceFirst, "{\n            matcher.replaceFirst(\"\")\n        }");
                }
                byte[] bArrDecode = Base64.decode(strReplaceFirst, 0);
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
                bitmapDecodeByteArray = null;
            }
            if (bitmapDecodeByteArray != null) {
                kotlinx.coroutines.internal.e eVar2 = c.f28206a;
                Context context = this.$context;
                AssetManager assets = context.getAssets();
                File file = new File(context.getCacheDir(), "gui_dial_binfile_watch_40000_1_20241023_MP-e3ee24107c1cffae9e4f3587f95b8df8.bin");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    InputStream inputStream = assets.open("dial/fc/gui_dial_binfile_watch_40000_1_20241023_MP-e3ee24107c1cffae9e4f3587f95b8df8.bin");
                    try {
                        kotlin.jvm.internal.h.f(inputStream, "inputStream");
                        Q3.l.o(inputStream, fileOutputStream);
                        inputStream.close();
                        fileOutputStream.close();
                        I8.b bVar = new I8.b(file, bitmapDecodeByteArray, bitmapDecodeByteArray, DialDrawer$Position.TOP);
                        bVar.f2726d = new File(file.getParent(), "temp_" + file.getName());
                        int i10 = this.$dialId;
                        if (i10 < 0 || i10 > 16777216) {
                            throw new IllegalArgumentException("dialNum limit in [0-16,777,216]");
                        }
                        bVar.f2724a = i10;
                        File fileD = bVar.d();
                        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$success, fileD, null);
                        this.label = 1;
                        if (D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(inputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        R5.a.k(fileOutputStream, th3);
                        throw th4;
                    }
                }
            } else {
                this.$fail.invoke(new Integer(500));
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FcPlateManager$asyncGeneratePlateBin$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
