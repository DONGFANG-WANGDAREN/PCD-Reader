.class public final enum Lu3/q;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final l:Ln0/K;

.field public static final synthetic m:[Lu3/q;


# instance fields
.field public final k:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lu3/q;

    .line 2
    .line 3
    const-string v1, "ALWAYS_ALLOW"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lu3/q;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lu3/q;

    .line 10
    .line 11
    const-string v2, "COMPATIBILITY_MODE"

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    invoke-direct {v1, v2, v3, v3}, Lu3/q;-><init>(Ljava/lang/String;II)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lu3/q;

    .line 18
    .line 19
    const-string v3, "NEVER_ALLOW"

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    invoke-direct {v2, v3, v4, v4}, Lu3/q;-><init>(Ljava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    filled-new-array {v0, v1, v2}, [Lu3/q;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lu3/q;->m:[Lu3/q;

    .line 30
    .line 31
    invoke-static {v0}, Ld4/a;->p([Ljava/lang/Enum;)LC3/b;

    .line 32
    .line 33
    .line 34
    new-instance v0, Ln0/K;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lu3/q;->l:Ln0/K;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lu3/q;->k:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lu3/q;
    .locals 1

    .line 1
    const-class v0, Lu3/q;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lu3/q;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lu3/q;
    .locals 1

    .line 1
    sget-object v0, Lu3/q;->m:[Lu3/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lu3/q;

    .line 8
    .line 9
    return-object v0
.end method
