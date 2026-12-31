.class public abstract Lr3/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lh3/v;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lh3/v;

    .line 2
    .line 3
    new-instance v1, Lf;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, v2}, Lf;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, v1}, Lh3/v;-><init>(Lh3/u;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lr3/m;->a:Lh3/v;

    .line 13
    .line 14
    return-void
.end method
