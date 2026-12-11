package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.luck.picture.lib.config.CustomIntentKey;
import com.quick.qt.analytics.pro.j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 &2\u00020\u0001:\u0004&'()B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J<\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J,\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0018H\u0002J<\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J4\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient;", "Lcom/facebook/react/uimanager/style/Gradient;", "shape", "Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "position", "Lcom/facebook/react/uimanager/style/RadialGradient$Position;", "colorStops", "", "Lcom/facebook/react/uimanager/style/ColorStop;", "<init>", "(Lcom/facebook/react/uimanager/style/RadialGradient$Shape;Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;Lcom/facebook/react/uimanager/style/RadialGradient$Position;Ljava/util/List;)V", "getShape", "()Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", "getSize", "()Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "getPosition", "()Lcom/facebook/react/uimanager/style/RadialGradient$Position;", "getColorStops", "()Ljava/util/List;", "getShader", "Landroid/graphics/Shader;", "width", "", "height", "radiusToSide", "Lkotlin/Pair;", "centerX", "centerY", "sizeKeyword", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "calculateEllipseRadius", CustomIntentKey.EXTRA_OFFSET_X, CustomIntentKey.EXTRA_OFFSET_Y, "aspectRatio", "radiusToCorner", "calculateRadius", "Companion", "Shape", "GradientSize", "Position", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadialGradient implements Gradient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ColorStop> colorStops;
    private final Position position;
    private final Shape shape;
    private final GradientSize size;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Companion;", "", "<init>", "()V", "parse", "Lcom/facebook/react/uimanager/style/Gradient;", "gradientMap", "Lcom/facebook/react/bridge/ReadableMap;", j.al, "Landroid/content/Context;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.String.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x008f  */
        public final Gradient parse(ReadableMap gradientMap, Context context) {
            GradientSize keyword;
            Position position;
            ArrayList arrayList;
            LengthPercentage fromDynamic;
            LengthPercentage fromDynamic2;
            LengthPercentage fromDynamic3;
            LengthPercentage fromDynamic4;
            ReadableMap map;
            String string;
            h.g(gradientMap, "gradientMap");
            h.g(context, "context");
            ReadableMap readableMap = gradientMap.hasKey("shape") ? gradientMap : null;
            Shape shapeFromString = (readableMap == null || (string = readableMap.getString("shape")) == null) ? null : Shape.INSTANCE.fromString(string);
            ReadableMap readableMap2 = gradientMap.hasKey(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE) ? gradientMap : null;
            if (readableMap2 != null) {
                int i3 = WhenMappings.$EnumSwitchMapping$0[readableMap2.getType(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE).ordinal()];
                if (i3 == 1) {
                    GradientSize.KeywordType keywordTypeFromString = GradientSize.KeywordType.INSTANCE.fromString(readableMap2.getString(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE));
                    if (keywordTypeFromString != null) {
                        keyword = new GradientSize.Keyword(keywordTypeFromString);
                    } else {
                        keyword = null;
                    }
                } else if (i3 == 2 && (map = readableMap2.getMap(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)) != null) {
                    if (!map.hasKey("x") || !map.hasKey("y")) {
                        map = null;
                    }
                    if (map != null) {
                        LengthPercentage.Companion companion = LengthPercentage.INSTANCE;
                        LengthPercentage fromDynamic5 = companion.setFromDynamic(map.getDynamic("x"));
                        LengthPercentage fromDynamic6 = companion.setFromDynamic(map.getDynamic("y"));
                        if (fromDynamic5 == null || fromDynamic6 == null) {
                            keyword = null;
                        } else {
                            keyword = new GradientSize.Dimensions(fromDynamic5, fromDynamic6);
                        }
                    } else {
                        keyword = null;
                    }
                } else {
                    keyword = null;
                }
            } else {
                keyword = null;
            }
            ReadableMap readableMap3 = gradientMap.hasKey("position") ? gradientMap : null;
            if (readableMap3 != null) {
                ReadableMap map2 = readableMap3.getMap("position");
                if (map2 != null) {
                    if (map2.hasKey(ViewProps.TOP)) {
                        fromDynamic2 = LengthPercentage.INSTANCE.setFromDynamic(map2.getDynamic(ViewProps.TOP));
                        fromDynamic = null;
                    } else if (map2.hasKey(ViewProps.BOTTOM)) {
                        fromDynamic = LengthPercentage.INSTANCE.setFromDynamic(map2.getDynamic(ViewProps.BOTTOM));
                        fromDynamic2 = null;
                    }
                    if (map2.hasKey(ViewProps.LEFT)) {
                        fromDynamic4 = LengthPercentage.INSTANCE.setFromDynamic(map2.getDynamic(ViewProps.LEFT));
                        fromDynamic3 = null;
                    } else if (map2.hasKey(ViewProps.RIGHT)) {
                        fromDynamic3 = LengthPercentage.INSTANCE.setFromDynamic(map2.getDynamic(ViewProps.RIGHT));
                        fromDynamic4 = null;
                    }
                    position = new Position(fromDynamic2, fromDynamic4, fromDynamic3, fromDynamic);
                }
                return null;
            }
            position = null;
            if (!gradientMap.hasKey("colorStops")) {
                gradientMap = null;
            }
            if (gradientMap != null) {
                ReadableArray array = gradientMap.getArray("colorStops");
                if (array != null) {
                    arrayList = new ArrayList(array.size());
                    int size = array.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ReadableMap map3 = array.getMap(i10);
                        if (map3 != null) {
                            arrayList.add(new ColorStop((!map3.hasKey(ViewProps.COLOR) || map3.isNull(ViewProps.COLOR)) ? null : map3.getType(ViewProps.COLOR) == ReadableType.Map ? ColorPropConverter.getColor(map3.getMap(ViewProps.COLOR), context) : Integer.valueOf(map3.getInt(ViewProps.COLOR)), LengthPercentage.INSTANCE.setFromDynamic(map3.getDynamic("position"))));
                        }
                    }
                }
                return null;
            }
            arrayList = null;
            if (shapeFromString != null && keyword != null && position != null && arrayList != null) {
                return new RadialGradient(shapeFromString, keyword, position, arrayList);
            }
            return null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "", "<init>", "()V", "Keyword", "Dimensions", "KeywordType", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Dimensions;", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Keyword;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class GradientSize {

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Dimensions;", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "x", "Lcom/facebook/react/uimanager/LengthPercentage;", "y", "<init>", "(Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;)V", "getX", "()Lcom/facebook/react/uimanager/LengthPercentage;", "getY", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Dimensions extends GradientSize {
            private final LengthPercentage x;
            private final LengthPercentage y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Dimensions(LengthPercentage x, LengthPercentage y6) {
                super(null);
                h.g(x, "x");
                h.g(y6, "y");
                this.x = x;
                this.y = y6;
            }

            public final LengthPercentage getX() {
                return this.x;
            }

            public final LengthPercentage getY() {
                return this.y;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Keyword;", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "keyword", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "<init>", "(Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;)V", "getKeyword", "()Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Keyword extends GradientSize {
            private final KeywordType keyword;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Keyword(KeywordType keyword) {
                super(null);
                h.g(keyword, "keyword");
                this.keyword = keyword;
            }

            public final KeywordType getKeyword() {
                return this.keyword;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "", TmpConstant.PROPERTY_VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CLOSEST_SIDE", "FARTHEST_SIDE", "CLOSEST_CORNER", "FARTHEST_CORNER", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum KeywordType {
            CLOSEST_SIDE("closest-side"),
            FARTHEST_SIDE("farthest-side"),
            CLOSEST_CORNER("closest-corner"),
            FARTHEST_CORNER("farthest-corner");

            private final String value;
            private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType$Companion;", "", "<init>", "()V", "fromString", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", TmpConstant.PROPERTY_VALUE, "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KeywordType fromString(String value) {
                    for (KeywordType keywordType : KeywordType.values()) {
                        if (h.b(keywordType.getValue(), value)) {
                            return keywordType;
                        }
                    }
                    return null;
                }

                private Companion() {
                }
            }

            KeywordType(String str) {
                this.value = str;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ GradientSize(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GradientSize() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Position;", "", ViewProps.TOP, "Lcom/facebook/react/uimanager/LengthPercentage;", ViewProps.LEFT, ViewProps.RIGHT, ViewProps.BOTTOM, "<init>", "(Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;)V", "getTop", "()Lcom/facebook/react/uimanager/LengthPercentage;", "getLeft", "getRight", "getBottom", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Position {
        private final LengthPercentage bottom;
        private final LengthPercentage left;
        private final LengthPercentage right;
        private final LengthPercentage top;

        public Position() {
            this(null, null, null, null, 15, null);
        }

        public final LengthPercentage getBottom() {
            return this.bottom;
        }

        public final LengthPercentage getLeft() {
            return this.left;
        }

        public final LengthPercentage getRight() {
            return this.right;
        }

        public final LengthPercentage getTop() {
            return this.top;
        }

        public Position(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4) {
            this.top = lengthPercentage;
            this.left = lengthPercentage2;
            this.right = lengthPercentage3;
            this.bottom = lengthPercentage4;
        }

        public /* synthetic */ Position(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : lengthPercentage, (i3 & 2) != 0 ? null : lengthPercentage2, (i3 & 4) != 0 ? null : lengthPercentage3, (i3 & 8) != 0 ? null : lengthPercentage4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", "", "<init>", "(Ljava/lang/String;I)V", "CIRCLE", "ELLIPSE", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Shape {
        CIRCLE,
        ELLIPSE;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Shape$Companion;", "", "<init>", "()V", "fromString", "Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", TmpConstant.PROPERTY_VALUE, "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Shape fromString(String value) {
                h.g(value, "value");
                if (value.equals("circle")) {
                    return Shape.CIRCLE;
                }
                if (value.equals("ellipse")) {
                    return Shape.ELLIPSE;
                }
                return null;
            }

            private Companion() {
            }
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientSize.KeywordType.values().length];
            try {
                iArr[GradientSize.KeywordType.CLOSEST_SIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientSize.KeywordType.FARTHEST_SIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GradientSize.KeywordType.CLOSEST_CORNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GradientSize.KeywordType.FARTHEST_CORNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RadialGradient(Shape shape, GradientSize size, Position position, List<ColorStop> colorStops) {
        h.g(shape, "shape");
        h.g(size, "size");
        h.g(position, "position");
        h.g(colorStops, "colorStops");
        this.shape = shape;
        this.size = size;
        this.position = position;
        this.colorStops = colorStops;
    }

    private final Pair<Float, Float> calculateEllipseRadius(float offsetX, float offsetY, float aspectRatio) {
        Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        if (aspectRatio == CropImageView.DEFAULT_ASPECT_RATIO || Math.abs(aspectRatio) > Float.MAX_VALUE) {
            return new Pair<>(fValueOf, fValueOf);
        }
        float fSqrt = (float) Math.sqrt((offsetY * offsetY * aspectRatio * aspectRatio) + (offsetX * offsetX));
        return new Pair<>(Float.valueOf(fSqrt), Float.valueOf(fSqrt / aspectRatio));
    }

    private final Pair<Float, Float> calculateRadius(float centerX, float centerY, float width, float height) {
        GradientSize gradientSize = this.size;
        if (gradientSize instanceof GradientSize.Keyword) {
            GradientSize.KeywordType keyword = ((GradientSize.Keyword) gradientSize).getKeyword();
            int i3 = WhenMappings.$EnumSwitchMapping$0[keyword.ordinal()];
            if (i3 == 1 || i3 == 2) {
                return radiusToSide(centerX, centerY, width, height, keyword);
            }
            if (i3 == 3 || i3 == 4) {
                return radiusToCorner(centerX, centerY, width, height, keyword);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(gradientSize instanceof GradientSize.Dimensions)) {
            return radiusToCorner(centerX, centerY, width, height, GradientSize.KeywordType.FARTHEST_CORNER);
        }
        LengthPercentageType type = ((GradientSize.Dimensions) gradientSize).getX().getType();
        LengthPercentageType lengthPercentageType = LengthPercentageType.PERCENT;
        float fResolve = type == lengthPercentageType ? ((GradientSize.Dimensions) this.size).getX().resolve(width) : PixelUtil.INSTANCE.dpToPx(((GradientSize.Dimensions) this.size).getX().resolve(width));
        float fResolve2 = ((GradientSize.Dimensions) this.size).getY().getType() == lengthPercentageType ? ((GradientSize.Dimensions) this.size).getY().resolve(height) : PixelUtil.INSTANCE.dpToPx(((GradientSize.Dimensions) this.size).getY().resolve(height));
        if (this.shape != Shape.CIRCLE) {
            return new Pair<>(Float.valueOf(fResolve), Float.valueOf(fResolve2));
        }
        float fMax = Math.max(fResolve, fResolve2);
        return new Pair<>(Float.valueOf(fMax), Float.valueOf(fMax));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a4  */
    private final Pair<Float, Float> radiusToCorner(float centerX, float centerY, float width, float height, GradientSize.KeywordType sizeKeyword) {
        Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        Pair[] pairArr = {new Pair(fValueOf, fValueOf), new Pair(Float.valueOf(width), fValueOf), new Pair(Float.valueOf(width), Float.valueOf(height)), new Pair(fValueOf, Float.valueOf(height))};
        int i3 = 0;
        double d10 = 2;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(centerX - ((Number) pairArr[0].getFirst()).floatValue(), d10)) + ((float) Math.pow(centerY - ((Number) pairArr[0].getSecond()).floatValue(), d10)));
        boolean z10 = sizeKeyword == GradientSize.KeywordType.CLOSEST_CORNER;
        for (int i10 = 1; i10 < 4; i10++) {
            float fSqrt2 = (float) Math.sqrt(((float) Math.pow(centerX - ((Number) pairArr[i10].getFirst()).floatValue(), d10)) + ((float) Math.pow(centerY - ((Number) pairArr[i10].getSecond()).floatValue(), d10)));
            if (z10) {
                if (fSqrt2 < fSqrt) {
                    fSqrt = fSqrt2;
                    i3 = i10;
                }
            } else if (fSqrt2 > fSqrt) {
                fSqrt = fSqrt2;
                i3 = i10;
            }
        }
        if (this.shape == Shape.CIRCLE) {
            return new Pair<>(Float.valueOf(fSqrt), Float.valueOf(fSqrt));
        }
        Pair<Float, Float> pairRadiusToSide = radiusToSide(centerX, centerY, width, height, z10 ? GradientSize.KeywordType.CLOSEST_SIDE : GradientSize.KeywordType.FARTHEST_SIDE);
        return calculateEllipseRadius(((Number) pairArr[i3].getFirst()).floatValue() - centerX, ((Number) pairArr[i3].getSecond()).floatValue() - centerY, pairRadiusToSide.getFirst().floatValue() / pairRadiusToSide.getSecond().floatValue());
    }

    private final Pair<Float, Float> radiusToSide(float centerX, float centerY, float width, float height, GradientSize.KeywordType sizeKeyword) {
        float fMax;
        float fMax2;
        float f10 = width - centerX;
        float f11 = height - centerY;
        GradientSize.KeywordType keywordType = GradientSize.KeywordType.CLOSEST_SIDE;
        if (sizeKeyword == keywordType) {
            fMax = Math.min(centerX, f10);
            fMax2 = Math.min(centerY, f11);
        } else {
            fMax = Math.max(centerX, f10);
            fMax2 = Math.max(centerY, f11);
        }
        if (this.shape != Shape.CIRCLE) {
            return new Pair<>(Float.valueOf(fMax), Float.valueOf(fMax2));
        }
        float fMin = sizeKeyword == keywordType ? Math.min(fMax, fMax2) : Math.max(fMax, fMax2);
        return new Pair<>(Float.valueOf(fMin), Float.valueOf(fMin));
    }

    public final List<ColorStop> getColorStops() {
        return this.colorStops;
    }

    public final Position getPosition() {
        return this.position;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139 A[SYNTHETIC] */
    @Override // com.facebook.react.uimanager.style.Gradient
    public Shader getShader(float width, float height) {
        float fResolve;
        float f10;
        float fFloatValue;
        float fFloatValue2;
        int i3;
        android.graphics.RadialGradient radialGradient;
        int i10;
        Integer color;
        float f11 = width / 2.0f;
        float fResolve2 = height / 2.0f;
        if (this.position.getTop() != null) {
            fResolve2 = this.position.getTop().getType() == LengthPercentageType.PERCENT ? this.position.getTop().resolve(height) : PixelUtil.INSTANCE.dpToPx(this.position.getTop().resolve(height));
        } else if (this.position.getBottom() != null) {
            fResolve2 = height - (this.position.getBottom().getType() == LengthPercentageType.PERCENT ? this.position.getBottom().resolve(height) : PixelUtil.INSTANCE.dpToPx(this.position.getBottom().resolve(height)));
        }
        float f12 = fResolve2;
        if (this.position.getLeft() == null) {
            if (this.position.getRight() != null) {
                fResolve = width - (this.position.getRight().getType() == LengthPercentageType.PERCENT ? this.position.getRight().resolve(width) : PixelUtil.INSTANCE.dpToPx(this.position.getRight().resolve(width)));
            }
            f10 = f11;
            Pair<Float, Float> pairCalculateRadius = calculateRadius(f10, f12, width, height);
            fFloatValue = pairCalculateRadius.component1().floatValue();
            fFloatValue2 = pairCalculateRadius.component2().floatValue();
            List<ProcessedColorStop> fixedColorStops = ColorStopUtils.INSTANCE.getFixedColorStops(this.colorStops, Math.max(fFloatValue, fFloatValue2));
            int[] iArr = new int[fixedColorStops.size()];
            float[] fArr = new float[fixedColorStops.size()];
            i3 = 0;
            for (Object obj : fixedColorStops) {
                i10 = i3 + 1;
                if (i3 >= 0) {
                    t.g0();
                    throw null;
                }
                ProcessedColorStop processedColorStop = (ProcessedColorStop) obj;
                color = processedColorStop.getColor();
                if (color == null && processedColorStop.getPosition() != null) {
                    iArr[i3] = color.intValue();
                    fArr[i3] = processedColorStop.getPosition().floatValue();
                }
                i3 = i10;
            }
            radialGradient = new android.graphics.RadialGradient(f10, f12, Math.max(fFloatValue, 1.0E-5f), iArr, fArr, Shader.TileMode.CLAMP);
            if (this.shape == Shape.CIRCLE && !FloatUtil.floatsEqual(fFloatValue, fFloatValue2)) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, fFloatValue2 / fFloatValue, f10, f12);
                radialGradient.setLocalMatrix(matrix);
            }
            return radialGradient;
        }
        fResolve = this.position.getLeft().getType() == LengthPercentageType.PERCENT ? this.position.getLeft().resolve(width) : PixelUtil.INSTANCE.dpToPx(this.position.getLeft().resolve(width));
        f11 = fResolve;
        f10 = f11;
        Pair<Float, Float> pairCalculateRadius2 = calculateRadius(f10, f12, width, height);
        fFloatValue = pairCalculateRadius2.component1().floatValue();
        fFloatValue2 = pairCalculateRadius2.component2().floatValue();
        List<ProcessedColorStop> fixedColorStops2 = ColorStopUtils.INSTANCE.getFixedColorStops(this.colorStops, Math.max(fFloatValue, fFloatValue2));
        int[] iArr2 = new int[fixedColorStops2.size()];
        float[] fArr2 = new float[fixedColorStops2.size()];
        i3 = 0;
        while (r0.hasNext()) {
            i10 = i3 + 1;
            if (i3 >= 0) {
                t.g0();
                throw null;
            }
            ProcessedColorStop processedColorStop2 = (ProcessedColorStop) obj;
            color = processedColorStop2.getColor();
            if (color == null) {
            }
            i3 = i10;
        }
        radialGradient = new android.graphics.RadialGradient(f10, f12, Math.max(fFloatValue, 1.0E-5f), iArr2, fArr2, Shader.TileMode.CLAMP);
        if (this.shape == Shape.CIRCLE) {
            return radialGradient;
        }
        Matrix matrix2 = new Matrix();
        matrix2.setScale(1.0f, fFloatValue2 / fFloatValue, f10, f12);
        radialGradient.setLocalMatrix(matrix2);
        return radialGradient;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final GradientSize getSize() {
        return this.size;
    }
}
