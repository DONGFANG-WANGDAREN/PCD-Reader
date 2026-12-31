.class public final Lb0/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LX/B;

.field public final c:LV/d;

.field public d:Lu2/m;

.field public e:Lu2/m;

.field public final f:LV/d;

.field public final g:Landroid/os/Looper;

.field public final h:I

.field public final i:LU/d;

.field public final j:I

.field public final k:Z

.field public final l:Lb0/o0;

.field public final m:Lb0/n0;

.field public final n:Lb0/e;

.field public final o:J

.field public final p:J

.field public final q:I

.field public final r:I

.field public final s:I

.field public final t:I

.field public final u:Z

.field public v:Z

.field public final w:Ljava/lang/String;

.field public final x:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 8

    .line 1
    new-instance v0, LV/d;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, v1}, LV/d;-><init>(Landroid/content/Context;I)V

    .line 5
    .line 6
    .line 7
    new-instance v2, LV/d;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    invoke-direct {v2, p1, v3}, LV/d;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    new-instance v3, LV/d;

    .line 14
    .line 15
    const/4 v4, 0x3

    .line 16
    invoke-direct {v3, p1, v4}, LV/d;-><init>(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    new-instance v4, LV/d;

    .line 20
    .line 21
    const/4 v5, 0x4

    .line 22
    invoke-direct {v4, p1, v5}, LV/d;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lb0/m;->a:Landroid/content/Context;

    .line 32
    .line 33
    iput-object v0, p0, Lb0/m;->c:LV/d;

    .line 34
    .line 35
    iput-object v2, p0, Lb0/m;->d:Lu2/m;

    .line 36
    .line 37
    iput-object v3, p0, Lb0/m;->e:Lu2/m;

    .line 38
    .line 39
    iput-object v4, p0, Lb0/m;->f:LV/d;

    .line 40
    .line 41
    sget-object p1, LX/G;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    iput-object p1, p0, Lb0/m;->g:Landroid/os/Looper;

    .line 55
    .line 56
    sget-object p1, LU/d;->c:LU/d;

    .line 57
    .line 58
    iput-object p1, p0, Lb0/m;->i:LU/d;

    .line 59
    .line 60
    iput v1, p0, Lb0/m;->j:I

    .line 61
    .line 62
    iput-boolean v1, p0, Lb0/m;->k:Z

    .line 63
    .line 64
    sget-object p1, Lb0/o0;->d:Lb0/o0;

    .line 65
    .line 66
    iput-object p1, p0, Lb0/m;->l:Lb0/o0;

    .line 67
    .line 68
    sget-object p1, Lb0/n0;->b:Lb0/n0;

    .line 69
    .line 70
    iput-object p1, p0, Lb0/m;->m:Lb0/n0;

    .line 71
    .line 72
    const-wide/16 v2, 0x14

    .line 73
    .line 74
    invoke-static {v2, v3}, LX/G;->M(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    const-wide/16 v4, 0x1f4

    .line 79
    .line 80
    invoke-static {v4, v5}, LX/G;->M(J)J

    .line 81
    .line 82
    .line 83
    move-result-wide v6

    .line 84
    new-instance p1, Lb0/e;

    .line 85
    .line 86
    invoke-direct {p1, v2, v3, v6, v7}, Lb0/e;-><init>(JJ)V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, Lb0/m;->n:Lb0/e;

    .line 90
    .line 91
    sget-object p1, LX/B;->a:LX/B;

    .line 92
    .line 93
    iput-object p1, p0, Lb0/m;->b:LX/B;

    .line 94
    .line 95
    iput-wide v4, p0, Lb0/m;->o:J

    .line 96
    .line 97
    const-wide/16 v2, 0x7d0

    .line 98
    .line 99
    iput-wide v2, p0, Lb0/m;->p:J

    .line 100
    .line 101
    const p1, 0x927c0

    .line 102
    .line 103
    .line 104
    iput p1, p0, Lb0/m;->q:I

    .line 105
    .line 106
    sget v0, Lb0/o;->a:I

    .line 107
    .line 108
    iput v0, p0, Lb0/m;->r:I

    .line 109
    .line 110
    const v0, 0xea60

    .line 111
    .line 112
    .line 113
    iput v0, p0, Lb0/m;->s:I

    .line 114
    .line 115
    iput p1, p0, Lb0/m;->t:I

    .line 116
    .line 117
    iput-boolean v1, p0, Lb0/m;->u:Z

    .line 118
    .line 119
    const-string p1, ""

    .line 120
    .line 121
    iput-object p1, p0, Lb0/m;->w:Ljava/lang/String;

    .line 122
    .line 123
    const/16 p1, -0x3e8

    .line 124
    .line 125
    iput p1, p0, Lb0/m;->h:I

    .line 126
    .line 127
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 128
    .line 129
    const/16 v0, 0x23

    .line 130
    .line 131
    if-lt p1, v0, :cond_1

    .line 132
    .line 133
    new-instance p1, Lb0/i;

    .line 134
    .line 135
    :cond_1
    iput-boolean v1, p0, Lb0/m;->x:Z

    .line 136
    .line 137
    return-void
.end method
