package com.liuma.app.features.screen;

@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 52\u00020\u0001:\u00015B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ.\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"J\u001c\u0010#\u001a\u00020\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0%2\u0006\u0010!\u001a\u00020\"J\u0016\u0010&\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0016\u0010\'\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0016\u0010(\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\u000fJ\b\u0010*\u001a\u00020\u000fH\u0002J \u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\fH\u0002J\b\u0010/\u001a\u00020\u000fH\u0002J\u000e\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u000202R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2 = {"Lcom/liuma/app/features/screen/RemoteControlService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "mainHandler", "Landroid/os/Handler;", "continuedStroke", "Landroid/accessibilityservice/GestureDescription$StrokeDescription;", "continuedPoint", "Landroid/graphics/PointF;", "queuedPoint", "continuousDispatching", "", "continuousEnding", "onServiceConnected", "", "onAccessibilityEvent", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "onUnbind", "intent", "Landroid/content/Intent;", "onDestroy", "performTap", "x", "", "y", "performSwipe", "startX", "startY", "endX", "endY", "duration", "", "performGesture", "points", "", "beginContinuousTouch", "moveContinuousTouch", "endContinuousTouch", "cancelContinuousTouch", "drainContinuousTouch", "dispatchContinuousStroke", "stroke", "target", "finishesTouch", "resetContinuousTouch", "performKey", "keyCode", "", "performText", "text", "Companion", "app_release"})
public final class RemoteControlService extends android.accessibilityservice.AccessibilityService {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.liuma.app.features.screen.RemoteControlService instance;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler mainHandler = null;
    @org.jetbrains.annotations.Nullable()
    private android.accessibilityservice.GestureDescription.StrokeDescription continuedStroke;
    @org.jetbrains.annotations.Nullable()
    private android.graphics.PointF continuedPoint;
    @org.jetbrains.annotations.Nullable()
    private android.graphics.PointF queuedPoint;
    private boolean continuousDispatching = false;
    private boolean continuousEnding = false;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.screen.RemoteControlService.Companion Companion = null;
    
    public RemoteControlService() {
        super();
    }
    
    @java.lang.Override()
    protected void onServiceConnected() {
    }
    
    @java.lang.Override()
    public void onAccessibilityEvent(@org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityEvent event) {
    }
    
    @java.lang.Override()
    public void onInterrupt() {
    }
    
    @java.lang.Override()
    public boolean onUnbind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return false;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    public final void performTap(float x, float y) {
    }
    
    public final void performSwipe(float startX, float startY, float endX, float endY, long duration) {
    }
    
    public final void performGesture(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends android.graphics.PointF> points, long duration) {
    }
    
    public final void beginContinuousTouch(float x, float y) {
    }
    
    public final void moveContinuousTouch(float x, float y) {
    }
    
    public final void endContinuousTouch(float x, float y) {
    }
    
    public final void cancelContinuousTouch() {
    }
    
    private final void drainContinuousTouch() {
    }
    
    private final void dispatchContinuousStroke(android.accessibilityservice.GestureDescription.StrokeDescription stroke, android.graphics.PointF target, boolean finishesTouch) {
    }
    
    private final void resetContinuousTouch() {
    }
    
    public final void performKey(@org.jetbrains.annotations.NotNull()
    java.lang.String keyCode) {
    }
    
    public final void performText(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/liuma/app/features/screen/RemoteControlService$Companion;", "", "<init>", "()V", "instance", "Lcom/liuma/app/features/screen/RemoteControlService;", "getInstance", "()Lcom/liuma/app/features/screen/RemoteControlService;", "setInstance", "(Lcom/liuma/app/features/screen/RemoteControlService;)V", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.liuma.app.features.screen.RemoteControlService getInstance() {
            return null;
        }
        
        public final void setInstance(@org.jetbrains.annotations.Nullable()
        com.liuma.app.features.screen.RemoteControlService p0) {
        }
    }
}