package io.netty.handler.ssl;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.SSL;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.Lock;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionBindingEvent;
import javax.net.ssl.SSLSessionBindingListener;
import javax.net.ssl.SSLSessionContext;
import javax.security.cert.X509Certificate;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class ReferenceCountedOpenSslEngine extends SSLEngine implements ReferenceCounted, ApplicationProtocolAccessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final SSLEngineResult CLOSED_NOT_HANDSHAKING;
    private static final int DEFAULT_HOSTNAME_VALIDATION_FLAGS = 0;
    private static final String INVALID_CIPHER = "SSL_NULL_WITH_NULL_NULL";
    private static final SSLEngineResult NEED_UNWRAP_CLOSED;
    private static final SSLEngineResult NEED_UNWRAP_OK;
    private static final SSLEngineResult NEED_WRAP_CLOSED;
    private static final SSLEngineResult NEED_WRAP_OK;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV2 = 0;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV3 = 1;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1 = 2;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_1 = 3;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_2 = 4;
    private Object algorithmConstraints;
    private final ByteBufAllocator alloc;
    private final OpenSslApplicationProtocolNegotiator apn;
    private volatile String applicationProtocol;
    private boolean certificateSet;
    private volatile ClientAuth clientAuth;
    private final boolean clientMode;
    private volatile int destroyed;
    private final boolean enableOcsp;
    private String endPointIdentificationAlgorithm;
    private final OpenSslEngineMap engineMap;
    SSLHandshakeException handshakeException;
    private HandshakeState handshakeState;
    private boolean isInboundDone;
    final boolean jdkCompatibilityMode;
    private final OpenSslKeyMaterialManager keyMaterialManager;
    private volatile long lastAccessed;
    private final ResourceLeakTracker<ReferenceCountedOpenSslEngine> leak;
    private final Certificate[] localCerts;
    private volatile Collection<?> matchers;
    private int maxWrapBufferSize;
    private int maxWrapOverhead;
    private long networkBIO;
    private boolean outboundClosed;
    private boolean receivedShutdown;
    private final AbstractReferenceCounted refCnt;
    private final OpenSslSession session;
    private final ByteBuffer[] singleDstBuffer;
    private final ByteBuffer[] singleSrcBuffer;
    private List<String> sniHostNames;
    private long ssl;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ReferenceCountedOpenSslEngine.class);
    private static final SSLException BEGIN_HANDSHAKE_ENGINE_CLOSED = (SSLException) ThrowableUtil.unknownStackTrace(new SSLException("engine closed"), ReferenceCountedOpenSslEngine.class, "beginHandshake()");
    private static final SSLException HANDSHAKE_ENGINE_CLOSED = (SSLException) ThrowableUtil.unknownStackTrace(new SSLException("engine closed"), ReferenceCountedOpenSslEngine.class, "handshake()");
    private static final SSLException RENEGOTIATION_UNSUPPORTED = (SSLException) ThrowableUtil.unknownStackTrace(new SSLException("renegotiation unsupported"), ReferenceCountedOpenSslEngine.class, "beginHandshake()");
    private static final ResourceLeakDetector<ReferenceCountedOpenSslEngine> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(ReferenceCountedOpenSslEngine.class);
    private static final int[] OPENSSL_OP_NO_PROTOCOLS = {SSL.SSL_OP_NO_SSLv2, SSL.SSL_OP_NO_SSLv3, SSL.SSL_OP_NO_TLSv1, SSL.SSL_OP_NO_TLSv1_1, SSL.SSL_OP_NO_TLSv1_2};
    static final int MAX_PLAINTEXT_LENGTH = SSL.SSL_MAX_PLAINTEXT_LENGTH;
    private static final int MAX_RECORD_SIZE = SSL.SSL_MAX_RECORD_LENGTH;
    private static final AtomicIntegerFieldUpdater<ReferenceCountedOpenSslEngine> DESTROYED_UPDATER = AtomicIntegerFieldUpdater.newUpdater(ReferenceCountedOpenSslEngine.class, "destroyed");

    /* JADX INFO: renamed from: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ClientAuth;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState;

        static {
            int[] iArr = new int[ApplicationProtocolConfig.Protocol.values().length];
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol = iArr;
            try {
                iArr[ApplicationProtocolConfig.Protocol.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig.Protocol.ALPN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig.Protocol.NPN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig.Protocol.NPN_AND_ALPN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ClientAuth.values().length];
            $SwitchMap$io$netty$handler$ssl$ClientAuth = iArr2;
            try {
                iArr2[ClientAuth.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.REQUIRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.OPTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[HandshakeState.values().length];
            $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState = iArr3;
            try {
                iArr3[HandshakeState.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[HandshakeState.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[HandshakeState.STARTED_IMPLICITLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[HandshakeState.STARTED_EXPLICITLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum HandshakeState {
        NOT_STARTED,
        STARTED_IMPLICITLY,
        STARTED_EXPLICITLY,
        FINISHED
    }

    static {
        SSLEngineResult.Status status = SSLEngineResult.Status.OK;
        SSLEngineResult.HandshakeStatus handshakeStatus = SSLEngineResult.HandshakeStatus.NEED_UNWRAP;
        NEED_UNWRAP_OK = new SSLEngineResult(status, handshakeStatus, 0, 0);
        SSLEngineResult.Status status2 = SSLEngineResult.Status.CLOSED;
        NEED_UNWRAP_CLOSED = new SSLEngineResult(status2, handshakeStatus, 0, 0);
        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.NEED_WRAP;
        NEED_WRAP_OK = new SSLEngineResult(status, handshakeStatus2, 0, 0);
        NEED_WRAP_CLOSED = new SSLEngineResult(status2, handshakeStatus2, 0, 0);
        CLOSED_NOT_HANDSHAKING = new SSLEngineResult(status2, SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, 0);
    }

    public ReferenceCountedOpenSslEngine(ReferenceCountedOpenSslContext referenceCountedOpenSslContext, ByteBufAllocator byteBufAllocator, String str, int i3, boolean z10, boolean z11) {
        super(str, i3);
        this.handshakeState = HandshakeState.NOT_STARTED;
        this.refCnt = new AbstractReferenceCounted() { // from class: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.1
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // io.netty.util.AbstractReferenceCounted
            public void deallocate() {
                ReferenceCountedOpenSslEngine.this.shutdown();
                if (ReferenceCountedOpenSslEngine.this.leak != null) {
                    ReferenceCountedOpenSslEngine.this.leak.close(ReferenceCountedOpenSslEngine.this);
                }
            }

            @Override // io.netty.util.ReferenceCounted
            public ReferenceCounted touch(Object obj) {
                if (ReferenceCountedOpenSslEngine.this.leak != null) {
                    ReferenceCountedOpenSslEngine.this.leak.record(obj);
                }
                return ReferenceCountedOpenSslEngine.this;
            }
        };
        ClientAuth clientAuth = ClientAuth.NONE;
        this.clientAuth = clientAuth;
        this.lastAccessed = -1L;
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        OpenSsl.ensureAvailability();
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        this.apn = (OpenSslApplicationProtocolNegotiator) referenceCountedOpenSslContext.applicationProtocolNegotiator();
        this.session = new OpenSslSession(referenceCountedOpenSslContext.sessionContext());
        boolean zIsClient = referenceCountedOpenSslContext.isClient();
        this.clientMode = zIsClient;
        this.engineMap = referenceCountedOpenSslContext.engineMap;
        this.localCerts = referenceCountedOpenSslContext.keyCertChain;
        this.keyMaterialManager = referenceCountedOpenSslContext.keyMaterialManager();
        boolean z12 = referenceCountedOpenSslContext.enableOcsp;
        this.enableOcsp = z12;
        this.jdkCompatibilityMode = z10;
        Lock lock = referenceCountedOpenSslContext.ctxLock.readLock();
        lock.lock();
        try {
            long jNewSSL = SSL.newSSL(referenceCountedOpenSslContext.ctx, true ^ referenceCountedOpenSslContext.isClient());
            lock.unlock();
            synchronized (this) {
                this.ssl = jNewSSL;
                try {
                    this.networkBIO = SSL.bioNewByteBuffer(jNewSSL, referenceCountedOpenSslContext.getBioNonApplicationBufferSize());
                    if (!zIsClient) {
                        clientAuth = referenceCountedOpenSslContext.clientAuth;
                    }
                    setClientAuth(clientAuth);
                    String[] strArr = referenceCountedOpenSslContext.protocols;
                    if (strArr != null) {
                        setEnabledProtocols(strArr);
                    }
                    if (zIsClient && str != null) {
                        SSL.setTlsExtHostName(this.ssl, str);
                    }
                    if (z12) {
                        SSL.enableOcsp(this.ssl);
                    }
                    if (!z10) {
                        long j = this.ssl;
                        SSL.setMode(j, SSL.getMode(j) | SSL.SSL_MODE_ENABLE_PARTIAL_WRITE);
                    }
                    calculateMaxWrapOverhead();
                } catch (Throwable th) {
                    SSL.freeSSL(this.ssl);
                    PlatformDependent.throwException(th);
                }
            }
            this.leak = z11 ? leakDetector.track(this) : null;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    private static long bufferAddress(ByteBuffer byteBuffer) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.directBufferAddress(byteBuffer) : Buffer.address(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateMaxWrapOverhead() {
        this.maxWrapOverhead = SSL.getMaxWrapOverhead(this.ssl);
        this.maxWrapBufferSize = this.jdkCompatibilityMode ? maxEncryptedPacketLength0() : maxEncryptedPacketLength0() << 4;
    }

    private void checkEngineClosed(SSLException sSLException) throws SSLException {
        if (isDestroyed()) {
            throw sSLException;
        }
    }

    private void closeAll() throws SSLException {
        this.receivedShutdown = true;
        closeOutbound();
        closeInbound();
    }

    private boolean doSSLShutdown() {
        if (SSL.isInInit(this.ssl) != 0) {
            return false;
        }
        int iShutdownSSL = SSL.shutdownSSL(this.ssl);
        if (iShutdownSSL >= 0) {
            return true;
        }
        int error = SSL.getError(this.ssl, iShutdownSSL);
        if (error != SSL.SSL_ERROR_SYSCALL && error != SSL.SSL_ERROR_SSL) {
            SSL.clearError();
            return true;
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("SSL_shutdown failed: OpenSSL error: {}", SSL.getLastError());
        }
        shutdown();
        return false;
    }

    private SSLEngineResult.HandshakeStatus handshake() throws Throwable {
        OpenSslKeyMaterialManager openSslKeyMaterialManager;
        if (this.handshakeState == HandshakeState.FINISHED) {
            return SSLEngineResult.HandshakeStatus.FINISHED;
        }
        checkEngineClosed(HANDSHAKE_ENGINE_CLOSED);
        SSLHandshakeException sSLHandshakeException = this.handshakeException;
        if (sSLHandshakeException != null) {
            if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
                return SSLEngineResult.HandshakeStatus.NEED_WRAP;
            }
            this.handshakeException = null;
            shutdown();
            throw sSLHandshakeException;
        }
        this.engineMap.add(this);
        if (this.lastAccessed == -1) {
            this.lastAccessed = System.currentTimeMillis();
        }
        if (!this.certificateSet && (openSslKeyMaterialManager = this.keyMaterialManager) != null) {
            this.certificateSet = true;
            openSslKeyMaterialManager.setKeyMaterial(this);
        }
        int iDoHandshake = SSL.doHandshake(this.ssl);
        if (iDoHandshake > 0) {
            this.session.handshakeFinished();
            this.engineMap.remove(this.ssl);
            return SSLEngineResult.HandshakeStatus.FINISHED;
        }
        SSLHandshakeException sSLHandshakeException2 = this.handshakeException;
        if (sSLHandshakeException2 != null) {
            this.handshakeException = null;
            shutdown();
            throw sSLHandshakeException2;
        }
        int error = SSL.getError(this.ssl, iDoHandshake);
        if (error == SSL.SSL_ERROR_WANT_READ || error == SSL.SSL_ERROR_WANT_WRITE) {
            return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
        }
        throw shutdownWithError("SSL_do_handshake");
    }

    private boolean isBytesAvailableEnoughForWrap(int i3, int i10, int i11) {
        return ((long) i3) - (((long) this.maxWrapOverhead) * ((long) i11)) >= ((long) i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDestroyed() {
        return this.destroyed != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    private static boolean isProtocolEnabled(int i3, int i10, String str) {
        return (i3 & i10) == 0 && OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str);
    }

    private SSLEngineResult.HandshakeStatus mayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus) throws SSLException {
        return (handshakeStatus != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING || this.handshakeState == HandshakeState.FINISHED) ? handshakeStatus : handshake();
    }

    private boolean needPendingStatus() {
        if (this.handshakeState == HandshakeState.NOT_STARTED || isDestroyed()) {
            return false;
        }
        return this.handshakeState != HandshakeState.FINISHED || isInboundDone() || isOutboundDone();
    }

    private SSLEngineResult newResult(SSLEngineResult.HandshakeStatus handshakeStatus, int i3, int i10) {
        return newResult(SSLEngineResult.Status.OK, handshakeStatus, i3, i10);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus, int i3, int i10) throws SSLException {
        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.FINISHED;
        if (handshakeStatus != handshakeStatus2) {
            handshakeStatus2 = getHandshakeStatus();
        }
        return newResult(mayFinishHandshake(handshakeStatus2), i3, i10);
    }

    private static SSLEngineResult.HandshakeStatus pendingStatus(int i3) {
        return i3 > 0 ? SSLEngineResult.HandshakeStatus.NEED_WRAP : SSLEngineResult.HandshakeStatus.NEED_UNWRAP;
    }

    private int readPlaintextData(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            int fromSSL = SSL.readFromSSL(this.ssl, bufferAddress(byteBuffer) + ((long) iPosition), byteBuffer.limit() - iPosition);
            if (fromSSL > 0) {
                byteBuffer.position(iPosition + fromSSL);
            }
            return fromSSL;
        }
        int iLimit = byteBuffer.limit();
        int iMin = Math.min(maxEncryptedPacketLength0(), iLimit - iPosition);
        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(iMin);
        try {
            int fromSSL2 = SSL.readFromSSL(this.ssl, OpenSsl.memoryAddress(byteBufDirectBuffer), iMin);
            if (fromSSL2 > 0) {
                byteBuffer.limit(iPosition + fromSSL2);
                byteBufDirectBuffer.getBytes(byteBufDirectBuffer.readerIndex(), byteBuffer);
                byteBuffer.limit(iLimit);
            }
            return fromSSL2;
        } finally {
            byteBufDirectBuffer.release();
        }
    }

    private void rejectRemoteInitiatedRenegotiation() throws SSLHandshakeException {
        if (isDestroyed() || SSL.getHandshakeCount(this.ssl) <= 1) {
            return;
        }
        shutdown();
        throw new SSLHandshakeException("remote-initiated renegotiation not allowed");
    }

    private void resetSingleDstBuffer() {
        this.singleDstBuffer[0] = null;
    }

    private void resetSingleSrcBuffer() {
        this.singleSrcBuffer[0] = null;
    }

    private void setClientAuth(ClientAuth clientAuth) {
        if (this.clientMode) {
            return;
        }
        synchronized (this) {
            try {
                if (this.clientAuth == clientAuth) {
                    return;
                }
                int i3 = AnonymousClass2.$SwitchMap$io$netty$handler$ssl$ClientAuth[clientAuth.ordinal()];
                if (i3 == 1) {
                    SSL.setVerify(this.ssl, 0, 10);
                } else if (i3 == 2) {
                    SSL.setVerify(this.ssl, 2, 10);
                } else {
                    if (i3 != 3) {
                        throw new Error(clientAuth.toString());
                    }
                    SSL.setVerify(this.ssl, 1, 10);
                }
                this.clientAuth = clientAuth;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private SSLException shutdownWithError(String str) {
        return shutdownWithError(str, SSL.getLastError());
    }

    private ByteBuffer[] singleDstBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleDstBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private ByteBuffer[] singleSrcBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleSrcBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private int sslPending0() {
        if (this.handshakeState != HandshakeState.FINISHED) {
            return 0;
        }
        return SSL.sslPending(this.ssl);
    }

    private SSLEngineResult sslReadErrorResult(int i3, int i10, int i11) throws SSLException {
        String errorString = SSL.getErrorString(i3);
        if (SSL.bioLengthNonApplication(this.networkBIO) <= 0) {
            throw shutdownWithError("SSL_read", errorString);
        }
        if (this.handshakeException == null && this.handshakeState != HandshakeState.FINISHED) {
            this.handshakeException = new SSLHandshakeException(errorString);
        }
        return new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_WRAP, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String toJavaCipherSuite(String str) {
        if (str == null) {
            return null;
        }
        return CipherSuiteConverter.toJava(str, toJavaCipherSuitePrefix(SSL.getVersion(this.ssl)));
    }

    private static String toJavaCipherSuitePrefix(String str) {
        char cCharAt = 0;
        if (str != null && !str.isEmpty()) {
            cCharAt = str.charAt(0);
        }
        if (cCharAt != 'S') {
            return cCharAt != 'T' ? "UNKNOWN" : SSLSocketFactoryFactory.DEFAULT_PROTOCOL;
        }
        return "SSL";
    }

    private ByteBuf writeEncryptedData(ByteBuffer byteBuffer, int i3) {
        int iPosition = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(byteBuffer) + ((long) iPosition), i3, false);
            return null;
        }
        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(i3);
        try {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(iPosition + i3);
            byteBufDirectBuffer.writeBytes(byteBuffer);
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(byteBufDirectBuffer), i3, false);
            return byteBufDirectBuffer;
        } catch (Throwable th) {
            byteBufDirectBuffer.release();
            PlatformDependent.throwException(th);
            return null;
        }
    }

    private int writePlaintextData(ByteBuffer byteBuffer, int i3) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (byteBuffer.isDirect()) {
            int iWriteToSSL = SSL.writeToSSL(this.ssl, bufferAddress(byteBuffer) + ((long) iPosition), i3);
            if (iWriteToSSL > 0) {
                byteBuffer.position(iPosition + iWriteToSSL);
            }
            return iWriteToSSL;
        }
        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(i3);
        try {
            byteBuffer.limit(iPosition + i3);
            byteBufDirectBuffer.setBytes(0, byteBuffer);
            byteBuffer.limit(iLimit);
            int iWriteToSSL2 = SSL.writeToSSL(this.ssl, OpenSsl.memoryAddress(byteBufDirectBuffer), i3);
            if (iWriteToSSL2 > 0) {
                byteBuffer.position(iPosition + iWriteToSSL2);
            } else {
                byteBuffer.position(iPosition);
            }
            return iWriteToSSL2;
        } finally {
            byteBufDirectBuffer.release();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void beginHandshake() throws SSLException {
        try {
            int i3 = AnonymousClass2.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
            if (i3 == 1) {
                this.handshakeState = HandshakeState.STARTED_EXPLICITLY;
                handshake();
                calculateMaxWrapOverhead();
            } else {
                if (i3 == 2) {
                    throw RENEGOTIATION_UNSUPPORTED;
                }
                if (i3 == 3) {
                    checkEngineClosed(BEGIN_HANDSHAKE_ENGINE_CLOSED);
                    this.handshakeState = HandshakeState.STARTED_EXPLICITLY;
                    calculateMaxWrapOverhead();
                } else if (i3 != 4) {
                    throw new Error();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int calculateMaxLengthForWrap(int i3, int i10) {
        return (int) Math.min(this.maxWrapBufferSize, (((long) this.maxWrapOverhead) * ((long) i10)) + ((long) i3));
    }

    public final boolean checkSniHostnameMatch(String str) {
        return Java8SslUtils.checkSniHostnameMatch(this.matchers, str);
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void closeInbound() throws SSLException {
        try {
            if (this.isInboundDone) {
                return;
            }
            this.isInboundDone = true;
            if (isOutboundDone()) {
                shutdown();
            }
            if (this.handshakeState != HandshakeState.NOT_STARTED && !this.receivedShutdown) {
                throw new SSLException("Inbound closed before receiving peer's close_notify: possible truncation attack?");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void closeOutbound() {
        try {
            if (this.outboundClosed) {
                return;
            }
            this.outboundClosed = true;
            if (this.handshakeState == HandshakeState.NOT_STARTED || isDestroyed()) {
                shutdown();
            } else if ((SSL.getShutdown(this.ssl) & SSL.SSL_SENT_SHUTDOWN) != SSL.SSL_SENT_SHUTDOWN) {
                doSSLShutdown();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final Runnable getDelegatedTask() {
        return null;
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getEnableSessionCreation() {
        return false;
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getEnabledCipherSuites() {
        synchronized (this) {
            if (isDestroyed()) {
                return EmptyArrays.EMPTY_STRINGS;
            }
            String[] ciphers = SSL.getCiphers(this.ssl);
            if (ciphers == null) {
                return EmptyArrays.EMPTY_STRINGS;
            }
            synchronized (this) {
                for (int i3 = 0; i3 < ciphers.length; i3++) {
                    try {
                        String javaCipherSuite = toJavaCipherSuite(ciphers[i3]);
                        if (javaCipherSuite != null) {
                            ciphers[i3] = javaCipherSuite;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return ciphers;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getEnabledProtocols() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add("SSLv2Hello");
        synchronized (this) {
            if (isDestroyed()) {
                return (String[]) arrayList.toArray(new String[1]);
            }
            int options = SSL.getOptions(this.ssl);
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1, "TLSv1")) {
                arrayList.add("TLSv1");
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_1, "TLSv1.1")) {
                arrayList.add("TLSv1.1");
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_2, "TLSv1.2")) {
                arrayList.add("TLSv1.2");
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_SSLv2, "SSLv2")) {
                arrayList.add("SSLv2");
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_SSLv3, "SSLv3")) {
                arrayList.add("SSLv3");
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLSession getHandshakeSession() {
        int i3 = AnonymousClass2.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return null;
        }
        return this.session;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult.HandshakeStatus getHandshakeStatus() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return needPendingStatus() ? pendingStatus(SSL.bioLengthNonApplication(this.networkBIO)) : SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getNeedClientAuth() {
        return this.clientAuth == ClientAuth.REQUIRE;
    }

    @Override // io.netty.handler.ssl.ApplicationProtocolAccessor
    public String getNegotiatedApplicationProtocol() {
        return this.applicationProtocol;
    }

    public byte[] getOcspResponse() {
        byte[] ocspResponse;
        if (!this.enableOcsp) {
            throw new IllegalStateException("OCSP stapling is not enabled");
        }
        if (!this.clientMode) {
            throw new IllegalStateException("Not a client SSLEngine");
        }
        synchronized (this) {
            ocspResponse = SSL.getOcspResponse(this.ssl);
        }
        return ocspResponse;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLParameters getSSLParameters() {
        SSLParameters sSLParameters;
        try {
            sSLParameters = super.getSSLParameters();
            int iJavaVersion = PlatformDependent.javaVersion();
            if (iJavaVersion >= 7) {
                sSLParameters.setEndpointIdentificationAlgorithm(this.endPointIdentificationAlgorithm);
                Java7SslParametersUtils.setAlgorithmConstraints(sSLParameters, this.algorithmConstraints);
                if (iJavaVersion >= 8) {
                    List<String> list = this.sniHostNames;
                    if (list != null) {
                        Java8SslUtils.setSniHostNames(sSLParameters, list);
                    }
                    if (!isDestroyed()) {
                        Java8SslUtils.setUseCipherSuitesOrder(sSLParameters, (SSL.getOptions(this.ssl) & SSL.SSL_OP_CIPHER_SERVER_PREFERENCE) != 0);
                    }
                    Java8SslUtils.setSNIMatchers(sSLParameters, this.matchers);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return sSLParameters;
    }

    @Override // javax.net.ssl.SSLEngine
    public final SSLSession getSession() {
        return this.session;
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getSupportedCipherSuites() {
        Set<String> set = OpenSsl.AVAILABLE_CIPHER_SUITES;
        return (String[]) set.toArray(new String[set.size()]);
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getSupportedProtocols() {
        Set<String> set = OpenSsl.SUPPORTED_PROTOCOLS_SET;
        return (String[]) set.toArray(new String[set.size()]);
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getUseClientMode() {
        return this.clientMode;
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getWantClientAuth() {
        return this.clientAuth == ClientAuth.OPTIONAL;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized boolean isInboundDone() {
        return this.isInboundDone;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    @Override // javax.net.ssl.SSLEngine
    public final synchronized boolean isOutboundDone() {
        boolean z10;
        if (this.outboundClosed) {
            long j = this.networkBIO;
            if (j == 0 || SSL.bioLengthNonApplication(j) == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10;
    }

    public final synchronized int maxEncryptedPacketLength() {
        return maxEncryptedPacketLength0();
    }

    public final int maxEncryptedPacketLength0() {
        return this.maxWrapOverhead + MAX_PLAINTEXT_LENGTH;
    }

    public final synchronized int maxWrapOverhead() {
        return this.maxWrapOverhead;
    }

    @Override // io.netty.util.ReferenceCounted
    public final int refCnt() {
        return this.refCnt.refCnt();
    }

    @Override // io.netty.util.ReferenceCounted
    public final boolean release() {
        return this.refCnt.release();
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted retain() {
        this.refCnt.retain();
        return this;
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setEnableSessionCreation(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setEnabledCipherSuites(String[] strArr) {
        ObjectUtil.checkNotNull(strArr, "cipherSuites");
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            if (str == null) {
                break;
            }
            String openSsl = CipherSuiteConverter.toOpenSsl(str);
            if (openSsl == null) {
                openSsl = str;
            }
            if (!OpenSsl.isCipherSuiteAvailable(openSsl)) {
                throw new IllegalArgumentException("unsupported cipher suite: " + str + '(' + openSsl + ')');
            }
            sb2.append(openSsl);
            sb2.append(':');
        }
        if (sb2.length() == 0) {
            throw new IllegalArgumentException("empty cipher suites");
        }
        sb2.setLength(sb2.length() - 1);
        String string = sb2.toString();
        synchronized (this) {
            try {
                if (isDestroyed()) {
                    throw new IllegalStateException("failed to enable cipher suites: " + string);
                }
                try {
                    SSL.setCipherSuites(this.ssl, string);
                } catch (Exception e10) {
                    throw new IllegalStateException("failed to enable cipher suites: " + string, e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032 A[PHI: r0 r5
  0x0032: PHI (r0v15 int) = (r0v9 int), (r0v11 int), (r0v13 int), (r0v16 int) binds: [B:39:0x005e, B:32:0x004f, B:25:0x0040, B:18:0x0030] A[DONT_GENERATE, DONT_INLINE]
  0x0032: PHI (r5v10 int) = (r5v7 int), (r5v8 int), (r5v9 int), (r5v0 int) binds: [B:39:0x005e, B:32:0x004f, B:25:0x0040, B:18:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // javax.net.ssl.SSLEngine
    public final void setEnabledProtocols(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException();
        }
        int length = OPENSSL_OP_NO_PROTOCOLS.length;
        int length2 = strArr.length;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            int i11 = 1;
            if (i3 >= length2) {
                synchronized (this) {
                    try {
                        if (isDestroyed()) {
                            throw new IllegalStateException("failed to enable protocols: " + Arrays.asList(strArr));
                        }
                        SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_SSLv2 | SSL.SSL_OP_NO_SSLv3 | SSL.SSL_OP_NO_TLSv1 | SSL.SSL_OP_NO_TLSv1_1 | SSL.SSL_OP_NO_TLSv1_2);
                        int i12 = 0;
                        for (int i13 = 0; i13 < length; i13++) {
                            i12 |= OPENSSL_OP_NO_PROTOCOLS[i13];
                        }
                        int i14 = i10 + 1;
                        while (true) {
                            int[] iArr = OPENSSL_OP_NO_PROTOCOLS;
                            if (i14 < iArr.length) {
                                i12 |= iArr[i14];
                                i14++;
                            } else {
                                SSL.setOptions(this.ssl, i12);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            String str = strArr[i3];
            if (!OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str)) {
                throw new IllegalArgumentException(o.C("Protocol ", str, " is not supported."));
            }
            if (str.equals("SSLv2")) {
                if (length > 0) {
                    length = 0;
                }
                if (i10 < 0) {
                    i10 = 0;
                }
            } else if (str.equals("SSLv3")) {
                if (length > 1) {
                    length = 1;
                }
                if (i10 < 1) {
                    i10 = i11;
                }
            } else if (str.equals("TLSv1")) {
                i11 = 2;
                if (length > 2) {
                    length = 2;
                }
                if (i10 < 2) {
                    i10 = i11;
                }
            } else if (str.equals("TLSv1.1")) {
                i11 = 3;
                if (length > 3) {
                    length = 3;
                }
                if (i10 < 3) {
                    i10 = i11;
                }
            } else if (str.equals("TLSv1.2")) {
                i11 = 4;
                if (length > 4) {
                    length = 4;
                }
                if (i10 < 4) {
                    i10 = i11;
                }
            }
            i3++;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setNeedClientAuth(boolean z10) {
        setClientAuth(z10 ? ClientAuth.REQUIRE : ClientAuth.NONE);
    }

    public void setOcspResponse(byte[] bArr) {
        if (!this.enableOcsp) {
            throw new IllegalStateException("OCSP stapling is not enabled");
        }
        if (this.clientMode) {
            throw new IllegalStateException("Not a server SSLEngine");
        }
        synchronized (this) {
            SSL.setOcspResponse(this.ssl, bArr);
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void setSSLParameters(SSLParameters sSLParameters) {
        try {
            int iJavaVersion = PlatformDependent.javaVersion();
            if (iJavaVersion >= 7) {
                if (sSLParameters.getAlgorithmConstraints() != null) {
                    throw new IllegalArgumentException("AlgorithmConstraints are not supported.");
                }
                if (iJavaVersion >= 8) {
                    if (!isDestroyed()) {
                        if (this.clientMode) {
                            List<String> sniHostNames = Java8SslUtils.getSniHostNames(sSLParameters);
                            Iterator<String> it = sniHostNames.iterator();
                            while (it.hasNext()) {
                                SSL.setTlsExtHostName(this.ssl, it.next());
                            }
                            this.sniHostNames = sniHostNames;
                        }
                        if (Java8SslUtils.getUseCipherSuitesOrder(sSLParameters)) {
                            SSL.setOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                        } else {
                            SSL.clearOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                        }
                    }
                    this.matchers = sSLParameters.getSNIMatchers();
                }
                String endpointIdentificationAlgorithm = sSLParameters.getEndpointIdentificationAlgorithm();
                boolean z10 = (endpointIdentificationAlgorithm == null || endpointIdentificationAlgorithm.isEmpty()) ? false : true;
                SSL.setHostNameValidation(this.ssl, 0, z10 ? getPeerHost() : null);
                if (this.clientMode && z10) {
                    SSL.setVerify(this.ssl, 2, -1);
                }
                this.endPointIdentificationAlgorithm = endpointIdentificationAlgorithm;
                this.algorithmConstraints = sSLParameters.getAlgorithmConstraints();
            }
            super.setSSLParameters(sSLParameters);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setUseClientMode(boolean z10) {
        if (z10 != this.clientMode) {
            throw new UnsupportedOperationException();
        }
    }

    public final synchronized void setVerify(int i3, int i10) {
        SSL.setVerify(this.ssl, i3, i10);
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setWantClientAuth(boolean z10) {
        setClientAuth(z10 ? ClientAuth.OPTIONAL : ClientAuth.NONE);
    }

    public final synchronized void shutdown() {
        try {
            if (DESTROYED_UPDATER.compareAndSet(this, 0, 1)) {
                this.engineMap.remove(this.ssl);
                SSL.freeSSL(this.ssl);
                this.networkBIO = 0L;
                this.ssl = 0L;
                this.outboundClosed = true;
                this.isInboundDone = true;
            }
            SSL.clearError();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int sslPending() {
        return sslPending0();
    }

    public final synchronized long sslPointer() {
        return this.ssl;
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted touch() {
        this.refCnt.touch();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0252 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:32:0x006f, B:34:0x0075, B:36:0x007b, B:39:0x0082, B:43:0x008a, B:42:0x0088, B:45:0x008c, B:47:0x0094, B:49:0x0098, B:50:0x009c, B:52:0x00a4, B:53:0x00a6, B:55:0x00a8, B:57:0x00ac, B:58:0x00ae, B:60:0x00b0, B:64:0x00c1, B:65:0x00c7, B:67:0x00c9, B:69:0x00d0, B:71:0x00d9, B:73:0x00dd, B:74:0x00e9, B:76:0x00eb, B:77:0x010f, B:78:0x0110, B:80:0x0117, B:81:0x011e, B:176:0x0246, B:178:0x0252, B:180:0x025f, B:181:0x0262, B:183:0x0268, B:185:0x026d, B:186:0x0271, B:184:0x026b, B:135:0x01d9, B:136:0x01de, B:137:0x01e1, B:164:0x0223, B:169:0x0236, B:194:0x0283, B:195:0x028b, B:84:0x0123, B:85:0x012a, B:89:0x0131, B:90:0x0138, B:94:0x013e, B:95:0x0145, B:97:0x0147, B:100:0x0152, B:103:0x015c, B:106:0x0162, B:115:0x0183, B:134:0x01d6, B:174:0x0242, B:163:0x0220, B:168:0x0233, B:189:0x0275, B:192:0x027f, B:193:0x0282, B:109:0x016d), top: B:207:0x006f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0268 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:32:0x006f, B:34:0x0075, B:36:0x007b, B:39:0x0082, B:43:0x008a, B:42:0x0088, B:45:0x008c, B:47:0x0094, B:49:0x0098, B:50:0x009c, B:52:0x00a4, B:53:0x00a6, B:55:0x00a8, B:57:0x00ac, B:58:0x00ae, B:60:0x00b0, B:64:0x00c1, B:65:0x00c7, B:67:0x00c9, B:69:0x00d0, B:71:0x00d9, B:73:0x00dd, B:74:0x00e9, B:76:0x00eb, B:77:0x010f, B:78:0x0110, B:80:0x0117, B:81:0x011e, B:176:0x0246, B:178:0x0252, B:180:0x025f, B:181:0x0262, B:183:0x0268, B:185:0x026d, B:186:0x0271, B:184:0x026b, B:135:0x01d9, B:136:0x01de, B:137:0x01e1, B:164:0x0223, B:169:0x0236, B:194:0x0283, B:195:0x028b, B:84:0x0123, B:85:0x012a, B:89:0x0131, B:90:0x0138, B:94:0x013e, B:95:0x0145, B:97:0x0147, B:100:0x0152, B:103:0x015c, B:106:0x0162, B:115:0x0183, B:134:0x01d6, B:174:0x0242, B:163:0x0220, B:168:0x0233, B:189:0x0275, B:192:0x027f, B:193:0x0282, B:109:0x016d), top: B:207:0x006f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x026b A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:32:0x006f, B:34:0x0075, B:36:0x007b, B:39:0x0082, B:43:0x008a, B:42:0x0088, B:45:0x008c, B:47:0x0094, B:49:0x0098, B:50:0x009c, B:52:0x00a4, B:53:0x00a6, B:55:0x00a8, B:57:0x00ac, B:58:0x00ae, B:60:0x00b0, B:64:0x00c1, B:65:0x00c7, B:67:0x00c9, B:69:0x00d0, B:71:0x00d9, B:73:0x00dd, B:74:0x00e9, B:76:0x00eb, B:77:0x010f, B:78:0x0110, B:80:0x0117, B:81:0x011e, B:176:0x0246, B:178:0x0252, B:180:0x025f, B:181:0x0262, B:183:0x0268, B:185:0x026d, B:186:0x0271, B:184:0x026b, B:135:0x01d9, B:136:0x01de, B:137:0x01e1, B:164:0x0223, B:169:0x0236, B:194:0x0283, B:195:0x028b, B:84:0x0123, B:85:0x012a, B:89:0x0131, B:90:0x0138, B:94:0x013e, B:95:0x0145, B:97:0x0147, B:100:0x0152, B:103:0x015c, B:106:0x0162, B:115:0x0183, B:134:0x01d6, B:174:0x0242, B:163:0x0220, B:168:0x0233, B:189:0x0275, B:192:0x027f, B:193:0x0282, B:109:0x016d), top: B:207:0x006f, inners: #2 }] */
    public final SSLEngineResult unwrap(ByteBuffer[] byteBufferArr, int i3, int i10, ByteBuffer[] byteBufferArr2, int i11, int i12) throws SSLException {
        int i13;
        int i14;
        int i15;
        int iMin;
        int iMin2;
        ByteBuf byteBufWriteEncryptedData;
        SSLEngineResult.Status status;
        SSLEngineResult sSLEngineResultSslReadErrorResult;
        int i16 = i3;
        int i17 = i11;
        if (byteBufferArr == null) {
            throw new NullPointerException("srcs");
        }
        if (i16 >= byteBufferArr.length || (i13 = i16 + i10) > byteBufferArr.length) {
            throw new IndexOutOfBoundsException(o.p(d.l(i16, i10, "offset: ", ", length: ", " (expected: offset <= offset + length <= srcs.length ("), byteBufferArr.length, "))"));
        }
        if (byteBufferArr2 == null) {
            throw new IllegalArgumentException("dsts is null");
        }
        if (i17 >= byteBufferArr2.length || (i14 = i17 + i12) > byteBufferArr2.length) {
            throw new IndexOutOfBoundsException(o.p(d.l(i17, i12, "offset: ", ", length: ", " (expected: offset <= offset + length <= dsts.length ("), byteBufferArr2.length, "))"));
        }
        long jRemaining = 0;
        for (int i18 = i17; i18 < i14; i18++) {
            ByteBuffer byteBuffer = byteBufferArr2[i18];
            if (byteBuffer == null) {
                throw new IllegalArgumentException(d1.m(i18, "dsts[", "] is null"));
            }
            if (byteBuffer.isReadOnly()) {
                throw new ReadOnlyBufferException();
            }
            jRemaining += (long) byteBuffer.remaining();
        }
        long jRemaining2 = 0;
        for (int i19 = i16; i19 < i13; i19++) {
            ByteBuffer byteBuffer2 = byteBufferArr[i19];
            if (byteBuffer2 == null) {
                throw new IllegalArgumentException(d1.m(i19, "srcs[", "] is null"));
            }
            jRemaining2 += (long) byteBuffer2.remaining();
        }
        synchronized (this) {
            try {
                if (isInboundDone()) {
                    return (isOutboundDone() || isDestroyed()) ? CLOSED_NOT_HANDSHAKING : NEED_WRAP_CLOSED;
                }
                SSLEngineResult.HandshakeStatus handshakeStatusHandshake = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
                HandshakeState handshakeState = this.handshakeState;
                if (handshakeState != HandshakeState.FINISHED) {
                    if (handshakeState != HandshakeState.STARTED_EXPLICITLY) {
                        this.handshakeState = HandshakeState.STARTED_IMPLICITLY;
                    }
                    handshakeStatusHandshake = handshake();
                    if (handshakeStatusHandshake == SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                        return NEED_WRAP_OK;
                    }
                    if (this.isInboundDone) {
                        return NEED_WRAP_CLOSED;
                    }
                }
                int iSslPending0 = sslPending0();
                if (this.jdkCompatibilityMode) {
                    if (jRemaining2 < 5) {
                        return newResultMayFinishHandshake(SSLEngineResult.Status.BUFFER_UNDERFLOW, handshakeStatusHandshake, 0, 0);
                    }
                    int encryptedPacketLength = SslUtils.getEncryptedPacketLength(byteBufferArr, i3);
                    if (encryptedPacketLength == -2) {
                        throw new NotSslRecordException("not an SSL/TLS record");
                    }
                    int i20 = encryptedPacketLength - 5;
                    if (i20 > jRemaining) {
                        if (i20 <= MAX_RECORD_SIZE) {
                            this.session.tryExpandApplicationBufferSize(i20);
                            return newResultMayFinishHandshake(SSLEngineResult.Status.BUFFER_OVERFLOW, handshakeStatusHandshake, 0, 0);
                        }
                        throw new SSLException("Illegal packet length: " + i20 + " > " + this.session.getApplicationBufferSize());
                    }
                    if (jRemaining2 < encryptedPacketLength) {
                        return newResultMayFinishHandshake(SSLEngineResult.Status.BUFFER_UNDERFLOW, handshakeStatusHandshake, 0, 0);
                    }
                    iMin = encryptedPacketLength;
                    i15 = 0;
                } else {
                    if (jRemaining2 == 0 && iSslPending0 <= 0) {
                        return newResultMayFinishHandshake(SSLEngineResult.Status.BUFFER_UNDERFLOW, handshakeStatusHandshake, 0, 0);
                    }
                    if (jRemaining == 0) {
                        return newResultMayFinishHandshake(SSLEngineResult.Status.BUFFER_OVERFLOW, handshakeStatusHandshake, 0, 0);
                    }
                    i15 = 0;
                    iMin = (int) Math.min(2147483647L, jRemaining2);
                }
                int i21 = iMin;
                int i22 = i15;
                while (true) {
                    try {
                        ByteBuffer byteBuffer3 = byteBufferArr[i16];
                        int iRemaining = byteBuffer3.remaining();
                        if (iRemaining != 0) {
                            iMin2 = Math.min(i21, iRemaining);
                            byteBufWriteEncryptedData = writeEncryptedData(byteBuffer3, iMin2);
                        } else if (iSslPending0 <= 0) {
                            i16++;
                            if (i16 >= i13) {
                                SSL.bioClearByteBuffer(this.networkBIO);
                                rejectRemoteInitiatedRenegotiation();
                                if (!this.receivedShutdown && (SSL.getShutdown(this.ssl) & SSL.SSL_RECEIVED_SHUTDOWN) == SSL.SSL_RECEIVED_SHUTDOWN) {
                                    closeAll();
                                }
                                if (isInboundDone()) {
                                    status = SSLEngineResult.Status.CLOSED;
                                } else {
                                    status = SSLEngineResult.Status.OK;
                                }
                                return newResultMayFinishHandshake(status, handshakeStatusHandshake, i22, i15);
                            }
                        } else {
                            iMin2 = SSL.bioLengthByteBuffer(this.networkBIO);
                            byteBufWriteEncryptedData = null;
                        }
                        while (true) {
                            try {
                                ByteBuffer byteBuffer4 = byteBufferArr2[i17];
                                if (byteBuffer4.hasRemaining()) {
                                    int i23 = i16;
                                    int plaintextData = readPlaintextData(byteBuffer4);
                                    int i24 = i22;
                                    int i25 = i21;
                                    int iBioLengthByteBuffer = iMin2 - SSL.bioLengthByteBuffer(this.networkBIO);
                                    int i26 = i24 + iBioLengthByteBuffer;
                                    int i27 = i25 - iBioLengthByteBuffer;
                                    iMin2 -= iBioLengthByteBuffer;
                                    byteBuffer3.position(byteBuffer3.position() + iBioLengthByteBuffer);
                                    if (plaintextData > 0) {
                                        i15 += plaintextData;
                                        if (byteBuffer4.hasRemaining()) {
                                            if (i27 != 0) {
                                                if (this.jdkCompatibilityMode) {
                                                }
                                            }
                                            if (byteBufWriteEncryptedData != null) {
                                                byteBufWriteEncryptedData.release();
                                            }
                                            i22 = i26;
                                        } else {
                                            iSslPending0 = sslPending0();
                                            i17++;
                                            if (i17 >= i14) {
                                                sSLEngineResultSslReadErrorResult = iSslPending0 > 0 ? newResult(SSLEngineResult.Status.BUFFER_OVERFLOW, handshakeStatusHandshake, i26, i15) : newResultMayFinishHandshake(isInboundDone() ? SSLEngineResult.Status.CLOSED : SSLEngineResult.Status.OK, handshakeStatusHandshake, i26, i15);
                                                if (byteBufWriteEncryptedData != null) {
                                                    byteBufWriteEncryptedData.release();
                                                }
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                                rejectRemoteInitiatedRenegotiation();
                                                return sSLEngineResultSslReadErrorResult;
                                            }
                                        }
                                        i16 = i23;
                                        i22 = i26;
                                        i21 = i27;
                                    } else {
                                        int error = SSL.getError(this.ssl, plaintextData);
                                        if (error != SSL.SSL_ERROR_WANT_READ && error != SSL.SSL_ERROR_WANT_WRITE) {
                                            if (error == SSL.SSL_ERROR_ZERO_RETURN) {
                                                if (!this.receivedShutdown) {
                                                    closeAll();
                                                }
                                                sSLEngineResultSslReadErrorResult = newResultMayFinishHandshake(isInboundDone() ? SSLEngineResult.Status.CLOSED : SSLEngineResult.Status.OK, handshakeStatusHandshake, i26, i15);
                                                if (byteBufWriteEncryptedData != null) {
                                                    byteBufWriteEncryptedData.release();
                                                }
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                            } else {
                                                sSLEngineResultSslReadErrorResult = sslReadErrorResult(SSL.getLastErrorNumber(), i26, i15);
                                                if (byteBufWriteEncryptedData != null) {
                                                    byteBufWriteEncryptedData.release();
                                                }
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                            }
                                            rejectRemoteInitiatedRenegotiation();
                                            return sSLEngineResultSslReadErrorResult;
                                        }
                                        i16 = i23 + 1;
                                        if (i16 >= i13) {
                                            if (byteBufWriteEncryptedData != null) {
                                                byteBufWriteEncryptedData.release();
                                            }
                                            i22 = i26;
                                        } else {
                                            if (byteBufWriteEncryptedData != null) {
                                                byteBufWriteEncryptedData.release();
                                            }
                                            i22 = i26;
                                            i21 = i27;
                                        }
                                    }
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    rejectRemoteInitiatedRenegotiation();
                                    if (!this.receivedShutdown) {
                                        closeAll();
                                    }
                                    if (isInboundDone()) {
                                        status = SSLEngineResult.Status.CLOSED;
                                    } else {
                                        status = SSLEngineResult.Status.OK;
                                    }
                                    return newResultMayFinishHandshake(status, handshakeStatusHandshake, i22, i15);
                                }
                                i17++;
                                if (i17 >= i14) {
                                    if (byteBufWriteEncryptedData != null) {
                                        byteBufWriteEncryptedData.release();
                                    }
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    rejectRemoteInitiatedRenegotiation();
                                    if (!this.receivedShutdown) {
                                        closeAll();
                                    }
                                    if (isInboundDone()) {
                                        status = SSLEngineResult.Status.CLOSED;
                                    } else {
                                        status = SSLEngineResult.Status.OK;
                                    }
                                    return newResultMayFinishHandshake(status, handshakeStatusHandshake, i22, i15);
                                }
                            } catch (Throwable th) {
                                if (byteBufWriteEncryptedData != null) {
                                    byteBufWriteEncryptedData.release();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        SSL.bioClearByteBuffer(this.networkBIO);
                        rejectRemoteInitiatedRenegotiation();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:229:0x03c3 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:11:0x0013, B:13:0x0019, B:15:0x001f, B:18:0x0026, B:22:0x002f, B:21:0x002d, B:36:0x0082, B:38:0x0089, B:39:0x008d, B:41:0x009e, B:40:0x0092, B:52:0x00c9, B:48:0x00b2, B:50:0x00b9, B:51:0x00be, B:57:0x00da, B:59:0x00e1, B:60:0x00e5, B:62:0x00f6, B:61:0x00ea, B:80:0x0136, B:227:0x03bc, B:229:0x03c3, B:231:0x03da, B:230:0x03d2, B:76:0x011f, B:78:0x0126, B:95:0x0173, B:79:0x012b, B:92:0x0168, B:94:0x016f, B:96:0x0179, B:104:0x0194, B:106:0x019b, B:107:0x01a0, B:113:0x01ba, B:115:0x01c1, B:116:0x01c7, B:141:0x022e, B:143:0x0235, B:160:0x0288, B:144:0x023a, B:175:0x02c2, B:177:0x02c9, B:178:0x02cf, B:193:0x0315, B:195:0x031c, B:196:0x0322, B:199:0x0335, B:201:0x033c, B:202:0x0342, B:207:0x0359, B:209:0x0360, B:210:0x0366, B:215:0x037d, B:217:0x0384, B:218:0x038a, B:157:0x027d, B:159:0x0284, B:161:0x028e, B:223:0x03a2, B:225:0x03a9, B:226:0x03af), top: B:244:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x03d2 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:11:0x0013, B:13:0x0019, B:15:0x001f, B:18:0x0026, B:22:0x002f, B:21:0x002d, B:36:0x0082, B:38:0x0089, B:39:0x008d, B:41:0x009e, B:40:0x0092, B:52:0x00c9, B:48:0x00b2, B:50:0x00b9, B:51:0x00be, B:57:0x00da, B:59:0x00e1, B:60:0x00e5, B:62:0x00f6, B:61:0x00ea, B:80:0x0136, B:227:0x03bc, B:229:0x03c3, B:231:0x03da, B:230:0x03d2, B:76:0x011f, B:78:0x0126, B:95:0x0173, B:79:0x012b, B:92:0x0168, B:94:0x016f, B:96:0x0179, B:104:0x0194, B:106:0x019b, B:107:0x01a0, B:113:0x01ba, B:115:0x01c1, B:116:0x01c7, B:141:0x022e, B:143:0x0235, B:160:0x0288, B:144:0x023a, B:175:0x02c2, B:177:0x02c9, B:178:0x02cf, B:193:0x0315, B:195:0x031c, B:196:0x0322, B:199:0x0335, B:201:0x033c, B:202:0x0342, B:207:0x0359, B:209:0x0360, B:210:0x0366, B:215:0x037d, B:217:0x0384, B:218:0x038a, B:157:0x027d, B:159:0x0284, B:161:0x028e, B:223:0x03a2, B:225:0x03a9, B:226:0x03af), top: B:244:0x0013 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // javax.net.ssl.SSLEngine
    public final SSLEngineResult wrap(ByteBuffer[] byteBufferArr, int i3, int i10, ByteBuffer byteBuffer) throws SSLException {
        int i11;
        Throwable th;
        int iBioFlushByteBuffer;
        SSLEngineResult sSLEngineResultNewResultMayFinishHandshake;
        int iPosition;
        int iWritePlaintextData;
        int iBioLengthByteBuffer;
        SSLEngineResult sSLEngineResultNewResult;
        int iPosition2;
        int iBioLengthByteBuffer2;
        int iPosition3;
        int iPosition4;
        if (byteBufferArr == null) {
            throw new IllegalArgumentException("srcs is null");
        }
        if (byteBuffer == null) {
            throw new IllegalArgumentException("dst is null");
        }
        if (i3 >= byteBufferArr.length || (i11 = i3 + i10) > byteBufferArr.length) {
            throw new IndexOutOfBoundsException(o.p(d.l(i3, i10, "offset: ", ", length: ", " (expected: offset <= offset + length <= srcs.length ("), byteBufferArr.length, "))"));
        }
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        synchronized (this) {
            try {
                if (isOutboundDone()) {
                    return (isInboundDone() || isDestroyed()) ? CLOSED_NOT_HANDSHAKING : NEED_UNWRAP_CLOSED;
                }
                ?? r13 = 0;
                int i12 = 0;
                ?? r3 = 0;
                ByteBuf byteBuf = null;
                try {
                    if (byteBuffer.isDirect()) {
                        SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(byteBuffer) + ((long) byteBuffer.position()), byteBuffer.remaining(), true);
                    } else {
                        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(byteBuffer.remaining());
                        SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(byteBufDirectBuffer), byteBufDirectBuffer.writableBytes(), true);
                        byteBuf = byteBufDirectBuffer;
                    }
                    int iBioLengthByteBuffer3 = SSL.bioLengthByteBuffer(this.networkBIO);
                    try {
                        try {
                            if (this.outboundClosed) {
                                iBioLengthByteBuffer = SSL.bioFlushByteBuffer(this.networkBIO);
                                if (iBioLengthByteBuffer <= 0) {
                                    sSLEngineResultNewResult = newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, 0);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBuf == null) {
                                        iPosition2 = byteBuffer.position();
                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                    } else {
                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioLengthByteBuffer));
                                        byteBuf.release();
                                    }
                                } else {
                                    if (doSSLShutdown()) {
                                        iBioLengthByteBuffer2 = iBioLengthByteBuffer3 - SSL.bioLengthByteBuffer(this.networkBIO);
                                        sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, iBioLengthByteBuffer2);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBuf == null) {
                                            iPosition3 = byteBuffer.position();
                                            byteBuffer.position(iPosition3 + iBioLengthByteBuffer2);
                                            return sSLEngineResultNewResultMayFinishHandshake;
                                        }
                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioLengthByteBuffer2));
                                        byteBuf.release();
                                        return sSLEngineResultNewResultMayFinishHandshake;
                                    }
                                    sSLEngineResultNewResult = newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, iBioLengthByteBuffer);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBuf == null) {
                                        iPosition2 = byteBuffer.position();
                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                    } else {
                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioLengthByteBuffer));
                                        byteBuf.release();
                                    }
                                }
                                return sSLEngineResultNewResult;
                            }
                            SSLEngineResult.HandshakeStatus handshakeStatus = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
                            HandshakeState handshakeState = this.handshakeState;
                            try {
                                if (handshakeState != HandshakeState.FINISHED) {
                                    if (handshakeState != HandshakeState.STARTED_EXPLICITLY) {
                                        this.handshakeState = HandshakeState.STARTED_IMPLICITLY;
                                    }
                                    int iBioFlushByteBuffer2 = SSL.bioFlushByteBuffer(this.networkBIO);
                                    if (iBioFlushByteBuffer2 > 0) {
                                        try {
                                            if (this.handshakeException != null) {
                                                sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, iBioFlushByteBuffer2);
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                                if (byteBuf == null) {
                                                    iPosition4 = byteBuffer.position();
                                                    byteBuffer.position(iPosition4 + iBioFlushByteBuffer2);
                                                } else {
                                                    byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer2));
                                                    byteBuf.release();
                                                }
                                            }
                                            return sSLEngineResultNewResultMayFinishHandshake;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r13 = iBioFlushByteBuffer2;
                                            r3 = byteBuf;
                                            SSL.bioClearByteBuffer(this.networkBIO);
                                            if (r3 != 0) {
                                                byteBuffer.position(byteBuffer.position() + r13);
                                                throw th;
                                            }
                                            byteBuffer.put(r3.internalNioBuffer(r3.readerIndex(), r13));
                                            r3.release();
                                            throw th;
                                        }
                                    }
                                    SSLEngineResult.HandshakeStatus handshakeStatusHandshake = handshake();
                                    iBioFlushByteBuffer2 = iBioLengthByteBuffer3 - SSL.bioLengthByteBuffer(this.networkBIO);
                                    if (iBioFlushByteBuffer2 > 0) {
                                        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.FINISHED;
                                        if (handshakeStatusHandshake != handshakeStatus2) {
                                            handshakeStatus2 = iBioFlushByteBuffer2 == iBioLengthByteBuffer3 ? SSLEngineResult.HandshakeStatus.NEED_WRAP : getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                                        }
                                        sSLEngineResultNewResultMayFinishHandshake = newResult(mayFinishHandshake(handshakeStatus2), 0, iBioFlushByteBuffer2);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBuf == null) {
                                            iPosition4 = byteBuffer.position();
                                            byteBuffer.position(iPosition4 + iBioFlushByteBuffer2);
                                        } else {
                                            byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer2));
                                            byteBuf.release();
                                        }
                                    } else {
                                        if (handshakeStatusHandshake == SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
                                            sSLEngineResultNewResultMayFinishHandshake = isOutboundDone() ? NEED_UNWRAP_CLOSED : NEED_UNWRAP_OK;
                                            SSL.bioClearByteBuffer(this.networkBIO);
                                            if (byteBuf == null) {
                                                iPosition4 = byteBuffer.position();
                                                byteBuffer.position(iPosition4 + iBioFlushByteBuffer2);
                                            } else {
                                                byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer2));
                                            }
                                        } else {
                                            if (this.outboundClosed) {
                                                iBioLengthByteBuffer = SSL.bioFlushByteBuffer(this.networkBIO);
                                                sSLEngineResultNewResult = newResultMayFinishHandshake(handshakeStatusHandshake, 0, iBioLengthByteBuffer);
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                                if (byteBuf == null) {
                                                    iPosition2 = byteBuffer.position();
                                                    byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                    return sSLEngineResultNewResult;
                                                }
                                                byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioLengthByteBuffer));
                                                byteBuf.release();
                                                return sSLEngineResultNewResult;
                                            }
                                            iBioFlushByteBuffer = iBioFlushByteBuffer2;
                                            handshakeStatus = handshakeStatusHandshake;
                                        }
                                        byteBuf.release();
                                    }
                                    return sSLEngineResultNewResultMayFinishHandshake;
                                }
                                iBioFlushByteBuffer = 0;
                                if (this.jdkCompatibilityMode) {
                                    int iRemaining = 0;
                                    for (int i13 = i3; i13 < i11; i13++) {
                                        ByteBuffer byteBuffer2 = byteBufferArr[i13];
                                        if (byteBuffer2 == null) {
                                            throw new IllegalArgumentException("srcs[" + i13 + "] is null");
                                        }
                                        int i14 = MAX_PLAINTEXT_LENGTH;
                                        if (iRemaining != i14 && ((iRemaining = iRemaining + byteBuffer2.remaining()) > i14 || iRemaining < 0)) {
                                            iRemaining = i14;
                                        }
                                    }
                                    if (!isBytesAvailableEnoughForWrap(byteBuffer.remaining(), iRemaining, 1)) {
                                        sSLEngineResultNewResultMayFinishHandshake = new SSLEngineResult(SSLEngineResult.Status.BUFFER_OVERFLOW, getHandshakeStatus(), 0, 0);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBuf == null) {
                                            iPosition = byteBuffer.position();
                                            byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                        } else {
                                            byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer));
                                            byteBuf.release();
                                        }
                                    }
                                    return sSLEngineResultNewResultMayFinishHandshake;
                                }
                                iBioFlushByteBuffer = SSL.bioFlushByteBuffer(this.networkBIO);
                                while (true) {
                                    if (i3 >= i11) {
                                        sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(handshakeStatus, i12, iBioFlushByteBuffer);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBuf == null) {
                                            iPosition = byteBuffer.position();
                                            byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                        } else {
                                            byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer));
                                            byteBuf.release();
                                        }
                                    } else {
                                        ByteBuffer byteBuffer3 = byteBufferArr[i3];
                                        int iRemaining2 = byteBuffer3.remaining();
                                        if (iRemaining2 != 0) {
                                            if (this.jdkCompatibilityMode) {
                                                iWritePlaintextData = writePlaintextData(byteBuffer3, Math.min(iRemaining2, MAX_PLAINTEXT_LENGTH - i12));
                                            } else {
                                                int iRemaining3 = (byteBuffer.remaining() - iBioFlushByteBuffer) - this.maxWrapOverhead;
                                                if (iRemaining3 <= 0) {
                                                    sSLEngineResultNewResultMayFinishHandshake = new SSLEngineResult(SSLEngineResult.Status.BUFFER_OVERFLOW, getHandshakeStatus(), i12, iBioFlushByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBuf == null) {
                                                        iPosition = byteBuffer.position();
                                                        byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer));
                                                        byteBuf.release();
                                                    }
                                                } else {
                                                    iWritePlaintextData = writePlaintextData(byteBuffer3, Math.min(iRemaining2, iRemaining3));
                                                }
                                            }
                                            if (iWritePlaintextData > 0) {
                                                i12 += iWritePlaintextData;
                                                int iBioLengthByteBuffer4 = SSL.bioLengthByteBuffer(this.networkBIO);
                                                iBioLengthByteBuffer2 = (iBioLengthByteBuffer3 - iBioLengthByteBuffer4) + iBioFlushByteBuffer;
                                                if (!this.jdkCompatibilityMode && iBioLengthByteBuffer2 != byteBuffer.remaining()) {
                                                    iBioFlushByteBuffer = iBioLengthByteBuffer2;
                                                    iBioLengthByteBuffer3 = iBioLengthByteBuffer4;
                                                }
                                                sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(handshakeStatus, i12, iBioLengthByteBuffer2);
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                                if (byteBuf == null) {
                                                    iPosition3 = byteBuffer.position();
                                                    byteBuffer.position(iPosition3 + iBioLengthByteBuffer2);
                                                } else {
                                                    byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioLengthByteBuffer2));
                                                }
                                            } else {
                                                int error = SSL.getError(this.ssl, iWritePlaintextData);
                                                if (error == SSL.SSL_ERROR_ZERO_RETURN) {
                                                    if (!this.receivedShutdown) {
                                                        closeAll();
                                                        iBioLengthByteBuffer = (iBioLengthByteBuffer3 - SSL.bioLengthByteBuffer(this.networkBIO)) + iBioFlushByteBuffer;
                                                        SSLEngineResult.HandshakeStatus handshakeStatus3 = SSLEngineResult.HandshakeStatus.FINISHED;
                                                        if (handshakeStatus != handshakeStatus3) {
                                                            handshakeStatus3 = iBioLengthByteBuffer == byteBuffer.remaining() ? SSLEngineResult.HandshakeStatus.NEED_WRAP : getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                                                        }
                                                        sSLEngineResultNewResult = newResult(mayFinishHandshake(handshakeStatus3), i12, iBioLengthByteBuffer);
                                                        SSL.bioClearByteBuffer(this.networkBIO);
                                                        if (byteBuf == null) {
                                                            iPosition2 = byteBuffer.position();
                                                            byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                            return sSLEngineResultNewResult;
                                                        }
                                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioLengthByteBuffer));
                                                        byteBuf.release();
                                                        return sSLEngineResultNewResult;
                                                    }
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, i12, iBioFlushByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBuf == null) {
                                                        iPosition = byteBuffer.position();
                                                        byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer));
                                                    }
                                                } else if (error == SSL.SSL_ERROR_WANT_READ) {
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult.HandshakeStatus.NEED_UNWRAP, i12, iBioFlushByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBuf == null) {
                                                        iPosition = byteBuffer.position();
                                                        byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer));
                                                    }
                                                } else {
                                                    if (error != SSL.SSL_ERROR_WANT_WRITE) {
                                                        throw shutdownWithError("SSL_write");
                                                    }
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult.Status.BUFFER_OVERFLOW, handshakeStatus, i12, iBioFlushByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBuf == null) {
                                                        iPosition = byteBuffer.position();
                                                        byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), iBioFlushByteBuffer));
                                                    }
                                                }
                                            }
                                            byteBuf.release();
                                        }
                                        i3++;
                                    }
                                    return sSLEngineResultNewResultMayFinishHandshake;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r13 = iBioFlushByteBuffer;
                                r3 = byteBuf;
                                SSL.bioClearByteBuffer(this.networkBIO);
                                if (r3 != 0) {
                                    byteBuffer.position(byteBuffer.position() + r13);
                                    throw th;
                                }
                                byteBuffer.put(r3.internalNioBuffer(r3.readerIndex(), r13));
                                r3.release();
                                throw th;
                            }
                        } catch (Throwable th4) {
                            r13 = byteBufferArr;
                            th = th4;
                            r3 = byteBuf;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r13 = iBioLengthByteBuffer3;
                        r3 = byteBuf;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    private SSLEngineResult.HandshakeStatus getHandshakeStatus(int i3) {
        return needPendingStatus() ? pendingStatus(i3) : SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    private SSLEngineResult newResult(SSLEngineResult.Status status, SSLEngineResult.HandshakeStatus handshakeStatus, int i3, int i10) {
        if (!isOutboundDone()) {
            return new SSLEngineResult(status, handshakeStatus, i3, i10);
        }
        if (isInboundDone()) {
            handshakeStatus = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
            shutdown();
        }
        return new SSLEngineResult(SSLEngineResult.Status.CLOSED, handshakeStatus, i3, i10);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.Status status, SSLEngineResult.HandshakeStatus handshakeStatus, int i3, int i10) throws SSLException {
        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.FINISHED;
        if (handshakeStatus != handshakeStatus2) {
            handshakeStatus2 = getHandshakeStatus();
        }
        return newResult(status, mayFinishHandshake(handshakeStatus2), i3, i10);
    }

    @Override // io.netty.util.ReferenceCounted
    public final boolean release(int i3) {
        return this.refCnt.release(i3);
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted retain(int i3) {
        this.refCnt.retain(i3);
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted touch(Object obj) {
        this.refCnt.touch(obj);
        return this;
    }

    private SSLException shutdownWithError(String str, String str2) {
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} failed: OpenSSL error: {}", str, str2);
        }
        shutdown();
        if (this.handshakeState == HandshakeState.FINISHED) {
            return new SSLException(str2);
        }
        return new SSLHandshakeException(str2);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class OpenSslSession implements SSLSession {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private volatile int applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
        private String cipher;
        private long creationTime;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private byte[] f32671id;
        private Certificate[] peerCerts;
        private String protocol;
        private final OpenSslSessionContext sessionContext;
        private Map<String, Object> values;
        private X509Certificate[] x509PeerCerts;

        public OpenSslSession(OpenSslSessionContext openSslSessionContext) {
            this.sessionContext = openSslSessionContext;
        }

        private void initCerts(byte[][] bArr, int i3) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                int i11 = i3 + i10;
                this.peerCerts[i11] = new OpenSslX509Certificate(bArr[i10]);
                this.x509PeerCerts[i11] = new OpenSslJavaxX509Certificate(bArr[i10]);
            }
        }

        private void initPeerCerts() {
            byte[][] peerCertChain = SSL.getPeerCertChain(ReferenceCountedOpenSslEngine.this.ssl);
            if (ReferenceCountedOpenSslEngine.this.clientMode) {
                if (ReferenceCountedOpenSslEngine.isEmpty(peerCertChain)) {
                    this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                    this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
                    return;
                } else {
                    this.peerCerts = new Certificate[peerCertChain.length];
                    this.x509PeerCerts = new X509Certificate[peerCertChain.length];
                    initCerts(peerCertChain, 0);
                    return;
                }
            }
            byte[] peerCertificate = SSL.getPeerCertificate(ReferenceCountedOpenSslEngine.this.ssl);
            if (ReferenceCountedOpenSslEngine.isEmpty(peerCertificate)) {
                this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
            } else {
                if (ReferenceCountedOpenSslEngine.isEmpty(peerCertChain)) {
                    this.peerCerts = new Certificate[]{new OpenSslX509Certificate(peerCertificate)};
                    this.x509PeerCerts = new X509Certificate[]{new OpenSslJavaxX509Certificate(peerCertificate)};
                    return;
                }
                Certificate[] certificateArr = new Certificate[peerCertChain.length + 1];
                this.peerCerts = certificateArr;
                this.x509PeerCerts = new X509Certificate[peerCertChain.length + 1];
                certificateArr[0] = new OpenSslX509Certificate(peerCertificate);
                this.x509PeerCerts[0] = new OpenSslJavaxX509Certificate(peerCertificate);
                initCerts(peerCertChain, 1);
            }
        }

        private void notifyUnbound(Object obj, String str) {
            if (obj instanceof SSLSessionBindingListener) {
                ((SSLSessionBindingListener) obj).valueUnbound(new SSLSessionBindingEvent(this, str));
            }
        }

        private void selectApplicationProtocol() throws SSLException {
            ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior = ReferenceCountedOpenSslEngine.this.apn.selectedListenerFailureBehavior();
            List<String> listProtocols = ReferenceCountedOpenSslEngine.this.apn.protocols();
            int i3 = AnonymousClass2.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ReferenceCountedOpenSslEngine.this.apn.protocol().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    String alpnSelected = SSL.getAlpnSelected(ReferenceCountedOpenSslEngine.this.ssl);
                    if (alpnSelected != null) {
                        ReferenceCountedOpenSslEngine.this.applicationProtocol = selectApplicationProtocol(listProtocols, selectedListenerFailureBehavior, alpnSelected);
                        return;
                    }
                    return;
                }
                if (i3 == 3) {
                    String nextProtoNegotiated = SSL.getNextProtoNegotiated(ReferenceCountedOpenSslEngine.this.ssl);
                    if (nextProtoNegotiated != null) {
                        ReferenceCountedOpenSslEngine.this.applicationProtocol = selectApplicationProtocol(listProtocols, selectedListenerFailureBehavior, nextProtoNegotiated);
                        return;
                    }
                    return;
                }
                if (i3 != 4) {
                    throw new Error();
                }
                String alpnSelected2 = SSL.getAlpnSelected(ReferenceCountedOpenSslEngine.this.ssl);
                if (alpnSelected2 == null) {
                    alpnSelected2 = SSL.getNextProtoNegotiated(ReferenceCountedOpenSslEngine.this.ssl);
                }
                if (alpnSelected2 != null) {
                    ReferenceCountedOpenSslEngine.this.applicationProtocol = selectApplicationProtocol(listProtocols, selectedListenerFailureBehavior, alpnSelected2);
                }
            }
        }

        @Override // javax.net.ssl.SSLSession
        public int getApplicationBufferSize() {
            return this.applicationBufferSize;
        }

        @Override // javax.net.ssl.SSLSession
        public String getCipherSuite() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    String str = this.cipher;
                    return str == null ? ReferenceCountedOpenSslEngine.INVALID_CIPHER : str;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // javax.net.ssl.SSLSession
        public long getCreationTime() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    if (this.creationTime == 0 && !ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                        this.creationTime = SSL.getTime(ReferenceCountedOpenSslEngine.this.ssl) * 1000;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return this.creationTime;
        }

        @Override // javax.net.ssl.SSLSession
        public byte[] getId() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    byte[] bArr = this.f32671id;
                    if (bArr == null) {
                        return EmptyArrays.EMPTY_BYTES;
                    }
                    return (byte[]) bArr.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // javax.net.ssl.SSLSession
        public long getLastAccessedTime() {
            long j = ReferenceCountedOpenSslEngine.this.lastAccessed;
            return j == -1 ? getCreationTime() : j;
        }

        @Override // javax.net.ssl.SSLSession
        public Certificate[] getLocalCertificates() {
            if (ReferenceCountedOpenSslEngine.this.localCerts == null) {
                return null;
            }
            return (Certificate[]) ReferenceCountedOpenSslEngine.this.localCerts.clone();
        }

        @Override // javax.net.ssl.SSLSession
        public Principal getLocalPrincipal() {
            Certificate[] certificateArr = ReferenceCountedOpenSslEngine.this.localCerts;
            if (certificateArr == null || certificateArr.length == 0) {
                return null;
            }
            return ((java.security.cert.X509Certificate) certificateArr[0]).getIssuerX500Principal();
        }

        @Override // javax.net.ssl.SSLSession
        public int getPacketBufferSize() {
            return ReferenceCountedOpenSslEngine.this.maxEncryptedPacketLength();
        }

        @Override // javax.net.ssl.SSLSession
        public X509Certificate[] getPeerCertificateChain() throws SSLPeerUnverifiedException {
            X509Certificate[] x509CertificateArr;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    if (ReferenceCountedOpenSslEngine.isEmpty(this.x509PeerCerts)) {
                        throw new SSLPeerUnverifiedException("peer not verified");
                    }
                    x509CertificateArr = (X509Certificate[]) this.x509PeerCerts.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return x509CertificateArr;
        }

        @Override // javax.net.ssl.SSLSession
        public Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
            Certificate[] certificateArr;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    if (ReferenceCountedOpenSslEngine.isEmpty(this.peerCerts)) {
                        throw new SSLPeerUnverifiedException("peer not verified");
                    }
                    certificateArr = (Certificate[]) this.peerCerts.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return certificateArr;
        }

        @Override // javax.net.ssl.SSLSession
        public String getPeerHost() {
            return ReferenceCountedOpenSslEngine.this.getPeerHost();
        }

        @Override // javax.net.ssl.SSLSession
        public int getPeerPort() {
            return ReferenceCountedOpenSslEngine.this.getPeerPort();
        }

        @Override // javax.net.ssl.SSLSession
        public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
            return ((java.security.cert.X509Certificate) getPeerCertificates()[0]).getSubjectX500Principal();
        }

        @Override // javax.net.ssl.SSLSession
        public String getProtocol() {
            String version;
            String str = this.protocol;
            if (str != null) {
                return str;
            }
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    version = !ReferenceCountedOpenSslEngine.this.isDestroyed() ? SSL.getVersion(ReferenceCountedOpenSslEngine.this.ssl) : "";
                } catch (Throwable th) {
                    throw th;
                }
            }
            return version;
        }

        @Override // javax.net.ssl.SSLSession
        public SSLSessionContext getSessionContext() {
            return this.sessionContext;
        }

        @Override // javax.net.ssl.SSLSession
        public Object getValue(String str) {
            if (str == null) {
                throw new NullPointerException("name");
            }
            Map<String, Object> map = this.values;
            if (map == null) {
                return null;
            }
            return map.get(str);
        }

        @Override // javax.net.ssl.SSLSession
        public String[] getValueNames() {
            Map<String, Object> map = this.values;
            return (map == null || map.isEmpty()) ? EmptyArrays.EMPTY_STRINGS : (String[]) map.keySet().toArray(new String[map.size()]);
        }

        public void handshakeFinished() throws SSLException {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    if (ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                        throw new SSLException("Already closed");
                    }
                    this.f32671id = SSL.getSessionId(ReferenceCountedOpenSslEngine.this.ssl);
                    ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = ReferenceCountedOpenSslEngine.this;
                    this.cipher = referenceCountedOpenSslEngine.toJavaCipherSuite(SSL.getCipherForSSL(referenceCountedOpenSslEngine.ssl));
                    this.protocol = SSL.getVersion(ReferenceCountedOpenSslEngine.this.ssl);
                    initPeerCerts();
                    selectApplicationProtocol();
                    ReferenceCountedOpenSslEngine.this.calculateMaxWrapOverhead();
                    ReferenceCountedOpenSslEngine.this.handshakeState = HandshakeState.FINISHED;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // javax.net.ssl.SSLSession
        public void invalidate() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    if (!ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                        SSL.setTimeout(ReferenceCountedOpenSslEngine.this.ssl, 0L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // javax.net.ssl.SSLSession
        public boolean isValid() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                try {
                    if (ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                        return false;
                    }
                    return System.currentTimeMillis() - (SSL.getTimeout(ReferenceCountedOpenSslEngine.this.ssl) * 1000) < SSL.getTime(ReferenceCountedOpenSslEngine.this.ssl) * 1000;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // javax.net.ssl.SSLSession
        public void putValue(String str, Object obj) {
            if (str == null) {
                throw new NullPointerException("name");
            }
            if (obj == null) {
                throw new NullPointerException(TmpConstant.PROPERTY_VALUE);
            }
            Map map = this.values;
            if (map == null) {
                map = new HashMap(2);
                this.values = map;
            }
            Object objPut = map.put(str, obj);
            if (obj instanceof SSLSessionBindingListener) {
                ((SSLSessionBindingListener) obj).valueBound(new SSLSessionBindingEvent(this, str));
            }
            notifyUnbound(objPut, str);
        }

        @Override // javax.net.ssl.SSLSession
        public void removeValue(String str) {
            if (str == null) {
                throw new NullPointerException("name");
            }
            Map<String, Object> map = this.values;
            if (map == null) {
                return;
            }
            notifyUnbound(map.remove(str), str);
        }

        public void tryExpandApplicationBufferSize(int i3) {
            if (i3 <= ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH || this.applicationBufferSize == ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE) {
                return;
            }
            this.applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
        }

        private String selectApplicationProtocol(List<String> list, ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior, String str) throws SSLException {
            if (selectedListenerFailureBehavior != ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT) {
                int size = list.size();
                if (!list.contains(str)) {
                    if (selectedListenerFailureBehavior == ApplicationProtocolConfig.SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL) {
                        return list.get(size - 1);
                    }
                    throw new SSLException(c.k("unknown protocol ", str));
                }
            }
            return str;
        }
    }

    public final SSLEngineResult unwrap(ByteBuffer[] byteBufferArr, ByteBuffer[] byteBufferArr2) throws SSLException {
        return unwrap(byteBufferArr, 0, byteBufferArr.length, byteBufferArr2, 0, byteBufferArr2.length);
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr, int i3, int i10) throws SSLException {
        SSLEngineResult sSLEngineResultUnwrap;
        try {
            try {
                try {
                    sSLEngineResultUnwrap = unwrap(singleSrcBuffer(byteBuffer), 0, 1, byteBufferArr, i3, i10);
                    resetSingleSrcBuffer();
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    resetSingleSrcBuffer();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return sSLEngineResultUnwrap;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws SSLException {
        SSLEngineResult sSLEngineResultUnwrap;
        try {
            sSLEngineResultUnwrap = unwrap(singleSrcBuffer(byteBuffer), singleDstBuffer(byteBuffer2));
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
        } catch (Throwable th) {
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
            throw th;
        }
        return sSLEngineResultUnwrap;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) throws SSLException {
        SSLEngineResult sSLEngineResultUnwrap;
        try {
            sSLEngineResultUnwrap = unwrap(singleSrcBuffer(byteBuffer), byteBufferArr);
            resetSingleSrcBuffer();
        } catch (Throwable th) {
            resetSingleSrcBuffer();
            throw th;
        }
        return sSLEngineResultUnwrap;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult wrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws SSLException {
        SSLEngineResult sSLEngineResultWrap;
        try {
            sSLEngineResultWrap = wrap(singleSrcBuffer(byteBuffer), byteBuffer2);
            resetSingleSrcBuffer();
        } catch (Throwable th) {
            resetSingleSrcBuffer();
            throw th;
        }
        return sSLEngineResultWrap;
    }
}
