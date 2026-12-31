.class public final synthetic LL2/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:LM2/f;

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LM2/f;ZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL2/h0;->k:LM2/f;

    iput-boolean p2, p0, LL2/h0;->l:Z

    iput-object p3, p0, LL2/h0;->m:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LL2/h0;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LL2/h0;->m:Ljava/lang/String;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "{\"state\":\"not_ready\"}"

    .line 9
    .line 10
    :goto_0
    iget-object v1, p0, LL2/h0;->k:LM2/f;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
