package com.ugreen.iot.ui.user;

import android.content.Intent;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.PersonalCenterActivityNew$openCamera$1", f = "PersonalCenterActivityNew.kt", l = {478}, m = "invokeSuspend")
final class PersonalCenterActivityNew$openCamera$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ PersonalCenterActivityNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalCenterActivityNew$openCamera$1(PersonalCenterActivityNew personalCenterActivityNew, Continuation<? super PersonalCenterActivityNew$openCamera$1> continuation) {
        super(2, continuation);
        this.this$0 = personalCenterActivityNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new PersonalCenterActivityNew$openCamera$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            PersonalCenterActivityNew personalCenterActivityNew = this.this$0;
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.b.f27744f};
            this.label = 1;
            obj = com.ugreen.commonui.utils.k.c(personalCenterActivityNew, gVarArr, false, this, 12);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        com.ugreen.commonui.utils.j jVar = (com.ugreen.commonui.utils.j) obj;
        jVar.getClass();
        if (jVar instanceof com.ugreen.commonui.utils.i) {
            PersonalCenterActivityNew personalCenterActivityNew2 = this.this$0;
            com.ugreen.common.utils.s sVar = personalCenterActivityNew2.f28934t;
            File file = new File(personalCenterActivityNew2.getExternalFilesDir(Environment.DIRECTORY_PICTURES), androidx.compose.foundation.text.o.j(System.currentTimeMillis(), "legacy_", PictureMimeType.JPG));
            personalCenterActivityNew2.H().f29260b.d(file.getAbsolutePath(), "key_camera_file_path");
            personalCenterActivityNew2.w = FileProvider.getUriForFile(personalCenterActivityNew2, personalCenterActivityNew2.getPackageName() + ".provider", file);
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", personalCenterActivityNew2.w);
            personalCenterActivityNew2.startActivityForResult(intent, 2002);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((PersonalCenterActivityNew$openCamera$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
