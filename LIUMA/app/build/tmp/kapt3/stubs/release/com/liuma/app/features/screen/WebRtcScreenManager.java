package com.liuma.app.features.screen;

/**
 * Keeps one user-approved projection alive while WebRTC viewers attach/detach.
 */
@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001cB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020*H\u0007J\u0010\u00105\u001a\u0002032\u0006\u00104\u001a\u00020*H\u0007J(\u00106\u001a\u0002032\u0006\u00107\u001a\u00020$2\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0007J \u0010;\u001a\u0002032\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0007J\u0012\u0010<\u001a\u0002032\b\b\u0002\u0010=\u001a\u00020>H\u0007J\u0012\u0010?\u001a\u0002032\b\b\u0002\u0010@\u001a\u00020\u0005H\u0007J\b\u0010A\u001a\u000203H\u0007J\b\u0010B\u001a\u000203H\u0007J\b\u0010C\u001a\u000203H\u0002J\u0010\u0010D\u001a\u0002032\u0006\u0010E\u001a\u00020$H\u0002J\u0018\u0010F\u001a\u0002032\u0006\u0010G\u001a\u00020\u00182\u0006\u0010H\u001a\u00020\u0005H\u0002J\u0015\u0010I\u001a\u00020J2\u0006\u0010H\u001a\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020\"H\u0002J\u0018\u0010N\u001a\u0002032\u0006\u0010@\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005H\u0002J\b\u0010P\u001a\u000203H\u0002J \u0010Q\u001a\u0002032\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0007H\u0002J\b\u0010R\u001a\u000203H\u0002J\b\u0010S\u001a\u000203H\u0002J\u0018\u0010T\u001a\b\u0012\u0004\u0012\u00020V0U2\b\u0010W\u001a\u0004\u0018\u00010XH\u0002J\b\u0010Y\u001a\u000203H\u0002J\u0010\u0010Z\u001a\u0002032\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010[\u001a\u000203H\u0002J\b\u0010\\\u001a\u000203H\u0002J\u0018\u0010]\u001a\u0002032\u0006\u0010^\u001a\u00020>2\u0006\u0010_\u001a\u00020\u0005H\u0002J\u0018\u0010`\u001a\u0002032\u0006\u0010@\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0010\u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020.0-0,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006d"}, d2 = {"Lcom/liuma/app/features/screen/WebRtcScreenManager;", "", "<init>", "()V", "TAG", "", "FPS", "", "MIN_BITRATE_BPS", "START_BITRATE_BPS", "MAX_BITRATE_BPS", "MAX_PENDING_ICE_PER_SESSION", "MAX_CONTROL_MESSAGE_BYTES", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "factoryInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "eglBase", "Lorg/webrtc/EglBase;", "factory", "Lorg/webrtc/PeerConnectionFactory;", "peerConnection", "Lorg/webrtc/PeerConnection;", "capturer", "Lorg/webrtc/ScreenCapturerAndroid;", "surfaceHelper", "Lorg/webrtc/SurfaceTextureHelper;", "videoSource", "Lorg/webrtc/VideoSource;", "videoTrack", "Lorg/webrtc/VideoTrack;", "controlChannel", "Lorg/webrtc/DataChannel;", "projectionData", "Landroid/content/Intent;", "captureWidth", "captureHeight", "captureDpi", "sessionId", "pendingOffer", "Lorg/json/JSONObject;", "pendingIce", "", "Lkotlin/Pair;", "Lorg/webrtc/IceCandidate;", "remoteDescriptionSet", "projectionGeneration", "", "handleOffer", "", "data", "handleRemoteIce", "attachProjection", "permissionData", "width", "height", "densityDpi", "updateCaptureFormat", "stopSession", "clearPendingOffer", "", "detachPeer", "targetSession", "emitCurrentStatus", "permissionDenied", "createPeerFromPendingOffer", "ensureCaptureStarted", "permission", "createAnswer", "pc", "peerSession", "createPeerObserver", "Lorg/webrtc/PeerConnection$Observer;", "(Ljava/lang/String;)Lorg/webrtc/PeerConnection$Observer;", "bindControlChannel", "channel", "failPeerConnection", "message", "configureSender", "applyCaptureFormat", "sendScreenInfo", "flushPendingIce", "parseIceServers", "", "Lorg/webrtc/PeerConnection$IceServer;", "array", "Lorg/json/JSONArray;", "ensureFactory", "releaseSession", "releasePeerConnectionOnly", "releaseCapture", "emitStatus", "streaming", "connectionState", "emitError", "even", "value", "SimpleSdpObserver", "app_release"})
public final class WebRtcScreenManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "WebRtcScreen";
    private static final int FPS = 30;
    private static final int MIN_BITRATE_BPS = 500000;
    private static final int START_BITRATE_BPS = 2000000;
    private static final int MAX_BITRATE_BPS = 12000000;
    private static final int MAX_PENDING_ICE_PER_SESSION = 256;
    private static final int MAX_CONTROL_MESSAGE_BYTES = 65536;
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
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.PeerConnection peerConnection;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.ScreenCapturerAndroid capturer;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.SurfaceTextureHelper surfaceHelper;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.VideoSource videoSource;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.VideoTrack videoTrack;
    @org.jetbrains.annotations.Nullable()
    private static org.webrtc.DataChannel controlChannel;
    @org.jetbrains.annotations.Nullable()
    private static android.content.Intent projectionData;
    private static int captureWidth = 0;
    private static int captureHeight = 0;
    private static int captureDpi = 0;
    @org.jetbrains.annotations.NotNull()
    private static java.lang.String sessionId = "";
    @org.jetbrains.annotations.Nullable()
    private static org.json.JSONObject pendingOffer;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.String, org.webrtc.IceCandidate>> pendingIce = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.atomic.AtomicBoolean remoteDescriptionSet = null;
    private static long projectionGeneration = 0L;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.screen.WebRtcScreenManager INSTANCE = null;
    
    private WebRtcScreenManager() {
        super();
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
    public static final void attachProjection(@org.jetbrains.annotations.NotNull()
    android.content.Intent permissionData, int width, int height, int densityDpi) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void updateCaptureFormat(int width, int height, int densityDpi) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void stopSession(boolean clearPendingOffer) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void detachPeer(@org.jetbrains.annotations.NotNull()
    java.lang.String targetSession) {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void emitCurrentStatus() {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void permissionDenied() {
    }
    
    private final void createPeerFromPendingOffer() {
    }
    
    private final void ensureCaptureStarted(android.content.Intent permission) {
    }
    
    private final void createAnswer(org.webrtc.PeerConnection pc, java.lang.String peerSession) {
    }
    
    private final org.webrtc.PeerConnection.Observer createPeerObserver(java.lang.String peerSession) {
        return null;
    }
    
    private final void bindControlChannel(org.webrtc.DataChannel channel) {
    }
    
    private final void failPeerConnection(java.lang.String targetSession, java.lang.String message) {
    }
    
    private final void configureSender() {
    }
    
    private final void applyCaptureFormat(int width, int height, int densityDpi) {
    }
    
    private final void sendScreenInfo() {
    }
    
    private final void flushPendingIce() {
    }
    
    private final java.util.List<org.webrtc.PeerConnection.IceServer> parseIceServers(org.json.JSONArray array) {
        return null;
    }
    
    private final void ensureFactory() {
    }
    
    private final void releaseSession(boolean clearPendingOffer) {
    }
    
    private final void releasePeerConnectionOnly() {
    }
    
    private final void releaseCapture() {
    }
    
    private final void emitStatus(boolean streaming, java.lang.String connectionState) {
    }
    
    private final void emitError(java.lang.String targetSession, java.lang.String message) {
    }
    
    private final int even(int value) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016\u00a8\u0006\r"}, d2 = {"Lcom/liuma/app/features/screen/WebRtcScreenManager$SimpleSdpObserver;", "Lorg/webrtc/SdpObserver;", "<init>", "()V", "onCreateSuccess", "", "description", "Lorg/webrtc/SessionDescription;", "onSetSuccess", "onCreateFailure", "error", "", "onSetFailure", "app_release"})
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