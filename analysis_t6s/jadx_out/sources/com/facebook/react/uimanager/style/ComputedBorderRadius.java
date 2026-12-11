package com.facebook.react.uimanager.style;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006 "}, d2 = {"Lcom/facebook/react/uimanager/style/ComputedBorderRadius;", "", "topLeft", "Lcom/facebook/react/uimanager/style/CornerRadii;", "topRight", "bottomLeft", "bottomRight", "<init>", "(Lcom/facebook/react/uimanager/style/CornerRadii;Lcom/facebook/react/uimanager/style/CornerRadii;Lcom/facebook/react/uimanager/style/CornerRadii;Lcom/facebook/react/uimanager/style/CornerRadii;)V", "()V", "getTopLeft", "()Lcom/facebook/react/uimanager/style/CornerRadii;", "getTopRight", "getBottomLeft", "getBottomRight", "hasRoundedBorders", "", "isUniform", TmpConstant.PROPERTY_IDENTIFIER_GET, "property", "Lcom/facebook/react/uimanager/style/ComputedBorderRadiusProp;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ComputedBorderRadius {
    private final CornerRadii bottomLeft;
    private final CornerRadii bottomRight;
    private final CornerRadii topLeft;
    private final CornerRadii topRight;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ComputedBorderRadiusProp.values().length];
            try {
                iArr[ComputedBorderRadiusProp.COMPUTED_BORDER_TOP_LEFT_RADIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ComputedBorderRadiusProp.COMPUTED_BORDER_TOP_RIGHT_RADIUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ComputedBorderRadiusProp.COMPUTED_BORDER_BOTTOM_LEFT_RADIUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ComputedBorderRadiusProp.COMPUTED_BORDER_BOTTOM_RIGHT_RADIUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ComputedBorderRadius(CornerRadii topLeft, CornerRadii topRight, CornerRadii bottomLeft, CornerRadii bottomRight) {
        h.g(topLeft, "topLeft");
        h.g(topRight, "topRight");
        h.g(bottomLeft, "bottomLeft");
        h.g(bottomRight, "bottomRight");
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }

    public static /* synthetic */ ComputedBorderRadius copy$default(ComputedBorderRadius computedBorderRadius, CornerRadii cornerRadii, CornerRadii cornerRadii2, CornerRadii cornerRadii3, CornerRadii cornerRadii4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            cornerRadii = computedBorderRadius.topLeft;
        }
        if ((i3 & 2) != 0) {
            cornerRadii2 = computedBorderRadius.topRight;
        }
        if ((i3 & 4) != 0) {
            cornerRadii3 = computedBorderRadius.bottomLeft;
        }
        if ((i3 & 8) != 0) {
            cornerRadii4 = computedBorderRadius.bottomRight;
        }
        return computedBorderRadius.copy(cornerRadii, cornerRadii2, cornerRadii3, cornerRadii4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CornerRadii getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CornerRadii getTopRight() {
        return this.topRight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CornerRadii getBottomLeft() {
        return this.bottomLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CornerRadii getBottomRight() {
        return this.bottomRight;
    }

    public final ComputedBorderRadius copy(CornerRadii topLeft, CornerRadii topRight, CornerRadii bottomLeft, CornerRadii bottomRight) {
        h.g(topLeft, "topLeft");
        h.g(topRight, "topRight");
        h.g(bottomLeft, "bottomLeft");
        h.g(bottomRight, "bottomRight");
        return new ComputedBorderRadius(topLeft, topRight, bottomLeft, bottomRight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComputedBorderRadius)) {
            return false;
        }
        ComputedBorderRadius computedBorderRadius = (ComputedBorderRadius) other;
        return h.b(this.topLeft, computedBorderRadius.topLeft) && h.b(this.topRight, computedBorderRadius.topRight) && h.b(this.bottomLeft, computedBorderRadius.bottomLeft) && h.b(this.bottomRight, computedBorderRadius.bottomRight);
    }

    public final CornerRadii get(ComputedBorderRadiusProp property) {
        h.g(property, "property");
        int i3 = WhenMappings.$EnumSwitchMapping$0[property.ordinal()];
        if (i3 == 1) {
            return this.topLeft;
        }
        if (i3 == 2) {
            return this.topRight;
        }
        if (i3 == 3) {
            return this.bottomLeft;
        }
        if (i3 == 4) {
            return this.bottomRight;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final CornerRadii getBottomLeft() {
        return this.bottomLeft;
    }

    public final CornerRadii getBottomRight() {
        return this.bottomRight;
    }

    public final CornerRadii getTopLeft() {
        return this.topLeft;
    }

    public final CornerRadii getTopRight() {
        return this.topRight;
    }

    public final boolean hasRoundedBorders() {
        return this.topLeft.getHorizontal() > CropImageView.DEFAULT_ASPECT_RATIO || this.topLeft.getVertical() > CropImageView.DEFAULT_ASPECT_RATIO || this.topRight.getHorizontal() > CropImageView.DEFAULT_ASPECT_RATIO || this.topRight.getVertical() > CropImageView.DEFAULT_ASPECT_RATIO || this.bottomLeft.getHorizontal() > CropImageView.DEFAULT_ASPECT_RATIO || this.bottomLeft.getVertical() > CropImageView.DEFAULT_ASPECT_RATIO || this.bottomRight.getHorizontal() > CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public int hashCode() {
        return this.bottomRight.hashCode() + ((this.bottomLeft.hashCode() + ((this.topRight.hashCode() + (this.topLeft.hashCode() * 31)) * 31)) * 31);
    }

    public final boolean isUniform() {
        return h.b(this.topLeft, this.topRight) && h.b(this.topLeft, this.bottomLeft) && h.b(this.topLeft, this.bottomRight);
    }

    public String toString() {
        return "ComputedBorderRadius(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ")";
    }

    public ComputedBorderRadius() {
        this(new CornerRadii(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO), new CornerRadii(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO), new CornerRadii(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO), new CornerRadii(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO));
    }
}
