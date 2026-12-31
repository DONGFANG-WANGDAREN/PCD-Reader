.class public final LO/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Lb2/g;


# instance fields
.field public final a:LO/i;

.field public b:I

.field public final c:LO/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb2/g;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lb2/g;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LO/r;->d:Lb2/g;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(LO/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LO/r;->b:I

    .line 6
    .line 7
    new-instance v0, LO/d;

    .line 8
    .line 9
    invoke-direct {v0}, LO/d;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LO/r;->c:LO/d;

    .line 13
    .line 14
    iput-object p1, p0, LO/r;->a:LO/i;

    .line 15
    .line 16
    return-void
.end method
