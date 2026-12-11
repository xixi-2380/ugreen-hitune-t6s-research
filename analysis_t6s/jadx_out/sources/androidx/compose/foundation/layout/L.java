package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p051dc.o f8624a = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            AnonymousClass1 anonymousClass1 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.A(i11));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.d(i11));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
            return Integer.valueOf(AbstractC0451b.e(list, anonymousClass1, anonymousClass2, i3, i10, layoutOrientation, layoutOrientation));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p051dc.o f8625b = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            return Integer.valueOf(AbstractC0451b.e(list, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.A(i11));
                }
            }, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.d(i11));
                }
            }, i3, i10, LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
        }
    };
    public static final p051dc.o c = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            return Integer.valueOf(AbstractC0451b.e(list, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.t(i11));
                }
            }, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.B(i11));
                }
            }, i3, i10, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p051dc.o f8626d = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            AnonymousClass1 anonymousClass1 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.t(i11));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.B(i11));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
            return Integer.valueOf(AbstractC0451b.e(list, anonymousClass1, anonymousClass2, i3, i10, layoutOrientation, layoutOrientation));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p051dc.o f8627e = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            AnonymousClass1 anonymousClass1 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.B(i11));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.d(i11));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
            return Integer.valueOf(AbstractC0451b.e(list, anonymousClass1, anonymousClass2, i3, i10, layoutOrientation, layoutOrientation));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p051dc.o f8628f = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            return Integer.valueOf(AbstractC0451b.e(list, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.B(i11));
                }
            }, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.d(i11));
                }
            }, i3, i10, LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p051dc.o f8629g = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            return Integer.valueOf(AbstractC0451b.e(list, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.d(i11));
                }
            }, new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.B(i11));
                }
            }, i3, i10, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p051dc.o f8630h = new p051dc.o() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends InterfaceC0755l>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        public final Integer invoke(List<? extends InterfaceC0755l> list, int i3, int i10) {
            AnonymousClass1 anonymousClass1 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.d(i11));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue());
                }

                public final Integer invoke(InterfaceC0755l interfaceC0755l, int i11) {
                    return Integer.valueOf(interfaceC0755l.B(i11));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
            return Integer.valueOf(AbstractC0451b.e(list, anonymousClass1, anonymousClass2, i3, i10, layoutOrientation, layoutOrientation));
        }
    };
}
