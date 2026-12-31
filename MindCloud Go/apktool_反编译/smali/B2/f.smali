.class public final synthetic LB2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic k:LB2/g;

.field public final synthetic l:LI2/c;

.field public final synthetic m:LM2/f;


# direct methods
.method public synthetic constructor <init>(LB2/g;LI2/c;LM2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB2/f;->k:LB2/g;

    iput-object p2, p0, LB2/f;->l:LI2/c;

    iput-object p3, p0, LB2/f;->m:LM2/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p0, LB2/f;->k:LB2/g;

    .line 4
    .line 5
    iget-object v0, p1, LB2/g;->h:LT2/d;

    .line 6
    .line 7
    new-instance v1, LB2/e;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    iget-object v3, p0, LB2/f;->l:LI2/c;

    .line 11
    .line 12
    iget-object v4, p0, LB2/f;->m:LM2/f;

    .line 13
    .line 14
    invoke-direct {v1, p1, v3, v4, v2}, LB2/e;-><init>(LB2/g;LI2/c;LM2/f;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v3, v1}, LT2/d;->r(LI2/c;LJ3/a;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lw3/h;->a:Lw3/h;

    .line 21
    .line 22
    return-object p1
.end method
