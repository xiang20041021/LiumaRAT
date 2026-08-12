package com.liuma.app.features.screen;

/**
 * Foreground-service owner for the user-approved MediaProjection WebRTC session.
 */
@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/liuma/app/features/screen/ScreenCaptureService;", "Landroid/app/Service;", "<init>", "()V", "actionController", "Lcom/liuma/app/features/screen/RemoteActionController;", "clearPendingOfferOnDestroy", "", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "startWebRtc", "data", "updateDisplayMetrics", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onBind", "Landroid/os/IBinder;", "readDisplayMetrics", "Lcom/liuma/app/features/screen/ScreenCaptureService$NativeDisplayMetrics;", "createNotificationChannel", "createNotification", "Landroid/app/Notification;", "Companion", "NativeDisplayMetrics", "app_release"})
public final class ScreenCaptureService extends android.app.Service {
    @org.jetbrains.annotations.Nullable()
    private com.liuma.app.features.screen.RemoteActionController actionController;
    private boolean clearPendingOfferOnDestroy = false;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_START = "START";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP = "STOP";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_RESULT_CODE = "RESULT_CODE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_DATA = "DATA";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String NOTIFICATION_CHANNEL = "ScreenCaptureChannel";
    private static final int NOTIFICATION_ID = 1002;
    @kotlin.jvm.Volatile()
    private static volatile boolean isStreaming = false;
    @kotlin.jvm.Volatile()
    private static volatile int screenWidth = 0;
    @kotlin.jvm.Volatile()
    private static volatile int screenHeight = 0;
    @kotlin.jvm.Volatile()
    private static volatile int screenDensityDpi = 0;
    
    /**
     * Current display rotation, in Surface.ROTATION_* values.
     */
    @kotlin.jvm.Volatile()
    private static volatile int screenRotation = 0;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.liuma.app.features.screen.ScreenCaptureService activeService;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.screen.ScreenCaptureService.Companion Companion = null;
    
    public ScreenCaptureService() {
        super();
    }
    
    @kotlin.jvm.JvmStatic()
    public static final boolean handleRemoteAction(@org.jetbrains.annotations.NotNull()
    java.lang.String message) {
        return false;
    }
    
    @kotlin.jvm.JvmStatic()
    public static final boolean isRemoteControlAvailable() {
        return false;
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void cancelRemoteTouch() {
    }
    
    @kotlin.jvm.JvmStatic()
    public static final void projectionStopped() {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final void startWebRtc(android.content.Intent data) {
    }
    
    private final void updateDisplayMetrics() {
    }
    
    @java.lang.Override()
    public void onConfigurationChanged(@org.jetbrains.annotations.NotNull()
    android.content.res.Configuration newConfig) {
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
    
    private final com.liuma.app.features.screen.ScreenCaptureService.NativeDisplayMetrics readDisplayMetrics() {
        return null;
    }
    
    private final void createNotificationChannel() {
    }
    
    private final android.app.Notification createNotification() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0005H\u0007J\b\u0010\u001d\u001a\u00020\rH\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0007J/\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000bH\u0000\u00a2\u0006\u0002\b%J\b\u0010&\u001a\u00020\u001fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/liuma/app/features/screen/ScreenCaptureService$Companion;", "", "<init>", "()V", "ACTION_START", "", "ACTION_STOP", "EXTRA_RESULT_CODE", "EXTRA_DATA", "NOTIFICATION_CHANNEL", "NOTIFICATION_ID", "", "value", "", "isStreaming", "()Z", "screenWidth", "getScreenWidth", "()I", "screenHeight", "getScreenHeight", "screenDensityDpi", "getScreenDensityDpi", "screenRotation", "getScreenRotation", "activeService", "Lcom/liuma/app/features/screen/ScreenCaptureService;", "handleRemoteAction", "message", "isRemoteControlAvailable", "cancelRemoteTouch", "", "updateCapturedDimensions", "width", "height", "densityDpi", "rotation", "updateCapturedDimensions$app_release", "projectionStopped", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final boolean isStreaming() {
            return false;
        }
        
        public final int getScreenWidth() {
            return 0;
        }
        
        public final int getScreenHeight() {
            return 0;
        }
        
        public final int getScreenDensityDpi() {
            return 0;
        }
        
        /**
         * Current display rotation, in Surface.ROTATION_* values.
         */
        public final int getScreenRotation() {
            return 0;
        }
        
        @kotlin.jvm.JvmStatic()
        public final boolean handleRemoteAction(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
            return false;
        }
        
        @kotlin.jvm.JvmStatic()
        public final boolean isRemoteControlAvailable() {
            return false;
        }
        
        @kotlin.jvm.JvmStatic()
        public final void cancelRemoteTouch() {
        }
        
        public final void updateCapturedDimensions$app_release(int width, int height, int densityDpi, int rotation) {
        }
        
        @kotlin.jvm.JvmStatic()
        public final void projectionStopped() {
        }
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/liuma/app/features/screen/ScreenCaptureService$NativeDisplayMetrics;", "", "width", "", "height", "densityDpi", "rotation", "<init>", "(IIII)V", "getWidth", "()I", "getHeight", "getDensityDpi", "getRotation", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"})
    static final class NativeDisplayMetrics {
        private final int width = 0;
        private final int height = 0;
        private final int densityDpi = 0;
        private final int rotation = 0;
        
        public NativeDisplayMetrics(int width, int height, int densityDpi, int rotation) {
            super();
        }
        
        public final int getWidth() {
            return 0;
        }
        
        public final int getHeight() {
            return 0;
        }
        
        public final int getDensityDpi() {
            return 0;
        }
        
        public final int getRotation() {
            return 0;
        }
        
        public final int component1() {
            return 0;
        }
        
        public final int component2() {
            return 0;
        }
        
        public final int component3() {
            return 0;
        }
        
        public final int component4() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.liuma.app.features.screen.ScreenCaptureService.NativeDisplayMetrics copy(int width, int height, int densityDpi, int rotation) {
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
}