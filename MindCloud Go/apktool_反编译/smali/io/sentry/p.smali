.class public final synthetic Lio/sentry/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Lio/sentry/ISerializer;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/Attachment;JLio/sentry/ISerializer;Lio/sentry/ILogger;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lio/sentry/p;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/p;->d:Ljava/lang/Object;

    iput-wide p2, p0, Lio/sentry/p;->b:J

    iput-object p4, p0, Lio/sentry/p;->c:Lio/sentry/ISerializer;

    iput-object p5, p0, Lio/sentry/p;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/io/File;JLio/sentry/ProfilingTraceData;Lio/sentry/ISerializer;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lio/sentry/p;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/p;->d:Ljava/lang/Object;

    iput-wide p2, p0, Lio/sentry/p;->b:J

    iput-object p4, p0, Lio/sentry/p;->e:Ljava/lang/Object;

    iput-object p5, p0, Lio/sentry/p;->c:Lio/sentry/ISerializer;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lio/sentry/p;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/p;->d:Ljava/lang/Object;

    check-cast v0, Lio/sentry/Attachment;

    iget-object v1, p0, Lio/sentry/p;->e:Ljava/lang/Object;

    check-cast v1, Lio/sentry/ILogger;

    iget-wide v2, p0, Lio/sentry/p;->b:J

    iget-object v4, p0, Lio/sentry/p;->c:Lio/sentry/ISerializer;

    invoke-static {v0, v2, v3, v4, v1}, Lio/sentry/SentryEnvelopeItem;->F(Lio/sentry/Attachment;JLio/sentry/ISerializer;Lio/sentry/ILogger;)[B

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/p;->d:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, Lio/sentry/p;->e:Ljava/lang/Object;

    check-cast v1, Lio/sentry/ProfilingTraceData;

    iget-object v2, p0, Lio/sentry/p;->c:Lio/sentry/ISerializer;

    iget-wide v3, p0, Lio/sentry/p;->b:J

    invoke-static {v0, v3, v4, v1, v2}, Lio/sentry/SentryEnvelopeItem;->s(Ljava/io/File;JLio/sentry/ProfilingTraceData;Lio/sentry/ISerializer;)[B

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
