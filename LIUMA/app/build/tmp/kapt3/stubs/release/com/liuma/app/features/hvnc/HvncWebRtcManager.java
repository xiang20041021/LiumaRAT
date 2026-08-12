package com.liuma.app.features.hvnc;

/**
 * HvncWebRtcManager - WebRTC manager với các cải tiến:
 *
 * - Mã hóa control message end-to-end
 * - Challenge-response authentication
 * - Anti-replay protection
 * - Adaptive bitrate dựa trên ICE statistics
 * - Heartbeat monitor 5 giây
 * - Multi-session isolation
 * - Auto-reconnect với exponential backoff
 * - Hardware/Software encoder fallback chain
 */
@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002lmB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001eJ\"\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010\'\u001a\u00020\u0005H\u0007J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020 2\u0006\u0010)\u001a\u00020*H\u0007J\u0012\u0010,\u001a\u00020 2\b\b\u0002\u0010\'\u001a\u00020\u0005H\u0007J\u0012\u0010-\u001a\u00020 2\b\b\u0002\u0010\'\u001a\u00020\u0005H\u0007J\b\u0010.\u001a\u00020 H\u0007J\u0012\u0010/\u001a\u00020 2\b\b\u0002\u0010\'\u001a\u00020\u0005H\u0007J\u0012\u00100\u001a\u00020 2\b\b\u0002\u0010\'\u001a\u00020\u0005H\u0007J\b\u00101\u001a\u00020 H\u0007J\u0010\u00102\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u00104\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0018\u00105\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u00106\u001a\u000207H\u0002J8\u00108\u001a\u00020 2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010A\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010B\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010C\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010D\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0018\u0010E\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010F\u001a\u00020GH\u0002J\u0015\u0010H\u001a\u00020I2\u0006\u0010\'\u001a\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010JJ\u0010\u0010K\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0018\u0010L\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010O\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0018\u0010P\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u0005H\u0002J\u0018\u0010R\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010S\u001a\u00020*H\u0002J\u0018\u0010T\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010S\u001a\u00020*H\u0002J\u0018\u0010U\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010S\u001a\u00020*H\u0007J\u0010\u0010V\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010W\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0018\u0010X\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\fH\u0002J\u0010\u0010[\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010\\\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\b\u0010]\u001a\u00020 H\u0002J\u0010\u0010^\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010_\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0010\u0010`\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u0005H\u0002J\u0018\u0010a\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u0005H\u0002J\u0018\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\b\u0010e\u001a\u0004\u0018\u00010fH\u0002J \u0010g\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u0005H\u0002J\u0018\u0010k\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006n"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncWebRtcManager;", "", "<init>", "()V", "TAG", "", "MIN_BITRATE_BPS", "", "START_BITRATE_BPS", "MAX_BITRATE_BPS", "MAX_PENDING_ICE", "HEARTBEAT_INTERVAL_MS", "", "HEARTBEAT_TIMEOUT_MS", "MAX_RECONNECT_DELAY_MS", "BASE_RECONNECT_DELAY_MS", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "factoryInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "eglBase", "Lorg/webrtc/EglBase;", "factory", "Lorg/webrtc/PeerConnectionFactory;", "sessions", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/liuma/app/features/hvnc/HvncWebRtcManager$SessionData;", "auditLogger", "Lcom/liuma/app/features/hvnc/HvncAuditLogger;", "setAuditLogger", "", "logger", "attach", "display", "Lcom/liuma/app/features/hvnc/HvncDisplayManager;", "injector", "Lcom/liuma/app/features/hvnc/HvncInputInjector;", "sessionId", "handleOffer", "data", "Lorg/json/JSONObject;", "handleRemoteIce", "onDisplayReady", "stopSession", "stopAllSessions", "emitCurrentStatus", "detachPeer", "registerDisconnectListener", "startHeartbeat", "scheduleReconnect", "resetPeerConnection", "onFrameAvailable", "reader", "Landroid/media/ImageReader;", "rgbaToI420", "rgba", "Ljava/nio/ByteBuffer;", "rowStride", "pixelStride", "width", "height", "i420", "Lorg/webrtc/JavaI420Buffer;", "recreateVideoSource", "ensureVideoSource", "releaseVideoSource", "createPeerFromPendingOffer", "createAnswer", "pc", "Lorg/webrtc/PeerConnection;", "createPeerObserver", "Lorg/webrtc/PeerConnection$Observer;", "(Ljava/lang/String;)Lorg/webrtc/PeerConnection$Observer;", "initiateChallengeResponse", "bindControlChannel", "channel", "Lorg/webrtc/DataChannel;", "initializeSecurity", "handleDataChannelMessage", "message", "handleAuthResponse", "json", "handleControlMessage", "injectFallbackControl", "sendDisplayInfo", "configureSender", "adjustBitrate", "bandwidthBps", "BANDWIDTH_CHECK_INTERVAL_MS", "startBandwidthMonitor", "stopBandwidthMonitor", "ensureFactory", "releaseSession", "releasePeerConnectionOnly", "flushPendingIce", "failPeer", "parseIceServers", "", "Lorg/webrtc/PeerConnection$IceServer;", "array", "Lorg/json/JSONArray;", "emitStatus", "active", "", "connectionState", "emitError", "SessionData", "SimpleSdpObserver", "app_release"})
public final class HvncWebRtcManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "HvncWebRtc";
    private static final int MIN_BITRATE_BPS = 300000;
    private static final int START_BITRATE_BPS = 1500000;
    private static final int MAX_BITRATE_BPS = 8000000;
    private static final int MAX_PENDING_ICE = 256;
    private static final long HEARTBEAT_INTERVAL_MS = 5000L;
    private static final long HEARTBEAT_TIMEOUT_MS = 15000L;
    private static final long MAX_RECONNECT_DELAY_MS = 30000L;
    private static final long BASE_RECONNECT_DELAY_MS = 1000L;
    @org.jetbrains.annotations.NotNull()
    private static final android.os.HandlerThread thread = null;
    @org.jetbrains.annotations.NotNull()
    private static final android.os.Handler handler = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.atomic.AtomicBoolean factoryInitialized = null;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.EglBase eglBase;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.PeerConnectionFactory factory;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.liuma.app.features.hvnc.HvncWebRtcManager.SessionData> sessions = null;
    @org.jetbrains.annotations.Nullable()
    private static com.liuma.app.features.hvnc.HvncAuditLogger auditLogger;
    private static final long BANDWIDTH_CHECK_INTERVAL_MS = 3000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.hvnc.HvncWebRtcManager INSTANCE = null;
    
    private HvncWebRtcManager() {
        super();
    }
    
    public final void setAuditLogger(@org.jetbrains.annotations.NotNull()
    com.liuma.app.features.hvnc.HvncAuditLogger logger) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void attach(@org.jetbrains.annotations.NotNull()
    com.liuma.app.features.hvnc.HvncDisplayManager display, @org.jetbrains.annotations.NotNull()
    com.liuma.app.features.hvnc.HvncInputInjector injector, @org.jetbrains.annotations.NotNull()
    java.lang.String sessionId) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void handleOffer(@org.jetbrains.annotations.NotNull()
    org.json.JSONObject data) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void handleRemoteIce(@org.jetbrains.annotations.NotNull()
    org.json.JSONObject data) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void onDisplayReady(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void stopSession(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void stopAllSessions() {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void emitCurrentStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId) {
    }
    
    /**
     * Ngắt peer connection nhưng giữ lại virtual display và session state.
     * Được gọi khi admin frontend disconnect HVNC stream.
     * Không destroy virtual display — chỉ release WebRTC resources.
     */
    @kotlin.jvm.JvmStatic()
    public static final void detachPeer(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId) {
    }
    
    /**
     * Đăng ký listener socket disconnect để tự động dừng tất cả HVNC sessions
     * khi mất kết nối đến server, tránh rò rỉ tài nguyên.
     */
    @kotlin.jvm.JvmStatic()
    public static final void registerDisconnectListener() {
    }
    
    private final void startHeartbeat(java.lang.String sessionId) {
    }
    
    private final void scheduleReconnect(java.lang.String sessionId) {
    }
    
    private final void resetPeerConnection(java.lang.String sessionId) {
    }
    
    private final void onFrameAvailable(java.lang.String sessionId, android.media.ImageReader reader) {
    }
    
    private final void rgbaToI420(java.nio.ByteBuffer rgba, int rowStride, int pixelStride, int width, int height, org.webrtc.JavaI420Buffer i420) {
    }
    
    private final void recreateVideoSource(java.lang.String sessionId) {
    }
    
    private final void ensureVideoSource(java.lang.String sessionId) {
    }
    
    private final void releaseVideoSource(java.lang.String sessionId) {
    }
    
    private final void createPeerFromPendingOffer(java.lang.String sessionId) {
    }
    
    private final void createAnswer(java.lang.String sessionId, org.webrtc.PeerConnection pc) {
    }
    
    private final org.webrtc.PeerConnection.Observer createPeerObserver(java.lang.String sessionId) {
        return null;
    }
    
    private final void initiateChallengeResponse(java.lang.String sessionId) {
    }
    
    private final void bindControlChannel(java.lang.String sessionId, org.webrtc.DataChannel channel) {
    }
    
    private final void initializeSecurity(java.lang.String sessionId) {
    }
    
    /**
     * Xử lý message plaintext JSON từ DataChannel.
     * WebRTC DTLS đã bảo vệ transport layer, không cần mã hóa thêm.
     */
    private final void handleDataChannelMessage(java.lang.String sessionId, java.lang.String message) {
    }
    
    private final void handleAuthResponse(java.lang.String sessionId, org.json.JSONObject json) {
    }
    
    private final void handleControlMessage(java.lang.String sessionId, org.json.JSONObject json) {
    }
    
    /**
     * Public method cho SocketCommandRouter fallback control.
     * Nhận action và payload JSON, chuyển đến handleControlMessage.
     */
    @kotlin.jvm.JvmStatic()
    public static final void injectFallbackControl(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId, @org.jetbrains.annotations.NotNull()
    org.json.JSONObject json) {
    }
    
    private final void sendDisplayInfo(java.lang.String sessionId) {
    }
    
    private final void configureSender(java.lang.String sessionId) {
    }
    
    private final void adjustBitrate(java.lang.String sessionId, long bandwidthBps) {
    }
    
    private final void startBandwidthMonitor(java.lang.String sessionId) {
    }
    
    private final void stopBandwidthMonitor(java.lang.String sessionId) {
    }
    
    private final void ensureFactory() {
    }
    
    private final void releaseSession(java.lang.String sessionId) {
    }
    
    private final void releasePeerConnectionOnly(java.lang.String sessionId) {
    }
    
    private final void flushPendingIce(java.lang.String sessionId) {
    }
    
    private final void failPeer(java.lang.String sessionId, java.lang.String message) {
    }
    
    private final java.util.List<org.webrtc.PeerConnection.IceServer> parseIceServers(org.json.JSONArray array) {
        return null;
    }
    
    private final void emitStatus(java.lang.String sessionId, boolean active, java.lang.String connectionState) {
    }
    
    private final void emitError(java.lang.String sessionId, java.lang.String message) {
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bm\b\u0082\b\u0018\u00002\u00020\u0001B\u0087\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010!\u001a\u00020\u000f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010$\u001a\u00020\u0011\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010&\u001a\u00020\u0016\u0012\b\b\u0002\u0010\'\u001a\u00020\u0016\u00a2\u0006\u0004\b(\u0010)J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010z\u001a\u00020\u000fH\u00c6\u0003J\t\u0010{\u001a\u00020\u0011H\u00c6\u0003J\u000f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u00c6\u0003J\t\u0010}\u001a\u00020\u0016H\u00c6\u0003J\t\u0010~\u001a\u00020\u0018H\u00c6\u0003J\t\u0010\u007f\u001a\u00020\u0018H\u00c6\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0018H\u00c6\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001dH\u00c6\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0011H\u00c6\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010 H\u00c6\u0003J\n\u0010\u0085\u0001\u001a\u00020\u000fH\u00c6\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010#H\u00c6\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0011H\u00c6\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001dH\u00c6\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0016H\u00c6\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0016H\u00c6\u0003J\u008a\u0002\u0010\u008b\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020\u00112\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010&\u001a\u00020\u00162\b\b\u0002\u0010\'\u001a\u00020\u0016H\u00c6\u0001J\u0016\u0010\u008c\u0001\u001a\u00020\u00112\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\u000b\u0010\u008e\u0001\u001a\u00020\u0018H\u00d6\u0081\u0004J\u000b\u0010\u008f\u0001\u001a\u00020\u000fH\u00d6\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001a\u0010\u0019\u001a\u00020\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bV\u0010S\"\u0004\bW\u0010UR\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bX\u0010O\"\u0004\bY\u0010QR\u001a\u0010\u001b\u001a\u00020\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010S\"\u0004\b[\u0010UR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001a\u0010\u001e\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b`\u0010G\"\u0004\ba\u0010IR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001a\u0010!\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bf\u0010C\"\u0004\bg\u0010ER\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001a\u0010$\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bl\u0010G\"\u0004\bm\u0010IR\u001c\u0010%\u001a\u0004\u0018\u00010\u001dX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bn\u0010]\"\u0004\bo\u0010_R\u001a\u0010&\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bp\u0010O\"\u0004\bq\u0010QR\u001a\u0010\'\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\br\u0010O\"\u0004\bs\u0010Q\u00a8\u0006\u0090\u0001"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncWebRtcManager$SessionData;", "", "peerConnection", "Lorg/webrtc/PeerConnection;", "videoSource", "Lorg/webrtc/VideoSource;", "videoTrack", "Lorg/webrtc/VideoTrack;", "controlChannel", "Lorg/webrtc/DataChannel;", "displayManager", "Lcom/liuma/app/features/hvnc/HvncDisplayManager;", "inputInjector", "Lcom/liuma/app/features/hvnc/HvncInputInjector;", "sessionId", "", "remoteDescriptionSet", "", "pendingIce", "", "Lorg/webrtc/IceCandidate;", "lastFrameTimeNs", "", "targetFps", "", "currentBitrate", "lastHeartbeatReceived", "reconnectAttempts", "reconnectRunnable", "Ljava/lang/Runnable;", "securityInitialized", "challengeData", "", "connectionState", "pendingOffer", "Lorg/json/JSONObject;", "authVerified", "bandwidthMonitorRunnable", "lastBytesSent", "lastBandwidthCheckTime", "<init>", "(Lorg/webrtc/PeerConnection;Lorg/webrtc/VideoSource;Lorg/webrtc/VideoTrack;Lorg/webrtc/DataChannel;Lcom/liuma/app/features/hvnc/HvncDisplayManager;Lcom/liuma/app/features/hvnc/HvncInputInjector;Ljava/lang/String;ZLjava/util/List;JIIJILjava/lang/Runnable;Z[BLjava/lang/String;Lorg/json/JSONObject;ZLjava/lang/Runnable;JJ)V", "getPeerConnection", "()Lorg/webrtc/PeerConnection;", "setPeerConnection", "(Lorg/webrtc/PeerConnection;)V", "getVideoSource", "()Lorg/webrtc/VideoSource;", "setVideoSource", "(Lorg/webrtc/VideoSource;)V", "getVideoTrack", "()Lorg/webrtc/VideoTrack;", "setVideoTrack", "(Lorg/webrtc/VideoTrack;)V", "getControlChannel", "()Lorg/webrtc/DataChannel;", "setControlChannel", "(Lorg/webrtc/DataChannel;)V", "getDisplayManager", "()Lcom/liuma/app/features/hvnc/HvncDisplayManager;", "setDisplayManager", "(Lcom/liuma/app/features/hvnc/HvncDisplayManager;)V", "getInputInjector", "()Lcom/liuma/app/features/hvnc/HvncInputInjector;", "setInputInjector", "(Lcom/liuma/app/features/hvnc/HvncInputInjector;)V", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "getRemoteDescriptionSet", "()Z", "setRemoteDescriptionSet", "(Z)V", "getPendingIce", "()Ljava/util/List;", "setPendingIce", "(Ljava/util/List;)V", "getLastFrameTimeNs", "()J", "setLastFrameTimeNs", "(J)V", "getTargetFps", "()I", "setTargetFps", "(I)V", "getCurrentBitrate", "setCurrentBitrate", "getLastHeartbeatReceived", "setLastHeartbeatReceived", "getReconnectAttempts", "setReconnectAttempts", "getReconnectRunnable", "()Ljava/lang/Runnable;", "setReconnectRunnable", "(Ljava/lang/Runnable;)V", "getSecurityInitialized", "setSecurityInitialized", "getChallengeData", "()[B", "setChallengeData", "([B)V", "getConnectionState", "setConnectionState", "getPendingOffer", "()Lorg/json/JSONObject;", "setPendingOffer", "(Lorg/json/JSONObject;)V", "getAuthVerified", "setAuthVerified", "getBandwidthMonitorRunnable", "setBandwidthMonitorRunnable", "getLastBytesSent", "setLastBytesSent", "getLastBandwidthCheckTime", "setLastBandwidthCheckTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "other", "hashCode", "toString", "app_release"})
    static final class SessionData {
        @org.jetbrains.annotations.Nullable()
        private org.webrtc.PeerConnection peerConnection;
        @org.jetbrains.annotations.Nullable()
        private org.webrtc.VideoSource videoSource;
        @org.jetbrains.annotations.Nullable()
        private org.webrtc.VideoTrack videoTrack;
        @org.jetbrains.annotations.Nullable()
        private org.webrtc.DataChannel controlChannel;
        @org.jetbrains.annotations.Nullable()
        private com.liuma.app.features.hvnc.HvncDisplayManager displayManager;
        @org.jetbrains.annotations.Nullable()
        private com.liuma.app.features.hvnc.HvncInputInjector inputInjector;
        @org.jetbrains.annotations.NotNull()
        private java.lang.String sessionId;
        private boolean remoteDescriptionSet;
        @org.jetbrains.annotations.NotNull()
        private java.util.List<org.webrtc.IceCandidate> pendingIce;
        private long lastFrameTimeNs;
        private int targetFps;
        private int currentBitrate;
        private long lastHeartbeatReceived;
        private int reconnectAttempts;
        @org.jetbrains.annotations.Nullable()
        private java.lang.Runnable reconnectRunnable;
        private boolean securityInitialized;
        @org.jetbrains.annotations.Nullable()
        private byte[] challengeData;
        @org.jetbrains.annotations.NotNull()
        private java.lang.String connectionState;
        @org.jetbrains.annotations.Nullable()
        private org.json.JSONObject pendingOffer;
        private boolean authVerified;
        @org.jetbrains.annotations.Nullable()
        private java.lang.Runnable bandwidthMonitorRunnable;
        private long lastBytesSent;
        private long lastBandwidthCheckTime;
        
        public SessionData(@org.jetbrains.annotations.Nullable()
        org.webrtc.PeerConnection peerConnection, @org.jetbrains.annotations.Nullable()
        org.webrtc.VideoSource videoSource, @org.jetbrains.annotations.Nullable()
        org.webrtc.VideoTrack videoTrack, @org.jetbrains.annotations.Nullable()
        org.webrtc.DataChannel controlChannel, @org.jetbrains.annotations.Nullable()
        com.liuma.app.features.hvnc.HvncDisplayManager displayManager, @org.jetbrains.annotations.Nullable()
        com.liuma.app.features.hvnc.HvncInputInjector inputInjector, @org.jetbrains.annotations.NotNull()
        java.lang.String sessionId, boolean remoteDescriptionSet, @org.jetbrains.annotations.NotNull()
        java.util.List<org.webrtc.IceCandidate> pendingIce, long lastFrameTimeNs, int targetFps, int currentBitrate, long lastHeartbeatReceived, int reconnectAttempts, @org.jetbrains.annotations.Nullable()
        java.lang.Runnable reconnectRunnable, boolean securityInitialized, @org.jetbrains.annotations.Nullable()
        byte[] challengeData, @org.jetbrains.annotations.NotNull()
        java.lang.String connectionState, @org.jetbrains.annotations.Nullable()
        org.json.JSONObject pendingOffer, boolean authVerified, @org.jetbrains.annotations.Nullable()
        java.lang.Runnable bandwidthMonitorRunnable, long lastBytesSent, long lastBandwidthCheckTime) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.PeerConnection getPeerConnection() {
            return null;
        }
        
        public final void setPeerConnection(@org.jetbrains.annotations.Nullable()
        org.webrtc.PeerConnection p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.VideoSource getVideoSource() {
            return null;
        }
        
        public final void setVideoSource(@org.jetbrains.annotations.Nullable()
        org.webrtc.VideoSource p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.VideoTrack getVideoTrack() {
            return null;
        }
        
        public final void setVideoTrack(@org.jetbrains.annotations.Nullable()
        org.webrtc.VideoTrack p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.DataChannel getControlChannel() {
            return null;
        }
        
        public final void setControlChannel(@org.jetbrains.annotations.Nullable()
        org.webrtc.DataChannel p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.hvnc.HvncDisplayManager getDisplayManager() {
            return null;
        }
        
        public final void setDisplayManager(@org.jetbrains.annotations.Nullable()
        com.liuma.app.features.hvnc.HvncDisplayManager p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.hvnc.HvncInputInjector getInputInjector() {
            return null;
        }
        
        public final void setInputInjector(@org.jetbrains.annotations.Nullable()
        com.liuma.app.features.hvnc.HvncInputInjector p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSessionId() {
            return null;
        }
        
        public final void setSessionId(@org.jetbrains.annotations.NotNull()
        java.lang.String p0) {
        }
        
        public final boolean getRemoteDescriptionSet() {
            return false;
        }
        
        public final void setRemoteDescriptionSet(boolean p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<org.webrtc.IceCandidate> getPendingIce() {
            return null;
        }
        
        public final void setPendingIce(@org.jetbrains.annotations.NotNull()
        java.util.List<org.webrtc.IceCandidate> p0) {
        }
        
        public final long getLastFrameTimeNs() {
            return 0L;
        }
        
        public final void setLastFrameTimeNs(long p0) {
        }
        
        public final int getTargetFps() {
            return 0;
        }
        
        public final void setTargetFps(int p0) {
        }
        
        public final int getCurrentBitrate() {
            return 0;
        }
        
        public final void setCurrentBitrate(int p0) {
        }
        
        public final long getLastHeartbeatReceived() {
            return 0L;
        }
        
        public final void setLastHeartbeatReceived(long p0) {
        }
        
        public final int getReconnectAttempts() {
            return 0;
        }
        
        public final void setReconnectAttempts(int p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Runnable getReconnectRunnable() {
            return null;
        }
        
        public final void setReconnectRunnable(@org.jetbrains.annotations.Nullable()
        java.lang.Runnable p0) {
        }
        
        public final boolean getSecurityInitialized() {
            return false;
        }
        
        public final void setSecurityInitialized(boolean p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final byte[] getChallengeData() {
            return null;
        }
        
        public final void setChallengeData(@org.jetbrains.annotations.Nullable()
        byte[] p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getConnectionState() {
            return null;
        }
        
        public final void setConnectionState(@org.jetbrains.annotations.NotNull()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.json.JSONObject getPendingOffer() {
            return null;
        }
        
        public final void setPendingOffer(@org.jetbrains.annotations.Nullable()
        org.json.JSONObject p0) {
        }
        
        public final boolean getAuthVerified() {
            return false;
        }
        
        public final void setAuthVerified(boolean p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Runnable getBandwidthMonitorRunnable() {
            return null;
        }
        
        public final void setBandwidthMonitorRunnable(@org.jetbrains.annotations.Nullable()
        java.lang.Runnable p0) {
        }
        
        public final long getLastBytesSent() {
            return 0L;
        }
        
        public final void setLastBytesSent(long p0) {
        }
        
        public final long getLastBandwidthCheckTime() {
            return 0L;
        }
        
        public final void setLastBandwidthCheckTime(long p0) {
        }
        
        public SessionData() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.PeerConnection component1() {
            return null;
        }
        
        public final long component10() {
            return 0L;
        }
        
        public final int component11() {
            return 0;
        }
        
        public final int component12() {
            return 0;
        }
        
        public final long component13() {
            return 0L;
        }
        
        public final int component14() {
            return 0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Runnable component15() {
            return null;
        }
        
        public final boolean component16() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final byte[] component17() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component18() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.json.JSONObject component19() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.VideoSource component2() {
            return null;
        }
        
        public final boolean component20() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Runnable component21() {
            return null;
        }
        
        public final long component22() {
            return 0L;
        }
        
        public final long component23() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.VideoTrack component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final org.webrtc.DataChannel component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.hvnc.HvncDisplayManager component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.hvnc.HvncInputInjector component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component7() {
            return null;
        }
        
        public final boolean component8() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<org.webrtc.IceCandidate> component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.liuma.app.features.hvnc.HvncWebRtcManager.SessionData copy(@org.jetbrains.annotations.Nullable()
        org.webrtc.PeerConnection peerConnection, @org.jetbrains.annotations.Nullable()
        org.webrtc.VideoSource videoSource, @org.jetbrains.annotations.Nullable()
        org.webrtc.VideoTrack videoTrack, @org.jetbrains.annotations.Nullable()
        org.webrtc.DataChannel controlChannel, @org.jetbrains.annotations.Nullable()
        com.liuma.app.features.hvnc.HvncDisplayManager displayManager, @org.jetbrains.annotations.Nullable()
        com.liuma.app.features.hvnc.HvncInputInjector inputInjector, @org.jetbrains.annotations.NotNull()
        java.lang.String sessionId, boolean remoteDescriptionSet, @org.jetbrains.annotations.NotNull()
        java.util.List<org.webrtc.IceCandidate> pendingIce, long lastFrameTimeNs, int targetFps, int currentBitrate, long lastHeartbeatReceived, int reconnectAttempts, @org.jetbrains.annotations.Nullable()
        java.lang.Runnable reconnectRunnable, boolean securityInitialized, @org.jetbrains.annotations.Nullable()
        byte[] challengeData, @org.jetbrains.annotations.NotNull()
        java.lang.String connectionState, @org.jetbrains.annotations.Nullable()
        org.json.JSONObject pendingOffer, boolean authVerified, @org.jetbrains.annotations.Nullable()
        java.lang.Runnable bandwidthMonitorRunnable, long lastBytesSent, long lastBandwidthCheckTime) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016\u00a8\u0006\r"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncWebRtcManager$SimpleSdpObserver;", "Lorg/webrtc/SdpObserver;", "<init>", "()V", "onCreateSuccess", "", "description", "Lorg/webrtc/SessionDescription;", "onSetSuccess", "onCreateFailure", "error", "", "onSetFailure", "app_release"})
    static class SimpleSdpObserver implements org.webrtc.SdpObserver {
        
        public SimpleSdpObserver() {
            super();
        }
        
        @java.lang.Override()
        public void onCreateSuccess(@org.jetbrains.annotations.NotNull()
        org.webrtc.SessionDescription description) {
        }
        
        @java.lang.Override()
        public void onSetSuccess() {
        }
        
        @java.lang.Override()
        public void onCreateFailure(@org.jetbrains.annotations.NotNull()
        java.lang.String error) {
        }
        
        @java.lang.Override()
        public void onSetFailure(@org.jetbrains.annotations.NotNull()
        java.lang.String error) {
        }
    }
}