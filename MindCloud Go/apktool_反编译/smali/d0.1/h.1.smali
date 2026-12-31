.class public final Ld0/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LU/p;

.field public b:LU/d;

.field public c:Landroid/media/AudioDeviceInfo;

.field public d:Z

.field public e:I

.field public f:I

.field public g:Z

.field public h:I


# direct methods
.method public constructor <init>(LU/p;)V
    .locals 0

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Ld0/h;->a:LU/p;

    .line 20
    sget-object p1, LU/d;->c:LU/d;

    iput-object p1, p0, Ld0/h;->b:LU/d;

    const/4 p1, 0x0

    .line 21
    iput p1, p0, Ld0/h;->e:I

    const/4 p1, -0x1

    .line 22
    iput p1, p0, Ld0/h;->f:I

    .line 23
    iput p1, p0, Ld0/h;->h:I

    return-void
.end method

.method public constructor <init>(Ld0/h;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object v0, p1, Ld0/h;->a:LU/p;

    .line 3
    iput-object v0, p0, Ld0/h;->a:LU/p;

    .line 4
    iget-object v0, p1, Ld0/h;->b:LU/d;

    .line 5
    iput-object v0, p0, Ld0/h;->b:LU/d;

    .line 6
    iget-object v0, p1, Ld0/h;->c:Landroid/media/AudioDeviceInfo;

    .line 7
    iput-object v0, p0, Ld0/h;->c:Landroid/media/AudioDeviceInfo;

    .line 8
    iget-boolean v0, p1, Ld0/h;->d:Z

    .line 9
    iput-boolean v0, p0, Ld0/h;->d:Z

    .line 10
    iget v0, p1, Ld0/h;->e:I

    .line 11
    iput v0, p0, Ld0/h;->e:I

    .line 12
    iget v0, p1, Ld0/h;->f:I

    .line 13
    iput v0, p0, Ld0/h;->f:I

    .line 14
    iget-boolean v0, p1, Ld0/h;->g:Z

    .line 15
    iput-boolean v0, p0, Ld0/h;->g:Z

    .line 16
    iget p1, p1, Ld0/h;->h:I

    .line 17
    iput p1, p0, Ld0/h;->h:I

    return-void
.end method
