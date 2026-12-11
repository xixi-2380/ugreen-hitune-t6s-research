package androidx.compose.foundation;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidExternalSurface_androidKt$AndroidExternalSurface$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $isOpaque;
    final /* synthetic */ boolean $isSecure;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onInit;
    final /* synthetic */ long $surfaceSize;
    final /* synthetic */ int $zOrder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidExternalSurface_androidKt$AndroidExternalSurface$4(androidx.compose.ui.p pVar, boolean z10, long j, int i3, boolean z11, Function1 function1, int i10, int i11) {
        super(2);
        this.$modifier = pVar;
        this.$isOpaque = z10;
        this.$surfaceSize = j;
        this.$zOrder = i3;
        this.$isSecure = z11;
        this.$onInit = function1;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x0123  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0175 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0177  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
        int i10;
        int i11;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2;
        Object objJ;
        androidx.compose.runtime.T t3;
        kotlinx.coroutines.internal.e eVar;
        Object objI;
        Object obj;
        boolean zE;
        Object objJ2;
        androidx.compose.ui.p pVar3;
        boolean z10;
        long j;
        int i12;
        boolean z11;
        C0691n c0691n;
        C0699r0 c0699r0S;
        androidx.compose.ui.p pVar4 = this.$modifier;
        boolean z12 = this.$isOpaque;
        long j2 = this.$surfaceSize;
        int i13 = this.$zOrder;
        boolean z13 = this.$isSecure;
        final Function1 function1 = this.$onInit;
        int iV = C0663c.V(this.$$changed | 1);
        int i14 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(640888974);
        int i15 = i14 & 1;
        if (i15 != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(pVar4) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i16 = i14 & 2;
        if (i16 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.g(z12) ? 32 : 16;
        }
        if ((iV & 896) == 0) {
            i10 |= ((i14 & 4) == 0 && c0691n2.e(j2)) ? 256 : 128;
        }
        int i17 = i14 & 8;
        if (i17 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.d(i13) ? 2048 : 1024;
        }
        int i18 = i14 & 16;
        if (i18 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.g(z13) ? 16384 : 8192;
        }
        if ((i14 & 32) == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.h(function1) ? 131072 : DataUtil.SIZE_64K;
            }
            if ((i10 & 374491) == 74898 || !c0691n2.z()) {
                c0691n2.P();
                if ((iV & 1) != 0 || c0691n2.y()) {
                    if (i15 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i16 != 0) {
                        z12 = true;
                    }
                    if ((i14 & 4) != 0) {
                        i10 &= -897;
                        j2 = 0;
                    }
                    if (i17 != 0) {
                        i13 = 0;
                    }
                    pVar2 = pVar;
                    if (i18 != 0) {
                        z13 = false;
                    }
                } else {
                    c0691n2.N();
                    if ((i14 & 4) != 0) {
                        i10 &= -897;
                    }
                    pVar2 = pVar4;
                }
                c0691n2.r();
                c0691n2.U(-873615933);
                c0691n2.U(773894976);
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                eVar = ((C0713x) objJ).f10992a;
                objI = d1.i(-492369756, c0691n2, false);
                obj = objI;
                if (objI == t3) {
                    SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f = new SurfaceHolderCallbackC0418f(eVar);
                    surfaceHolderCallbackC0418f.f8424a = -1;
                    surfaceHolderCallbackC0418f.f8425b = -1;
                    c0691n2.d0(surfaceHolderCallbackC0418f);
                    obj = surfaceHolderCallbackC0418f;
                }
                c0691n2.q(false);
                final SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f2 = (SurfaceHolderCallbackC0418f) obj;
                c0691n2.q(false);
                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final SurfaceView invoke(Context context) {
                        SurfaceView surfaceView = new SurfaceView(context);
                        Function1 function3 = function1;
                        SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f3 = surfaceHolderCallbackC0418f2;
                        function3.invoke(surfaceHolderCallbackC0418f3);
                        surfaceView.getHolder().addCallback(surfaceHolderCallbackC0418f3);
                        return surfaceView;
                    }
                };
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    public final void invoke(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((SurfaceView) obj2);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.U(-1909066533);
                zE = c0691n2.e(j2) | c0691n2.g(z12) | c0691n2.d(i13) | c0691n2.g(z13);
                objJ2 = c0691n2.J();
                if (zE || objJ2 == t3) {
                    final boolean z14 = z12;
                    final long j3 = j2;
                    final int i19 = i13;
                    final boolean z15 = z13;
                    objJ2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((SurfaceView) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(SurfaceView surfaceView) {
                            if (T.k.a(j3, 0L)) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                SurfaceHolder holder = surfaceView.getHolder();
                                long j9 = j3;
                                holder.setFixedSize((int) (j9 >> 32), (int) (j9 & 4294967295L));
                            }
                            surfaceView.getHolder().setFormat(z14 ? -1 : -3);
                            int i20 = i19;
                            if (i20 == 0) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (i20 == 1) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (i20 == 2) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z15);
                        }
                    };
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                C0691n c0691n3 = c0691n2;
                androidx.compose.ui.viewinterop.g.a(function2, pVar2, androidExternalSurface_androidKt$AndroidExternalSurface$2, null, (Function1) objJ2, c0691n3, ((i10 << 3) & 112) | 384, 8);
                pVar3 = pVar2;
                z10 = z12;
                j = j2;
                i12 = i13;
                z11 = z13;
                c0691n = c0691n3;
            } else {
                c0691n2.N();
                c0691n = c0691n2;
                pVar3 = pVar4;
                j = j2;
                i12 = i13;
                z11 = z13;
                z10 = z12;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new AndroidExternalSurface_androidKt$AndroidExternalSurface$4(pVar3, z10, j, i12, z11, function1, iV, i14);
            }
        }
        i11 = 196608;
        i10 |= i11;
        if ((i10 & 374491) == 74898) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i15 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i16 != 0) {
                    z12 = true;
                }
                if ((i14 & 4) != 0) {
                    i10 &= -897;
                    j2 = 0;
                }
                if (i17 != 0) {
                    i13 = 0;
                }
                pVar2 = pVar;
                if (i18 != 0) {
                    z13 = false;
                }
            } else {
                if (i15 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i16 != 0) {
                    z12 = true;
                }
                if ((i14 & 4) != 0) {
                    i10 &= -897;
                    j2 = 0;
                }
                if (i17 != 0) {
                    i13 = 0;
                }
                pVar2 = pVar;
                if (i18 != 0) {
                    z13 = false;
                }
            }
            c0691n2.r();
            c0691n2.U(-873615933);
            c0691n2.U(773894976);
            c0691n2.U(-492369756);
            objJ = c0691n2.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            eVar = ((C0713x) objJ).f10992a;
            objI = d1.i(-492369756, c0691n2, false);
            obj = objI;
            if (objI == t3) {
                SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f3 = new SurfaceHolderCallbackC0418f(eVar);
                surfaceHolderCallbackC0418f3.f8424a = -1;
                surfaceHolderCallbackC0418f3.f8425b = -1;
                c0691n2.d0(surfaceHolderCallbackC0418f3);
                obj = surfaceHolderCallbackC0418f3;
            }
            c0691n2.q(false);
            final SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f4 = (SurfaceHolderCallbackC0418f) obj;
            c0691n2.q(false);
            Function1 function3 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final SurfaceView invoke(Context context) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    Function1 function4 = function1;
                    SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f5 = surfaceHolderCallbackC0418f4;
                    function4.invoke(surfaceHolderCallbackC0418f5);
                    surfaceView.getHolder().addCallback(surfaceHolderCallbackC0418f5);
                    return surfaceView;
                }
            };
            AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$3 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                public final void invoke(SurfaceView surfaceView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((SurfaceView) obj2);
                    return kotlin.m.f33901a;
                }
            };
            c0691n2.U(-1909066533);
            zE = c0691n2.e(j2) | c0691n2.g(z12) | c0691n2.d(i13) | c0691n2.g(z13);
            objJ2 = c0691n2.J();
            if (zE) {
                final boolean z16 = z12;
                final long j9 = j2;
                final int i110 = i13;
                final boolean z17 = z13;
                objJ2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((SurfaceView) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(SurfaceView surfaceView) {
                        if (T.k.a(j9, 0L)) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            SurfaceHolder holder = surfaceView.getHolder();
                            long j10 = j9;
                            holder.setFixedSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
                        }
                        surfaceView.getHolder().setFormat(z16 ? -1 : -3);
                        int i20 = i110;
                        if (i20 == 0) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (i20 == 1) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (i20 == 2) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z17);
                    }
                };
                c0691n2.d0(objJ2);
            } else {
                final boolean z18 = z12;
                final long j10 = j2;
                final int i111 = i13;
                final boolean z19 = z13;
                objJ2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((SurfaceView) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(SurfaceView surfaceView) {
                        if (T.k.a(j10, 0L)) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            SurfaceHolder holder = surfaceView.getHolder();
                            long j11 = j10;
                            holder.setFixedSize((int) (j11 >> 32), (int) (j11 & 4294967295L));
                        }
                        surfaceView.getHolder().setFormat(z18 ? -1 : -3);
                        int i20 = i111;
                        if (i20 == 0) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (i20 == 1) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (i20 == 2) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z19);
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            C0691n c0691n4 = c0691n2;
            androidx.compose.ui.viewinterop.g.a(function3, pVar2, androidExternalSurface_androidKt$AndroidExternalSurface$3, null, (Function1) objJ2, c0691n4, ((i10 << 3) & 112) | 384, 8);
            pVar3 = pVar2;
            z10 = z12;
            j = j2;
            i12 = i13;
            z11 = z13;
            c0691n = c0691n4;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i15 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i16 != 0) {
                    z12 = true;
                }
                if ((i14 & 4) != 0) {
                    i10 &= -897;
                    j2 = 0;
                }
                if (i17 != 0) {
                    i13 = 0;
                }
                pVar2 = pVar;
                if (i18 != 0) {
                    z13 = false;
                }
            } else {
                if (i15 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i16 != 0) {
                    z12 = true;
                }
                if ((i14 & 4) != 0) {
                    i10 &= -897;
                    j2 = 0;
                }
                if (i17 != 0) {
                    i13 = 0;
                }
                pVar2 = pVar;
                if (i18 != 0) {
                    z13 = false;
                }
            }
            c0691n2.r();
            c0691n2.U(-873615933);
            c0691n2.U(773894976);
            c0691n2.U(-492369756);
            objJ = c0691n2.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            eVar = ((C0713x) objJ).f10992a;
            objI = d1.i(-492369756, c0691n2, false);
            obj = objI;
            if (objI == t3) {
                SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f5 = new SurfaceHolderCallbackC0418f(eVar);
                surfaceHolderCallbackC0418f5.f8424a = -1;
                surfaceHolderCallbackC0418f5.f8425b = -1;
                c0691n2.d0(surfaceHolderCallbackC0418f5);
                obj = surfaceHolderCallbackC0418f5;
            }
            c0691n2.q(false);
            final SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f6 = (SurfaceHolderCallbackC0418f) obj;
            c0691n2.q(false);
            Function1 function4 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final SurfaceView invoke(Context context) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    Function1 function5 = function1;
                    SurfaceHolderCallbackC0418f surfaceHolderCallbackC0418f7 = surfaceHolderCallbackC0418f6;
                    function5.invoke(surfaceHolderCallbackC0418f7);
                    surfaceView.getHolder().addCallback(surfaceHolderCallbackC0418f7);
                    return surfaceView;
                }
            };
            AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$4 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                public final void invoke(SurfaceView surfaceView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((SurfaceView) obj2);
                    return kotlin.m.f33901a;
                }
            };
            c0691n2.U(-1909066533);
            zE = c0691n2.e(j2) | c0691n2.g(z12) | c0691n2.d(i13) | c0691n2.g(z13);
            objJ2 = c0691n2.J();
            if (zE) {
                final boolean z110 = z12;
                final long j11 = j2;
                final int i112 = i13;
                final boolean z111 = z13;
                objJ2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((SurfaceView) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(SurfaceView surfaceView) {
                        if (T.k.a(j11, 0L)) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            SurfaceHolder holder = surfaceView.getHolder();
                            long j12 = j11;
                            holder.setFixedSize((int) (j12 >> 32), (int) (j12 & 4294967295L));
                        }
                        surfaceView.getHolder().setFormat(z110 ? -1 : -3);
                        int i20 = i112;
                        if (i20 == 0) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (i20 == 1) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (i20 == 2) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z111);
                    }
                };
                c0691n2.d0(objJ2);
            } else {
                final boolean z112 = z12;
                final long j12 = j2;
                final int i113 = i13;
                final boolean z113 = z13;
                objJ2 = new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((SurfaceView) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(SurfaceView surfaceView) {
                        if (T.k.a(j12, 0L)) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            SurfaceHolder holder = surfaceView.getHolder();
                            long j13 = j12;
                            holder.setFixedSize((int) (j13 >> 32), (int) (j13 & 4294967295L));
                        }
                        surfaceView.getHolder().setFormat(z112 ? -1 : -3);
                        int i20 = i113;
                        if (i20 == 0) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (i20 == 1) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (i20 == 2) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z113);
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            C0691n c0691n5 = c0691n2;
            androidx.compose.ui.viewinterop.g.a(function4, pVar2, androidExternalSurface_androidKt$AndroidExternalSurface$4, null, (Function1) objJ2, c0691n5, ((i10 << 3) & 112) | 384, 8);
            pVar3 = pVar2;
            z10 = z12;
            j = j2;
            i12 = i13;
            z11 = z13;
            c0691n = c0691n5;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidExternalSurface_androidKt$AndroidExternalSurface$4(pVar3, z10, j, i12, z11, function1, iV, i14);
        }
    }
}
