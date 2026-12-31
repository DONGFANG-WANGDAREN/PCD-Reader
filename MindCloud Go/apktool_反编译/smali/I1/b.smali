.class public final LI1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lh3/o;


# direct methods
.method public synthetic constructor <init>(Lh3/o;I)V
    .locals 0

    .line 1
    iput p2, p0, LI1/b;->k:I

    iput-object p1, p0, LI1/b;->l:Lh3/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LI1/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "WEP is not supported for Android SDK "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, ""

    .line 23
    .line 24
    iget-object v2, p0, LI1/b;->l:Lh3/o;

    .line 25
    .line 26
    const-string v3, "Error"

    .line 27
    .line 28
    invoke-interface {v2, v3, v0, v1}, Lh3/o;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    const-string v0, "Invalid BSSID representation"

    .line 33
    .line 34
    const-string v1, ""

    .line 35
    .line 36
    iget-object v2, p0, LI1/b;->l:Lh3/o;

    .line 37
    .line 38
    const-string v3, "Error"

    .line 39
    .line 40
    invoke-interface {v2, v3, v0, v1}, Lh3/o;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_1
    const-string v0, "Invalid BSSID representation"

    .line 45
    .line 46
    const-string v1, ""

    .line 47
    .line 48
    iget-object v2, p0, LI1/b;->l:Lh3/o;

    .line 49
    .line 50
    const-string v3, "Error"

    .line 51
    .line 52
    invoke-interface {v2, v3, v0, v1}, Lh3/o;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
