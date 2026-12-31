.class public final synthetic Lb0/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lb0/a0;

.field public final synthetic l:Landroid/util/Pair;

.field public final synthetic m:Lr0/t;

.field public final synthetic n:Lo0/g;

.field public final synthetic o:Ljava/io/IOException;

.field public final synthetic p:Z


# direct methods
.method public synthetic constructor <init>(Lb0/a0;Landroid/util/Pair;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/Z;->k:Lb0/a0;

    iput-object p2, p0, Lb0/Z;->l:Landroid/util/Pair;

    iput-object p3, p0, Lb0/Z;->m:Lr0/t;

    iput-object p4, p0, Lb0/Z;->n:Lo0/g;

    iput-object p5, p0, Lb0/Z;->o:Ljava/io/IOException;

    iput-boolean p6, p0, Lb0/Z;->p:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lb0/Z;->k:Lb0/a0;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/a0;->b:Lb0/d0;

    .line 4
    .line 5
    iget-object v1, v0, Lb0/d0;->h:Lc0/f;

    .line 6
    .line 7
    iget-object v0, p0, Lb0/Z;->l:Landroid/util/Pair;

    .line 8
    .line 9
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 18
    .line 19
    move-object v3, v0

    .line 20
    check-cast v3, Lr0/B;

    .line 21
    .line 22
    iget-object v4, p0, Lb0/Z;->m:Lr0/t;

    .line 23
    .line 24
    iget-object v5, p0, Lb0/Z;->n:Lo0/g;

    .line 25
    .line 26
    iget-object v6, p0, Lb0/Z;->o:Ljava/io/IOException;

    .line 27
    .line 28
    iget-boolean v7, p0, Lb0/Z;->p:Z

    .line 29
    .line 30
    invoke-virtual/range {v1 .. v7}, Lc0/f;->e(ILr0/B;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
