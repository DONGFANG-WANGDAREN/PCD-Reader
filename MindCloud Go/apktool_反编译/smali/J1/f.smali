.class public final synthetic LJ1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK1/a;
.implements LL1/o;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LM2/f;


# direct methods
.method public synthetic constructor <init>(LM2/f;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ1/f;->a:I

    iput-object p1, p0, LJ1/f;->b:LM2/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/location/Location;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ1/f;->b:LM2/f;

    .line 2
    .line 3
    invoke-static {p1}, Ld4/a;->U(Landroid/location/Location;)Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, LM2/f;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onError(I)V
    .locals 3

    .line 1
    iget v0, p0, LJ1/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LA2/j;->e(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, LA2/j;->d(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x0

    .line 15
    iget-object v2, p0, LJ1/f;->b:LM2/f;

    .line 16
    .line 17
    invoke-virtual {v2, v0, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    invoke-static {p1}, LA2/j;->e(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1}, LA2/j;->d(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v1, 0x0

    .line 30
    iget-object v2, p0, LJ1/f;->b:LM2/f;

    .line 31
    .line 32
    invoke-virtual {v2, v0, p1, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
