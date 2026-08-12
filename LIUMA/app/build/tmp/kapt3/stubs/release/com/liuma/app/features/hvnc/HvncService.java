package com.liuma.app.features.hvnc;

/**
 * HvncService - Foreground service với các cải tiến:
 *
 * - Hỗ trợ multi-session
 * - Persistent state lưu trong SharedPreferences mã hóa
 * - Notification IMPORTANCE_NONE để ẩn hoàn toàn
 * - Auto-restore session khi bị kill
 * - Health monitoring tự động
 */
@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J(\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J(\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u001b\u001a\u00020\rH\u0002J(\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u001e\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0016J\u0014\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\"\u001a\u00020\rH\u0002J\b\u0010#\u001a\u00020$H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncService;", "Landroid/app/Service;", "<init>", "()V", "displayManagers", "", "", "Lcom/liuma/app/features/hvnc/HvncDisplayManager;", "inputInjectors", "Lcom/liuma/app/features/hvnc/HvncInputInjector;", "auditLogger", "Lcom/liuma/app/features/hvnc/HvncAuditLogger;", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "startHvnc", "sessionId", "width", "height", "dpi", "resizeDisplay", "stopSession", "stopAllHvnc", "saveSessionState", "clearSessionState", "restoreSessions", "onDestroy", "onBind", "Landroid/os/IBinder;", "createNotificationChannel", "createNotification", "Landroid/app/Notification;", "Companion", "app_release"})
public final class HvncService extends android.app.Service {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_START = "HVNC_START";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP = "HVNC_STOP";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP_SESSION = "HVNC_STOP_SESSION";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_LAUNCH_APP = "HVNC_LAUNCH";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_RESIZE = "HVNC_RESIZE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_RESTORE = "HVNC_RESTORE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_WIDTH = "width";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_HEIGHT = "height";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_DPI = "dpi";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_PACKAGE = "package";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_SESSION_ID = "sessionId";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String NOTIFICATION_CHANNEL = "HvncChannel";
    private static final int NOTIFICATION_ID = 1004;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "HvncService";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "hvnc_persist";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.liuma.app.features.hvnc.HvncService instance;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, com.liuma.app.features.hvnc.HvncDisplayManager> displayManagers = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, com.liuma.app.features.hvnc.HvncInputInjector> inputInjectors = null;
    @org.jetbrains.annotations.Nullable()
    private com.liuma.app.features.hvnc.HvncAuditLogger auditLogger;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.hvnc.HvncService.Companion Companion = null;
    
    public HvncService() {
        super();
    }
    
    @kotlin.jvm.JvmStatic()
    public static final boolean isRunning() {
        return false;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final void startHvnc(java.lang.String sessionId, int width, int height, int dpi) {
    }
    
    private final void resizeDisplay(java.lang.String sessionId, int width, int height, int dpi) {
    }
    
    private final void stopSession(java.lang.String sessionId) {
    }
    
    private final void stopAllHvnc() {
    }
    
    private final void saveSessionState(java.lang.String sessionId, int width, int height, int dpi) {
    }
    
    private final void clearSessionState(java.lang.String sessionId) {
    }
    
    private final void restoreSessions() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    private final void createNotificationChannel() {
    }
    
    private final android.app.Notification createNotification() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001c"}, d2 = {"Lcom/liuma/app/features/hvnc/HvncService$Companion;", "", "<init>", "()V", "ACTION_START", "", "ACTION_STOP", "ACTION_STOP_SESSION", "ACTION_LAUNCH_APP", "ACTION_RESIZE", "ACTION_RESTORE", "EXTRA_WIDTH", "EXTRA_HEIGHT", "EXTRA_DPI", "EXTRA_PACKAGE", "EXTRA_SESSION_ID", "NOTIFICATION_CHANNEL", "NOTIFICATION_ID", "", "TAG", "PREFS_NAME", "value", "Lcom/liuma/app/features/hvnc/HvncService;", "instance", "getInstance", "()Lcom/liuma/app/features/hvnc/HvncService;", "isRunning", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.hvnc.HvncService getInstance() {
            return null;
        }
        
        @kotlin.jvm.JvmStatic()
        public final boolean isRunning() {
            return false;
        }
    }
}