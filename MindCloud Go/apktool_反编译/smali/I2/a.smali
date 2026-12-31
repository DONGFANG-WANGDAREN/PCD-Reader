.class public final enum LI2/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final l:LL1/g;

.field public static final enum m:LI2/a;

.field public static final enum n:LI2/a;

.field public static final enum o:LI2/a;

.field public static final synthetic p:[LI2/a;

.field public static final synthetic q:LC3/b;


# instance fields
.field public final k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, LI2/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "aacLc"

    .line 5
    .line 6
    const-string v3, "AacLc"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LI2/a;->m:LI2/a;

    .line 12
    .line 13
    new-instance v1, LI2/a;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const-string v3, "aacEld"

    .line 17
    .line 18
    const-string v4, "AacEld"

    .line 19
    .line 20
    invoke-direct {v1, v4, v2, v3}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LI2/a;->n:LI2/a;

    .line 24
    .line 25
    new-instance v2, LI2/a;

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    const-string v4, "aacHe"

    .line 29
    .line 30
    const-string v5, "AacHe"

    .line 31
    .line 32
    invoke-direct {v2, v5, v3, v4}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, LI2/a;->o:LI2/a;

    .line 36
    .line 37
    new-instance v3, LI2/a;

    .line 38
    .line 39
    const/4 v4, 0x3

    .line 40
    const-string v5, "amrNb"

    .line 41
    .line 42
    const-string v6, "AmrNb"

    .line 43
    .line 44
    invoke-direct {v3, v6, v4, v5}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v4, LI2/a;

    .line 48
    .line 49
    const/4 v5, 0x4

    .line 50
    const-string v6, "amrWb"

    .line 51
    .line 52
    const-string v7, "AmrWb"

    .line 53
    .line 54
    invoke-direct {v4, v7, v5, v6}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v5, LI2/a;

    .line 58
    .line 59
    const/4 v6, 0x5

    .line 60
    const-string v7, "flac"

    .line 61
    .line 62
    const-string v8, "Flac"

    .line 63
    .line 64
    invoke-direct {v5, v8, v6, v7}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v6, LI2/a;

    .line 68
    .line 69
    const/4 v7, 0x6

    .line 70
    const-string v8, "pcm16bits"

    .line 71
    .line 72
    const-string v9, "Pcm16bits"

    .line 73
    .line 74
    invoke-direct {v6, v9, v7, v8}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v7, LI2/a;

    .line 78
    .line 79
    const/4 v8, 0x7

    .line 80
    const-string v9, "opus"

    .line 81
    .line 82
    const-string v10, "Opus"

    .line 83
    .line 84
    invoke-direct {v7, v10, v8, v9}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 85
    .line 86
    .line 87
    new-instance v8, LI2/a;

    .line 88
    .line 89
    const/16 v9, 0x8

    .line 90
    .line 91
    const-string v10, "wav"

    .line 92
    .line 93
    const-string v11, "Wav"

    .line 94
    .line 95
    invoke-direct {v8, v11, v9, v10}, LI2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 96
    .line 97
    .line 98
    filled-new-array/range {v0 .. v8}, [LI2/a;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sput-object v0, LI2/a;->p:[LI2/a;

    .line 103
    .line 104
    invoke-static {v0}, Ld4/a;->p([Ljava/lang/Enum;)LC3/b;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sput-object v0, LI2/a;->q:LC3/b;

    .line 109
    .line 110
    new-instance v0, LL1/g;

    .line 111
    .line 112
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 113
    .line 114
    .line 115
    sput-object v0, LI2/a;->l:LL1/g;

    .line 116
    .line 117
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LI2/a;->k:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LI2/a;
    .locals 1

    .line 1
    const-class v0, LI2/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI2/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LI2/a;
    .locals 1

    .line 1
    sget-object v0, LI2/a;->p:[LI2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LI2/a;

    .line 8
    .line 9
    return-object v0
.end method
