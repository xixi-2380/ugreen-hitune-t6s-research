package androidx.compose.material3;

import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0454e;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.foundation.layout.C0467s;
import androidx.compose.foundation.layout.C0470v;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.window.SecureFlagPolicy;
import com.alibaba.fastjson.asm.Opcodes;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ModalBottomSheet_androidKt$ModalBottomSheet$5 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Function2 $dragHandle;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onDismissRequest;
    final /* synthetic */ O1 $properties;
    final /* synthetic */ long $scrimColor;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ float $sheetMaxWidth;
    final /* synthetic */ M2 $sheetState;
    final /* synthetic */ float $tonalElevation;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheet_androidKt$ModalBottomSheet$5(p051dc.a aVar, androidx.compose.ui.p pVar, M2 m2, float f10, androidx.compose.ui.graphics.W w, long j, long j2, float f11, long j3, Function2 function2, androidx.compose.foundation.layout.q0 q0Var, O1 o3, p051dc.o oVar, int i3, int i10, int i11) {
        super(2);
        this.$onDismissRequest = aVar;
        this.$modifier = pVar;
        this.$sheetState = m2;
        this.$sheetMaxWidth = f10;
        this.$shape = w;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$tonalElevation = f11;
        this.$scrimColor = j3;
        this.$dragHandle = function2;
        this.$windowInsets = q0Var;
        this.$properties = o3;
        this.$content = oVar;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:106:0x0158  */
    /* JADX WARN: Code duplicated, block: B:108:0x015d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0167  */
    /* JADX WARN: Code duplicated, block: B:113:0x016d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0175  */
    /* JADX WARN: Code duplicated, block: B:116:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x0181  */
    /* JADX WARN: Code duplicated, block: B:122:0x018a  */
    /* JADX WARN: Code duplicated, block: B:123:0x018f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0197  */
    /* JADX WARN: Code duplicated, block: B:127:0x019f  */
    /* JADX WARN: Code duplicated, block: B:139:0x01da  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:168:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0239  */
    /* JADX WARN: Code duplicated, block: B:170:0x023c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0242  */
    /* JADX WARN: Code duplicated, block: B:174:0x0261  */
    /* JADX WARN: Code duplicated, block: B:176:0x026b  */
    /* JADX WARN: Code duplicated, block: B:177:0x026e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0274  */
    /* JADX WARN: Code duplicated, block: B:181:0x0289  */
    /* JADX WARN: Code duplicated, block: B:184:0x028f  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:189:0x02af  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:198:0x02de  */
    /* JADX WARN: Code duplicated, block: B:199:0x0313  */
    /* JADX WARN: Code duplicated, block: B:202:0x031f  */
    /* JADX WARN: Code duplicated, block: B:203:0x033f  */
    /* JADX WARN: Code duplicated, block: B:206:0x036c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0372  */
    /* JADX WARN: Code duplicated, block: B:214:0x0387 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x0389  */
    /* JADX WARN: Code duplicated, block: B:218:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:221:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:223:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:229:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:230:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:233:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:237:0x040e  */
    /* JADX WARN: Code duplicated, block: B:239:0x0414  */
    /* JADX WARN: Code duplicated, block: B:245:0x0420  */
    /* JADX WARN: Code duplicated, block: B:246:0x0423  */
    /* JADX WARN: Code duplicated, block: B:249:0x042b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x042d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0447  */
    /* JADX WARN: Code duplicated, block: B:255:0x044d  */
    /* JADX WARN: Code duplicated, block: B:261:0x045d  */
    /* JADX WARN: Code duplicated, block: B:262:0x0460  */
    /* JADX WARN: Code duplicated, block: B:265:0x0468 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x046a  */
    /* JADX WARN: Code duplicated, block: B:269:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:271:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:273:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:279:0x04dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x04de  */
    /* JADX WARN: Code duplicated, block: B:285:0x050d  */
    /* JADX WARN: Code duplicated, block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v2, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function2 function2;
        androidx.compose.foundation.layout.q0 q0Var;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        final float f10;
        M2 m2A;
        float f11;
        androidx.compose.ui.graphics.W wA;
        Function2 function3;
        Function2 function4;
        androidx.compose.foundation.layout.q0 p3;
        androidx.compose.foundation.layout.q0 q0Var2;
        final androidx.compose.ui.graphics.W w;
        final long j;
        final float f12;
        final Function2 function5;
        final M2 m2;
        final androidx.compose.ui.p pVar;
        final long j2;
        final T.b bVar;
        int i17;
        boolean zF;
        Object objJ;
        androidx.compose.runtime.T t3;
        Object objJ2;
        final kotlinx.coroutines.internal.e eVar;
        int i18;
        boolean z10;
        boolean z11;
        Object objJ3;
        boolean z12;
        boolean z13;
        Object objJ4;
        boolean z14;
        boolean z15;
        Object objJ5;
        M2 m3;
        float f13;
        long j3;
        long j9;
        androidx.compose.ui.graphics.W w3;
        long j10;
        float f14;
        androidx.compose.foundation.layout.q0 q0Var3;
        Function2 function6;
        Object objJ6;
        androidx.compose.ui.p pVar2;
        C0699r0 c0699r0S;
        O1 o3;
        final p051dc.a aVar = this.$onDismissRequest;
        androidx.compose.ui.p pVar3 = this.$modifier;
        M2 m10 = this.$sheetState;
        float f15 = this.$sheetMaxWidth;
        androidx.compose.ui.graphics.W w10 = this.$shape;
        long jD = this.$containerColor;
        long jB = this.$contentColor;
        float f16 = this.$tonalElevation;
        long jB2 = this.$scrimColor;
        Function2 function7 = this.$dragHandle;
        androidx.compose.foundation.layout.q0 q0Var4 = this.$windowInsets;
        O1 o5 = this.$properties;
        final p051dc.o oVar = this.$content;
        boolean z16 = true;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i19 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(944867294);
        int i20 = 2;
        if ((i19 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = iV | (c0691n.h(aVar) ? 4 : 2);
        } else {
            i10 = iV;
        }
        int i21 = i19 & 2;
        int i22 = 16;
        if (i21 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar3) ? 32 : 16;
        }
        androidx.compose.ui.p pVar4 = pVar3;
        if ((iV & 384) == 0) {
            i10 |= ((i19 & 4) == 0 && c0691n.f(m10)) ? 256 : 128;
        }
        int i23 = i10;
        int i24 = i19 & 8;
        if (i24 != 0) {
            i23 |= 3072;
        } else if ((iV & 3072) == 0) {
            i23 |= c0691n.c(f15) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i23 |= ((i19 & 16) == 0 && c0691n.f(w10)) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i23 |= ((i19 & 32) == 0 && c0691n.e(jD)) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & iV) == 0) {
            i23 |= ((i19 & 64) == 0 && c0691n.e(jB)) ? 1048576 : 524288;
        }
        int i25 = i19 & 128;
        int i26 = 12582912;
        if (i25 != 0) {
            i23 |= i26;
        } else if ((iV & 12582912) == 0) {
            i26 = c0691n.c(f16) ? 8388608 : 4194304;
            i23 |= i26;
        }
        if ((iV & 100663296) == 0) {
            i23 |= ((i19 & 256) == 0 && c0691n.e(jB2)) ? 67108864 : 33554432;
        }
        int i27 = i19 & 512;
        if (i27 == 0) {
            if ((iV & 805306368) == 0) {
                function2 = function7;
                i23 |= c0691n.h(function2) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            }
            if ((iV2 & 6) == 0) {
                if ((i19 & 1024) == 0) {
                    q0Var = q0Var4;
                    if (c0691n.f(q0Var)) {
                        i20 = 4;
                    }
                } else {
                    q0Var = q0Var4;
                }
                i11 = iV2 | i20;
            } else {
                q0Var = q0Var4;
                i11 = iV2;
            }
            if ((iV2 & 48) != 0) {
                if ((i19 & 2048) == 0) {
                    o3 = o5;
                    if (c0691n.f(o3)) {
                        i22 = 32;
                    }
                } else {
                    o3 = o5;
                }
                i11 |= i22;
                o5 = o3;
            }
            i12 = i11;
            if ((i19 & 4096) != 0) {
                i15 = i12 | 384;
                i13 = iV2;
            } else {
                i13 = iV2;
                i14 = i12;
                if ((i13 & 384) == 0) {
                    i14 |= c0691n.h(oVar) ? 256 : 128;
                    oVar = oVar;
                }
                i15 = i14;
            }
            i16 = i13;
            f10 = f15;
            if ((i23 & 306783379) != 306783378 && (i15 & 147) == 146 && c0691n.z()) {
                c0691n.N();
                j9 = jB2;
                m3 = m10;
                function6 = function2;
                f14 = f16;
                q0Var3 = q0Var;
                j10 = jB;
                j3 = jD;
                w3 = w10;
                f13 = f10;
            } else {
                c0691n.P();
                if ((iV & 1) != 0 || c0691n.y()) {
                    if (i21 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar4 = pVar4;
                    }
                    if ((i19 & 4) != 0) {
                        c0691n.U(-1261794383);
                        m2A = L2.a(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$rememberModalBottomSheetState$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(SheetValue sheetValue) {
                                return Boolean.TRUE;
                            }
                        }, SheetValue.Hidden, c0691n, 384, 8);
                        c0691n.q(false);
                        i23 &= -897;
                    }
                    if (i24 != 0) {
                        m2A = m10;
                        f11 = D.f9838d;
                    } else {
                        m2A = m10;
                        f11 = f10;
                    }
                    if ((i19 & 16) != 0) {
                        D d10 = D.f9836a;
                        c0691n.U(1683783414);
                        wA = J2.a(p285y.W.f38670b, c0691n);
                        c0691n.q(false);
                        i23 &= -57345;
                    } else {
                        wA = w10;
                    }
                    if ((i19 & 32) != 0) {
                        D d11 = D.f9836a;
                        c0691n.U(433375448);
                        jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n);
                        c0691n.q(false);
                        i23 &= -458753;
                    }
                    if ((i19 & 64) != 0) {
                        jB = AbstractC0572h0.b(jD, c0691n);
                        i23 &= -3670017;
                    }
                    if (i25 != 0) {
                        f16 = D.f9837b;
                    }
                    if ((i19 & 256) != 0) {
                        D d12 = D.f9836a;
                        c0691n.U(-2040719176);
                        jB2 = C0737u.b(0.32f, AbstractC0572h0.d(p285y.Q.f38653a, c0691n));
                        c0691n.q(false);
                        i23 &= -234881025;
                    }
                    if (i27 != 0) {
                        function3 = AbstractC0602n0.f10363a;
                    } else {
                        function3 = function2;
                    }
                    function4 = function3;
                    if ((i19 & 1024) != 0) {
                        D d13 = D.f9836a;
                        c0691n.U(-511309409);
                        c0691n.U(1816710665);
                        c0691n.U(-282936756);
                        WeakHashMap weakHashMap = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e = C0466q.f(c0691n).f8761g;
                        c0691n.q(false);
                        c0691n.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e, AbstractC0451b.f8686f);
                        c0691n.q(false);
                        i15 &= -15;
                    } else {
                        p3 = q0Var;
                        i15 = i15;
                    }
                    if ((i19 & 2048) != 0) {
                        w = wA;
                        j = jB;
                        f12 = f16;
                        function5 = function4;
                        f10 = f11;
                        pVar = pVar4;
                        o5 = new O1(SecureFlagPolicy.Inherit);
                        i15 &= -113;
                        j2 = jD;
                        q0Var2 = p3;
                        m2 = m2A;
                    } else {
                        q0Var2 = p3;
                        w = wA;
                        j = jB;
                        f12 = f16;
                        function5 = function4;
                        m2 = m2A;
                        f10 = f11;
                    }
                    final long j11 = jB2;
                    c0691n.r();
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    c0691n.U(-203430466);
                    i17 = (i23 & 896) ^ 384;
                    zF = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.f(bVar);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (zF || objJ == t3) {
                        objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m225invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m225invoke() {
                                m2.f9942d = bVar;
                            }
                        };
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n);
                    c0691n.U(773894976);
                    c0691n.U(-492369756);
                    objJ2 = c0691n.J();
                    if (objJ2 == t3) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
                    }
                    c0691n.q(false);
                    eVar = ((C0713x) objJ2).f10992a;
                    c0691n.q(false);
                    c0691n.U(-203430341);
                    boolean zH = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
                    i18 = i23 & 14;
                    if (i18 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zH | z10;
                    objJ3 = c0691n.J();
                    if (z11 || objJ3 == t3) {
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                final /* synthetic */ M2 $sheetState;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$sheetState = m2;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$sheetState, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        M2 m2 = this.$sheetState;
                                        this.label = 1;
                                        if (m2.c(this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                    return kotlin.m.f33901a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m228invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m228invoke() {
                                if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                                    kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                    final M2 m11 = m2;
                                    final p051dc.a aVar2 = aVar;
                                    x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((Throwable) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(Throwable th) {
                                            if (m11.d()) {
                                                return;
                                            }
                                            aVar2.invoke();
                                        }
                                    });
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    final p051dc.a aVar2 = (p051dc.a) objJ3;
                    c0691n.q(false);
                    c0691n.U(-203430010);
                    boolean zH2 = c0691n.h(eVar) | ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256);
                    if (i18 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zH2 | z12;
                    objJ4 = c0691n.J();
                    if (z13 || objJ4 == t3) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                final /* synthetic */ float $it;
                                final /* synthetic */ M2 $sheetState;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$sheetState = m2;
                                    this.$it = f10;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    kotlin.m mVar = kotlin.m.f33901a;
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        M2 m2 = this.$sheetState;
                                        float f10 = this.$it;
                                        this.label = 1;
                                        Object objI = m2.c.i(f10, this);
                                        if (objI != coroutineSingletons) {
                                            objI = mVar;
                                        }
                                        if (objI == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                    return mVar;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke(((Number) obj).floatValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(float f17) {
                                kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f17, null), 3);
                                final M2 m11 = m2;
                                final p051dc.a aVar3 = aVar;
                                x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Throwable) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(Throwable th) {
                                        if (m11.d()) {
                                            return;
                                        }
                                        aVar3.invoke();
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    final Function1 function1 = (Function1) objJ4;
                    c0691n.q(false);
                    c0691n.U(-203429778);
                    boolean zH3 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
                    if (i18 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zH3 | z14;
                    objJ5 = c0691n.J();
                    if (z15 || objJ5 == t3) {
                        objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                final /* synthetic */ M2 $sheetState;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$sheetState = m2;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$sheetState, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        M2 m2 = this.$sheetState;
                                        this.label = 1;
                                        if (m2.e(this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                    return kotlin.m.f33901a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                            public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                                final /* synthetic */ M2 $sheetState;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                                    super(2, continuation);
                                    this.$sheetState = m2;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass2(this.$sheetState, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        M2 m2 = this.$sheetState;
                                        this.label = 1;
                                        if (m2.c(this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                    return kotlin.m.f33901a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                    return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m226invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m226invoke() {
                                if (m2.b() == SheetValue.Expanded) {
                                    S0 s0D = m2.c.d();
                                    if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                        return;
                                    }
                                }
                                kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                                final p051dc.a aVar3 = aVar;
                                x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Throwable) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(Throwable th) {
                                        aVar3.invoke();
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    final M2 m11 = m2;
                    ?? r16 = new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i28) {
                            if ((i28 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            FillElement fillElement = androidx.compose.foundation.layout.j0.c;
                            final long j12 = j11;
                            final p051dc.a aVar3 = aVar2;
                            final M2 m12 = m11;
                            final androidx.compose.ui.p pVar5 = pVar;
                            final float f17 = f10;
                            final Function1 function8 = function1;
                            final androidx.compose.ui.graphics.W w11 = w;
                            final long j13 = j2;
                            final long j14 = j;
                            final float f18 = f12;
                            final Function2 function9 = function5;
                            final kotlinx.coroutines.B b10 = eVar;
                            final p051dc.o oVar2 = oVar;
                            AbstractC0451b.a(fillElement, null, false, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 2008499679, new p051dc.o() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // p051dc.o
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((androidx.compose.foundation.layout.r) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                    return kotlin.m.f33901a;
                                }

                                /* JADX WARN: Type inference failed for: r5v15, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5, kotlin.jvm.internal.Lambda] */
                                public final void invoke(androidx.compose.foundation.layout.r rVar, InterfaceC0683j interfaceC0683j3, int i29) {
                                    int i30;
                                    if ((i29 & 6) == 0) {
                                        i30 = i29 | (((C0691n) interfaceC0683j3).f(rVar) ? 4 : 2);
                                    } else {
                                        i30 = i29;
                                    }
                                    if ((i30 & 19) == 18) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    C0467s c0467s = (C0467s) rVar;
                                    int iH = T.a.h(c0467s.f8755b);
                                    AbstractC0581j.t(j12, aVar3, ((SheetValue) m12.c.f10358h.getValue()) != SheetValue.Hidden, interfaceC0683j3, 0);
                                    final String strL = AbstractC0581j.L(interfaceC0683j3, R.string.m3c_bottom_sheet_pane_title);
                                    androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.p(pVar5, CropImageView.DEFAULT_ASPECT_RATIO, f17, 1).f0(androidx.compose.foundation.layout.j0.f8717a);
                                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11018b;
                                    c0467s.getClass();
                                    androidx.compose.ui.p pVarB = C0466q.f8750b.b(pVarF0, iVar);
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    c0691n4.U(-1482644208);
                                    boolean zF2 = c0691n4.f(strL);
                                    Object objJ7 = c0691n4.J();
                                    androidx.compose.runtime.T t8 = C0681i.f10754a;
                                    if (zF2 || objJ7 == t8) {
                                        objJ7 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((androidx.compose.ui.semantics.v) obj);
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                androidx.compose.ui.semantics.t.m(vVar, strL);
                                            }
                                        };
                                        c0691n4.d0(objJ7);
                                    }
                                    c0691n4.q(false);
                                    androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarB, false, (Function1) objJ7);
                                    c0691n4.U(-1482644143);
                                    boolean zF3 = c0691n4.f(m12);
                                    final M2 m13 = m12;
                                    Object objJ8 = c0691n4.J();
                                    if (zF3 || objJ8 == t8) {
                                        objJ8 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$2$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* synthetic */ Object invoke(Object obj) {
                                                return new T.i(m227invokeBjo55l4((T.b) obj));
                                            }

                                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                            public final long m227invokeBjo55l4(T.b bVar2) {
                                                return ve.a.k(0, (int) m13.c.f());
                                            }
                                        };
                                        c0691n4.d0(objJ8);
                                    }
                                    c0691n4.q(false);
                                    androidx.compose.ui.p pVarK = AbstractC0451b.k(pVarB2, (Function1) objJ8);
                                    c0691n4.U(-1482643839);
                                    boolean zF4 = c0691n4.f(m12);
                                    M2 m14 = m12;
                                    Function1 function10 = function8;
                                    Object objJ9 = c0691n4.J();
                                    if (zF4 || objJ9 == t8) {
                                        Orientation orientation = Orientation.Vertical;
                                        float f19 = L2.f9933a;
                                        objJ9 = new K2(m14, function10, orientation);
                                        c0691n4.d0(objJ9);
                                    }
                                    c0691n4.q(false);
                                    androidx.compose.ui.p pVarA = androidx.compose.ui.input.nestedscroll.c.a(pVarK, (androidx.compose.ui.input.nestedscroll.a) objJ9, null);
                                    M2 m15 = m12;
                                    C0596m c0596m = m15.c.f10356f;
                                    Orientation orientation2 = Orientation.Vertical;
                                    boolean zD = m15.d();
                                    boolean z17 = m12.c.f10360l.getValue() != null;
                                    c0691n4.U(-1482643097);
                                    boolean zF5 = c0691n4.f(function8);
                                    Function1 function11 = function8;
                                    Object objJ10 = c0691n4.J();
                                    if (zF5 || objJ10 == t8) {
                                        objJ10 = new ModalBottomSheet_androidKt$ModalBottomSheet$3$1$4$1(function11, null);
                                        c0691n4.d0(objJ10);
                                    }
                                    c0691n4.q(false);
                                    androidx.compose.ui.p pVarL = AbstractC0424e.l(pVarA, c0596m, orientation2, zD, null, z17, (p051dc.o) objJ10, false, 168);
                                    final M2 m16 = m12;
                                    final float f20 = iH;
                                    androidx.compose.ui.p pVarN = AbstractC0760q.n(pVarL, new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* synthetic */ Object invoke(Object obj) {
                                            m230invokeozmzZPI(((T.k) obj).f4796a);
                                            return kotlin.m.f33901a;
                                        }

                                        /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                        public final void m230invokeozmzZPI(final long j15) {
                                            SheetValue sheetValue;
                                            final float f21 = f20;
                                            final M2 m17 = m16;
                                            D1 d1F = AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1$newAnchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((T0) obj);
                                                    return kotlin.m.f33901a;
                                                }

                                                public final void invoke(T0 t10) {
                                                    t10.a(SheetValue.Hidden, f21);
                                                    float f22 = (int) (j15 & 4294967295L);
                                                    float f23 = f21;
                                                    if (f22 > f23 / 2 && !m17.f9940a) {
                                                        t10.a(SheetValue.PartiallyExpanded, f23 / 2.0f);
                                                    }
                                                    int i31 = (int) (j15 & 4294967295L);
                                                    if (i31 != 0) {
                                                        t10.a(SheetValue.Expanded, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f21 - i31));
                                                    }
                                                }
                                            });
                                            int i31 = U1.f10025a[((SheetValue) m16.c.f10358h.getValue()).ordinal()];
                                            if (i31 == 1) {
                                                sheetValue = SheetValue.Hidden;
                                            } else {
                                                if (i31 != 2 && i31 != 3) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                sheetValue = SheetValue.PartiallyExpanded;
                                                Map map = d1F.f9840a;
                                                if (!map.containsKey(sheetValue)) {
                                                    sheetValue = SheetValue.Expanded;
                                                    if (!map.containsKey(sheetValue)) {
                                                        sheetValue = SheetValue.Hidden;
                                                    }
                                                }
                                            }
                                            m16.c.j(d1F, sheetValue);
                                        }
                                    });
                                    androidx.compose.ui.graphics.W w12 = w11;
                                    long j15 = j13;
                                    long j16 = j14;
                                    float f21 = f18;
                                    final Function2 function12 = function9;
                                    final M2 m17 = m12;
                                    final p051dc.a aVar4 = aVar3;
                                    final kotlinx.coroutines.B b11 = b10;
                                    final p051dc.o oVar3 = oVar2;
                                    AbstractC0550c3.a(pVarN, w12, j15, j16, f21, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n4, 1096570852, new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheet.3.1.5
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(InterfaceC0683j interfaceC0683j4, int i31) {
                                            boolean z18;
                                            boolean z19;
                                            Object obj;
                                            Function2 function13;
                                            if ((i31 & 3) == 2) {
                                                C0691n c0691n5 = (C0691n) interfaceC0683j4;
                                                if (c0691n5.z()) {
                                                    c0691n5.N();
                                                    return;
                                                }
                                            }
                                            FillElement fillElement2 = androidx.compose.foundation.layout.j0.f8717a;
                                            Function2 function14 = function12;
                                            final M2 m18 = m17;
                                            final p051dc.a aVar5 = aVar4;
                                            final kotlinx.coroutines.B b12 = b11;
                                            p051dc.o oVar4 = oVar3;
                                            C0691n c0691n6 = (C0691n) interfaceC0683j4;
                                            c0691n6.U(-483455358);
                                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n6);
                                            c0691n6.U(-1323940314);
                                            int i32 = c0691n6.f10798P;
                                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                            InterfaceC0776h.f11724n1.getClass();
                                            p051dc.a aVar6 = C0775g.f11719b;
                                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(fillElement2);
                                            c0691n6.X();
                                            if (c0691n6.f10797O) {
                                                c0691n6.l(aVar6);
                                            } else {
                                                c0691n6.g0();
                                            }
                                            Function2 function15 = C0775g.f11722f;
                                            C0663c.R(c0691n6, hA, function15);
                                            Function2 function16 = C0775g.f11721e;
                                            C0663c.R(c0691n6, interfaceC0688l0M, function16);
                                            Function2 function17 = C0775g.f11723g;
                                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i32))) {
                                                androidx.appcompat.widget.d1.v(i32, c0691n6, i32, function17);
                                            }
                                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                            c0691n6.U(-11289086);
                                            C0470v c0470v = C0470v.f8785a;
                                            if (function14 != null) {
                                                final String strL2 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_collapse_description);
                                                final String strL3 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_dismiss_description);
                                                final String strL4 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_expand_description);
                                                androidx.compose.ui.p pVarA2 = c0470v.a(androidx.compose.ui.m.f11532a, androidx.compose.ui.b.f11026m);
                                                c0691n6.U(-11288530);
                                                boolean zF6 = c0691n6.f(m18) | c0691n6.f(strL3) | c0691n6.f(aVar5) | c0691n6.f(strL4) | c0691n6.h(b12) | c0691n6.f(strL2);
                                                Object objJ11 = c0691n6.J();
                                                if (zF6 || objJ11 == C0681i.f10754a) {
                                                    function13 = function17;
                                                    obj = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                            invoke((androidx.compose.ui.semantics.v) obj2);
                                                            return kotlin.m.f33901a;
                                                        }

                                                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                            final M2 m19 = m18;
                                                            String str = strL3;
                                                            String str2 = strL4;
                                                            String str3 = strL2;
                                                            final p051dc.a aVar7 = aVar5;
                                                            final kotlinx.coroutines.B b13 = b12;
                                                            p051dc.a aVar8 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$1
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public final Boolean invoke() {
                                                                    aVar7.invoke();
                                                                    return Boolean.TRUE;
                                                                }
                                                            };
                                                            kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                            androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                                            kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(str, aVar8));
                                                            SheetValue sheetValueB = m19.b();
                                                            SheetValue sheetValue = SheetValue.PartiallyExpanded;
                                                            if (sheetValueB == sheetValue) {
                                                                kVar.d(androidx.compose.ui.semantics.j.f12119q, new androidx.compose.ui.semantics.a(str2, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2

                                                                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1, reason: invalid class name */
                                                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1", f = "ModalBottomSheet.android.kt", l = {254}, m = "invokeSuspend")
                                                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                        final /* synthetic */ M2 $sheetState;
                                                                        int label;

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                            super(2, continuation);
                                                                            this.$sheetState = m2;
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                            return new AnonymousClass1(this.$sheetState, continuation);
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                            int i3 = this.label;
                                                                            kotlin.m mVar = kotlin.m.f33901a;
                                                                            if (i3 == 0) {
                                                                                kotlin.f.b(obj);
                                                                                M2 m2 = this.$sheetState;
                                                                                this.label = 1;
                                                                                C0601n c0601n = m2.c;
                                                                                Object objY = AbstractC0581j.y(c0601n, SheetValue.Expanded, c0601n.k.k(), this);
                                                                                if (objY != coroutineSingletons) {
                                                                                    objY = mVar;
                                                                                }
                                                                                if (objY == coroutineSingletons) {
                                                                                    return coroutineSingletons;
                                                                                }
                                                                            } else {
                                                                                if (i3 != 1) {
                                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                                }
                                                                                kotlin.f.b(obj);
                                                                            }
                                                                            return mVar;
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                        }
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    @Override // p051dc.a
                                                                    public final Boolean invoke() {
                                                                        if (((Boolean) m19.c.f10354d.invoke(SheetValue.Expanded)).booleanValue()) {
                                                                            kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m19, null), 3);
                                                                        }
                                                                        return Boolean.TRUE;
                                                                    }
                                                                }));
                                                            } else if (((D1) m19.c.d()).f9840a.containsKey(sheetValue)) {
                                                                kVar.d(androidx.compose.ui.semantics.j.f12120r, new androidx.compose.ui.semantics.a(str3, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3

                                                                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1, reason: invalid class name */
                                                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1", f = "ModalBottomSheet.android.kt", l = {264}, m = "invokeSuspend")
                                                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                        final /* synthetic */ M2 $this_with;
                                                                        int label;

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                            super(2, continuation);
                                                                            this.$this_with = m2;
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                            return new AnonymousClass1(this.$this_with, continuation);
                                                                        }

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                            int i3 = this.label;
                                                                            if (i3 == 0) {
                                                                                kotlin.f.b(obj);
                                                                                M2 m2 = this.$this_with;
                                                                                this.label = 1;
                                                                                if (m2.e(this) == coroutineSingletons) {
                                                                                    return coroutineSingletons;
                                                                                }
                                                                            } else {
                                                                                if (i3 != 1) {
                                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                                }
                                                                                kotlin.f.b(obj);
                                                                            }
                                                                            return kotlin.m.f33901a;
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                        }
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    @Override // p051dc.a
                                                                    public final Boolean invoke() {
                                                                        if (((Boolean) m19.c.f10354d.invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
                                                                            kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m19, null), 3);
                                                                        }
                                                                        return Boolean.TRUE;
                                                                    }
                                                                }));
                                                            }
                                                        }
                                                    };
                                                    c0691n6.d0(obj);
                                                } else {
                                                    obj = objJ11;
                                                    function13 = function17;
                                                }
                                                c0691n6.q(false);
                                                androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarA2, true, (Function1) obj);
                                                c0691n6.U(733328855);
                                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                                c0691n6.U(-1323940314);
                                                int i33 = c0691n6.f10798P;
                                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n6.m();
                                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarB3);
                                                c0691n6.X();
                                                if (c0691n6.f10797O) {
                                                    c0691n6.l(aVar6);
                                                } else {
                                                    c0691n6.g0();
                                                }
                                                C0663c.R(c0691n6, hC, function15);
                                                C0663c.R(c0691n6, interfaceC0688l0M2, function16);
                                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i33))) {
                                                    androidx.appcompat.widget.d1.v(i33, c0691n6, i33, function13);
                                                }
                                                androidx.appcompat.widget.d1.y(c0691n6, aVarL2, c0691n6, 0, 2058660585);
                                                z18 = false;
                                                z19 = true;
                                                androidx.appcompat.widget.d1.D(function14, c0691n6, 0, false, true);
                                                c0691n6.q(false);
                                                c0691n6.q(false);
                                            } else {
                                                oVar4 = oVar4;
                                                z18 = false;
                                                z19 = true;
                                            }
                                            c0691n6.q(z18);
                                            oVar4.invoke(c0470v, c0691n6, 6);
                                            c0691n6.q(z18);
                                            androidx.appcompat.widget.d1.z(c0691n6, z19, z18, z18);
                                        }
                                    }), c0691n4, 12582912, 96);
                                }
                            }), interfaceC0683j2, 3078, 6);
                        }
                    };
                    int i28 = i15;
                    float f17 = f10;
                    long j12 = j2;
                    pVar4 = pVar;
                    androidx.compose.foundation.layout.q0 q0Var5 = q0Var2;
                    O1 o8 = o5;
                    AbstractC0581j.l(o8, (p051dc.a) objJ5, q0Var5, androidx.compose.runtime.internal.b.b(c0691n, -1311525899, r16), c0691n, ((i28 >> 3) & 14) | 3072 | ((i28 << 6) & 896));
                    if (((D1) m2.c.d()).f9840a.containsKey(SheetValue.Expanded)) {
                        c0691n.U(-203424502);
                        if ((i17 > 256 || !c0691n.f(m2)) && (i23 & 384) != 256) {
                        }
                        objJ6 = c0691n.J();
                        if (z16 || objJ6 == t3) {
                            objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                            c0691n.d0(objJ6);
                        }
                        c0691n.q(false);
                        C0663c.e(c0691n, m2, (Function2) objJ6);
                    }
                    m3 = m2;
                    f13 = f17;
                    j3 = j12;
                    j9 = j11;
                    o5 = o8;
                    w3 = w;
                    j10 = j;
                    f14 = f12;
                    q0Var3 = q0Var5;
                    function6 = function5;
                } else {
                    c0691n.N();
                    if ((i19 & 4) != 0) {
                        i23 &= -897;
                    }
                    if ((i19 & 16) != 0) {
                        i23 &= -57345;
                    }
                    if ((i19 & 32) != 0) {
                        i23 &= -458753;
                    }
                    if ((i19 & 64) != 0) {
                        i23 &= -3670017;
                    }
                    if ((i19 & 256) != 0) {
                        i23 &= -234881025;
                    }
                    if ((i19 & 1024) != 0) {
                        i15 &= -15;
                    }
                    if ((i19 & 2048) != 0) {
                        i15 &= -113;
                    }
                    w = w10;
                    j = jB;
                    f12 = f16;
                    m2 = m10;
                    function5 = function2;
                    q0Var2 = q0Var;
                }
                pVar = pVar4;
                j2 = jD;
                final long j13 = jB2;
                c0691n.r();
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                c0691n.U(-203430466);
                i17 = (i23 & 896) ^ 384;
                zF = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.f(bVar);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (zF) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m225invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m225invoke() {
                            m2.f9942d = bVar;
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m225invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m225invoke() {
                            m2.f9942d = bVar;
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                C0663c.g((p051dc.a) objJ, c0691n);
                c0691n.U(773894976);
                c0691n.U(-492369756);
                objJ2 = c0691n.J();
                if (objJ2 == t3) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
                }
                c0691n.q(false);
                eVar = ((C0713x) objJ2).f10992a;
                c0691n.q(false);
                c0691n.U(-203430341);
                boolean zH4 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
                i18 = i23 & 14;
                if (i18 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zH4 | z10;
                objJ3 = c0691n.J();
                if (z11) {
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$sheetState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    this.label = 1;
                                    if (m2.c(this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return kotlin.m.f33901a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m228invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m228invoke() {
                            if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                                kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                final M2 m12 = m2;
                                final p051dc.a aVar3 = aVar;
                                x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Throwable) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(Throwable th) {
                                        if (m12.d()) {
                                            return;
                                        }
                                        aVar3.invoke();
                                    }
                                });
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$sheetState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    this.label = 1;
                                    if (m2.c(this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return kotlin.m.f33901a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m228invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m228invoke() {
                            if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                                kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                final M2 m12 = m2;
                                final p051dc.a aVar3 = aVar;
                                x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Throwable) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(Throwable th) {
                                        if (m12.d()) {
                                            return;
                                        }
                                        aVar3.invoke();
                                    }
                                });
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                final p051dc.a aVar3 = (p051dc.a) objJ3;
                c0691n.q(false);
                c0691n.U(-203430010);
                boolean zH5 = c0691n.h(eVar) | ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256);
                if (i18 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zH5 | z12;
                objJ4 = c0691n.J();
                if (z13) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ float $it;
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                                this.$it = f10;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                kotlin.m mVar = kotlin.m.f33901a;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    float f10 = this.$it;
                                    this.label = 1;
                                    Object objI = m2.c.i(f10, this);
                                    if (objI != coroutineSingletons) {
                                        objI = mVar;
                                    }
                                    if (objI == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return mVar;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Number) obj).floatValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(float f18) {
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f18, null), 3);
                            final M2 m12 = m2;
                            final p051dc.a aVar4 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    if (m12.d()) {
                                        return;
                                    }
                                    aVar4.invoke();
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ float $it;
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                                this.$it = f10;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                kotlin.m mVar = kotlin.m.f33901a;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    float f10 = this.$it;
                                    this.label = 1;
                                    Object objI = m2.c.i(f10, this);
                                    if (objI != coroutineSingletons) {
                                        objI = mVar;
                                    }
                                    if (objI == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return mVar;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Number) obj).floatValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(float f18) {
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f18, null), 3);
                            final M2 m12 = m2;
                            final p051dc.a aVar4 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    if (m12.d()) {
                                        return;
                                    }
                                    aVar4.invoke();
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                final Function1 function8 = (Function1) objJ4;
                c0691n.q(false);
                c0691n.U(-203429778);
                boolean zH6 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
                if (i18 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zH6 | z14;
                objJ5 = c0691n.J();
                if (z15) {
                    objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$sheetState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    this.label = 1;
                                    if (m2.e(this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return kotlin.m.f33901a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                        public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass2(this.$sheetState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    this.label = 1;
                                    if (m2.c(this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return kotlin.m.f33901a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m226invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m226invoke() {
                            if (m2.b() == SheetValue.Expanded) {
                                S0 s0D = m2.c.d();
                                if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                    kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                    return;
                                }
                            }
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                            final p051dc.a aVar4 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    aVar4.invoke();
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$sheetState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    this.label = 1;
                                    if (m2.e(this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return kotlin.m.f33901a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                        public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                            final /* synthetic */ M2 $sheetState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                                super(2, continuation);
                                this.$sheetState = m2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass2(this.$sheetState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    M2 m2 = this.$sheetState;
                                    this.label = 1;
                                    if (m2.c(this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                                return kotlin.m.f33901a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m226invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m226invoke() {
                            if (m2.b() == SheetValue.Expanded) {
                                S0 s0D = m2.c.d();
                                if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                    kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                    return;
                                }
                            }
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                            final p051dc.a aVar4 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    aVar4.invoke();
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                final M2 m12 = m2;
                ?? r17 = new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i29) {
                        if ((i29 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        FillElement fillElement = androidx.compose.foundation.layout.j0.c;
                        final long j14 = j13;
                        final p051dc.a aVar4 = aVar3;
                        final M2 m13 = m12;
                        final androidx.compose.ui.p pVar5 = pVar;
                        final float f18 = f10;
                        final Function1 function9 = function8;
                        final androidx.compose.ui.graphics.W w11 = w;
                        final long j15 = j2;
                        final long j16 = j;
                        final float f19 = f12;
                        final Function2 function10 = function5;
                        final kotlinx.coroutines.B b10 = eVar;
                        final p051dc.o oVar2 = oVar;
                        AbstractC0451b.a(fillElement, null, false, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 2008499679, new p051dc.o() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((androidx.compose.foundation.layout.r) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            /* JADX WARN: Type inference failed for: r5v15, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5, kotlin.jvm.internal.Lambda] */
                            public final void invoke(androidx.compose.foundation.layout.r rVar, InterfaceC0683j interfaceC0683j3, int i210) {
                                int i30;
                                if ((i210 & 6) == 0) {
                                    i30 = i210 | (((C0691n) interfaceC0683j3).f(rVar) ? 4 : 2);
                                } else {
                                    i30 = i210;
                                }
                                if ((i30 & 19) == 18) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0467s c0467s = (C0467s) rVar;
                                int iH = T.a.h(c0467s.f8755b);
                                AbstractC0581j.t(j14, aVar4, ((SheetValue) m13.c.f10358h.getValue()) != SheetValue.Hidden, interfaceC0683j3, 0);
                                final String strL = AbstractC0581j.L(interfaceC0683j3, R.string.m3c_bottom_sheet_pane_title);
                                androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.p(pVar5, CropImageView.DEFAULT_ASPECT_RATIO, f18, 1).f0(androidx.compose.foundation.layout.j0.f8717a);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11018b;
                                c0467s.getClass();
                                androidx.compose.ui.p pVarB = C0466q.f8750b.b(pVarF0, iVar);
                                C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                c0691n4.U(-1482644208);
                                boolean zF2 = c0691n4.f(strL);
                                Object objJ7 = c0691n4.J();
                                androidx.compose.runtime.T t8 = C0681i.f10754a;
                                if (zF2 || objJ7 == t8) {
                                    objJ7 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((androidx.compose.ui.semantics.v) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                            androidx.compose.ui.semantics.t.m(vVar, strL);
                                        }
                                    };
                                    c0691n4.d0(objJ7);
                                }
                                c0691n4.q(false);
                                androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarB, false, (Function1) objJ7);
                                c0691n4.U(-1482644143);
                                boolean zF3 = c0691n4.f(m13);
                                final M2 m14 = m13;
                                Object objJ8 = c0691n4.J();
                                if (zF3 || objJ8 == t8) {
                                    objJ8 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$2$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* synthetic */ Object invoke(Object obj) {
                                            return new T.i(m227invokeBjo55l4((T.b) obj));
                                        }

                                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                        public final long m227invokeBjo55l4(T.b bVar2) {
                                            return ve.a.k(0, (int) m14.c.f());
                                        }
                                    };
                                    c0691n4.d0(objJ8);
                                }
                                c0691n4.q(false);
                                androidx.compose.ui.p pVarK = AbstractC0451b.k(pVarB2, (Function1) objJ8);
                                c0691n4.U(-1482643839);
                                boolean zF4 = c0691n4.f(m13);
                                M2 m15 = m13;
                                Function1 function11 = function9;
                                Object objJ9 = c0691n4.J();
                                if (zF4 || objJ9 == t8) {
                                    Orientation orientation = Orientation.Vertical;
                                    float f110 = L2.f9933a;
                                    objJ9 = new K2(m15, function11, orientation);
                                    c0691n4.d0(objJ9);
                                }
                                c0691n4.q(false);
                                androidx.compose.ui.p pVarA = androidx.compose.ui.input.nestedscroll.c.a(pVarK, (androidx.compose.ui.input.nestedscroll.a) objJ9, null);
                                M2 m16 = m13;
                                C0596m c0596m = m16.c.f10356f;
                                Orientation orientation2 = Orientation.Vertical;
                                boolean zD = m16.d();
                                boolean z17 = m13.c.f10360l.getValue() != null;
                                c0691n4.U(-1482643097);
                                boolean zF5 = c0691n4.f(function9);
                                Function1 function12 = function9;
                                Object objJ10 = c0691n4.J();
                                if (zF5 || objJ10 == t8) {
                                    objJ10 = new ModalBottomSheet_androidKt$ModalBottomSheet$3$1$4$1(function12, null);
                                    c0691n4.d0(objJ10);
                                }
                                c0691n4.q(false);
                                androidx.compose.ui.p pVarL = AbstractC0424e.l(pVarA, c0596m, orientation2, zD, null, z17, (p051dc.o) objJ10, false, 168);
                                final M2 m17 = m13;
                                final float f20 = iH;
                                androidx.compose.ui.p pVarN = AbstractC0760q.n(pVarL, new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        m230invokeozmzZPI(((T.k) obj).f4796a);
                                        return kotlin.m.f33901a;
                                    }

                                    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                    public final void m230invokeozmzZPI(final long j17) {
                                        SheetValue sheetValue;
                                        final float f21 = f20;
                                        final M2 m18 = m17;
                                        D1 d1F = AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1$newAnchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((T0) obj);
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(T0 t10) {
                                                t10.a(SheetValue.Hidden, f21);
                                                float f22 = (int) (j17 & 4294967295L);
                                                float f23 = f21;
                                                if (f22 > f23 / 2 && !m18.f9940a) {
                                                    t10.a(SheetValue.PartiallyExpanded, f23 / 2.0f);
                                                }
                                                int i31 = (int) (j17 & 4294967295L);
                                                if (i31 != 0) {
                                                    t10.a(SheetValue.Expanded, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f21 - i31));
                                                }
                                            }
                                        });
                                        int i31 = U1.f10025a[((SheetValue) m17.c.f10358h.getValue()).ordinal()];
                                        if (i31 == 1) {
                                            sheetValue = SheetValue.Hidden;
                                        } else {
                                            if (i31 != 2 && i31 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            sheetValue = SheetValue.PartiallyExpanded;
                                            Map map = d1F.f9840a;
                                            if (!map.containsKey(sheetValue)) {
                                                sheetValue = SheetValue.Expanded;
                                                if (!map.containsKey(sheetValue)) {
                                                    sheetValue = SheetValue.Hidden;
                                                }
                                            }
                                        }
                                        m17.c.j(d1F, sheetValue);
                                    }
                                });
                                androidx.compose.ui.graphics.W w12 = w11;
                                long j17 = j15;
                                long j18 = j16;
                                float f21 = f19;
                                final Function2 function13 = function10;
                                final M2 m18 = m13;
                                final p051dc.a aVar5 = aVar4;
                                final kotlinx.coroutines.B b11 = b10;
                                final p051dc.o oVar3 = oVar2;
                                AbstractC0550c3.a(pVarN, w12, j17, j18, f21, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n4, 1096570852, new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheet.3.1.5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(InterfaceC0683j interfaceC0683j4, int i31) {
                                        boolean z18;
                                        boolean z19;
                                        Object obj;
                                        Function2 function14;
                                        if ((i31 & 3) == 2) {
                                            C0691n c0691n5 = (C0691n) interfaceC0683j4;
                                            if (c0691n5.z()) {
                                                c0691n5.N();
                                                return;
                                            }
                                        }
                                        FillElement fillElement2 = androidx.compose.foundation.layout.j0.f8717a;
                                        Function2 function15 = function13;
                                        final M2 m19 = m18;
                                        final p051dc.a aVar6 = aVar5;
                                        final kotlinx.coroutines.B b12 = b11;
                                        p051dc.o oVar4 = oVar3;
                                        C0691n c0691n6 = (C0691n) interfaceC0683j4;
                                        c0691n6.U(-483455358);
                                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n6);
                                        c0691n6.U(-1323940314);
                                        int i32 = c0691n6.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                        InterfaceC0776h.f11724n1.getClass();
                                        p051dc.a aVar7 = C0775g.f11719b;
                                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(fillElement2);
                                        c0691n6.X();
                                        if (c0691n6.f10797O) {
                                            c0691n6.l(aVar7);
                                        } else {
                                            c0691n6.g0();
                                        }
                                        Function2 function16 = C0775g.f11722f;
                                        C0663c.R(c0691n6, hA, function16);
                                        Function2 function17 = C0775g.f11721e;
                                        C0663c.R(c0691n6, interfaceC0688l0M, function17);
                                        Function2 function18 = C0775g.f11723g;
                                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i32))) {
                                            androidx.appcompat.widget.d1.v(i32, c0691n6, i32, function18);
                                        }
                                        androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                        c0691n6.U(-11289086);
                                        C0470v c0470v = C0470v.f8785a;
                                        if (function15 != null) {
                                            final String strL2 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_collapse_description);
                                            final String strL3 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_dismiss_description);
                                            final String strL4 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_expand_description);
                                            androidx.compose.ui.p pVarA2 = c0470v.a(androidx.compose.ui.m.f11532a, androidx.compose.ui.b.f11026m);
                                            c0691n6.U(-11288530);
                                            boolean zF6 = c0691n6.f(m19) | c0691n6.f(strL3) | c0691n6.f(aVar6) | c0691n6.f(strL4) | c0691n6.h(b12) | c0691n6.f(strL2);
                                            Object objJ11 = c0691n6.J();
                                            if (zF6 || objJ11 == C0681i.f10754a) {
                                                function14 = function18;
                                                obj = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                        invoke((androidx.compose.ui.semantics.v) obj2);
                                                        return kotlin.m.f33901a;
                                                    }

                                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                        final M2 m110 = m19;
                                                        String str = strL3;
                                                        String str2 = strL4;
                                                        String str3 = strL2;
                                                        final p051dc.a aVar8 = aVar6;
                                                        final kotlinx.coroutines.B b13 = b12;
                                                        p051dc.a aVar9 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$1
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                aVar8.invoke();
                                                                return Boolean.TRUE;
                                                            }
                                                        };
                                                        kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                                        kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(str, aVar9));
                                                        SheetValue sheetValueB = m110.b();
                                                        SheetValue sheetValue = SheetValue.PartiallyExpanded;
                                                        if (sheetValueB == sheetValue) {
                                                            kVar.d(androidx.compose.ui.semantics.j.f12119q, new androidx.compose.ui.semantics.a(str2, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2

                                                                /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1, reason: invalid class name */
                                                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                                @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1", f = "ModalBottomSheet.android.kt", l = {254}, m = "invokeSuspend")
                                                                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                    final /* synthetic */ M2 $sheetState;
                                                                    int label;

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                        super(2, continuation);
                                                                        this.$sheetState = m2;
                                                                    }

                                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                        return new AnonymousClass1(this.$sheetState, continuation);
                                                                    }

                                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final Object invokeSuspend(Object obj) {
                                                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                        int i3 = this.label;
                                                                        kotlin.m mVar = kotlin.m.f33901a;
                                                                        if (i3 == 0) {
                                                                            kotlin.f.b(obj);
                                                                            M2 m2 = this.$sheetState;
                                                                            this.label = 1;
                                                                            C0601n c0601n = m2.c;
                                                                            Object objY = AbstractC0581j.y(c0601n, SheetValue.Expanded, c0601n.k.k(), this);
                                                                            if (objY != coroutineSingletons) {
                                                                                objY = mVar;
                                                                            }
                                                                            if (objY == coroutineSingletons) {
                                                                                return coroutineSingletons;
                                                                            }
                                                                        } else {
                                                                            if (i3 != 1) {
                                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                            }
                                                                            kotlin.f.b(obj);
                                                                        }
                                                                        return mVar;
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                    }
                                                                }

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public final Boolean invoke() {
                                                                    if (((Boolean) m110.c.f10354d.invoke(SheetValue.Expanded)).booleanValue()) {
                                                                        kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m110, null), 3);
                                                                    }
                                                                    return Boolean.TRUE;
                                                                }
                                                            }));
                                                        } else if (((D1) m110.c.d()).f9840a.containsKey(sheetValue)) {
                                                            kVar.d(androidx.compose.ui.semantics.j.f12120r, new androidx.compose.ui.semantics.a(str3, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3

                                                                /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1, reason: invalid class name */
                                                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                                @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1", f = "ModalBottomSheet.android.kt", l = {264}, m = "invokeSuspend")
                                                                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                    final /* synthetic */ M2 $this_with;
                                                                    int label;

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                        super(2, continuation);
                                                                        this.$this_with = m2;
                                                                    }

                                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                        return new AnonymousClass1(this.$this_with, continuation);
                                                                    }

                                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final Object invokeSuspend(Object obj) {
                                                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                        int i3 = this.label;
                                                                        if (i3 == 0) {
                                                                            kotlin.f.b(obj);
                                                                            M2 m2 = this.$this_with;
                                                                            this.label = 1;
                                                                            if (m2.e(this) == coroutineSingletons) {
                                                                                return coroutineSingletons;
                                                                            }
                                                                        } else {
                                                                            if (i3 != 1) {
                                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                            }
                                                                            kotlin.f.b(obj);
                                                                        }
                                                                        return kotlin.m.f33901a;
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                    }
                                                                }

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public final Boolean invoke() {
                                                                    if (((Boolean) m110.c.f10354d.invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
                                                                        kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m110, null), 3);
                                                                    }
                                                                    return Boolean.TRUE;
                                                                }
                                                            }));
                                                        }
                                                    }
                                                };
                                                c0691n6.d0(obj);
                                            } else {
                                                obj = objJ11;
                                                function14 = function18;
                                            }
                                            c0691n6.q(false);
                                            androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarA2, true, (Function1) obj);
                                            c0691n6.U(733328855);
                                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                            c0691n6.U(-1323940314);
                                            int i33 = c0691n6.f10798P;
                                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n6.m();
                                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarB3);
                                            c0691n6.X();
                                            if (c0691n6.f10797O) {
                                                c0691n6.l(aVar7);
                                            } else {
                                                c0691n6.g0();
                                            }
                                            C0663c.R(c0691n6, hC, function16);
                                            C0663c.R(c0691n6, interfaceC0688l0M2, function17);
                                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i33))) {
                                                androidx.appcompat.widget.d1.v(i33, c0691n6, i33, function14);
                                            }
                                            androidx.appcompat.widget.d1.y(c0691n6, aVarL2, c0691n6, 0, 2058660585);
                                            z18 = false;
                                            z19 = true;
                                            androidx.appcompat.widget.d1.D(function15, c0691n6, 0, false, true);
                                            c0691n6.q(false);
                                            c0691n6.q(false);
                                        } else {
                                            oVar4 = oVar4;
                                            z18 = false;
                                            z19 = true;
                                        }
                                        c0691n6.q(z18);
                                        oVar4.invoke(c0470v, c0691n6, 6);
                                        c0691n6.q(z18);
                                        androidx.appcompat.widget.d1.z(c0691n6, z19, z18, z18);
                                    }
                                }), c0691n4, 12582912, 96);
                            }
                        }), interfaceC0683j2, 3078, 6);
                    }
                };
                int i29 = i15;
                float f18 = f10;
                long j14 = j2;
                pVar4 = pVar;
                androidx.compose.foundation.layout.q0 q0Var6 = q0Var2;
                O1 o10 = o5;
                AbstractC0581j.l(o10, (p051dc.a) objJ5, q0Var6, androidx.compose.runtime.internal.b.b(c0691n, -1311525899, r17), c0691n, ((i29 >> 3) & 14) | 3072 | ((i29 << 6) & 896));
                if (((D1) m2.c.d()).f9840a.containsKey(SheetValue.Expanded)) {
                    c0691n.U(-203424502);
                    z16 = i17 > 256 ? false : false;
                    objJ6 = c0691n.J();
                    if (z16) {
                        objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                        c0691n.d0(objJ6);
                    } else {
                        objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                        c0691n.d0(objJ6);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, m2, (Function2) objJ6);
                }
                m3 = m2;
                f13 = f18;
                j3 = j14;
                j9 = j13;
                o5 = o10;
                w3 = w;
                j10 = j;
                f14 = f12;
                q0Var3 = q0Var6;
                function6 = function5;
            }
            pVar2 = pVar4;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ModalBottomSheet_androidKt$ModalBottomSheet$5(aVar, pVar2, m3, f13, w3, j3, j10, f14, j9, function6, q0Var3, o5, oVar, iV, i16, i19);
            }
        }
        i23 |= 805306368;
        function2 = function7;
        if ((iV2 & 6) == 0) {
            if ((i19 & 1024) == 0) {
                q0Var = q0Var4;
                if (c0691n.f(q0Var)) {
                    i20 = 4;
                }
            } else {
                q0Var = q0Var4;
            }
            i11 = iV2 | i20;
        } else {
            q0Var = q0Var4;
            i11 = iV2;
        }
        if ((iV2 & 48) != 0) {
            if ((i19 & 2048) == 0) {
                o3 = o5;
                if (c0691n.f(o3)) {
                    i22 = 32;
                }
            } else {
                o3 = o5;
            }
            i11 |= i22;
            o5 = o3;
        }
        i12 = i11;
        if ((i19 & 4096) != 0) {
            i15 = i12 | 384;
            i13 = iV2;
        } else {
            i13 = iV2;
            i14 = i12;
            if ((i13 & 384) == 0) {
                i14 |= c0691n.h(oVar) ? 256 : 128;
                oVar = oVar;
            }
            i15 = i14;
        }
        i16 = i13;
        f10 = f15;
        if ((i23 & 306783379) != 306783378) {
            c0691n.P();
            if ((iV & 1) != 0) {
                if (i21 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar4 = pVar4;
                }
                if ((i19 & 4) != 0) {
                    c0691n.U(-1261794383);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$rememberModalBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.Hidden, c0691n, 384, 8);
                    c0691n.q(false);
                    i23 &= -897;
                }
                if (i24 != 0) {
                    m2A = m10;
                    f11 = D.f9838d;
                } else {
                    m2A = m10;
                    f11 = f10;
                }
                if ((i19 & 16) != 0) {
                    D d14 = D.f9836a;
                    c0691n.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n);
                    c0691n.q(false);
                    i23 &= -57345;
                } else {
                    wA = w10;
                }
                if ((i19 & 32) != 0) {
                    D d15 = D.f9836a;
                    c0691n.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n);
                    c0691n.q(false);
                    i23 &= -458753;
                }
                if ((i19 & 64) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n);
                    i23 &= -3670017;
                }
                if (i25 != 0) {
                    f16 = D.f9837b;
                }
                if ((i19 & 256) != 0) {
                    D d16 = D.f9836a;
                    c0691n.U(-2040719176);
                    jB2 = C0737u.b(0.32f, AbstractC0572h0.d(p285y.Q.f38653a, c0691n));
                    c0691n.q(false);
                    i23 &= -234881025;
                }
                if (i27 != 0) {
                    function3 = AbstractC0602n0.f10363a;
                } else {
                    function3 = function2;
                }
                function4 = function3;
                if ((i19 & 1024) != 0) {
                    D d17 = D.f9836a;
                    c0691n.U(-511309409);
                    c0691n.U(1816710665);
                    c0691n.U(-282936756);
                    WeakHashMap weakHashMap2 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e2 = C0466q.f(c0691n).f8761g;
                    c0691n.q(false);
                    c0691n.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e2, AbstractC0451b.f8686f);
                    c0691n.q(false);
                    i15 &= -15;
                } else {
                    p3 = q0Var;
                    i15 = i15;
                }
                if ((i19 & 2048) != 0) {
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    f10 = f11;
                    pVar = pVar4;
                    o5 = new O1(SecureFlagPolicy.Inherit);
                    i15 &= -113;
                    j2 = jD;
                    q0Var2 = p3;
                    m2 = m2A;
                } else {
                    q0Var2 = p3;
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    m2 = m2A;
                    f10 = f11;
                    pVar = pVar4;
                    j2 = jD;
                }
            } else {
                if (i21 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar4 = pVar4;
                }
                if ((i19 & 4) != 0) {
                    c0691n.U(-1261794383);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$rememberModalBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.Hidden, c0691n, 384, 8);
                    c0691n.q(false);
                    i23 &= -897;
                }
                if (i24 != 0) {
                    m2A = m10;
                    f11 = D.f9838d;
                } else {
                    m2A = m10;
                    f11 = f10;
                }
                if ((i19 & 16) != 0) {
                    D d18 = D.f9836a;
                    c0691n.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n);
                    c0691n.q(false);
                    i23 &= -57345;
                } else {
                    wA = w10;
                }
                if ((i19 & 32) != 0) {
                    D d19 = D.f9836a;
                    c0691n.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n);
                    c0691n.q(false);
                    i23 &= -458753;
                }
                if ((i19 & 64) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n);
                    i23 &= -3670017;
                }
                if (i25 != 0) {
                    f16 = D.f9837b;
                }
                if ((i19 & 256) != 0) {
                    D d110 = D.f9836a;
                    c0691n.U(-2040719176);
                    jB2 = C0737u.b(0.32f, AbstractC0572h0.d(p285y.Q.f38653a, c0691n));
                    c0691n.q(false);
                    i23 &= -234881025;
                }
                if (i27 != 0) {
                    function3 = AbstractC0602n0.f10363a;
                } else {
                    function3 = function2;
                }
                function4 = function3;
                if ((i19 & 1024) != 0) {
                    D d111 = D.f9836a;
                    c0691n.U(-511309409);
                    c0691n.U(1816710665);
                    c0691n.U(-282936756);
                    WeakHashMap weakHashMap3 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e3 = C0466q.f(c0691n).f8761g;
                    c0691n.q(false);
                    c0691n.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e3, AbstractC0451b.f8686f);
                    c0691n.q(false);
                    i15 &= -15;
                } else {
                    p3 = q0Var;
                    i15 = i15;
                }
                if ((i19 & 2048) != 0) {
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    f10 = f11;
                    pVar = pVar4;
                    o5 = new O1(SecureFlagPolicy.Inherit);
                    i15 &= -113;
                    j2 = jD;
                    q0Var2 = p3;
                    m2 = m2A;
                } else {
                    q0Var2 = p3;
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    m2 = m2A;
                    f10 = f11;
                    pVar = pVar4;
                    j2 = jD;
                }
            }
            final long j15 = jB2;
            c0691n.r();
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            c0691n.U(-203430466);
            i17 = (i23 & 896) ^ 384;
            zF = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.f(bVar);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (zF) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m225invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m225invoke() {
                        m2.f9942d = bVar;
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m225invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m225invoke() {
                        m2.f9942d = bVar;
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            C0663c.g((p051dc.a) objJ, c0691n);
            c0691n.U(773894976);
            c0691n.U(-492369756);
            objJ2 = c0691n.J();
            if (objJ2 == t3) {
                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            eVar = ((C0713x) objJ2).f10992a;
            c0691n.q(false);
            c0691n.U(-203430341);
            boolean zH7 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
            i18 = i23 & 14;
            if (i18 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zH7 | z10;
            objJ3 = c0691n.J();
            if (z11) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m228invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m228invoke() {
                        if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                            final M2 m13 = m2;
                            final p051dc.a aVar4 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    if (m13.d()) {
                                        return;
                                    }
                                    aVar4.invoke();
                                }
                            });
                        }
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m228invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m228invoke() {
                        if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                            final M2 m13 = m2;
                            final p051dc.a aVar4 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    if (m13.d()) {
                                        return;
                                    }
                                    aVar4.invoke();
                                }
                            });
                        }
                    }
                };
                c0691n.d0(objJ3);
            }
            final p051dc.a aVar4 = (p051dc.a) objJ3;
            c0691n.q(false);
            c0691n.U(-203430010);
            boolean zH8 = c0691n.h(eVar) | ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256);
            if (i18 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zH8 | z12;
            objJ4 = c0691n.J();
            if (z13) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ float $it;
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                            this.$it = f10;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                float f10 = this.$it;
                                this.label = 1;
                                Object objI = m2.c.i(f10, this);
                                if (objI != coroutineSingletons) {
                                    objI = mVar;
                                }
                                if (objI == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f19) {
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f19, null), 3);
                        final M2 m13 = m2;
                        final p051dc.a aVar5 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                if (m13.d()) {
                                    return;
                                }
                                aVar5.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            } else {
                objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ float $it;
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                            this.$it = f10;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                float f10 = this.$it;
                                this.label = 1;
                                Object objI = m2.c.i(f10, this);
                                if (objI != coroutineSingletons) {
                                    objI = mVar;
                                }
                                if (objI == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f19) {
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f19, null), 3);
                        final M2 m13 = m2;
                        final p051dc.a aVar5 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                if (m13.d()) {
                                    return;
                                }
                                aVar5.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            }
            final Function1 function9 = (Function1) objJ4;
            c0691n.q(false);
            c0691n.U(-203429778);
            boolean zH9 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
            if (i18 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zH9 | z14;
            objJ5 = c0691n.J();
            if (z15) {
                objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.e(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass2(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m226invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m226invoke() {
                        if (m2.b() == SheetValue.Expanded) {
                            S0 s0D = m2.c.d();
                            if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                return;
                            }
                        }
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                        final p051dc.a aVar5 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                aVar5.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ5);
            } else {
                objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.e(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass2(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m226invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m226invoke() {
                        if (m2.b() == SheetValue.Expanded) {
                            S0 s0D = m2.c.d();
                            if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                return;
                            }
                        }
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                        final p051dc.a aVar5 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                aVar5.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ5);
            }
            c0691n.q(false);
            final M2 m13 = m2;
            ?? r18 = new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i210) {
                    if ((i210 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    FillElement fillElement = androidx.compose.foundation.layout.j0.c;
                    final long j16 = j15;
                    final p051dc.a aVar5 = aVar4;
                    final M2 m14 = m13;
                    final androidx.compose.ui.p pVar5 = pVar;
                    final float f19 = f10;
                    final Function1 function10 = function9;
                    final androidx.compose.ui.graphics.W w11 = w;
                    final long j17 = j2;
                    final long j18 = j;
                    final float f110 = f12;
                    final Function2 function11 = function5;
                    final kotlinx.coroutines.B b10 = eVar;
                    final p051dc.o oVar2 = oVar;
                    AbstractC0451b.a(fillElement, null, false, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 2008499679, new p051dc.o() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.r) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r5v15, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5, kotlin.jvm.internal.Lambda] */
                        public final void invoke(androidx.compose.foundation.layout.r rVar, InterfaceC0683j interfaceC0683j3, int i211) {
                            int i30;
                            if ((i211 & 6) == 0) {
                                i30 = i211 | (((C0691n) interfaceC0683j3).f(rVar) ? 4 : 2);
                            } else {
                                i30 = i211;
                            }
                            if ((i30 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0467s c0467s = (C0467s) rVar;
                            int iH = T.a.h(c0467s.f8755b);
                            AbstractC0581j.t(j16, aVar5, ((SheetValue) m14.c.f10358h.getValue()) != SheetValue.Hidden, interfaceC0683j3, 0);
                            final String strL = AbstractC0581j.L(interfaceC0683j3, R.string.m3c_bottom_sheet_pane_title);
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.p(pVar5, CropImageView.DEFAULT_ASPECT_RATIO, f19, 1).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11018b;
                            c0467s.getClass();
                            androidx.compose.ui.p pVarB = C0466q.f8750b.b(pVarF0, iVar);
                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                            c0691n4.U(-1482644208);
                            boolean zF2 = c0691n4.f(strL);
                            Object objJ7 = c0691n4.J();
                            androidx.compose.runtime.T t8 = C0681i.f10754a;
                            if (zF2 || objJ7 == t8) {
                                objJ7 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.semantics.v) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                        androidx.compose.ui.semantics.t.m(vVar, strL);
                                    }
                                };
                                c0691n4.d0(objJ7);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarB, false, (Function1) objJ7);
                            c0691n4.U(-1482644143);
                            boolean zF3 = c0691n4.f(m14);
                            final M2 m15 = m14;
                            Object objJ8 = c0691n4.J();
                            if (zF3 || objJ8 == t8) {
                                objJ8 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$2$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        return new T.i(m227invokeBjo55l4((T.b) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m227invokeBjo55l4(T.b bVar2) {
                                        return ve.a.k(0, (int) m15.c.f());
                                    }
                                };
                                c0691n4.d0(objJ8);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarK = AbstractC0451b.k(pVarB2, (Function1) objJ8);
                            c0691n4.U(-1482643839);
                            boolean zF4 = c0691n4.f(m14);
                            M2 m16 = m14;
                            Function1 function12 = function10;
                            Object objJ9 = c0691n4.J();
                            if (zF4 || objJ9 == t8) {
                                Orientation orientation = Orientation.Vertical;
                                float f111 = L2.f9933a;
                                objJ9 = new K2(m16, function12, orientation);
                                c0691n4.d0(objJ9);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarA = androidx.compose.ui.input.nestedscroll.c.a(pVarK, (androidx.compose.ui.input.nestedscroll.a) objJ9, null);
                            M2 m17 = m14;
                            C0596m c0596m = m17.c.f10356f;
                            Orientation orientation2 = Orientation.Vertical;
                            boolean zD = m17.d();
                            boolean z17 = m14.c.f10360l.getValue() != null;
                            c0691n4.U(-1482643097);
                            boolean zF5 = c0691n4.f(function10);
                            Function1 function13 = function10;
                            Object objJ10 = c0691n4.J();
                            if (zF5 || objJ10 == t8) {
                                objJ10 = new ModalBottomSheet_androidKt$ModalBottomSheet$3$1$4$1(function13, null);
                                c0691n4.d0(objJ10);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarL = AbstractC0424e.l(pVarA, c0596m, orientation2, zD, null, z17, (p051dc.o) objJ10, false, 168);
                            final M2 m18 = m14;
                            final float f20 = iH;
                            androidx.compose.ui.p pVarN = AbstractC0760q.n(pVarL, new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    m230invokeozmzZPI(((T.k) obj).f4796a);
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m230invokeozmzZPI(final long j19) {
                                    SheetValue sheetValue;
                                    final float f21 = f20;
                                    final M2 m19 = m18;
                                    D1 d1F = AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((T0) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(T0 t10) {
                                            t10.a(SheetValue.Hidden, f21);
                                            float f22 = (int) (j19 & 4294967295L);
                                            float f23 = f21;
                                            if (f22 > f23 / 2 && !m19.f9940a) {
                                                t10.a(SheetValue.PartiallyExpanded, f23 / 2.0f);
                                            }
                                            int i31 = (int) (j19 & 4294967295L);
                                            if (i31 != 0) {
                                                t10.a(SheetValue.Expanded, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f21 - i31));
                                            }
                                        }
                                    });
                                    int i31 = U1.f10025a[((SheetValue) m18.c.f10358h.getValue()).ordinal()];
                                    if (i31 == 1) {
                                        sheetValue = SheetValue.Hidden;
                                    } else {
                                        if (i31 != 2 && i31 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        sheetValue = SheetValue.PartiallyExpanded;
                                        Map map = d1F.f9840a;
                                        if (!map.containsKey(sheetValue)) {
                                            sheetValue = SheetValue.Expanded;
                                            if (!map.containsKey(sheetValue)) {
                                                sheetValue = SheetValue.Hidden;
                                            }
                                        }
                                    }
                                    m18.c.j(d1F, sheetValue);
                                }
                            });
                            androidx.compose.ui.graphics.W w12 = w11;
                            long j19 = j17;
                            long j110 = j18;
                            float f21 = f110;
                            final Function2 function14 = function11;
                            final M2 m19 = m14;
                            final p051dc.a aVar6 = aVar5;
                            final kotlinx.coroutines.B b11 = b10;
                            final p051dc.o oVar3 = oVar2;
                            AbstractC0550c3.a(pVarN, w12, j19, j110, f21, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n4, 1096570852, new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheet.3.1.5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j4, int i31) {
                                    boolean z18;
                                    boolean z19;
                                    Object obj;
                                    Function2 function15;
                                    if ((i31 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j4;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    FillElement fillElement2 = androidx.compose.foundation.layout.j0.f8717a;
                                    Function2 function16 = function14;
                                    final M2 m110 = m19;
                                    final p051dc.a aVar7 = aVar6;
                                    final kotlinx.coroutines.B b12 = b11;
                                    p051dc.o oVar4 = oVar3;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j4;
                                    c0691n6.U(-483455358);
                                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i32 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar8 = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(fillElement2);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar8);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    Function2 function17 = C0775g.f11722f;
                                    C0663c.R(c0691n6, hA, function17);
                                    Function2 function18 = C0775g.f11721e;
                                    C0663c.R(c0691n6, interfaceC0688l0M, function18);
                                    Function2 function19 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i32))) {
                                        androidx.appcompat.widget.d1.v(i32, c0691n6, i32, function19);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    c0691n6.U(-11289086);
                                    C0470v c0470v = C0470v.f8785a;
                                    if (function16 != null) {
                                        final String strL2 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_collapse_description);
                                        final String strL3 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_dismiss_description);
                                        final String strL4 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_expand_description);
                                        androidx.compose.ui.p pVarA2 = c0470v.a(androidx.compose.ui.m.f11532a, androidx.compose.ui.b.f11026m);
                                        c0691n6.U(-11288530);
                                        boolean zF6 = c0691n6.f(m110) | c0691n6.f(strL3) | c0691n6.f(aVar7) | c0691n6.f(strL4) | c0691n6.h(b12) | c0691n6.f(strL2);
                                        Object objJ11 = c0691n6.J();
                                        if (zF6 || objJ11 == C0681i.f10754a) {
                                            function15 = function19;
                                            obj = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                    invoke((androidx.compose.ui.semantics.v) obj2);
                                                    return kotlin.m.f33901a;
                                                }

                                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                    final M2 m111 = m110;
                                                    String str = strL3;
                                                    String str2 = strL4;
                                                    String str3 = strL2;
                                                    final p051dc.a aVar9 = aVar7;
                                                    final kotlinx.coroutines.B b13 = b12;
                                                    p051dc.a aVar10 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$1
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // p051dc.a
                                                        public final Boolean invoke() {
                                                            aVar9.invoke();
                                                            return Boolean.TRUE;
                                                        }
                                                    };
                                                    kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                    androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(str, aVar10));
                                                    SheetValue sheetValueB = m111.b();
                                                    SheetValue sheetValue = SheetValue.PartiallyExpanded;
                                                    if (sheetValueB == sheetValue) {
                                                        kVar.d(androidx.compose.ui.semantics.j.f12119q, new androidx.compose.ui.semantics.a(str2, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2

                                                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1, reason: invalid class name */
                                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1", f = "ModalBottomSheet.android.kt", l = {254}, m = "invokeSuspend")
                                                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                final /* synthetic */ M2 $sheetState;
                                                                int label;

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                    super(2, continuation);
                                                                    this.$sheetState = m2;
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                    return new AnonymousClass1(this.$sheetState, continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                    int i3 = this.label;
                                                                    kotlin.m mVar = kotlin.m.f33901a;
                                                                    if (i3 == 0) {
                                                                        kotlin.f.b(obj);
                                                                        M2 m2 = this.$sheetState;
                                                                        this.label = 1;
                                                                        C0601n c0601n = m2.c;
                                                                        Object objY = AbstractC0581j.y(c0601n, SheetValue.Expanded, c0601n.k.k(), this);
                                                                        if (objY != coroutineSingletons) {
                                                                            objY = mVar;
                                                                        }
                                                                        if (objY == coroutineSingletons) {
                                                                            return coroutineSingletons;
                                                                        }
                                                                    } else {
                                                                        if (i3 != 1) {
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                        kotlin.f.b(obj);
                                                                    }
                                                                    return mVar;
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                }
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                if (((Boolean) m111.c.f10354d.invoke(SheetValue.Expanded)).booleanValue()) {
                                                                    kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m111, null), 3);
                                                                }
                                                                return Boolean.TRUE;
                                                            }
                                                        }));
                                                    } else if (((D1) m111.c.d()).f9840a.containsKey(sheetValue)) {
                                                        kVar.d(androidx.compose.ui.semantics.j.f12120r, new androidx.compose.ui.semantics.a(str3, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3

                                                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1, reason: invalid class name */
                                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1", f = "ModalBottomSheet.android.kt", l = {264}, m = "invokeSuspend")
                                                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                final /* synthetic */ M2 $this_with;
                                                                int label;

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                    super(2, continuation);
                                                                    this.$this_with = m2;
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                    return new AnonymousClass1(this.$this_with, continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                    int i3 = this.label;
                                                                    if (i3 == 0) {
                                                                        kotlin.f.b(obj);
                                                                        M2 m2 = this.$this_with;
                                                                        this.label = 1;
                                                                        if (m2.e(this) == coroutineSingletons) {
                                                                            return coroutineSingletons;
                                                                        }
                                                                    } else {
                                                                        if (i3 != 1) {
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                        kotlin.f.b(obj);
                                                                    }
                                                                    return kotlin.m.f33901a;
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                }
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                if (((Boolean) m111.c.f10354d.invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
                                                                    kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m111, null), 3);
                                                                }
                                                                return Boolean.TRUE;
                                                            }
                                                        }));
                                                    }
                                                }
                                            };
                                            c0691n6.d0(obj);
                                        } else {
                                            obj = objJ11;
                                            function15 = function19;
                                        }
                                        c0691n6.q(false);
                                        androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarA2, true, (Function1) obj);
                                        c0691n6.U(733328855);
                                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                        c0691n6.U(-1323940314);
                                        int i33 = c0691n6.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M2 = c0691n6.m();
                                        androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarB3);
                                        c0691n6.X();
                                        if (c0691n6.f10797O) {
                                            c0691n6.l(aVar8);
                                        } else {
                                            c0691n6.g0();
                                        }
                                        C0663c.R(c0691n6, hC, function17);
                                        C0663c.R(c0691n6, interfaceC0688l0M2, function18);
                                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i33))) {
                                            androidx.appcompat.widget.d1.v(i33, c0691n6, i33, function15);
                                        }
                                        androidx.appcompat.widget.d1.y(c0691n6, aVarL2, c0691n6, 0, 2058660585);
                                        z18 = false;
                                        z19 = true;
                                        androidx.appcompat.widget.d1.D(function16, c0691n6, 0, false, true);
                                        c0691n6.q(false);
                                        c0691n6.q(false);
                                    } else {
                                        oVar4 = oVar4;
                                        z18 = false;
                                        z19 = true;
                                    }
                                    c0691n6.q(z18);
                                    oVar4.invoke(c0470v, c0691n6, 6);
                                    c0691n6.q(z18);
                                    androidx.appcompat.widget.d1.z(c0691n6, z19, z18, z18);
                                }
                            }), c0691n4, 12582912, 96);
                        }
                    }), interfaceC0683j2, 3078, 6);
                }
            };
            int i210 = i15;
            float f19 = f10;
            long j16 = j2;
            pVar4 = pVar;
            androidx.compose.foundation.layout.q0 q0Var7 = q0Var2;
            O1 o11 = o5;
            AbstractC0581j.l(o11, (p051dc.a) objJ5, q0Var7, androidx.compose.runtime.internal.b.b(c0691n, -1311525899, r18), c0691n, ((i210 >> 3) & 14) | 3072 | ((i210 << 6) & 896));
            if (((D1) m2.c.d()).f9840a.containsKey(SheetValue.Expanded)) {
                c0691n.U(-203424502);
                if (i17 > 256) {
                }
                objJ6 = c0691n.J();
                if (z16) {
                    objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                    c0691n.d0(objJ6);
                } else {
                    objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                    c0691n.d0(objJ6);
                }
                c0691n.q(false);
                C0663c.e(c0691n, m2, (Function2) objJ6);
            }
            m3 = m2;
            f13 = f19;
            j3 = j16;
            j9 = j15;
            o5 = o11;
            w3 = w;
            j10 = j;
            f14 = f12;
            q0Var3 = q0Var7;
            function6 = function5;
        } else {
            c0691n.P();
            if ((iV & 1) != 0) {
                if (i21 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar4 = pVar4;
                }
                if ((i19 & 4) != 0) {
                    c0691n.U(-1261794383);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$rememberModalBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.Hidden, c0691n, 384, 8);
                    c0691n.q(false);
                    i23 &= -897;
                }
                if (i24 != 0) {
                    m2A = m10;
                    f11 = D.f9838d;
                } else {
                    m2A = m10;
                    f11 = f10;
                }
                if ((i19 & 16) != 0) {
                    D d112 = D.f9836a;
                    c0691n.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n);
                    c0691n.q(false);
                    i23 &= -57345;
                } else {
                    wA = w10;
                }
                if ((i19 & 32) != 0) {
                    D d113 = D.f9836a;
                    c0691n.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n);
                    c0691n.q(false);
                    i23 &= -458753;
                }
                if ((i19 & 64) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n);
                    i23 &= -3670017;
                }
                if (i25 != 0) {
                    f16 = D.f9837b;
                }
                if ((i19 & 256) != 0) {
                    D d114 = D.f9836a;
                    c0691n.U(-2040719176);
                    jB2 = C0737u.b(0.32f, AbstractC0572h0.d(p285y.Q.f38653a, c0691n));
                    c0691n.q(false);
                    i23 &= -234881025;
                }
                if (i27 != 0) {
                    function3 = AbstractC0602n0.f10363a;
                } else {
                    function3 = function2;
                }
                function4 = function3;
                if ((i19 & 1024) != 0) {
                    D d115 = D.f9836a;
                    c0691n.U(-511309409);
                    c0691n.U(1816710665);
                    c0691n.U(-282936756);
                    WeakHashMap weakHashMap4 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e4 = C0466q.f(c0691n).f8761g;
                    c0691n.q(false);
                    c0691n.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e4, AbstractC0451b.f8686f);
                    c0691n.q(false);
                    i15 &= -15;
                } else {
                    p3 = q0Var;
                    i15 = i15;
                }
                if ((i19 & 2048) != 0) {
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    f10 = f11;
                    pVar = pVar4;
                    o5 = new O1(SecureFlagPolicy.Inherit);
                    i15 &= -113;
                    j2 = jD;
                    q0Var2 = p3;
                    m2 = m2A;
                } else {
                    q0Var2 = p3;
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    m2 = m2A;
                    f10 = f11;
                    pVar = pVar4;
                    j2 = jD;
                }
            } else {
                if (i21 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar4 = pVar4;
                }
                if ((i19 & 4) != 0) {
                    c0691n.U(-1261794383);
                    m2A = L2.a(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$rememberModalBottomSheetState$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Boolean invoke(SheetValue sheetValue) {
                            return Boolean.TRUE;
                        }
                    }, SheetValue.Hidden, c0691n, 384, 8);
                    c0691n.q(false);
                    i23 &= -897;
                }
                if (i24 != 0) {
                    m2A = m10;
                    f11 = D.f9838d;
                } else {
                    m2A = m10;
                    f11 = f10;
                }
                if ((i19 & 16) != 0) {
                    D d116 = D.f9836a;
                    c0691n.U(1683783414);
                    wA = J2.a(p285y.W.f38670b, c0691n);
                    c0691n.q(false);
                    i23 &= -57345;
                } else {
                    wA = w10;
                }
                if ((i19 & 32) != 0) {
                    D d117 = D.f9836a;
                    c0691n.U(433375448);
                    jD = AbstractC0572h0.d(p285y.W.f38669a, c0691n);
                    c0691n.q(false);
                    i23 &= -458753;
                }
                if ((i19 & 64) != 0) {
                    jB = AbstractC0572h0.b(jD, c0691n);
                    i23 &= -3670017;
                }
                if (i25 != 0) {
                    f16 = D.f9837b;
                }
                if ((i19 & 256) != 0) {
                    D d118 = D.f9836a;
                    c0691n.U(-2040719176);
                    jB2 = C0737u.b(0.32f, AbstractC0572h0.d(p285y.Q.f38653a, c0691n));
                    c0691n.q(false);
                    i23 &= -234881025;
                }
                if (i27 != 0) {
                    function3 = AbstractC0602n0.f10363a;
                } else {
                    function3 = function2;
                }
                function4 = function3;
                if ((i19 & 1024) != 0) {
                    D d119 = D.f9836a;
                    c0691n.U(-511309409);
                    c0691n.U(1816710665);
                    c0691n.U(-282936756);
                    WeakHashMap weakHashMap5 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e5 = C0466q.f(c0691n).f8761g;
                    c0691n.q(false);
                    c0691n.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e5, AbstractC0451b.f8686f);
                    c0691n.q(false);
                    i15 &= -15;
                } else {
                    p3 = q0Var;
                    i15 = i15;
                }
                if ((i19 & 2048) != 0) {
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    f10 = f11;
                    pVar = pVar4;
                    o5 = new O1(SecureFlagPolicy.Inherit);
                    i15 &= -113;
                    j2 = jD;
                    q0Var2 = p3;
                    m2 = m2A;
                } else {
                    q0Var2 = p3;
                    w = wA;
                    j = jB;
                    f12 = f16;
                    function5 = function4;
                    m2 = m2A;
                    f10 = f11;
                    pVar = pVar4;
                    j2 = jD;
                }
            }
            final long j17 = jB2;
            c0691n.r();
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            c0691n.U(-203430466);
            i17 = (i23 & 896) ^ 384;
            zF = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.f(bVar);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (zF) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m225invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m225invoke() {
                        m2.f9942d = bVar;
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m225invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m225invoke() {
                        m2.f9942d = bVar;
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            C0663c.g((p051dc.a) objJ, c0691n);
            c0691n.U(773894976);
            c0691n.U(-492369756);
            objJ2 = c0691n.J();
            if (objJ2 == t3) {
                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            eVar = ((C0713x) objJ2).f10992a;
            c0691n.q(false);
            c0691n.U(-203430341);
            boolean zH10 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
            i18 = i23 & 14;
            if (i18 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zH10 | z10;
            objJ3 = c0691n.J();
            if (z11) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m228invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m228invoke() {
                        if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                            final M2 m14 = m2;
                            final p051dc.a aVar5 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    if (m14.d()) {
                                        return;
                                    }
                                    aVar5.invoke();
                                }
                            });
                        }
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m228invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m228invoke() {
                        if (((Boolean) m2.c.f10354d.invoke(SheetValue.Hidden)).booleanValue()) {
                            kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                            final M2 m14 = m2;
                            final p051dc.a aVar5 = aVar;
                            x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th) {
                                    if (m14.d()) {
                                        return;
                                    }
                                    aVar5.invoke();
                                }
                            });
                        }
                    }
                };
                c0691n.d0(objJ3);
            }
            final p051dc.a aVar5 = (p051dc.a) objJ3;
            c0691n.q(false);
            c0691n.U(-203430010);
            boolean zH11 = c0691n.h(eVar) | ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256);
            if (i18 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zH11 | z12;
            objJ4 = c0691n.J();
            if (z13) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ float $it;
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                            this.$it = f10;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                float f10 = this.$it;
                                this.label = 1;
                                Object objI = m2.c.i(f10, this);
                                if (objI != coroutineSingletons) {
                                    objI = mVar;
                                }
                                if (objI == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f110) {
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f110, null), 3);
                        final M2 m14 = m2;
                        final p051dc.a aVar6 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                if (m14.d()) {
                                    return;
                                }
                                aVar6.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            } else {
                objJ4 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ float $it;
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, float f10, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                            this.$it = f10;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, this.$it, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                float f10 = this.$it;
                                this.label = 1;
                                Object objI = m2.c.i(f10, this);
                                if (objI != coroutineSingletons) {
                                    objI = mVar;
                                }
                                if (objI == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f110) {
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, f110, null), 3);
                        final M2 m14 = m2;
                        final p051dc.a aVar6 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                if (m14.d()) {
                                    return;
                                }
                                aVar6.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            }
            final Function1 function10 = (Function1) objJ4;
            c0691n.q(false);
            c0691n.U(-203429778);
            boolean zH12 = ((i17 <= 256 && c0691n.f(m2)) || (i23 & 384) == 256) | c0691n.h(eVar);
            if (i18 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zH12 | z14;
            objJ5 = c0691n.J();
            if (z15) {
                objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.e(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass2(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m226invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m226invoke() {
                        if (m2.b() == SheetValue.Expanded) {
                            S0 s0D = m2.c.d();
                            if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                return;
                            }
                        }
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                        final p051dc.a aVar6 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                aVar6.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ5);
            } else {
                objJ5 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {Opcodes.RETURN}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.e(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                        final /* synthetic */ M2 $sheetState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(M2 m2, Continuation<? super AnonymousClass2> continuation) {
                            super(2, continuation);
                            this.$sheetState = m2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass2(this.$sheetState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                M2 m2 = this.$sheetState;
                                this.label = 1;
                                if (m2.c(this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.f.b(obj);
                            }
                            return kotlin.m.f33901a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m226invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m226invoke() {
                        if (m2.b() == SheetValue.Expanded) {
                            S0 s0D = m2.c.d();
                            if (((D1) s0D).f9840a.containsKey(SheetValue.PartiallyExpanded)) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(m2, null), 3);
                                return;
                            }
                        }
                        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(m2, null), 3);
                        final p051dc.a aVar6 = aVar;
                        x0VarA.C(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Throwable th) {
                                aVar6.invoke();
                            }
                        });
                    }
                };
                c0691n.d0(objJ5);
            }
            c0691n.q(false);
            final M2 m14 = m2;
            ?? r19 = new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i211) {
                    if ((i211 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    FillElement fillElement = androidx.compose.foundation.layout.j0.c;
                    final long j18 = j17;
                    final p051dc.a aVar6 = aVar5;
                    final M2 m15 = m14;
                    final androidx.compose.ui.p pVar5 = pVar;
                    final float f110 = f10;
                    final Function1 function11 = function10;
                    final androidx.compose.ui.graphics.W w11 = w;
                    final long j19 = j2;
                    final long j110 = j;
                    final float f111 = f12;
                    final Function2 function12 = function5;
                    final kotlinx.coroutines.B b10 = eVar;
                    final p051dc.o oVar2 = oVar;
                    AbstractC0451b.a(fillElement, null, false, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 2008499679, new p051dc.o() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.r) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r5v15, types: [androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5, kotlin.jvm.internal.Lambda] */
                        public final void invoke(androidx.compose.foundation.layout.r rVar, InterfaceC0683j interfaceC0683j3, int i212) {
                            int i30;
                            if ((i212 & 6) == 0) {
                                i30 = i212 | (((C0691n) interfaceC0683j3).f(rVar) ? 4 : 2);
                            } else {
                                i30 = i212;
                            }
                            if ((i30 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0467s c0467s = (C0467s) rVar;
                            int iH = T.a.h(c0467s.f8755b);
                            AbstractC0581j.t(j18, aVar6, ((SheetValue) m15.c.f10358h.getValue()) != SheetValue.Hidden, interfaceC0683j3, 0);
                            final String strL = AbstractC0581j.L(interfaceC0683j3, R.string.m3c_bottom_sheet_pane_title);
                            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.p(pVar5, CropImageView.DEFAULT_ASPECT_RATIO, f110, 1).f0(androidx.compose.foundation.layout.j0.f8717a);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11018b;
                            c0467s.getClass();
                            androidx.compose.ui.p pVarB = C0466q.f8750b.b(pVarF0, iVar);
                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                            c0691n4.U(-1482644208);
                            boolean zF2 = c0691n4.f(strL);
                            Object objJ7 = c0691n4.J();
                            androidx.compose.runtime.T t8 = C0681i.f10754a;
                            if (zF2 || objJ7 == t8) {
                                objJ7 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.semantics.v) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                        androidx.compose.ui.semantics.t.m(vVar, strL);
                                    }
                                };
                                c0691n4.d0(objJ7);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarB, false, (Function1) objJ7);
                            c0691n4.U(-1482644143);
                            boolean zF3 = c0691n4.f(m15);
                            final M2 m16 = m15;
                            Object objJ8 = c0691n4.J();
                            if (zF3 || objJ8 == t8) {
                                objJ8 = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$2$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        return new T.i(m227invokeBjo55l4((T.b) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m227invokeBjo55l4(T.b bVar2) {
                                        return ve.a.k(0, (int) m16.c.f());
                                    }
                                };
                                c0691n4.d0(objJ8);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarK = AbstractC0451b.k(pVarB2, (Function1) objJ8);
                            c0691n4.U(-1482643839);
                            boolean zF4 = c0691n4.f(m15);
                            M2 m17 = m15;
                            Function1 function13 = function11;
                            Object objJ9 = c0691n4.J();
                            if (zF4 || objJ9 == t8) {
                                Orientation orientation = Orientation.Vertical;
                                float f112 = L2.f9933a;
                                objJ9 = new K2(m17, function13, orientation);
                                c0691n4.d0(objJ9);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarA = androidx.compose.ui.input.nestedscroll.c.a(pVarK, (androidx.compose.ui.input.nestedscroll.a) objJ9, null);
                            M2 m18 = m15;
                            C0596m c0596m = m18.c.f10356f;
                            Orientation orientation2 = Orientation.Vertical;
                            boolean zD = m18.d();
                            boolean z17 = m15.c.f10360l.getValue() != null;
                            c0691n4.U(-1482643097);
                            boolean zF5 = c0691n4.f(function11);
                            Function1 function14 = function11;
                            Object objJ10 = c0691n4.J();
                            if (zF5 || objJ10 == t8) {
                                objJ10 = new ModalBottomSheet_androidKt$ModalBottomSheet$3$1$4$1(function14, null);
                                c0691n4.d0(objJ10);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarL = AbstractC0424e.l(pVarA, c0596m, orientation2, zD, null, z17, (p051dc.o) objJ10, false, 168);
                            final M2 m19 = m15;
                            final float f20 = iH;
                            androidx.compose.ui.p pVarN = AbstractC0760q.n(pVarL, new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    m230invokeozmzZPI(((T.k) obj).f4796a);
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m230invokeozmzZPI(final long j111) {
                                    SheetValue sheetValue;
                                    final float f21 = f20;
                                    final M2 m110 = m19;
                                    D1 d1F = AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((T0) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(T0 t10) {
                                            t10.a(SheetValue.Hidden, f21);
                                            float f22 = (int) (j111 & 4294967295L);
                                            float f23 = f21;
                                            if (f22 > f23 / 2 && !m110.f9940a) {
                                                t10.a(SheetValue.PartiallyExpanded, f23 / 2.0f);
                                            }
                                            int i31 = (int) (j111 & 4294967295L);
                                            if (i31 != 0) {
                                                t10.a(SheetValue.Expanded, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f21 - i31));
                                            }
                                        }
                                    });
                                    int i31 = U1.f10025a[((SheetValue) m19.c.f10358h.getValue()).ordinal()];
                                    if (i31 == 1) {
                                        sheetValue = SheetValue.Hidden;
                                    } else {
                                        if (i31 != 2 && i31 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        sheetValue = SheetValue.PartiallyExpanded;
                                        Map map = d1F.f9840a;
                                        if (!map.containsKey(sheetValue)) {
                                            sheetValue = SheetValue.Expanded;
                                            if (!map.containsKey(sheetValue)) {
                                                sheetValue = SheetValue.Hidden;
                                            }
                                        }
                                    }
                                    m19.c.j(d1F, sheetValue);
                                }
                            });
                            androidx.compose.ui.graphics.W w12 = w11;
                            long j111 = j19;
                            long j112 = j110;
                            float f21 = f111;
                            final Function2 function15 = function12;
                            final M2 m110 = m15;
                            final p051dc.a aVar7 = aVar6;
                            final kotlinx.coroutines.B b11 = b10;
                            final p051dc.o oVar3 = oVar2;
                            AbstractC0550c3.a(pVarN, w12, j111, j112, f21, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n4, 1096570852, new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheet.3.1.5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j4, int i31) {
                                    boolean z18;
                                    boolean z19;
                                    Object obj;
                                    Function2 function16;
                                    if ((i31 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j4;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    FillElement fillElement2 = androidx.compose.foundation.layout.j0.f8717a;
                                    Function2 function17 = function15;
                                    final M2 m111 = m110;
                                    final p051dc.a aVar8 = aVar7;
                                    final kotlinx.coroutines.B b12 = b11;
                                    p051dc.o oVar4 = oVar3;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j4;
                                    c0691n6.U(-483455358);
                                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i32 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar9 = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(fillElement2);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar9);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    Function2 function18 = C0775g.f11722f;
                                    C0663c.R(c0691n6, hA, function18);
                                    Function2 function19 = C0775g.f11721e;
                                    C0663c.R(c0691n6, interfaceC0688l0M, function19);
                                    Function2 function110 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i32))) {
                                        androidx.appcompat.widget.d1.v(i32, c0691n6, i32, function110);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    c0691n6.U(-11289086);
                                    C0470v c0470v = C0470v.f8785a;
                                    if (function17 != null) {
                                        final String strL2 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_collapse_description);
                                        final String strL3 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_dismiss_description);
                                        final String strL4 = AbstractC0581j.L(c0691n6, R.string.m3c_bottom_sheet_expand_description);
                                        androidx.compose.ui.p pVarA2 = c0470v.a(androidx.compose.ui.m.f11532a, androidx.compose.ui.b.f11026m);
                                        c0691n6.U(-11288530);
                                        boolean zF6 = c0691n6.f(m111) | c0691n6.f(strL3) | c0691n6.f(aVar8) | c0691n6.f(strL4) | c0691n6.h(b12) | c0691n6.f(strL2);
                                        Object objJ11 = c0691n6.J();
                                        if (zF6 || objJ11 == C0681i.f10754a) {
                                            function16 = function110;
                                            obj = new Function1() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                    invoke((androidx.compose.ui.semantics.v) obj2);
                                                    return kotlin.m.f33901a;
                                                }

                                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                    final M2 m112 = m111;
                                                    String str = strL3;
                                                    String str2 = strL4;
                                                    String str3 = strL2;
                                                    final p051dc.a aVar10 = aVar8;
                                                    final kotlinx.coroutines.B b13 = b12;
                                                    p051dc.a aVar11 = new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$1
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // p051dc.a
                                                        public final Boolean invoke() {
                                                            aVar10.invoke();
                                                            return Boolean.TRUE;
                                                        }
                                                    };
                                                    kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                    androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(str, aVar11));
                                                    SheetValue sheetValueB = m112.b();
                                                    SheetValue sheetValue = SheetValue.PartiallyExpanded;
                                                    if (sheetValueB == sheetValue) {
                                                        kVar.d(androidx.compose.ui.semantics.j.f12119q, new androidx.compose.ui.semantics.a(str2, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2

                                                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1, reason: invalid class name */
                                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1", f = "ModalBottomSheet.android.kt", l = {254}, m = "invokeSuspend")
                                                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                final /* synthetic */ M2 $sheetState;
                                                                int label;

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                    super(2, continuation);
                                                                    this.$sheetState = m2;
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                    return new AnonymousClass1(this.$sheetState, continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                    int i3 = this.label;
                                                                    kotlin.m mVar = kotlin.m.f33901a;
                                                                    if (i3 == 0) {
                                                                        kotlin.f.b(obj);
                                                                        M2 m2 = this.$sheetState;
                                                                        this.label = 1;
                                                                        C0601n c0601n = m2.c;
                                                                        Object objY = AbstractC0581j.y(c0601n, SheetValue.Expanded, c0601n.k.k(), this);
                                                                        if (objY != coroutineSingletons) {
                                                                            objY = mVar;
                                                                        }
                                                                        if (objY == coroutineSingletons) {
                                                                            return coroutineSingletons;
                                                                        }
                                                                    } else {
                                                                        if (i3 != 1) {
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                        kotlin.f.b(obj);
                                                                    }
                                                                    return mVar;
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                }
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                if (((Boolean) m112.c.f10354d.invoke(SheetValue.Expanded)).booleanValue()) {
                                                                    kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m112, null), 3);
                                                                }
                                                                return Boolean.TRUE;
                                                            }
                                                        }));
                                                    } else if (((D1) m112.c.d()).f9840a.containsKey(sheetValue)) {
                                                        kVar.d(androidx.compose.ui.semantics.j.f12120r, new androidx.compose.ui.semantics.a(str3, new p051dc.a() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3

                                                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1, reason: invalid class name */
                                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                            @Wb.c(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1", f = "ModalBottomSheet.android.kt", l = {264}, m = "invokeSuspend")
                                                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                final /* synthetic */ M2 $this_with;
                                                                int label;

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                public AnonymousClass1(M2 m2, Continuation<? super AnonymousClass1> continuation) {
                                                                    super(2, continuation);
                                                                    this.$this_with = m2;
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                    return new AnonymousClass1(this.$this_with, continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                    int i3 = this.label;
                                                                    if (i3 == 0) {
                                                                        kotlin.f.b(obj);
                                                                        M2 m2 = this.$this_with;
                                                                        this.label = 1;
                                                                        if (m2.e(this) == coroutineSingletons) {
                                                                            return coroutineSingletons;
                                                                        }
                                                                    } else {
                                                                        if (i3 != 1) {
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                        kotlin.f.b(obj);
                                                                    }
                                                                    return kotlin.m.f33901a;
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                }
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                if (((Boolean) m112.c.f10354d.invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
                                                                    kotlinx.coroutines.D.A(b13, null, null, new AnonymousClass1(m112, null), 3);
                                                                }
                                                                return Boolean.TRUE;
                                                            }
                                                        }));
                                                    }
                                                }
                                            };
                                            c0691n6.d0(obj);
                                        } else {
                                            obj = objJ11;
                                            function16 = function110;
                                        }
                                        c0691n6.q(false);
                                        androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarA2, true, (Function1) obj);
                                        c0691n6.U(733328855);
                                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                        c0691n6.U(-1323940314);
                                        int i33 = c0691n6.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M2 = c0691n6.m();
                                        androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarB3);
                                        c0691n6.X();
                                        if (c0691n6.f10797O) {
                                            c0691n6.l(aVar9);
                                        } else {
                                            c0691n6.g0();
                                        }
                                        C0663c.R(c0691n6, hC, function18);
                                        C0663c.R(c0691n6, interfaceC0688l0M2, function19);
                                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i33))) {
                                            androidx.appcompat.widget.d1.v(i33, c0691n6, i33, function16);
                                        }
                                        androidx.appcompat.widget.d1.y(c0691n6, aVarL2, c0691n6, 0, 2058660585);
                                        z18 = false;
                                        z19 = true;
                                        androidx.appcompat.widget.d1.D(function17, c0691n6, 0, false, true);
                                        c0691n6.q(false);
                                        c0691n6.q(false);
                                    } else {
                                        oVar4 = oVar4;
                                        z18 = false;
                                        z19 = true;
                                    }
                                    c0691n6.q(z18);
                                    oVar4.invoke(c0470v, c0691n6, 6);
                                    c0691n6.q(z18);
                                    androidx.appcompat.widget.d1.z(c0691n6, z19, z18, z18);
                                }
                            }), c0691n4, 12582912, 96);
                        }
                    }), interfaceC0683j2, 3078, 6);
                }
            };
            int i211 = i15;
            float f110 = f10;
            long j18 = j2;
            pVar4 = pVar;
            androidx.compose.foundation.layout.q0 q0Var8 = q0Var2;
            O1 o12 = o5;
            AbstractC0581j.l(o12, (p051dc.a) objJ5, q0Var8, androidx.compose.runtime.internal.b.b(c0691n, -1311525899, r19), c0691n, ((i211 >> 3) & 14) | 3072 | ((i211 << 6) & 896));
            if (((D1) m2.c.d()).f9840a.containsKey(SheetValue.Expanded)) {
                c0691n.U(-203424502);
                if (i17 > 256) {
                }
                objJ6 = c0691n.J();
                if (z16) {
                    objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                    c0691n.d0(objJ6);
                } else {
                    objJ6 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(m2, null);
                    c0691n.d0(objJ6);
                }
                c0691n.q(false);
                C0663c.e(c0691n, m2, (Function2) objJ6);
            }
            m3 = m2;
            f13 = f110;
            j3 = j18;
            j9 = j17;
            o5 = o12;
            w3 = w;
            j10 = j;
            f14 = f12;
            q0Var3 = q0Var8;
            function6 = function5;
        }
        pVar2 = pVar4;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ModalBottomSheet_androidKt$ModalBottomSheet$5(aVar, pVar2, m3, f13, w3, j3, j10, f14, j9, function6, q0Var3, o5, oVar, iV, i16, i19);
        }
    }
}
