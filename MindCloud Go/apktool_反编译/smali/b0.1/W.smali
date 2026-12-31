.class public final synthetic Lb0/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/C;


# instance fields
.field public final synthetic a:Lb0/d0;


# direct methods
.method public synthetic constructor <init>(Lb0/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/W;->a:Lb0/d0;

    return-void
.end method


# virtual methods
.method public final a(Lr0/a;LU/T;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lb0/W;->a:Lb0/d0;

    .line 2
    .line 3
    iget-object p1, p1, Lb0/d0;->e:Lb0/L;

    .line 4
    .line 5
    iget-object p1, p1, Lb0/L;->r:LX/D;

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    invoke-virtual {p1, p2}, LX/D;->d(I)V

    .line 9
    .line 10
    .line 11
    const/16 p2, 0x16

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LX/D;->e(I)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
