.class public final Ld0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld0/i;

    .line 2
    .line 3
    invoke-direct {v0}, Ld0/i;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ld0/i;->a()Ld0/j;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ld0/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p1, Ld0/i;->a:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Ld0/j;->a:Z

    .line 7
    .line 8
    iget-boolean v0, p1, Ld0/i;->b:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Ld0/j;->b:Z

    .line 11
    .line 12
    iget-boolean v0, p1, Ld0/i;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Ld0/j;->c:Z

    .line 15
    .line 16
    iget p1, p1, Ld0/i;->d:I

    .line 17
    .line 18
    iput p1, p0, Ld0/j;->d:I

    .line 19
    .line 20
    return-void
.end method
