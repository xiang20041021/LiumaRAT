package com.liuma.app.features.gps;

@kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00112\u0010\u0010\u001a\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001bH\u0002\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/liuma/app/features/gps/LocationRepository;", "", "locationDao", "Lcom/liuma/app/features/gps/LocationDao;", "<init>", "(Lcom/liuma/app/features/gps/LocationDao;)V", "saveLocationLocally", "", "lat", "", "lng", "timestamp", "", "deviceId", "", "(DDJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncLocations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitLocationWithAck", "socket", "Lio/socket/client/Socket;", "payload", "Lorg/json/JSONObject;", "(Lio/socket/client/Socket;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAckSuccess", "args", "", "([Ljava/lang/Object;)Z", "Companion", "app_release"})
public final class LocationRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.liuma.app.features.gps.LocationDao locationDao = null;
    private static final long ACK_TIMEOUT_MS = 10000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.liuma.app.features.gps.LocationRepository.Companion Companion = null;
    
    public LocationRepository(@org.jetbrains.annotations.NotNull()
    com.liuma.app.features.gps.LocationDao locationDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveLocationLocally(double lat, double lng, long timestamp, @org.jetbrains.annotations.NotNull()
    java.lang.String deviceId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncLocations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final java.lang.Object emitLocationWithAck(io.socket.client.Socket socket, org.json.JSONObject payload, kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final boolean isAckSuccess(java.lang.Object[] args) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 3, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/liuma/app/features/gps/LocationRepository$Companion;", "", "<init>", "()V", "ACK_TIMEOUT_MS", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}