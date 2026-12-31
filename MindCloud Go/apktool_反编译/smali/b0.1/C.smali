.class public final synthetic Lb0/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/IntConsumer;


# instance fields
.field public final synthetic a:LC1/i;


# direct methods
.method public synthetic constructor <init>(LC1/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/C;->a:LC1/i;

    return-void
.end method


# virtual methods
.method public final accept(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/C;->a:LC1/i;

    .line 2
    .line 3
    iget-object v0, v0, LC1/i;->n:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lb0/E;

    .line 6
    .line 7
    iget-boolean v1, v0, Lb0/E;->f0:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/16 v1, 0x13

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v0, v2, v1, p1}, Lb0/E;->F(IILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
