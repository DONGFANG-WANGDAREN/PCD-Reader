.class public final Lg4/j;
.super LB3/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic o:Lh4/d;

.field public final synthetic p:Lg4/k;

.field public final synthetic q:Lg4/k;

.field public final synthetic r:J


# direct methods
.method public constructor <init>(Lh4/d;Lg4/k;Lg4/k;JLz3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg4/j;->o:Lh4/d;

    .line 2
    .line 3
    iput-object p2, p0, Lg4/j;->p:Lg4/k;

    .line 4
    .line 5
    iput-object p3, p0, Lg4/j;->q:Lg4/k;

    .line 6
    .line 7
    iput-wide p4, p0, Lg4/j;->r:J

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, LB3/h;-><init>(ILz3/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lz3/c;)Lz3/c;
    .locals 7

    .line 1
    new-instance v0, Lg4/j;

    .line 2
    .line 3
    iget-object v3, p0, Lg4/j;->q:Lg4/k;

    .line 4
    .line 5
    iget-wide v4, p0, Lg4/j;->r:J

    .line 6
    .line 7
    iget-object v1, p0, Lg4/j;->o:Lh4/d;

    .line 8
    .line 9
    iget-object v2, p0, Lg4/j;->p:Lg4/k;

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lg4/j;-><init>(Lh4/d;Lg4/k;Lg4/k;JLz3/c;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, LA3/a;->k:LA3/a;

    .line 2
    .line 3
    invoke-static {p1}, Lw1/g;->n(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lg4/j;->o:Lh4/d;

    .line 7
    .line 8
    iget-object v0, p1, Lh4/d;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget-boolean p1, p1, Lh4/d;->b:Z

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    const-string p1, "file://"

    .line 15
    .line 16
    invoke-static {v0, p1}, LT3/o;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x7

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string p1, "substring(...)"

    .line 28
    .line 29
    invoke-static {v0, p1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    :goto_0
    move-object v3, v0

    .line 33
    goto :goto_3

    .line 34
    :cond_1
    invoke-static {v0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "toURL(...)"

    .line 43
    .line 44
    invoke-static {p1, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/net/URL;->openStream()Ljava/io/InputStream;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const/16 v1, 0x1000

    .line 57
    .line 58
    :try_start_0
    new-array v1, v1, [B

    .line 59
    .line 60
    :goto_1
    invoke-virtual {p1, v1}, Ljava/io/InputStream;->read([B)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-lez v2, :cond_2

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const/4 v3, 0x0

    .line 72
    :goto_2
    if-eqz v3, :cond_3

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    const/4 v3, 0x0

    .line 79
    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    move-object v1, v0

    .line 85
    goto :goto_4

    .line 86
    :cond_3
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string v0, "toByteArray(...)"

    .line 94
    .line 95
    invoke-static {p1, v0}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const-string v0, "sound"

    .line 99
    .line 100
    const-string v1, ""

    .line 101
    .line 102
    invoke-static {v0, v1}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Ljava/io/FileOutputStream;

    .line 107
    .line 108
    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 109
    .line 110
    .line 111
    :try_start_1
    invoke-virtual {v1, p1}, Ljava/io/FileOutputStream;->write([B)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/io/File;->deleteOnExit()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const-string p1, "getAbsolutePath(...)"

    .line 125
    .line 126
    invoke-static {v0, p1}, LK3/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :goto_3
    iget-object v2, p0, Lg4/j;->p:Lg4/k;

    .line 131
    .line 132
    iget-object p1, v2, Lg4/k;->m:LZ3/c;

    .line 133
    .line 134
    sget-object v0, LU3/B;->a:Lb4/e;

    .line 135
    .line 136
    sget-object v0, LZ3/n;->a:LV3/c;

    .line 137
    .line 138
    new-instance v1, Lg4/i;

    .line 139
    .line 140
    iget-wide v6, p0, Lg4/j;->r:J

    .line 141
    .line 142
    const/4 v8, 0x0

    .line 143
    iget-object v4, p0, Lg4/j;->q:Lg4/k;

    .line 144
    .line 145
    iget-object v5, p0, Lg4/j;->o:Lh4/d;

    .line 146
    .line 147
    invoke-direct/range {v1 .. v8}, Lg4/i;-><init>(Lg4/k;Ljava/lang/String;Lg4/k;Lh4/d;JLz3/c;)V

    .line 148
    .line 149
    .line 150
    const/4 v2, 0x2

    .line 151
    invoke-static {p1, v0, v1, v2}, LU3/v;->g(LU3/t;Lz3/h;Lkotlin/jvm/functions/Function2;I)LU3/c0;

    .line 152
    .line 153
    .line 154
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 155
    .line 156
    return-object p1

    .line 157
    :catchall_1
    move-exception v0

    .line 158
    move-object p1, v0

    .line 159
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 160
    :catchall_2
    move-exception v0

    .line 161
    invoke-static {v1, p1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    throw v0

    .line 165
    :goto_4
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 166
    :catchall_3
    move-exception v0

    .line 167
    invoke-static {p1, v1}, Lk2/a;->i(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    throw v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/t;

    .line 2
    .line 3
    check-cast p2, Lz3/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lg4/j;->c(Ljava/lang/Object;Lz3/c;)Lz3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lg4/j;

    .line 10
    .line 11
    sget-object p2, Lw3/h;->a:Lw3/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lg4/j;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
