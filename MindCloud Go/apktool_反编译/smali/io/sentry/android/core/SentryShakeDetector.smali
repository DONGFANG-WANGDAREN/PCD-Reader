.class public final Lio/sentry/android/core/SentryShakeDetector;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/hardware/SensorEventListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/android/core/SentryShakeDetector$Listener;
    }
.end annotation


# static fields
.field private static final SHAKE_COOLDOWN_MS:I = 0x3e8

.field private static final SHAKE_COUNT_THRESHOLD:I = 0x2

.field private static final SHAKE_THRESHOLD_GRAVITY:F = 2.7f

.field private static final SHAKE_WINDOW_MS:I = 0x5dc


# instance fields
.field private accelerometer:Landroid/hardware/Sensor;

.field private firstShakeTimestamp:J

.field private handler:Landroid/os/Handler;

.field private handlerThread:Landroid/os/HandlerThread;

.field private final lastShakeTimestamp:Ljava/util/concurrent/atomic/AtomicLong;

.field private volatile listener:Lio/sentry/android/core/SentryShakeDetector$Listener;

.field private logger:Lio/sentry/ILogger;

.field private sensorManager:Landroid/hardware/SensorManager;

.field private shakeCount:I


# direct methods
.method public constructor <init>(Lio/sentry/ILogger;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->lastShakeTimestamp:Ljava/util/concurrent/atomic/AtomicLong;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lio/sentry/android/core/SentryShakeDetector;->shakeCount:I

    .line 15
    .line 16
    iput-wide v1, p0, Lio/sentry/android/core/SentryShakeDetector;->firstShakeTimestamp:J

    .line 17
    .line 18
    iput-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->logger:Lio/sentry/ILogger;

    .line 19
    .line 20
    return-void
.end method

.method private init(Landroid/content/Context;)V
    .locals 2

    .line 3
    iget-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->sensorManager:Landroid/hardware/SensorManager;

    if-nez v0, :cond_0

    .line 4
    const-string v0, "sensor"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/SensorManager;

    iput-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->sensorManager:Landroid/hardware/SensorManager;

    .line 5
    :cond_0
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->sensorManager:Landroid/hardware/SensorManager;

    if-eqz p1, :cond_1

    iget-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->accelerometer:Landroid/hardware/Sensor;

    if-nez v0, :cond_1

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/hardware/SensorManager;->getDefaultSensor(IZ)Landroid/hardware/Sensor;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->accelerometer:Landroid/hardware/Sensor;

    .line 7
    :cond_1
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->accelerometer:Landroid/hardware/Sensor;

    if-eqz p1, :cond_2

    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->handlerThread:Landroid/os/HandlerThread;

    if-nez p1, :cond_2

    .line 8
    new-instance p1, Landroid/os/HandlerThread;

    const-string v0, "sentry-shake"

    invoke-direct {p1, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->handlerThread:Landroid/os/HandlerThread;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 10
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->handlerThread:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->handler:Landroid/os/Handler;

    :cond_2
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/core/SentryShakeDetector;->stop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->handlerThread:Landroid/os/HandlerThread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->handlerThread:Landroid/os/HandlerThread;

    .line 13
    .line 14
    iput-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->handler:Landroid/os/Handler;

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public init(Landroid/content/Context;Lio/sentry/ILogger;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lio/sentry/android/core/SentryShakeDetector;->logger:Lio/sentry/ILogger;

    .line 2
    invoke-direct {p0, p1}, Lio/sentry/android/core/SentryShakeDetector;->init(Landroid/content/Context;)V

    return-void
.end method

.method public onAccuracyChanged(Landroid/hardware/Sensor;I)V
    .locals 0

    return-void
.end method

.method public onSensorChanged(Landroid/hardware/SensorEvent;)V
    .locals 10

    .line 1
    iget-object v0, p1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/hardware/Sensor;->getType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p1, Landroid/hardware/SensorEvent;->values:[F

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget v2, p1, v0

    .line 15
    .line 16
    const v3, 0x411ce80a

    .line 17
    .line 18
    .line 19
    div-float/2addr v2, v3

    .line 20
    aget v4, p1, v1

    .line 21
    .line 22
    div-float/2addr v4, v3

    .line 23
    const/4 v5, 0x2

    .line 24
    aget p1, p1, v5

    .line 25
    .line 26
    div-float/2addr p1, v3

    .line 27
    mul-float/2addr v2, v2

    .line 28
    mul-float/2addr v4, v4

    .line 29
    add-float/2addr v4, v2

    .line 30
    mul-float/2addr p1, p1

    .line 31
    add-float/2addr p1, v4

    .line 32
    float-to-double v2, p1

    .line 33
    const-wide v6, 0x401d28f5e0000000L    # 7.2900004386901855

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    cmpl-double p1, v2, v6

    .line 39
    .line 40
    if-lez p1, :cond_2

    .line 41
    .line 42
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    iget-wide v6, p0, Lio/sentry/android/core/SentryShakeDetector;->firstShakeTimestamp:J

    .line 47
    .line 48
    sub-long v6, v2, v6

    .line 49
    .line 50
    const-wide/16 v8, 0x5dc

    .line 51
    .line 52
    cmp-long p1, v6, v8

    .line 53
    .line 54
    if-lez p1, :cond_1

    .line 55
    .line 56
    iput v0, p0, Lio/sentry/android/core/SentryShakeDetector;->shakeCount:I

    .line 57
    .line 58
    iput-wide v2, p0, Lio/sentry/android/core/SentryShakeDetector;->firstShakeTimestamp:J

    .line 59
    .line 60
    :cond_1
    iget p1, p0, Lio/sentry/android/core/SentryShakeDetector;->shakeCount:I

    .line 61
    .line 62
    add-int/2addr p1, v1

    .line 63
    iput p1, p0, Lio/sentry/android/core/SentryShakeDetector;->shakeCount:I

    .line 64
    .line 65
    if-lt p1, v5, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->lastShakeTimestamp:Ljava/util/concurrent/atomic/AtomicLong;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    sub-long v4, v2, v4

    .line 74
    .line 75
    const-wide/16 v6, 0x3e8

    .line 76
    .line 77
    cmp-long p1, v4, v6

    .line 78
    .line 79
    if-lez p1, :cond_2

    .line 80
    .line 81
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->lastShakeTimestamp:Ljava/util/concurrent/atomic/AtomicLong;

    .line 82
    .line 83
    invoke-virtual {p1, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 84
    .line 85
    .line 86
    iput v0, p0, Lio/sentry/android/core/SentryShakeDetector;->shakeCount:I

    .line 87
    .line 88
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->listener:Lio/sentry/android/core/SentryShakeDetector$Listener;

    .line 89
    .line 90
    if-eqz p1, :cond_2

    .line 91
    .line 92
    invoke-interface {p1}, Lio/sentry/android/core/SentryShakeDetector$Listener;->onShake()V

    .line 93
    .line 94
    .line 95
    :cond_2
    :goto_0
    return-void
.end method

.method public start(Landroid/content/Context;Lio/sentry/android/core/SentryShakeDetector$Listener;)V
    .locals 2

    .line 1
    iput-object p2, p0, Lio/sentry/android/core/SentryShakeDetector;->listener:Lio/sentry/android/core/SentryShakeDetector$Listener;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lio/sentry/android/core/SentryShakeDetector;->init(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->sensorManager:Landroid/hardware/SensorManager;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->logger:Lio/sentry/ILogger;

    .line 12
    .line 13
    sget-object v0, Lio/sentry/SentryLevel;->WARNING:Lio/sentry/SentryLevel;

    .line 14
    .line 15
    const-string v1, "SensorManager is not available. Shake detection disabled."

    .line 16
    .line 17
    new-array p2, p2, [Ljava/lang/Object;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1, p2}, Lio/sentry/ILogger;->log(Lio/sentry/SentryLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->accelerometer:Landroid/hardware/Sensor;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lio/sentry/android/core/SentryShakeDetector;->logger:Lio/sentry/ILogger;

    .line 28
    .line 29
    sget-object v0, Lio/sentry/SentryLevel;->WARNING:Lio/sentry/SentryLevel;

    .line 30
    .line 31
    const-string v1, "Accelerometer sensor not available. Shake detection disabled."

    .line 32
    .line 33
    new-array p2, p2, [Ljava/lang/Object;

    .line 34
    .line 35
    invoke-interface {p1, v0, v1, p2}, Lio/sentry/ILogger;->log(Lio/sentry/SentryLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    const/4 p2, 0x3

    .line 40
    iget-object v1, p0, Lio/sentry/android/core/SentryShakeDetector;->handler:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-virtual {p1, p0, v0, p2, v1}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public stop()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->listener:Lio/sentry/android/core/SentryShakeDetector$Listener;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lio/sentry/android/core/SentryShakeDetector;->shakeCount:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lio/sentry/android/core/SentryShakeDetector;->firstShakeTimestamp:J

    .line 10
    .line 11
    iget-object v0, p0, Lio/sentry/android/core/SentryShakeDetector;->sensorManager:Landroid/hardware/SensorManager;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
