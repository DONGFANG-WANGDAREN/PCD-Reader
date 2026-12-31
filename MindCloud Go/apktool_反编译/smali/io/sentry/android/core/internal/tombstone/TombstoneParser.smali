.class public Lio/sentry/android/core/internal/tombstone/TombstoneParser;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;
    }
.end annotation


# instance fields
.field private final excTypeValueMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final inAppExcludes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final inAppIncludes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final nativeLibraryDir:Ljava/lang/String;

.field private final tombstoneStream:Ljava/io/InputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->excTypeValueMap:Ljava/util/Map;

    .line 4
    iput-object p1, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->tombstoneStream:Ljava/io/InputStream;

    .line 5
    iput-object p2, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->inAppIncludes:Ljava/util/List;

    .line 6
    iput-object p3, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->inAppExcludes:Ljava/util/List;

    .line 7
    iput-object p4, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->nativeLibraryDir:Ljava/lang/String;

    .line 8
    const-string p1, "SIGILL"

    const-string p2, "IllegalInstruction"

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    const-string p1, "SIGTRAP"

    const-string p2, "Trap"

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    const-string p1, "SIGABRT"

    const-string p2, "Abort"

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    const-string p1, "SIGBUS"

    const-string p2, "BusError"

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    const-string p1, "SIGFPE"

    const-string p2, "FloatingPointException"

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    const-string p1, "SIGSEGV"

    const-string p2, "Segfault"

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1, p2, p3}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;-><init>(Ljava/io/InputStream;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$000(J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->formatHex(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private constructMessage(LF1/e;)Lio/sentry/protocol/Message;
    .locals 10

    .line 1
    new-instance v0, Lio/sentry/protocol/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/protocol/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, LF1/e;->d:LF1/d;

    .line 7
    .line 8
    iget v2, p1, LF1/e;->a:I

    .line 9
    .line 10
    iget-object v3, p1, LF1/e;->c:Ljava/util/List;

    .line 11
    .line 12
    new-instance v4, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    check-cast v5, Ljava/lang/CharSequence;

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    const-string v5, " "

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iget-object v4, p1, LF1/e;->d:LF1/d;

    .line 53
    .line 54
    const-string v5, ")"

    .line 55
    .line 56
    const-string v6, " ("

    .line 57
    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    iget-object p1, p1, LF1/e;->e:Ljava/lang/String;

    .line 61
    .line 62
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_1

    .line 69
    .line 70
    const-string v4, ": "

    .line 71
    .line 72
    invoke-virtual {p1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    const-string p1, ""

    .line 78
    .line 79
    :goto_1
    iget-object v4, v1, LF1/d;->b:Ljava/lang/String;

    .line 80
    .line 81
    iget v7, v1, LF1/d;->a:I

    .line 82
    .line 83
    iget-object v8, v1, LF1/d;->d:Ljava/lang/String;

    .line 84
    .line 85
    iget v1, v1, LF1/d;->c:I

    .line 86
    .line 87
    new-instance v9, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string p1, "Fatal signal "

    .line 96
    .line 97
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p1, "), "

    .line 110
    .line 111
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string p1, "), pid = "

    .line 124
    .line 125
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {v0, p1}, Lio/sentry/protocol/Message;->setFormatted(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    return-object v0

    .line 148
    :cond_2
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 149
    .line 150
    new-instance p1, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v1, "Fatal exit pid = "

    .line 153
    .line 154
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {v0, p1}, Lio/sentry/protocol/Message;->setFormatted(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return-object v0
.end method

.method private createDebugMeta(LF1/e;)Lio/sentry/protocol/DebugMeta;
    .locals 11

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LF1/e;->g:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_7

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LF1/b;

    .line 24
    .line 25
    iget-boolean v3, v2, LF1/b;->d:Z

    .line 26
    .line 27
    iget-wide v4, v2, LF1/b;->b:J

    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v3, v2, LF1/b;->e:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-nez v6, :cond_0

    .line 39
    .line 40
    const-string v6, "/dev/"

    .line 41
    .line 42
    invoke-virtual {v3, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v6, v2, LF1/b;->f:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    iget-wide v7, v2, LF1/b;->c:J

    .line 56
    .line 57
    const-wide/16 v9, 0x0

    .line 58
    .line 59
    cmp-long v7, v7, v9

    .line 60
    .line 61
    if-nez v7, :cond_3

    .line 62
    .line 63
    const/4 v7, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const/4 v7, 0x0

    .line 66
    :goto_1
    if-nez v6, :cond_6

    .line 67
    .line 68
    if-eqz v7, :cond_6

    .line 69
    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    iget-object v6, v1, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;->mappingName:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    invoke-virtual {v1, v4, v5}, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;->extendTo(J)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    if-eqz v1, :cond_5

    .line 85
    .line 86
    invoke-virtual {v1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;->toDebugImage()Lio/sentry/protocol/DebugImage;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    :cond_5
    new-instance v1, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;

    .line 96
    .line 97
    invoke-direct {v1, v2}, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;-><init>(LF1/b;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_6
    if-eqz v1, :cond_0

    .line 102
    .line 103
    iget-object v2, v1, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;->mappingName:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_0

    .line 110
    .line 111
    invoke-virtual {v1, v4, v5}, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;->extendTo(J)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_7
    if-eqz v1, :cond_8

    .line 116
    .line 117
    invoke-virtual {v1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser$ModuleAccumulator;->toDebugImage()Lio/sentry/protocol/DebugImage;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_8

    .line 122
    .line 123
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    :cond_8
    new-instance p1, Lio/sentry/protocol/DebugMeta;

    .line 127
    .line 128
    invoke-direct {p1}, Lio/sentry/protocol/DebugMeta;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Lio/sentry/protocol/DebugMeta;->setImages(Ljava/util/List;)V

    .line 132
    .line 133
    .line 134
    return-object p1
.end method

.method private createException(LF1/e;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF1/e;",
            ")",
            "Ljava/util/List<",
            "Lio/sentry/protocol/SentryException;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/sentry/protocol/SentryException;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/protocol/SentryException;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, LF1/e;->d:LF1/d;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v2, v1, LF1/d;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lio/sentry/protocol/SentryException;->setType(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->excTypeValueMap:Ljava/util/Map;

    .line 16
    .line 17
    iget-object v3, v1, LF1/d;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Lio/sentry/protocol/SentryException;->setValue(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->createMechanismFromSignalInfo(LF1/d;)Lio/sentry/protocol/Mechanism;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lio/sentry/protocol/SentryException;->setMechanism(Lio/sentry/protocol/Mechanism;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget p1, p1, LF1/e;->b:I

    .line 36
    .line 37
    int-to-long v1, p1

    .line 38
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Lio/sentry/protocol/SentryException;->setThreadId(Ljava/lang/Long;)V

    .line 43
    .line 44
    .line 45
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    return-object p1
.end method

.method private static createMechanismFromSignalInfo(LF1/d;)Lio/sentry/protocol/Mechanism;
    .locals 4

    .line 1
    new-instance v0, Lio/sentry/protocol/Mechanism;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/protocol/Mechanism;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lio/sentry/android/core/internal/tombstone/NativeExceptionMechanism;->TOMBSTONE:Lio/sentry/android/core/internal/tombstone/NativeExceptionMechanism;

    .line 7
    .line 8
    invoke-virtual {v1}, Lio/sentry/android/core/internal/tombstone/NativeExceptionMechanism;->getValue()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lio/sentry/protocol/Mechanism;->setType(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lio/sentry/protocol/Mechanism;->setHandled(Ljava/lang/Boolean;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lio/sentry/protocol/Mechanism;->setSynthetic(Ljava/lang/Boolean;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iget v2, p0, LF1/d;->a:I

    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "number"

    .line 37
    .line 38
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const-string v2, "name"

    .line 42
    .line 43
    iget-object v3, p0, LF1/d;->b:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget v2, p0, LF1/d;->c:I

    .line 49
    .line 50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const-string v3, "code"

    .line 55
    .line 56
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    const-string v2, "code_name"

    .line 60
    .line 61
    iget-object p0, p0, LF1/d;->d:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v1, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lio/sentry/protocol/Mechanism;->setMeta(Ljava/util/Map;)V

    .line 67
    .line 68
    .line 69
    return-object v0
.end method

.method private createStackTrace(LF1/f;)Lio/sentry/protocol/SentryStackTrace;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, LF1/f;->d:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_7

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, LF1/a;

    .line 23
    .line 24
    iget-object v3, v2, LF1/a;->c:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, v2, LF1/a;->b:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v5, v2, LF1/a;->c:Ljava/lang/String;

    .line 29
    .line 30
    const-string v6, "libart.so"

    .line 31
    .line 32
    invoke-virtual {v3, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v3, "<anonymous"

    .line 40
    .line 41
    invoke-virtual {v5, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v3, Lio/sentry/protocol/SentryStackFrame;

    .line 55
    .line 56
    invoke-direct {v3}, Lio/sentry/protocol/SentryStackFrame;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v5}, Lio/sentry/protocol/SentryStackFrame;->setPackage(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v4}, Lio/sentry/protocol/SentryStackFrame;->setFunction(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-wide v6, v2, LF1/a;->a:J

    .line 66
    .line 67
    invoke-static {v6, v7}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->formatHex(J)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v3, v2}, Lio/sentry/protocol/SentryStackFrame;->setInstructionAddr(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    iget-object v2, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->inAppIncludes:Ljava/util/List;

    .line 84
    .line 85
    iget-object v6, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->inAppExcludes:Ljava/util/List;

    .line 86
    .line 87
    invoke-static {v4, v2, v6}, Lio/sentry/SentryStackTraceFactory;->isInApp(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    :goto_1
    iget-object v4, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->nativeLibraryDir:Ljava/lang/String;

    .line 92
    .line 93
    const/4 v6, 0x1

    .line 94
    const/4 v7, 0x0

    .line 95
    if-eqz v4, :cond_3

    .line 96
    .line 97
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    move v4, v6

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    move v4, v7

    .line 106
    :goto_2
    if-eqz v2, :cond_4

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_6

    .line 113
    .line 114
    :cond_4
    if-eqz v4, :cond_5

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_5
    move v6, v7

    .line 118
    :cond_6
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v3, v2}, Lio/sentry/protocol/SentryStackFrame;->setInApp(Ljava/lang/Boolean;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v7, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_7
    new-instance v1, Lio/sentry/protocol/SentryStackTrace;

    .line 130
    .line 131
    invoke-direct {v1}, Lio/sentry/protocol/SentryStackTrace;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1, v0}, Lio/sentry/protocol/SentryStackTrace;->setFrames(Ljava/util/List;)V

    .line 135
    .line 136
    .line 137
    sget-object v0, Lio/sentry/protocol/SentryStackTrace$InstructionAddressAdjustment;->NONE:Lio/sentry/protocol/SentryStackTrace$InstructionAddressAdjustment;

    .line 138
    .line 139
    invoke-virtual {v1, v0}, Lio/sentry/protocol/SentryStackTrace;->setInstructionAddressAdjustment(Lio/sentry/protocol/SentryStackTrace$InstructionAddressAdjustment;)V

    .line 140
    .line 141
    .line 142
    new-instance v0, Ljava/util/HashMap;

    .line 143
    .line 144
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 145
    .line 146
    .line 147
    iget-object p1, p1, LF1/f;->c:Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-eqz v2, :cond_8

    .line 158
    .line 159
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, LF1/c;

    .line 164
    .line 165
    iget-object v3, v2, LF1/c;->a:Ljava/lang/String;

    .line 166
    .line 167
    iget-wide v4, v2, LF1/c;->b:J

    .line 168
    .line 169
    invoke-static {v4, v5}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->formatHex(J)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_8
    invoke-virtual {v1, v0}, Lio/sentry/protocol/SentryStackTrace;->setRegisters(Ljava/util/Map;)V

    .line 178
    .line 179
    .line 180
    return-object v1
.end method

.method private createThreads(LF1/e;Lio/sentry/protocol/SentryException;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF1/e;",
            "Lio/sentry/protocol/SentryException;",
            ")",
            "Ljava/util/List<",
            "Lio/sentry/protocol/SentryThread;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, LF1/e;->f:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, LF1/f;

    .line 33
    .line 34
    new-instance v4, Lio/sentry/protocol/SentryThread;

    .line 35
    .line 36
    invoke-direct {v4}, Lio/sentry/protocol/SentryThread;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    int-to-long v5, v2

    .line 50
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v4, v2}, Lio/sentry/protocol/SentryThread;->setId(Ljava/lang/Long;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, v3, LF1/f;->b:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v4, v2}, Lio/sentry/protocol/SentryThread;->setName(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, v3}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->createStackTrace(LF1/f;)Lio/sentry/protocol/SentryStackTrace;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v4, v2}, Lio/sentry/protocol/SentryThread;->setStacktrace(Lio/sentry/protocol/SentryStackTrace;)V

    .line 67
    .line 68
    .line 69
    iget v5, p1, LF1/e;->b:I

    .line 70
    .line 71
    iget v3, v3, LF1/f;->a:I

    .line 72
    .line 73
    if-ne v5, v3, :cond_0

    .line 74
    .line 75
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 76
    .line 77
    invoke-virtual {v4, v3}, Lio/sentry/protocol/SentryThread;->setCrashed(Ljava/lang/Boolean;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v2}, Lio/sentry/protocol/SentryException;->setStacktrace(Lio/sentry/protocol/SentryStackTrace;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    return-object v0
.end method

.method private static formatHex(J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "0x%x"

    .line 10
    .line 11
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->tombstoneStream:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public parse()Lio/sentry/SentryEvent;
    .locals 34

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->tombstoneStream:Ljava/io/InputStream;

    if-eqz v1, :cond_26

    .line 2
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v3, 0x2000

    .line 3
    new-array v3, v3, [B

    .line 4
    :goto_0
    invoke-virtual {v1, v3}, Ljava/io/InputStream;->read([B)I

    move-result v4

    const/4 v5, -0x1

    const/4 v6, 0x0

    if-eq v4, v5, :cond_0

    .line 5
    invoke-virtual {v2, v3, v6, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_0

    .line 6
    :cond_0
    new-instance v1, LG1/a;

    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v2

    invoke-direct {v1, v2}, LG1/a;-><init>([B)V

    .line 7
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 8
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 9
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 10
    new-instance v15, Ljava/util/HashMap;

    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 11
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 12
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 13
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 14
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 15
    const-string v7, ""

    const/4 v8, 0x0

    move v9, v6

    move-object v12, v7

    move-object v11, v8

    move v8, v9

    .line 16
    :goto_1
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v16

    if-eqz v16, :cond_25

    ushr-int/lit8 v6, v16, 0x3

    move-object/from16 v18, v7

    and-int/lit8 v7, v16, 0x7

    move/from16 v16, v8

    const/16 v19, 0x6

    packed-switch v6, :pswitch_data_0

    .line 17
    :pswitch_0
    invoke-virtual {v1, v7}, LG1/a;->k(I)V

    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    goto/16 :goto_b

    :pswitch_1
    const/4 v8, 0x2

    .line 18
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 19
    invoke-virtual {v1}, LG1/a;->g()LG1/a;

    move-result-object v6

    .line 20
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 21
    :goto_2
    invoke-virtual {v6}, LG1/a;->i()I

    move-result v8

    if-eqz v8, :cond_7

    move-object/from16 v22, v1

    ushr-int/lit8 v1, v8, 0x3

    and-int/lit8 v8, v8, 0x7

    move/from16 v23, v9

    const/4 v9, 0x1

    if-eq v1, v9, :cond_6

    const/4 v9, 0x2

    if-eq v1, v9, :cond_1

    .line 22
    invoke-virtual {v6, v8}, LG1/a;->k(I)V

    move-object/from16 v19, v6

    goto :goto_5

    .line 23
    :cond_1
    invoke-static {v1, v9, v8}, LG1/a;->d(III)V

    .line 24
    invoke-virtual {v6}, LG1/a;->g()LG1/a;

    move-result-object v1

    .line 25
    :goto_3
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v8

    if-eqz v8, :cond_5

    ushr-int/lit8 v9, v8, 0x3

    and-int/lit8 v8, v8, 0x7

    move-object/from16 v19, v6

    const/4 v6, 0x1

    if-eq v9, v6, :cond_4

    const/4 v6, 0x2

    if-eq v9, v6, :cond_3

    const/4 v6, 0x3

    if-eq v9, v6, :cond_2

    .line 26
    invoke-virtual {v1, v8}, LG1/a;->k(I)V

    goto :goto_4

    :cond_2
    const/4 v6, 0x0

    .line 27
    invoke-static {v9, v6, v8}, LG1/a;->d(III)V

    .line 28
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_4

    :cond_3
    const/4 v6, 0x0

    .line 29
    invoke-static {v9, v6, v8}, LG1/a;->d(III)V

    .line 30
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_4

    :cond_4
    const/4 v6, 0x2

    .line 31
    invoke-static {v9, v6, v8}, LG1/a;->d(III)V

    .line 32
    invoke-virtual {v1}, LG1/a;->g()LG1/a;

    move-result-object v6

    invoke-static {v6}, LV/i;->c(LG1/a;)LF1/a;

    :goto_4
    move-object/from16 v6, v19

    const/4 v9, 0x2

    goto :goto_3

    :cond_5
    move-object/from16 v19, v6

    .line 33
    new-instance v1, Lb2/g;

    const/4 v6, 0x4

    .line 34
    invoke-direct {v1, v6}, Lb2/g;-><init>(I)V

    .line 35
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_5
    const/4 v9, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v19, v6

    const/4 v9, 0x0

    .line 36
    invoke-static {v1, v9, v8}, LG1/a;->d(III)V

    .line 37
    invoke-virtual/range {v19 .. v19}, LG1/a;->j()J

    :goto_6
    move-object/from16 v6, v19

    move-object/from16 v1, v22

    move/from16 v9, v23

    goto :goto_2

    :cond_7
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 38
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    :goto_7
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    :cond_8
    :goto_8
    move/from16 v8, v16

    goto/16 :goto_22

    :pswitch_2
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v8, 0x2

    const/4 v9, 0x0

    .line 39
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 40
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    invoke-static {v1, v2}, LV/i;->e(LG1/a;Ljava/util/HashMap;)V

    goto :goto_a

    :pswitch_3
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 41
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 42
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    move-result-wide v6

    long-to-int v1, v6

    .line 43
    invoke-static/range {v19 .. v19}, LM/i;->b(I)[I

    move-result-object v6

    .line 44
    array-length v7, v6

    const/4 v8, 0x0

    :goto_9
    if-ge v8, v7, :cond_a

    aget v9, v6, v8

    .line 45
    invoke-static {v9}, LM/i;->a(I)I

    move-result v9

    if-ne v9, v1, :cond_9

    goto :goto_a

    :cond_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_a
    :goto_a
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    :goto_b
    move/from16 v8, v16

    :goto_c
    const/4 v9, 0x0

    goto/16 :goto_22

    :pswitch_4
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 46
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 47
    invoke-virtual/range {v22 .. v22}, LG1/a;->e()Z

    goto :goto_7

    :pswitch_5
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 48
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 49
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    goto :goto_a

    :pswitch_6
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 50
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 51
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    .line 52
    :goto_d
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v6

    if-eqz v6, :cond_d

    ushr-int/lit8 v7, v6, 0x3

    and-int/lit8 v6, v6, 0x7

    const/4 v9, 0x1

    if-eq v7, v9, :cond_c

    if-eq v7, v8, :cond_b

    .line 53
    invoke-virtual {v1, v6}, LG1/a;->k(I)V

    goto :goto_d

    .line 54
    :cond_b
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 55
    invoke-virtual {v1}, LG1/a;->f()[B

    goto :goto_d

    .line 56
    :cond_c
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 57
    invoke-virtual {v1}, LG1/a;->f()[B

    goto :goto_d

    .line 58
    :cond_d
    new-instance v1, LL1/g;

    .line 59
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 60
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :pswitch_7
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 61
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 62
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    goto :goto_a

    :pswitch_8
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 63
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 64
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    .line 65
    :goto_e
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v6

    if-eqz v6, :cond_12

    ushr-int/lit8 v7, v6, 0x3

    and-int/lit8 v6, v6, 0x7

    const/4 v9, 0x1

    if-eq v7, v9, :cond_11

    if-eq v7, v8, :cond_10

    const/4 v9, 0x3

    if-eq v7, v9, :cond_f

    const/4 v9, 0x4

    if-eq v7, v9, :cond_e

    .line 66
    invoke-virtual {v1, v6}, LG1/a;->k(I)V

    goto :goto_f

    :cond_e
    const/4 v9, 0x0

    .line 67
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 68
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_f

    :cond_f
    const/4 v9, 0x0

    .line 69
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 70
    invoke-virtual {v1}, LG1/a;->h()Ljava/lang/String;

    goto :goto_f

    :cond_10
    const/4 v9, 0x0

    .line 71
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 72
    invoke-virtual {v1}, LG1/a;->h()Ljava/lang/String;

    goto :goto_f

    :cond_11
    const/4 v9, 0x0

    .line 73
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 74
    invoke-virtual {v1}, LG1/a;->j()J

    :goto_f
    const/4 v8, 0x2

    goto :goto_e

    .line 75
    :cond_12
    new-instance v1, Lb2/g;

    const/4 v6, 0x2

    .line 76
    invoke-direct {v1, v6}, Lb2/g;-><init>(I)V

    .line 77
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_a

    :pswitch_9
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 78
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 79
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    .line 80
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 81
    :goto_10
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v7

    if-eqz v7, :cond_16

    ushr-int/lit8 v8, v7, 0x3

    and-int/lit8 v7, v7, 0x7

    const/4 v9, 0x1

    if-eq v8, v9, :cond_15

    const/4 v9, 0x2

    if-eq v8, v9, :cond_13

    .line 82
    invoke-virtual {v1, v7}, LG1/a;->k(I)V

    move-object/from16 v19, v1

    move v1, v9

    goto/16 :goto_14

    .line 83
    :cond_13
    invoke-static {v8, v9, v7}, LG1/a;->d(III)V

    .line 84
    invoke-virtual {v1}, LG1/a;->g()LG1/a;

    move-result-object v7

    .line 85
    :goto_11
    invoke-virtual {v7}, LG1/a;->i()I

    move-result v8

    if-eqz v8, :cond_14

    ushr-int/lit8 v9, v8, 0x3

    and-int/lit8 v8, v8, 0x7

    packed-switch v9, :pswitch_data_1

    .line 86
    invoke-virtual {v7, v8}, LG1/a;->k(I)V

    move-object/from16 v19, v1

    :goto_12
    const/4 v1, 0x2

    goto :goto_13

    :pswitch_a
    move-object/from16 v19, v1

    const/4 v1, 0x2

    .line 87
    invoke-static {v9, v1, v8}, LG1/a;->d(III)V

    .line 88
    invoke-virtual {v7}, LG1/a;->h()Ljava/lang/String;

    goto :goto_13

    :pswitch_b
    move-object/from16 v19, v1

    const/4 v1, 0x2

    .line 89
    invoke-static {v9, v1, v8}, LG1/a;->d(III)V

    .line 90
    invoke-virtual {v7}, LG1/a;->h()Ljava/lang/String;

    goto :goto_12

    :pswitch_c
    move-object/from16 v19, v1

    const/4 v1, 0x0

    .line 91
    invoke-static {v9, v1, v8}, LG1/a;->d(III)V

    .line 92
    invoke-virtual {v7}, LG1/a;->j()J

    goto :goto_12

    :pswitch_d
    move-object/from16 v19, v1

    const/4 v1, 0x0

    .line 93
    invoke-static {v9, v1, v8}, LG1/a;->d(III)V

    .line 94
    invoke-virtual {v7}, LG1/a;->j()J

    goto :goto_12

    :pswitch_e
    move-object/from16 v19, v1

    const/4 v1, 0x0

    .line 95
    invoke-static {v9, v1, v8}, LG1/a;->d(III)V

    .line 96
    invoke-virtual {v7}, LG1/a;->j()J

    goto :goto_12

    :pswitch_f
    move-object/from16 v19, v1

    const/4 v1, 0x2

    .line 97
    invoke-static {v9, v1, v8}, LG1/a;->d(III)V

    .line 98
    invoke-virtual {v7}, LG1/a;->h()Ljava/lang/String;

    :goto_13
    move-object/from16 v1, v19

    goto :goto_11

    :cond_14
    move-object/from16 v19, v1

    const/4 v1, 0x2

    .line 99
    new-instance v7, Lb2/g;

    const/4 v8, 0x3

    .line 100
    invoke-direct {v7, v8}, Lb2/g;-><init>(I)V

    .line 101
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_15
    move-object/from16 v19, v1

    const/4 v1, 0x2

    .line 102
    invoke-static {v8, v1, v7}, LG1/a;->d(III)V

    .line 103
    invoke-virtual/range {v19 .. v19}, LG1/a;->h()Ljava/lang/String;

    :goto_14
    move-object/from16 v1, v19

    goto/16 :goto_10

    .line 104
    :cond_16
    new-instance v1, LL1/g;

    .line 105
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 106
    invoke-static {v6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 107
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_a

    :pswitch_10
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v1, 0x2

    .line 108
    invoke-static {v6, v1, v7}, LG1/a;->d(III)V

    .line 109
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    const-wide/16 v6, 0x0

    move-wide/from16 v25, v6

    move-wide/from16 v27, v25

    move-wide/from16 v29, v27

    move-object/from16 v32, v18

    move-object/from16 v33, v32

    const/16 v31, 0x0

    .line 110
    :goto_15
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v6

    if-eqz v6, :cond_17

    ushr-int/lit8 v7, v6, 0x3

    and-int/lit8 v6, v6, 0x7

    packed-switch v7, :pswitch_data_2

    .line 111
    invoke-virtual {v1, v6}, LG1/a;->k(I)V

    goto :goto_15

    :pswitch_11
    const/4 v9, 0x0

    .line 112
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 113
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_15

    :pswitch_12
    const/4 v8, 0x2

    const/4 v9, 0x0

    .line 114
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 115
    invoke-virtual {v1}, LG1/a;->h()Ljava/lang/String;

    move-result-object v33

    goto :goto_15

    :pswitch_13
    const/4 v8, 0x2

    const/4 v9, 0x0

    .line 116
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 117
    invoke-virtual {v1}, LG1/a;->h()Ljava/lang/String;

    move-result-object v32

    goto :goto_15

    :pswitch_14
    const/4 v9, 0x0

    .line 118
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 119
    invoke-virtual {v1}, LG1/a;->e()Z

    goto :goto_15

    :pswitch_15
    const/4 v9, 0x0

    .line 120
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 121
    invoke-virtual {v1}, LG1/a;->e()Z

    goto :goto_15

    :pswitch_16
    const/4 v9, 0x0

    .line 122
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 123
    invoke-virtual {v1}, LG1/a;->e()Z

    move-result v6

    move/from16 v31, v6

    goto :goto_15

    :pswitch_17
    const/4 v9, 0x0

    .line 124
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 125
    invoke-virtual {v1}, LG1/a;->j()J

    move-result-wide v6

    move-wide/from16 v29, v6

    goto :goto_15

    :pswitch_18
    const/4 v9, 0x0

    .line 126
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 127
    invoke-virtual {v1}, LG1/a;->j()J

    move-result-wide v6

    move-wide/from16 v27, v6

    goto :goto_15

    :pswitch_19
    const/4 v9, 0x0

    .line 128
    invoke-static {v7, v9, v6}, LG1/a;->d(III)V

    .line 129
    invoke-virtual {v1}, LG1/a;->j()J

    move-result-wide v6

    move-wide/from16 v25, v6

    goto :goto_15

    .line 130
    :cond_17
    new-instance v24, LF1/b;

    invoke-direct/range {v24 .. v33}, LF1/b;-><init>(JJJZLjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v24

    .line 131
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_a

    :pswitch_1a
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 132
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 133
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    invoke-static {v1, v15}, LV/i;->e(LG1/a;Ljava/util/HashMap;)V

    goto/16 :goto_a

    :pswitch_1b
    move-object/from16 v22, v1

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 134
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 135
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    .line 136
    :goto_16
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v6

    if-eqz v6, :cond_22

    ushr-int/lit8 v7, v6, 0x3

    and-int/lit8 v6, v6, 0x7

    const/4 v9, 0x1

    if-eq v7, v9, :cond_21

    if-eq v7, v8, :cond_19

    .line 137
    invoke-virtual {v1, v6}, LG1/a;->k(I)V

    :cond_18
    move-object/from16 v24, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    goto/16 :goto_1e

    .line 138
    :cond_19
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 139
    invoke-virtual {v1}, LG1/a;->g()LG1/a;

    move-result-object v6

    .line 140
    :goto_17
    invoke-virtual {v6}, LG1/a;->i()I

    move-result v7

    if-eqz v7, :cond_18

    ushr-int/lit8 v9, v7, 0x3

    and-int/lit8 v7, v7, 0x7

    move-object/from16 v24, v1

    const/4 v1, 0x1

    if-eq v9, v1, :cond_1e

    if-eq v9, v8, :cond_1c

    const/4 v1, 0x3

    if-eq v9, v1, :cond_1a

    .line 141
    invoke-virtual {v6, v7}, LG1/a;->k(I)V

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    goto/16 :goto_1d

    .line 142
    :cond_1a
    invoke-static {v9, v8, v7}, LG1/a;->d(III)V

    .line 143
    invoke-virtual {v6}, LG1/a;->g()LG1/a;

    move-result-object v7

    .line 144
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 145
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 146
    :goto_18
    invoke-virtual {v7}, LG1/a;->i()I

    move-result v21

    if-eqz v21, :cond_1b

    ushr-int/lit8 v1, v21, 0x3

    move-object/from16 v26, v2

    and-int/lit8 v2, v21, 0x7

    packed-switch v1, :pswitch_data_3

    .line 147
    invoke-virtual {v7, v2}, LG1/a;->k(I)V

    move-object/from16 v21, v3

    goto :goto_19

    :pswitch_1c
    move-object/from16 v21, v3

    const/4 v3, 0x2

    .line 148
    invoke-static {v1, v3, v2}, LG1/a;->d(III)V

    .line 149
    invoke-virtual {v7}, LG1/a;->g()LG1/a;

    move-result-object v1

    invoke-static {v1}, LV/i;->c(LG1/a;)LF1/a;

    move-result-object v1

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :pswitch_1d
    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 150
    invoke-static {v1, v3, v2}, LG1/a;->d(III)V

    .line 151
    invoke-virtual {v7}, LG1/a;->j()J

    goto :goto_1a

    :pswitch_1e
    move-object/from16 v21, v3

    const/4 v3, 0x2

    .line 152
    invoke-static {v1, v3, v2}, LG1/a;->d(III)V

    .line 153
    invoke-virtual {v7}, LG1/a;->g()LG1/a;

    move-result-object v1

    invoke-static {v1}, LV/i;->c(LG1/a;)LF1/a;

    move-result-object v1

    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_19
    const/4 v3, 0x0

    goto :goto_1a

    :pswitch_1f
    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 154
    invoke-static {v1, v3, v2}, LG1/a;->d(III)V

    .line 155
    invoke-virtual {v7}, LG1/a;->j()J

    goto :goto_1a

    :pswitch_20
    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 156
    invoke-static {v1, v3, v2}, LG1/a;->d(III)V

    .line 157
    invoke-virtual {v7}, LG1/a;->j()J

    goto :goto_1a

    :pswitch_21
    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 158
    invoke-static {v1, v3, v2}, LG1/a;->d(III)V

    .line 159
    invoke-virtual {v7}, LG1/a;->j()J

    :goto_1a
    move-object/from16 v3, v21

    move-object/from16 v2, v26

    const/4 v1, 0x3

    goto :goto_18

    :cond_1b
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 160
    invoke-static {v8}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 161
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    goto :goto_1d

    :cond_1c
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 162
    invoke-static {v9, v3, v7}, LG1/a;->d(III)V

    .line 163
    invoke-virtual {v6}, LG1/a;->j()J

    move-result-wide v1

    long-to-int v1, v1

    .line 164
    invoke-static/range {v19 .. v19}, LM/i;->b(I)[I

    move-result-object v2

    .line 165
    array-length v3, v2

    const/4 v7, 0x0

    :goto_1b
    if-ge v7, v3, :cond_20

    aget v8, v2, v7

    .line 166
    invoke-static {v8}, LM/i;->a(I)I

    move-result v8

    if-ne v8, v1, :cond_1d

    goto :goto_1d

    :cond_1d
    add-int/lit8 v7, v7, 0x1

    goto :goto_1b

    :cond_1e
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    const/4 v3, 0x0

    .line 167
    invoke-static {v9, v3, v7}, LG1/a;->d(III)V

    .line 168
    invoke-virtual {v6}, LG1/a;->j()J

    move-result-wide v1

    long-to-int v1, v1

    const/16 v20, 0x2

    .line 169
    invoke-static/range {v20 .. v20}, LM/i;->b(I)[I

    move-result-object v2

    .line 170
    array-length v3, v2

    const/4 v7, 0x0

    :goto_1c
    if-ge v7, v3, :cond_20

    aget v8, v2, v7

    .line 171
    invoke-static {v8}, LM/i;->a(I)I

    move-result v8

    if-ne v8, v1, :cond_1f

    goto :goto_1d

    :cond_1f
    add-int/lit8 v7, v7, 0x1

    goto :goto_1c

    :cond_20
    :goto_1d
    move-object/from16 v3, v21

    move-object/from16 v1, v24

    move-object/from16 v2, v26

    const/4 v8, 0x2

    goto/16 :goto_17

    :cond_21
    move-object/from16 v24, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    .line 172
    invoke-static {v7, v8, v6}, LG1/a;->d(III)V

    .line 173
    invoke-virtual/range {v24 .. v24}, LG1/a;->h()Ljava/lang/String;

    :goto_1e
    move-object/from16 v3, v21

    move-object/from16 v1, v24

    move-object/from16 v2, v26

    goto/16 :goto_16

    :cond_22
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    .line 174
    new-instance v1, Lb2/g;

    const/4 v2, 0x1

    .line 175
    invoke-direct {v1, v2}, Lb2/g;-><init>(I)V

    .line 176
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_b

    :pswitch_22
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 177
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 178
    invoke-virtual/range {v22 .. v22}, LG1/a;->h()Ljava/lang/String;

    move-result-object v12

    goto/16 :goto_b

    :pswitch_23
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 179
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 180
    invoke-virtual/range {v22 .. v22}, LG1/a;->g()LG1/a;

    move-result-object v1

    move-object/from16 v6, v18

    move-object v7, v6

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 181
    :goto_1f
    invoke-virtual {v1}, LG1/a;->i()I

    move-result v8

    if-eqz v8, :cond_23

    ushr-int/lit8 v9, v8, 0x3

    and-int/lit8 v8, v8, 0x7

    packed-switch v9, :pswitch_data_4

    .line 182
    invoke-virtual {v1, v8}, LG1/a;->k(I)V

    :goto_20
    const/16 v20, 0x2

    goto :goto_1f

    :pswitch_24
    const/4 v11, 0x2

    .line 183
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 184
    invoke-virtual {v1}, LG1/a;->g()LG1/a;

    move-result-object v8

    invoke-static {v8}, LV/i;->d(LG1/a;)LL1/g;

    goto :goto_20

    :pswitch_25
    const/4 v11, 0x0

    .line 185
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 186
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_20

    :pswitch_26
    const/4 v11, 0x0

    .line 187
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 188
    invoke-virtual {v1}, LG1/a;->e()Z

    goto :goto_20

    :pswitch_27
    const/4 v11, 0x0

    .line 189
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 190
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_20

    :pswitch_28
    const/4 v11, 0x0

    .line 191
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 192
    invoke-virtual {v1}, LG1/a;->j()J

    goto :goto_20

    :pswitch_29
    const/4 v11, 0x0

    .line 193
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 194
    invoke-virtual {v1}, LG1/a;->e()Z

    goto :goto_20

    :pswitch_2a
    const/4 v7, 0x2

    const/4 v11, 0x0

    .line 195
    invoke-static {v9, v7, v8}, LG1/a;->d(III)V

    .line 196
    invoke-virtual {v1}, LG1/a;->h()Ljava/lang/String;

    move-result-object v8

    move/from16 v20, v7

    move-object v7, v8

    goto :goto_1f

    :pswitch_2b
    const/4 v11, 0x0

    const/16 v20, 0x2

    .line 197
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 198
    invoke-virtual {v1}, LG1/a;->j()J

    move-result-wide v8

    long-to-int v3, v8

    goto :goto_1f

    :pswitch_2c
    const/4 v6, 0x2

    const/4 v11, 0x0

    .line 199
    invoke-static {v9, v6, v8}, LG1/a;->d(III)V

    .line 200
    invoke-virtual {v1}, LG1/a;->h()Ljava/lang/String;

    move-result-object v8

    move/from16 v20, v6

    move-object v6, v8

    goto :goto_1f

    :pswitch_2d
    const/4 v11, 0x0

    const/16 v20, 0x2

    .line 201
    invoke-static {v9, v11, v8}, LG1/a;->d(III)V

    .line 202
    invoke-virtual {v1}, LG1/a;->j()J

    move-result-wide v8

    long-to-int v2, v8

    goto :goto_1f

    .line 203
    :cond_23
    new-instance v1, LF1/d;

    invoke-direct {v1, v2, v3, v6, v7}, LF1/d;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    move-object v11, v1

    goto/16 :goto_b

    :pswitch_2e
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 204
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 205
    invoke-virtual/range {v22 .. v22}, LG1/a;->h()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_b

    :pswitch_2f
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 206
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 207
    invoke-virtual/range {v22 .. v22}, LG1/a;->h()Ljava/lang/String;

    goto/16 :goto_b

    :pswitch_30
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 208
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 209
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    goto/16 :goto_8

    :pswitch_31
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    const/4 v9, 0x0

    .line 210
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 211
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    move-result-wide v1

    long-to-int v1, v1

    move/from16 v23, v1

    goto/16 :goto_8

    :pswitch_32
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 212
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 213
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    move-result-wide v1

    long-to-int v8, v1

    goto/16 :goto_c

    :pswitch_33
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 214
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 215
    invoke-virtual/range {v22 .. v22}, LG1/a;->h()Ljava/lang/String;

    goto/16 :goto_b

    :pswitch_34
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 216
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 217
    invoke-virtual/range {v22 .. v22}, LG1/a;->h()Ljava/lang/String;

    goto/16 :goto_b

    :pswitch_35
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v8, 0x2

    .line 218
    invoke-static {v6, v8, v7}, LG1/a;->d(III)V

    .line 219
    invoke-virtual/range {v22 .. v22}, LG1/a;->h()Ljava/lang/String;

    goto/16 :goto_b

    :pswitch_36
    move-object/from16 v22, v1

    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v23, v9

    const/4 v9, 0x0

    .line 220
    invoke-static {v6, v9, v7}, LG1/a;->d(III)V

    .line 221
    invoke-virtual/range {v22 .. v22}, LG1/a;->j()J

    move-result-wide v1

    long-to-int v1, v1

    .line 222
    invoke-static/range {v19 .. v19}, LM/i;->b(I)[I

    move-result-object v2

    .line 223
    array-length v3, v2

    move v6, v9

    :goto_21
    if-ge v6, v3, :cond_8

    aget v7, v2, v6

    .line 224
    invoke-static {v7}, LM/i;->a(I)I

    move-result v7

    if-ne v7, v1, :cond_24

    goto/16 :goto_8

    :cond_24
    add-int/lit8 v6, v6, 0x1

    goto :goto_21

    :goto_22
    move v6, v9

    move-object/from16 v7, v18

    move-object/from16 v3, v21

    move-object/from16 v1, v22

    move/from16 v9, v23

    move-object/from16 v2, v26

    goto/16 :goto_1

    :cond_25
    move-object/from16 v26, v2

    move-object/from16 v21, v3

    move/from16 v16, v8

    move/from16 v23, v9

    .line 225
    new-instance v7, LF1/e;

    move-object/from16 v18, v4

    move-object/from16 v19, v5

    move-object/from16 v17, v21

    move-object/from16 v16, v26

    invoke-direct/range {v7 .. v19}, LF1/e;-><init>(IILjava/util/ArrayList;LF1/d;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 226
    invoke-virtual {v0, v7}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->parse(LF1/e;)Lio/sentry/SentryEvent;

    move-result-object v1

    return-object v1

    .line 227
    :cond_26
    new-instance v1, Ljava/io/IOException;

    const-string v2, "No InputStream provided; use parse(Tombstone) instead."

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_23
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_22
        :pswitch_1b
        :pswitch_1a
        :pswitch_10
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
    .end packed-switch
.end method

.method public parse(LF1/e;)Lio/sentry/SentryEvent;
    .locals 3

    .line 228
    new-instance v0, Lio/sentry/SentryEvent;

    invoke-direct {v0}, Lio/sentry/SentryEvent;-><init>()V

    .line 229
    sget-object v1, Lio/sentry/SentryLevel;->FATAL:Lio/sentry/SentryLevel;

    invoke-virtual {v0, v1}, Lio/sentry/SentryEvent;->setLevel(Lio/sentry/SentryLevel;)V

    .line 230
    const-string v1, "native"

    invoke-virtual {v0, v1}, Lio/sentry/SentryBaseEvent;->setPlatform(Ljava/lang/String;)V

    .line 231
    invoke-direct {p0, p1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->constructMessage(LF1/e;)Lio/sentry/protocol/Message;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/sentry/SentryEvent;->setMessage(Lio/sentry/protocol/Message;)V

    .line 232
    invoke-direct {p0, p1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->createDebugMeta(LF1/e;)Lio/sentry/protocol/DebugMeta;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/sentry/SentryBaseEvent;->setDebugMeta(Lio/sentry/protocol/DebugMeta;)V

    .line 233
    invoke-direct {p0, p1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->createException(LF1/e;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/sentry/SentryEvent;->setExceptions(Ljava/util/List;)V

    .line 234
    invoke-virtual {v0}, Lio/sentry/SentryEvent;->getExceptions()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/protocol/SentryException;

    invoke-direct {p0, p1, v1}, Lio/sentry/android/core/internal/tombstone/TombstoneParser;->createThreads(LF1/e;Lio/sentry/protocol/SentryException;)Ljava/util/List;

    move-result-object p1

    .line 235
    invoke-virtual {v0, p1}, Lio/sentry/SentryEvent;->setThreads(Ljava/util/List;)V

    return-object v0
.end method
