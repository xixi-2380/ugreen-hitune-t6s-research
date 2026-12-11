package coil.decode;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.compose.ui.graphics.C0740x;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.D;
import okio.BufferedSource;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f14238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final coil.request.m f14239b;

    public u(v vVar, coil.request.m mVar) {
        this.f14238a = vVar;
        this.f14239b = mVar;
    }

    public static final ImageDecoder.Source b(u uVar, v vVar) {
        Context context = uVar.f14239b.f14414a;
        Path pathC = vVar.c();
        if (pathC != null) {
            return ImageDecoder.createSource(pathC.toFile());
        }
        w wVarD = vVar.d();
        if (wVarD instanceof a) {
            return ImageDecoder.createSource(context.getAssets(), ((a) wVarD).f14207a);
        }
        if (wVarD instanceof e) {
            return ImageDecoder.createSource(context.getContentResolver(), ((e) wVarD).f14214a);
        }
        if (wVarD instanceof x) {
            x xVar = (x) wVarD;
            if (xVar.f14240a.equals(context.getPackageName())) {
                return ImageDecoder.createSource(context.getResources(), xVar.f14241b);
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            return ImageDecoder.createSource(vVar.l().readByteArray());
        }
        return i3 == 30 ? ImageDecoder.createSource(ByteBuffer.wrap(vVar.l().readByteArray())) : ImageDecoder.createSource(vVar.a().toFile());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.decode.i
    public final Object a(Continuation continuation) {
        ImageDecoderDecoder$decode$1 imageDecoderDecoder$decode$1;
        Ref$BooleanRef ref$BooleanRef;
        u uVar;
        Ref$BooleanRef ref$BooleanRef2;
        if (continuation instanceof ImageDecoderDecoder$decode$1) {
            imageDecoderDecoder$decode$1 = (ImageDecoderDecoder$decode$1) continuation;
            int i3 = imageDecoderDecoder$decode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                imageDecoderDecoder$decode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                imageDecoderDecoder$decode$1 = new ImageDecoderDecoder$decode$1(this, continuation);
            }
        } else {
            imageDecoderDecoder$decode$1 = new ImageDecoderDecoder$decode$1(this, continuation);
        }
        Object objC = imageDecoderDecoder$decode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = imageDecoderDecoder$decode$1.label;
        if (i10 != 0) {
            if (i10 == 1) {
                ref$BooleanRef = (Ref$BooleanRef) imageDecoderDecoder$decode$1.L$1;
                uVar = (u) imageDecoderDecoder$decode$1.L$0;
                kotlin.f.b(objC);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$BooleanRef2 = (Ref$BooleanRef) imageDecoderDecoder$decode$1.L$0;
                kotlin.f.b(objC);
            }
            return new f((Drawable) objC, ref$BooleanRef2.element);
        }
        kotlin.f.b(objC);
        final Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
        p051dc.a aVar = new p051dc.a() { // from class: coil.decode.ImageDecoderDecoder$decode$drawable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Drawable invoke() throws IOException {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                u uVar2 = this.this$0;
                v vVarB = uVar2.f14238a;
                BufferedSource bufferedSourceL = vVarB.l();
                if (bufferedSourceL.rangeEquals(0L, q.f14233b) || bufferedSourceL.rangeEquals(0L, q.f14232a)) {
                    vVarB = w.b(Okio.buffer(new p(vVarB.l())), uVar2.f14239b.f14414a);
                }
                try {
                    return ImageDecoder.decodeDrawable(u.b(this.this$0, vVarB), new t(ref$ObjectRef, this.this$0, ref$BooleanRef3));
                } finally {
                    ImageDecoder imageDecoderH = C0740x.h(ref$ObjectRef.element);
                    if (imageDecoderH != null) {
                        imageDecoderH.close();
                    }
                    vVarB.close();
                }
            }
        };
        imageDecoderDecoder$decode$1.L$0 = this;
        imageDecoderDecoder$decode$1.L$1 = ref$BooleanRef3;
        imageDecoderDecoder$decode$1.label = 1;
        Object objH = D.H(aVar, imageDecoderDecoder$decode$1);
        if (objH != coroutineSingletons) {
            ref$BooleanRef = ref$BooleanRef3;
            objC = objH;
            uVar = this;
        }
        return coroutineSingletons;
        imageDecoderDecoder$decode$1.L$0 = ref$BooleanRef;
        imageDecoderDecoder$decode$1.L$1 = null;
        imageDecoderDecoder$decode$1.label = 2;
        objC = uVar.c((Drawable) objC, imageDecoderDecoder$decode$1);
        if (objC != coroutineSingletons) {
            ref$BooleanRef2 = ref$BooleanRef;
            return new f((Drawable) objC, ref$BooleanRef2.element);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Drawable c(Drawable drawable, ContinuationImpl continuationImpl) {
        ImageDecoderDecoder$wrapDrawable$1 imageDecoderDecoder$wrapDrawable$1;
        u uVar;
        coil.request.n nVar = this.f14239b.f14422l;
        if (continuationImpl instanceof ImageDecoderDecoder$wrapDrawable$1) {
            imageDecoderDecoder$wrapDrawable$1 = (ImageDecoderDecoder$wrapDrawable$1) continuationImpl;
            int i3 = imageDecoderDecoder$wrapDrawable$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                imageDecoderDecoder$wrapDrawable$1.label = i3 - Integer.MIN_VALUE;
            } else {
                imageDecoderDecoder$wrapDrawable$1 = new ImageDecoderDecoder$wrapDrawable$1(this, continuationImpl);
            }
        } else {
            imageDecoderDecoder$wrapDrawable$1 = new ImageDecoderDecoder$wrapDrawable$1(this, continuationImpl);
        }
        Object obj = imageDecoderDecoder$wrapDrawable$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = imageDecoderDecoder$wrapDrawable$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (!(drawable instanceof AnimatedImageDrawable)) {
                return drawable;
            }
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawable;
            if (nVar.f14427a.get("coil#repeat_count") != null) {
                throw new ClassCastException();
            }
            animatedImageDrawable.setRepeatCount(-1);
            if (nVar.f14427a.get("coil#animation_start_callback") != null) {
                throw new ClassCastException();
            }
            if (nVar.f14427a.get("coil#animation_end_callback") != null) {
                throw new ClassCastException();
            }
            uVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            drawable = (Drawable) imageDecoderDecoder$wrapDrawable$1.L$1;
            uVar = (u) imageDecoderDecoder$wrapDrawable$1.L$0;
            kotlin.f.b(obj);
        }
        return new p156m1.c(drawable, uVar.f14239b.f14417e);
    }
}
