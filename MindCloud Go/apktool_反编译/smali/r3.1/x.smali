.class public final Lr3/x;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ln0/n;


# direct methods
.method public synthetic constructor <init>(Ln0/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr3/x;->a:Ln0/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lh3/f;Ljava/lang/String;)Lr3/x;
    .locals 5

    .line 1
    new-instance v0, Ln0/n;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ln0/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lr3/x;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lr3/x;-><init>(Ln0/n;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "messenger"

    .line 13
    .line 14
    invoke-static {p0, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "instanceName"

    .line 18
    .line 19
    invoke-static {p1, v2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-lez v2, :cond_0

    .line 27
    .line 28
    const-string v2, "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents."

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string p1, "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents"

    .line 36
    .line 37
    :goto_0
    new-instance v2, Lg3/n;

    .line 38
    .line 39
    const/16 v3, 0x1a

    .line 40
    .line 41
    invoke-direct {v2, v3, v1}, Lg3/n;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, LC1/i;

    .line 45
    .line 46
    sget-object v3, Lr3/m;->a:Lh3/v;

    .line 47
    .line 48
    const/16 v4, 0x11

    .line 49
    .line 50
    invoke-direct {v1, p0, p1, v3, v4}, LC1/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, LC1/i;->b0(Lh3/h;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Lr3/x;

    .line 57
    .line 58
    invoke-direct {p0, v0}, Lr3/x;-><init>(Ln0/n;)V

    .line 59
    .line 60
    .line 61
    return-object p0
.end method
