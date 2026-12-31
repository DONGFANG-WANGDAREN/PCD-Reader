.class public final Ld0/v;
.super Landroid/media/AudioTrack$StreamEventCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LC1/i;


# direct methods
.method public constructor <init>(LC1/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld0/v;->a:LC1/i;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/AudioTrack$StreamEventCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDataRequest(Landroid/media/AudioTrack;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Ld0/v;->a:LC1/i;

    .line 2
    .line 3
    iget-object p1, p1, LC1/i;->n:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Ld0/w;

    .line 6
    .line 7
    iget-object p1, p1, Ld0/w;->i:LX/n;

    .line 8
    .line 9
    new-instance p2, Lc0/d;

    .line 10
    .line 11
    const/16 v0, 0xa

    .line 12
    .line 13
    invoke-direct {p2, v0}, Lc0/d;-><init>(I)V

    .line 14
    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    invoke-virtual {p1, v0, p2}, LX/n;->e(ILX/k;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onPresentationEnded(Landroid/media/AudioTrack;)V
    .locals 2

    .line 1
    iget-object p1, p0, Ld0/v;->a:LC1/i;

    .line 2
    .line 3
    iget-object p1, p1, LC1/i;->n:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Ld0/w;

    .line 6
    .line 7
    iget-object p1, p1, Ld0/w;->i:LX/n;

    .line 8
    .line 9
    new-instance v0, Lc0/d;

    .line 10
    .line 11
    const/16 v1, 0xb

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 14
    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-virtual {p1, v1, v0}, LX/n;->e(ILX/k;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onTearDown(Landroid/media/AudioTrack;)V
    .locals 2

    .line 1
    iget-object p1, p0, Ld0/v;->a:LC1/i;

    .line 2
    .line 3
    iget-object p1, p1, LC1/i;->n:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Ld0/w;

    .line 6
    .line 7
    iget-object p1, p1, Ld0/w;->i:LX/n;

    .line 8
    .line 9
    new-instance v0, Lc0/d;

    .line 10
    .line 11
    const/16 v1, 0xa

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lc0/d;-><init>(I)V

    .line 14
    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-virtual {p1, v1, v0}, LX/n;->e(ILX/k;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
