.class public final synthetic LL2/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LL2/j0;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LL2/j0;->k:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    check-cast p1, Lw3/e;

    .line 8
    .line 9
    sget p1, Lu3/S;->n:I

    .line 10
    .line 11
    return-object v1

    .line 12
    :pswitch_0
    check-cast p1, Lw3/e;

    .line 13
    .line 14
    sget p1, Lu3/N;->c:I

    .line 15
    .line 16
    return-object v1

    .line 17
    :pswitch_1
    check-cast p1, Lw3/e;

    .line 18
    .line 19
    sget p1, Lu3/K;->h:I

    .line 20
    .line 21
    return-object v1

    .line 22
    :pswitch_2
    check-cast p1, Lw3/e;

    .line 23
    .line 24
    return-object v1

    .line 25
    :pswitch_3
    check-cast p1, Lio/sentry/Integration;

    .line 26
    .line 27
    invoke-static {p1}, Lio/sentry/flutter/SentryFlutterPlugin$Companion;->a(Lio/sentry/Integration;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :pswitch_4
    check-cast p1, Lz3/f;

    .line 37
    .line 38
    instance-of v0, p1, LU3/r;

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    move-object v1, p1

    .line 43
    check-cast v1, LU3/r;

    .line 44
    .line 45
    :cond_0
    return-object v1

    .line 46
    :pswitch_5
    check-cast p1, Ljava/lang/Byte;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Byte;->byteValue()B

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    and-int/lit16 p1, p1, 0xff

    .line 53
    .line 54
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 v0, 0x1

    .line 63
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "%02x"

    .line 68
    .line 69
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :pswitch_6
    check-cast p1, Ljava/io/File;

    .line 75
    .line 76
    const-string v0, "it"

    .line 77
    .line 78
    invoke-static {p1, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/io/File;->isFile()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    return-object p1

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
