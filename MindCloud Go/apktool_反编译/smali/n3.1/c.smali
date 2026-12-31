.class public final enum Ln3/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final l:Ln1/k;

.field public static final enum m:Ln3/c;

.field public static final enum n:Ln3/c;

.field public static final synthetic o:[Ln3/c;


# instance fields
.field public final k:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ln3/c;

    .line 2
    .line 3
    const-string v1, "IMAGE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Ln3/c;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ln3/c;->m:Ln3/c;

    .line 10
    .line 11
    new-instance v1, Ln3/c;

    .line 12
    .line 13
    const-string v2, "VIDEO"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Ln3/c;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Ln3/c;->n:Ln3/c;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Ln3/c;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Ln3/c;->o:[Ln3/c;

    .line 26
    .line 27
    invoke-static {v0}, Ld4/a;->p([Ljava/lang/Enum;)LC3/b;

    .line 28
    .line 29
    .line 30
    new-instance v0, Ln1/k;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    sput-object v0, Ln3/c;->l:Ln1/k;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Ln3/c;->k:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ln3/c;
    .locals 1

    .line 1
    const-class v0, Ln3/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ln3/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ln3/c;
    .locals 1

    .line 1
    sget-object v0, Ln3/c;->o:[Ln3/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ln3/c;

    .line 8
    .line 9
    return-object v0
.end method
