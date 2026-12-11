package com.ugreen.care.domain.exception;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/ugreen/care/domain/exception/SetupException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "ErrorCode", "DeviceRegionError", "DeviceBoundByOther", "DeviceCannotBind", "Lcom/ugreen/care/domain/exception/SetupException$DeviceBoundByOther;", "Lcom/ugreen/care/domain/exception/SetupException$DeviceCannotBind;", "Lcom/ugreen/care/domain/exception/SetupException$DeviceRegionError;", "Lcom/ugreen/care/domain/exception/SetupException$ErrorCode;", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SetupException extends Exception {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"Lcom/ugreen/care/domain/exception/SetupException$DeviceBoundByOther;", "Lcom/ugreen/care/domain/exception/SetupException;", "<init>", "()V", "readResolve", "", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeviceBoundByOther extends SetupException {
        public static final DeviceBoundByOther INSTANCE = new DeviceBoundByOther();

        private DeviceBoundByOther() {
            super(null);
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/ugreen/care/domain/exception/SetupException$DeviceCannotBind;", "Lcom/ugreen/care/domain/exception/SetupException;", TmpConstant.PAYLOAD_CODE, "", "<init>", "(I)V", "getCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceCannotBind extends SetupException {
        private final int code;

        public DeviceCannotBind(int i3) {
            super(null);
            this.code = i3;
        }

        public static /* synthetic */ DeviceCannotBind copy$default(DeviceCannotBind deviceCannotBind, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = deviceCannotBind.code;
            }
            return deviceCannotBind.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final DeviceCannotBind copy(int code) {
            return new DeviceCannotBind(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeviceCannotBind) && this.code == ((DeviceCannotBind) other).code;
        }

        public final int getCode() {
            return this.code;
        }

        public int hashCode() {
            return Integer.hashCode(this.code);
        }

        @Override // java.lang.Throwable
        public String toString() {
            return d1.m(this.code, "DeviceCannotBind(code=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"Lcom/ugreen/care/domain/exception/SetupException$DeviceRegionError;", "Lcom/ugreen/care/domain/exception/SetupException;", "<init>", "()V", "readResolve", "", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeviceRegionError extends SetupException {
        public static final DeviceRegionError INSTANCE = new DeviceRegionError();

        private DeviceRegionError() {
            super(null);
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/ugreen/care/domain/exception/SetupException$ErrorCode;", "Lcom/ugreen/care/domain/exception/SetupException;", TmpConstant.PAYLOAD_CODE, "", "<init>", "(I)V", "getCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ErrorCode extends SetupException {
        private final int code;

        public ErrorCode(int i3) {
            super(null);
            this.code = i3;
        }

        public static /* synthetic */ ErrorCode copy$default(ErrorCode errorCode, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = errorCode.code;
            }
            return errorCode.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final ErrorCode copy(int code) {
            return new ErrorCode(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorCode) && this.code == ((ErrorCode) other).code;
        }

        public final int getCode() {
            return this.code;
        }

        public int hashCode() {
            return Integer.hashCode(this.code);
        }

        @Override // java.lang.Throwable
        public String toString() {
            return d1.m(this.code, "ErrorCode(code=", ")");
        }
    }

    public /* synthetic */ SetupException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SetupException() {
    }
}
