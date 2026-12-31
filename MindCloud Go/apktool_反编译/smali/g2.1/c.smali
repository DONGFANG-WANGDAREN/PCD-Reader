.class public final Lg2/c;
.super Lc2/f;
.source "SourceFile"


# static fields
.field public static final i:LT2/d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL1/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lg2/b;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2}, Lg2/b;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v2, LT2/d;

    .line 13
    .line 14
    const-string v3, "ClientTelemetry.API"

    .line 15
    .line 16
    invoke-direct {v2, v3, v1, v0}, LT2/d;-><init>(Ljava/lang/String;La/a;LL1/g;)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lg2/c;->i:LT2/d;

    .line 20
    .line 21
    return-void
.end method
