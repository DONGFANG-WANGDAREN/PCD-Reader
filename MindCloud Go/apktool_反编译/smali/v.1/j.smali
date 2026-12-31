.class public final synthetic Lv/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lv/j;->k:I

    iput-object p2, p0, Lv/j;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lv/j;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lv/j;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lx0/x;

    .line 9
    .line 10
    iget-object v1, v0, Lx0/v;->a:Landroid/view/Choreographer;

    .line 11
    .line 12
    invoke-static {v1, v0}, Lio/flutter/plugin/platform/b;->j(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lv/j;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lx0/r;

    .line 19
    .line 20
    iget v1, v0, Lx0/r;->m:I

    .line 21
    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    iput v1, v0, Lx0/r;->m:I

    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_1
    iget-object v0, p0, Lv/j;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lx0/c;

    .line 30
    .line 31
    iget-object v0, v0, Lx0/c;->h:Lx0/C;

    .line 32
    .line 33
    invoke-interface {v0}, Lx0/C;->d()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_2
    iget-object v0, p0, Lv/j;->l:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, LT0/g;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
