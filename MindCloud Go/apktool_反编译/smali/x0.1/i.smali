.class public final Lx0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Z

.field public c:Lk0/j;

.field public d:J

.field public e:Landroid/os/Handler;

.field public f:Lb0/z;

.field public g:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/i;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, LO/m;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, v1}, LO/m;-><init>(Landroid/content/Context;B)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lx0/i;->c:Lk0/j;

    .line 13
    .line 14
    return-void
.end method
