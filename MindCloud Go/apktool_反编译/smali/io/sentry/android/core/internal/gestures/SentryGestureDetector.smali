.class public final Lio/sentry/android/core/internal/gestures/SentryGestureDetector;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private currentDownEvent:Landroid/view/MotionEvent;

.field private downX:F

.field private downY:F

.field private ignoreUpEvent:Z

.field private isInTapRegion:Z

.field private lastX:F

.field private lastY:F

.field private final listener:Landroid/view/GestureDetector$OnGestureListener;

.field private final maximumFlingVelocity:I

.field private final minimumFlingVelocity:I

.field private final touchSlopSquare:I

.field private velocityTracker:Landroid/view/VelocityTracker;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->listener:Landroid/view/GestureDetector$OnGestureListener;

    .line 5
    .line 6
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    mul-int/2addr p2, p2

    .line 15
    iput p2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->touchSlopSquare:I

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iput p2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->minimumFlingVelocity:I

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->maximumFlingVelocity:I

    .line 28
    .line 29
    return-void
.end method

.method private endGesture()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->currentDownEvent:Landroid/view/MotionEvent;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->currentDownEvent:Landroid/view/MotionEvent;

    .line 10
    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public onTouchEvent(Landroid/view/MotionEvent;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 14
    .line 15
    :cond_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/view/VelocityTracker;->clear()V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 25
    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v0, :cond_b

    .line 30
    .line 31
    if-eq v0, v1, :cond_6

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    if-eq v0, v3, :cond_4

    .line 35
    .line 36
    const/4 p1, 0x3

    .line 37
    if-eq v0, p1, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x5

    .line 40
    if-eq v0, p1, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iput-boolean v2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->isInTapRegion:Z

    .line 44
    .line 45
    iput-boolean v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->ignoreUpEvent:Z

    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    invoke-direct {p0}, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->endGesture()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iget v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->downX:F

    .line 61
    .line 62
    sub-float v3, v0, v3

    .line 63
    .line 64
    iget v4, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->downY:F

    .line 65
    .line 66
    sub-float v4, v1, v4

    .line 67
    .line 68
    mul-float/2addr v3, v3

    .line 69
    mul-float/2addr v4, v4

    .line 70
    add-float/2addr v4, v3

    .line 71
    iget v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->touchSlopSquare:I

    .line 72
    .line 73
    int-to-float v3, v3

    .line 74
    cmpl-float v3, v4, v3

    .line 75
    .line 76
    if-lez v3, :cond_5

    .line 77
    .line 78
    iget v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->lastX:F

    .line 79
    .line 80
    sub-float/2addr v3, v0

    .line 81
    iget v4, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->lastY:F

    .line 82
    .line 83
    sub-float/2addr v4, v1

    .line 84
    iget-object v5, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->listener:Landroid/view/GestureDetector$OnGestureListener;

    .line 85
    .line 86
    iget-object v6, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->currentDownEvent:Landroid/view/MotionEvent;

    .line 87
    .line 88
    invoke-interface {v5, v6, p1, v3, v4}, Landroid/view/GestureDetector$OnGestureListener;->onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z

    .line 89
    .line 90
    .line 91
    iput-boolean v2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->isInTapRegion:Z

    .line 92
    .line 93
    iput v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->lastX:F

    .line 94
    .line 95
    iput v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->lastY:F

    .line 96
    .line 97
    :cond_5
    :goto_0
    return-void

    .line 98
    :cond_6
    iget-boolean v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->ignoreUpEvent:Z

    .line 99
    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    invoke-direct {p0}, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->endGesture()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_7
    iget-boolean v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->isInTapRegion:Z

    .line 107
    .line 108
    if-eqz v0, :cond_8

    .line 109
    .line 110
    iget-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->listener:Landroid/view/GestureDetector$OnGestureListener;

    .line 111
    .line 112
    invoke-interface {v0, p1}, Landroid/view/GestureDetector$OnGestureListener;->onSingleTapUp(Landroid/view/MotionEvent;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_8
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    iget-object v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 121
    .line 122
    iget v2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->maximumFlingVelocity:I

    .line 123
    .line 124
    int-to-float v2, v2

    .line 125
    const/16 v3, 0x3e8

    .line 126
    .line 127
    invoke-virtual {v1, v3, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 128
    .line 129
    .line 130
    iget-object v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 131
    .line 132
    invoke-virtual {v1, v0}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    iget-object v2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 137
    .line 138
    invoke-virtual {v2, v0}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    iget v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->minimumFlingVelocity:I

    .line 147
    .line 148
    int-to-float v3, v3

    .line 149
    cmpl-float v2, v2, v3

    .line 150
    .line 151
    if-gtz v2, :cond_9

    .line 152
    .line 153
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    iget v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->minimumFlingVelocity:I

    .line 158
    .line 159
    int-to-float v3, v3

    .line 160
    cmpl-float v2, v2, v3

    .line 161
    .line 162
    if-lez v2, :cond_a

    .line 163
    .line 164
    :cond_9
    iget-object v2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->listener:Landroid/view/GestureDetector$OnGestureListener;

    .line 165
    .line 166
    iget-object v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->currentDownEvent:Landroid/view/MotionEvent;

    .line 167
    .line 168
    invoke-interface {v2, v3, p1, v1, v0}, Landroid/view/GestureDetector$OnGestureListener;->onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z

    .line 169
    .line 170
    .line 171
    :cond_a
    :goto_1
    invoke-direct {p0}, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->endGesture()V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_b
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    iput v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->downX:F

    .line 180
    .line 181
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    iput v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->downY:F

    .line 186
    .line 187
    iget v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->downX:F

    .line 188
    .line 189
    iput v3, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->lastX:F

    .line 190
    .line 191
    iput v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->lastY:F

    .line 192
    .line 193
    iput-boolean v1, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->isInTapRegion:Z

    .line 194
    .line 195
    iput-boolean v2, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->ignoreUpEvent:Z

    .line 196
    .line 197
    iget-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->currentDownEvent:Landroid/view/MotionEvent;

    .line 198
    .line 199
    if-eqz v0, :cond_c

    .line 200
    .line 201
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 202
    .line 203
    .line 204
    :cond_c
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    iput-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->currentDownEvent:Landroid/view/MotionEvent;

    .line 209
    .line 210
    iget-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->listener:Landroid/view/GestureDetector$OnGestureListener;

    .line 211
    .line 212
    invoke-interface {v0, p1}, Landroid/view/GestureDetector$OnGestureListener;->onDown(Landroid/view/MotionEvent;)Z

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->endGesture()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lio/sentry/android/core/internal/gestures/SentryGestureDetector;->velocityTracker:Landroid/view/VelocityTracker;

    .line 13
    .line 14
    :cond_0
    return-void
.end method
