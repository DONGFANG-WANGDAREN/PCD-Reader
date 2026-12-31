.class public final LF0/f;
.super LF0/e;
.source "SourceFile"


# instance fields
.field public final c:LX/s;

.field public final d:LX/s;

.field public e:I

.field public f:Z

.field public g:Z

.field public h:I


# direct methods
.method public constructor <init>(Lz0/F;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LF0/e;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LX/s;

    .line 5
    .line 6
    sget-object v0, LY/q;->a:[B

    .line 7
    .line 8
    invoke-direct {p1, v0}, LX/s;-><init>([B)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LF0/f;->c:LX/s;

    .line 12
    .line 13
    new-instance p1, LX/s;

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    invoke-direct {p1, v0}, LX/s;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LF0/f;->d:LX/s;

    .line 20
    .line 21
    return-void
.end method
