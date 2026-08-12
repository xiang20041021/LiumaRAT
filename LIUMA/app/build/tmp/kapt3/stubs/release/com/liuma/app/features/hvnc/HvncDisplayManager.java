package com.liuma.app.features.hvnc;

/**
 * HvncDisplayManager - Quản lý VirtualDisplay ẩn với các cải tiến:
 *
 * - Sử dụng VIRTUAL_DISPLAY_FLAG_PRIVATE + SECURE để ẩn hoàn toàn
 * - Tăng buffer lên 6 frames cho encoder resilience
 * - Memory pressure handling tự động giảm chất lượng
 * - Cleaner/ReferenceQueue đảm bảo Image luôn được close
 * - Hỗ trợ multi-display với isolation hoàn toàn
 * - Watchdog timer phát hiện frame capture stall
 */
@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 E2\u00020\u0001:\u0001EB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J$\u00102\u001a\u0002032\b\b\u0002\u00104\u001a\u00020\u001e2\b\b\u0002\u00105\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020\u001eJ \u00107\u001a\u0002032\u0006\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020\u001eJ\u000e\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001eJ\b\u0010:\u001a\u0004\u0018\u00010;J\u0006\u0010<\u001a\u00020\u001cJ\u0006\u0010=\u001a\u000203J\u0006\u0010>\u001a\u00020\u001eJ\b\u0010?\u001a\u00020\u001cH\u0002J\b\u0010@\u001a\u00020\u001cH\u0002J\b\u0010A\u001a\u00020\u001cH\u0002J\b\u0010B\u001a\u00020\u001cH\u0002J\u0006\u0010C\u001a\u00020\u001cJ\u0010\u0010D\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u001e\u0010$\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u001e\u0010&\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010!R\u000e\u0010(\u001a\u00020\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R(\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001c\u0018\u00010*X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001c\u0018\u00010*X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.\u00a8\u0006F"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncDisplayManager;", "", "context", "Landroid/content/Context;", "displayId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "virtualDisplay", "Landroid/hardware/display/VirtualDisplay;", "imageReader", "Landroid/media/ImageReader;", "active", "Ljava/util/concurrent/atomic/AtomicBoolean;", "generation", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastFrameTimestamp", "", "watchdogRunnable", "Ljava/lang/Runnable;", "onStallDetected", "Lkotlin/Function0;", "", "value", "", "displayIdValue", "getDisplayIdValue", "()I", "displayWidth", "getDisplayWidth", "displayHeight", "getDisplayHeight", "displayDpi", "getDisplayDpi", "currentFps", "frameListener", "Lkotlin/Function1;", "getFrameListener", "()Lkotlin/jvm/functions/Function1;", "setFrameListener", "(Lkotlin/jvm/functions/Function1;)V", "stallListener", "getStallListener", "setStallListener", "create", "", "width", "height", "dpi", "resize", "adjustFps", "newFps", "getSurface", "Landroid/view/Surface;", "destroy", "isActive", "getCurrentFps", "registerMemoryPressureListener", "startWatchdog", "stopWatchdog", "releaseResources", "shutdown", "even", "Companion", "app_release"})
public final class HvncDisplayManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String displayId = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "HvncDisplay";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DISPLAY_NAME = "liuma-hvnc";
    public static final int DEFAULT_WIDTH = 720;
    public static final int DEFAULT_HEIGHT = 1280;
    public static final int DEFAULT_DPI = 320;
    public static final int MAX_IMAGES = 6;
    private static final long WATCHDOG_TIMEOUT_MS = 15000L;
    private static final int MEMORY_PRESSURE_FPS_REDUCTION = 15;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.liuma.app.features.hvnc.HvncDisplayManager> activeDisplays = null;
    private static final java.lang.ref.Cleaner cleaner = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.HandlerThread thread = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler handler = null;
    @org.jetbrains.annotations.Nullable()
    private android.hardware.display.VirtualDisplay virtualDisplay;
    @org.jetbrains.annotations.Nullable()
    private android.media.ImageReader imageReader;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicBoolean active = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.atomic.AtomicInteger generation = null;
    private long lastFrameTimestamp = 0L;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Runnable watchdogRunnable;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<kotlin.Unit> onStallDetected;
    private int displayIdValue = -1;
    private int displayWidth = 720;
    private int displayHeight = 1280;
    private int displayDpi = 320;
    private int currentFps = 30;
    
    /**
     * Callback khi có frame mới từ ImageReader.
     */
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super android.media.ImageReader, kotlin.Unit> frameListener;
    
    /**
     * Callback khi watchdog phát hiện stall.
     */
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super com.liuma.app.features.hvnc.HvncDisplayManager, kotlin.Unit> stallListener;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.hvnc.HvncDisplayManager.Companion Companion = null;
    
    public HvncDisplayManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String displayId) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.os.Handler getHandler() {
        return null;
    }
    
    public final int getDisplayIdValue() {
        return 0;
    }
    
    public final int getDisplayWidth() {
        return 0;
    }
    
    public final int getDisplayHeight() {
        return 0;
    }
    
    public final int getDisplayDpi() {
        return 0;
    }
    
    /**
     * Callback khi có frame mới từ ImageReader.
     */
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function1<android.media.ImageReader, kotlin.Unit> getFrameListener() {
        return null;
    }
    
    /**
     * Callback khi có frame mới từ ImageReader.
     */
    public final void setFrameListener(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super android.media.ImageReader, kotlin.Unit> p0) {
    }
    
    /**
     * Callback khi watchdog phát hiện stall.
     */
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function1<com.liuma.app.features.hvnc.HvncDisplayManager, kotlin.Unit> getStallListener() {
        return null;
    }
    
    /**
     * Callback khi watchdog phát hiện stall.
     */
    public final void setStallListener(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.liuma.app.features.hvnc.HvncDisplayManager, kotlin.Unit> p0) {
    }
    
    /**
     * Tạo hidden virtual display với các flag bảo mật tối đa.
     * Trả về true nếu tạo thành công.
     */
    public final boolean create(int width, int height, int dpi) {
        return false;
    }
    
    /**
     * Resize virtual display - hủy và tạo lại an toàn.
     */
    public final boolean resize(int width, int height, int dpi) {
        return false;
    }
    
    /**
     * Điều chỉnh FPS dựa trên memory pressure hoặc điều kiện mạng.
     */
    public final void adjustFps(int newFps) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.view.Surface getSurface() {
        return null;
    }
    
    public final void destroy() {
    }
    
    public final boolean isActive() {
        return false;
    }
    
    public final int getCurrentFps() {
        return 0;
    }
    
    private final void registerMemoryPressureListener() {
    }
    
    private final void startWatchdog() {
    }
    
    private final void stopWatchdog() {
    }
    
    private final void releaseResources() {
    }
    
    public final void shutdown() {
    }
    
    private final int even(int value) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncDisplayManager$Companion;", "", "<init>", "()V", "TAG", "", "DISPLAY_NAME", "DEFAULT_WIDTH", "", "DEFAULT_HEIGHT", "DEFAULT_DPI", "MAX_IMAGES", "WATCHDOG_TIMEOUT_MS", "", "MEMORY_PRESSURE_FPS_REDUCTION", "activeDisplays", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/liuma/app/features/hvnc/HvncDisplayManager;", "cleaner", "Ljava/lang/ref/Cleaner;", "kotlin.jvm.PlatformType", "getDisplay", "id", "getActiveDisplayCount", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.hvnc.HvncDisplayManager getDisplay(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
        
        public final int getActiveDisplayCount() {
            return 0;
        }
    }
}