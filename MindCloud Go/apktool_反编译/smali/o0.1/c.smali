.class public final Lo0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/i;


# static fields
.field public static final r:[I

.field public static final s:[I


# instance fields
.field public final k:Ln0/k;

.field public final l:Z

.field public final m:I

.field public n:Lz0/F;

.field public o:J

.field public p:J

.field public q:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, Lo0/c;->r:[I

    .line 9
    .line 10
    new-array v0, v0, [I

    .line 11
    .line 12
    fill-array-data v0, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v0, Lo0/c;->s:[I

    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :array_0
    .array-data 4
        0xd
        0xe
        0x10
        0x12
        0x14
        0x15
        0x1b
        0x20
        0x6
        0x7
        0x6
        0x6
        0x1
        0x1
        0x1
        0x1
    .end array-data

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    :array_1
    .array-data 4
        0x12
        0x18
        0x21
        0x25
        0x29
        0x2f
        0x33
        0x3b
        0x3d
        0x6
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
    .end array-data
.end method

.method public constructor <init>(Ln0/k;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/c;->k:Ln0/k;

    .line 5
    .line 6
    iget-object v0, p1, Ln0/k;->c:LU/p;

    .line 7
    .line 8
    iget-object v0, v0, LU/p;->n:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v1, "audio/amr-wb"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput-boolean v0, p0, Lo0/c;->l:Z

    .line 20
    .line 21
    iget p1, p1, Ln0/k;->b:I

    .line 22
    .line 23
    iput p1, p0, Lo0/c;->m:I

    .line 24
    .line 25
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    iput-wide v0, p0, Lo0/c;->o:J

    .line 31
    .line 32
    const/4 p1, -0x1

    .line 33
    iput p1, p0, Lo0/c;->q:I

    .line 34
    .line 35
    const-wide/16 v0, 0x0

    .line 36
    .line 37
    iput-wide v0, p0, Lo0/c;->p:J

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lo0/c;->o:J

    .line 2
    .line 3
    iput-wide p3, p0, Lo0/c;->p:J

    .line 4
    .line 5
    return-void
.end method

.method public final b(Lz0/q;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p1, p2, v0}, Lz0/q;->u(II)Lz0/F;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iput-object p1, p0, Lo0/c;->n:Lz0/F;

    .line 7
    .line 8
    iget-object p2, p0, Lo0/c;->k:Ln0/k;

    .line 9
    .line 10
    iget-object p2, p2, Ln0/k;->c:LU/p;

    .line 11
    .line 12
    invoke-interface {p1, p2}, Lz0/F;->a(LU/p;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lo0/c;->o:J

    .line 2
    .line 3
    return-void
.end method

.method public final d(LX/s;JIZ)V
    .locals 10

    .line 1
    iget-object p5, p0, Lo0/c;->n:Lz0/F;

    .line 2
    .line 3
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget p5, p0, Lo0/c;->q:I

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    if-eq p5, v0, :cond_0

    .line 10
    .line 11
    invoke-static {p5}, Ln0/i;->a(I)I

    .line 12
    .line 13
    .line 14
    move-result p5

    .line 15
    if-eq p4, p5, :cond_0

    .line 16
    .line 17
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 18
    .line 19
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v1, "Received RTP packet with unexpected sequence number. Expected: "

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p5, "; received: "

    .line 32
    .line 33
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p5, "."

    .line 40
    .line 41
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p5

    .line 48
    const-string v0, "RtpAmrReader"

    .line 49
    .line 50
    invoke-static {v0, p5}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    const/4 p5, 0x1

    .line 54
    invoke-virtual {p1, p5}, LX/s;->N(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, LX/s;->j()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    shr-int/lit8 v0, v0, 0x3

    .line 62
    .line 63
    const/16 v1, 0xf

    .line 64
    .line 65
    and-int/2addr v0, v1

    .line 66
    const/4 v2, 0x0

    .line 67
    if-ltz v0, :cond_1

    .line 68
    .line 69
    const/16 v3, 0x8

    .line 70
    .line 71
    if-le v0, v3, :cond_2

    .line 72
    .line 73
    :cond_1
    if-ne v0, v1, :cond_3

    .line 74
    .line 75
    :cond_2
    move v1, p5

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    move v1, v2

    .line 78
    :goto_0
    iget-boolean v3, p0, Lo0/c;->l:Z

    .line 79
    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    const-string v4, "WB"

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    const-string v4, "NB"

    .line 86
    .line 87
    :goto_1
    if-eqz v1, :cond_7

    .line 88
    .line 89
    if-eqz v3, :cond_5

    .line 90
    .line 91
    sget-object v1, Lo0/c;->s:[I

    .line 92
    .line 93
    aget v0, v1, v0

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    sget-object v1, Lo0/c;->r:[I

    .line 97
    .line 98
    aget v0, v1, v0

    .line 99
    .line 100
    :goto_2
    invoke-virtual {p1}, LX/s;->a()I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-ne v7, v0, :cond_6

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_6
    move p5, v2

    .line 108
    :goto_3
    const-string v0, "compound payload not supported currently"

    .line 109
    .line 110
    invoke-static {v0, p5}, La/a;->h(Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    iget-object p5, p0, Lo0/c;->n:Lz0/F;

    .line 114
    .line 115
    invoke-interface {p5, v7, p1}, Lz0/F;->e(ILX/s;)V

    .line 116
    .line 117
    .line 118
    iget-wide v0, p0, Lo0/c;->p:J

    .line 119
    .line 120
    iget-wide v5, p0, Lo0/c;->o:J

    .line 121
    .line 122
    iget v2, p0, Lo0/c;->m:I

    .line 123
    .line 124
    move-wide v3, p2

    .line 125
    invoke-static/range {v0 .. v6}, La/a;->g0(JIJJ)J

    .line 126
    .line 127
    .line 128
    move-result-wide v4

    .line 129
    iget-object v3, p0, Lo0/c;->n:Lz0/F;

    .line 130
    .line 131
    const/4 v8, 0x0

    .line 132
    const/4 v9, 0x0

    .line 133
    const/4 v6, 0x1

    .line 134
    invoke-interface/range {v3 .. v9}, Lz0/F;->g(JIIILz0/E;)V

    .line 135
    .line 136
    .line 137
    iput p4, p0, Lo0/c;->q:I

    .line 138
    .line 139
    return-void

    .line 140
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 141
    .line 142
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    filled-new-array {v4, p2}, [Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    const-string p3, "Illegal AMR %s frame type %s"

    .line 151
    .line 152
    invoke-static {p3, p2}, Ld4/a;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p1
.end method
