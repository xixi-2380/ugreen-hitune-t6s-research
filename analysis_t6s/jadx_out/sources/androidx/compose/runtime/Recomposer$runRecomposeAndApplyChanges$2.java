package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Landroidx/compose/runtime/U;", "parentFrameClock", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;Landroidx/compose/runtime/U;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", l = {574, 585}, m = "invokeSuspend")
final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements p051dc.o {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ C0701s0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(C0701s0 c0701s0, Continuation<? super Recomposer$runRecomposeAndApplyChanges$2> continuation) {
        super(3, continuation);
        this.this$0 = c0701s0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[Catch: all -> 0x002b, LOOP:1: B:12:0x0043->B:22:0x007b, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0073, B:24:0x0086, B:27:0x0093, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:34:0x00ba, B:37:0x00c2, B:38:0x00c5, B:41:0x00d5, B:43:0x00e0, B:45:0x00ea, B:47:0x00f0, B:48:0x00ff, B:51:0x0107, B:52:0x010a, B:22:0x007b), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[Catch: all -> 0x002b, LOOP:3: B:27:0x0093->B:37:0x00c2, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0073, B:24:0x0086, B:27:0x0093, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:34:0x00ba, B:37:0x00c2, B:38:0x00c5, B:41:0x00d5, B:43:0x00e0, B:45:0x00ea, B:47:0x00f0, B:48:0x00ff, B:51:0x0107, B:52:0x010a, B:22:0x007b), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0107 A[Catch: all -> 0x002b, LOOP:5: B:41:0x00d5->B:51:0x0107, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0073, B:24:0x0086, B:27:0x0093, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:34:0x00ba, B:37:0x00c2, B:38:0x00c5, B:41:0x00d5, B:43:0x00e0, B:45:0x00ea, B:47:0x00f0, B:48:0x00ff, B:51:0x0107, B:52:0x010a, B:22:0x007b), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0086 A[EDGE_INSN: B:61:0x0086->B:24:0x0086 BREAK  A[LOOP:1: B:12:0x0043->B:22:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5 A[EDGE_INSN: B:66:0x00c5->B:38:0x00c5 BREAK  A[LOOP:3: B:27:0x0093->B:37:0x00c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x010a A[EDGE_INSN: B:71:0x010a->B:52:0x010a BREAK  A[LOOP:5: B:41:0x00d5->B:51:0x0107], SYNTHETIC] */
    public static final void invokeSuspend$clearRecompositionState(C0701s0 c0701s0, List<InterfaceC0715z> list, List<X> list2, List<InterfaceC0715z> list3, androidx.collection.w wVar, androidx.collection.w wVar2, androidx.collection.w wVar3, androidx.collection.w wVar4) {
        char c;
        long j;
        long j2;
        synchronized (c0701s0.f10861b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C0700s c0700s = (C0700s) list3.get(i3);
                    c0700s.a();
                    c0701s0.F(c0700s);
                }
                list3.clear();
                Object[] objArr = wVar.f8028b;
                long[] jArr = wVar.f8027a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i10];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((j3 & 255) < 128) {
                                    C0700s c0700s2 = (C0700s) ((InterfaceC0715z) objArr[(i10 << 3) + i12]);
                                    c0700s2.a();
                                    c0701s0.F(c0700s2);
                                }
                                j3 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            } else if (i10 != length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                wVar.e();
                Object[] objArr2 = wVar2.f8028b;
                long[] jArr2 = wVar2.f8027a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j9 = jArr2[i13];
                        if ((((~j9) << c) & j9 & j2) == j2) {
                            if (i13 != length2) {
                                break;
                                break;
                            }
                            i13++;
                        } else {
                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                            for (int i15 = 0; i15 < i14; i15++) {
                                if ((j9 & j) < 128) {
                                    ((C0700s) ((InterfaceC0715z) objArr2[(i13 << 3) + i15])).g();
                                }
                                j9 >>= 8;
                            }
                            if (i14 != 8) {
                                break;
                            } else if (i13 != length2) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                wVar2.e();
                wVar3.e();
                Object[] objArr3 = wVar4.f8028b;
                long[] jArr3 = wVar4.f8027a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j10 = jArr3[i16];
                        if ((((~j10) << c) & j10 & j2) == j2) {
                            if (i16 != length3) {
                                break;
                                break;
                            }
                            i16++;
                        } else {
                            int i17 = 8 - ((~(i16 - length3)) >>> 31);
                            for (int i18 = 0; i18 < i17; i18++) {
                                if ((j10 & j) < 128) {
                                    C0700s c0700s3 = (C0700s) ((InterfaceC0715z) objArr3[(i16 << 3) + i18]);
                                    c0700s3.a();
                                    c0701s0.F(c0700s3);
                                }
                                j10 >>= 8;
                            }
                            if (i17 != 8) {
                                break;
                            } else if (i16 != length3) {
                                break;
                            } else {
                                i16++;
                            }
                        }
                    }
                }
                wVar4.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$fillToInsert(List<X> list, C0701s0 c0701s0) {
        list.clear();
        synchronized (c0701s0.f10861b) {
            try {
                ArrayList arrayList = c0701s0.j;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    list.add((X) arrayList.get(i3));
                }
                c0701s0.j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00be  */
    /* JADX WARN: Code duplicated, block: B:17:0x00db  */
    /* JADX WARN: Code duplicated, block: B:20:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:23:0x010b  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x010b -> B:24:0x0113). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01a1 -> B:12:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p051dc.o
    public final Object invoke(kotlinx.coroutines.B b10, U u3, Continuation<? super kotlin.m> continuation) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, continuation);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = u3;
        return recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(kotlin.m.f33901a);
    }
}
