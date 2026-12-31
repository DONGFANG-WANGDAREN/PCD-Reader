.class public final LT/a;
.super LF0/e;
.source "SourceFile"


# static fields
.field public static final c:LT/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LT/a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LF0/e;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LT/a;->c:LT/a;

    .line 8
    .line 9
    return-void
.end method
