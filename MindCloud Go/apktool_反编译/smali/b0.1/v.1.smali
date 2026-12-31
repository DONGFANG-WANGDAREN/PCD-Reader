.class public final synthetic Lb0/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/k;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LU/M;

.field public final synthetic m:LU/M;


# direct methods
.method public synthetic constructor <init>(ILU/M;LU/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lb0/v;->k:I

    iput-object p2, p0, Lb0/v;->l:LU/M;

    iput-object p3, p0, Lb0/v;->m:LU/M;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LU/L;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lb0/v;->k:I

    .line 7
    .line 8
    iget-object v1, p0, Lb0/v;->l:LU/M;

    .line 9
    .line 10
    iget-object v2, p0, Lb0/v;->m:LU/M;

    .line 11
    .line 12
    invoke-interface {p1, v0, v1, v2}, LU/L;->w(ILU/M;LU/M;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
