.class public final synthetic LV/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LV/c;->a:I

    iput-object p2, p0, LV/c;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAudioFocusChange(I)V
    .locals 4

    .line 1
    iget v0, p0, LV/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg4/a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, La/a;->N(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, LV/c;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lg4/a;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, La/a;->N(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, LV/c;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LV/e;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const/4 v1, -0x3

    .line 30
    const/4 v2, -0x2

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eq p1, v1, :cond_2

    .line 33
    .line 34
    if-eq p1, v2, :cond_2

    .line 35
    .line 36
    const/4 v1, -0x1

    .line 37
    if-eq p1, v1, :cond_1

    .line 38
    .line 39
    if-eq p1, v3, :cond_0

    .line 40
    .line 41
    const-string v0, "AudioFocusManager"

    .line 42
    .line 43
    const-string v1, "Unknown focus change type: "

    .line 44
    .line 45
    invoke-static {v1, p1, v0}, LA2/j;->s(Ljava/lang/String;ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    const/4 p1, 0x2

    .line 50
    invoke-virtual {v0, p1}, LV/e;->c(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v3}, LV/e;->b(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v0, v1}, LV/e;->b(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, LV/e;->a()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, LV/e;->c(I)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    if-eq p1, v2, :cond_4

    .line 68
    .line 69
    iget-object p1, v0, LV/e;->d:LU/d;

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    iget p1, p1, LU/d;->a:I

    .line 74
    .line 75
    if-ne p1, v3, :cond_3

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    const/4 p1, 0x4

    .line 79
    invoke-virtual {v0, p1}, LV/e;->c(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 84
    invoke-virtual {v0, p1}, LV/e;->b(I)V

    .line 85
    .line 86
    .line 87
    const/4 p1, 0x3

    .line 88
    invoke-virtual {v0, p1}, LV/e;->c(I)V

    .line 89
    .line 90
    .line 91
    :goto_1
    return-void

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
