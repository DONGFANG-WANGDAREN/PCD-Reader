.class public final synthetic Lr0/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/g;


# instance fields
.field public final synthetic k:Lg0/e;

.field public final synthetic l:Lr0/t;

.field public final synthetic m:Lo0/g;

.field public final synthetic n:Ljava/io/IOException;

.field public final synthetic o:Z


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr0/F;->k:Lg0/e;

    iput-object p2, p0, Lr0/F;->l:Lr0/t;

    iput-object p3, p0, Lr0/F;->m:Lo0/g;

    iput-object p4, p0, Lr0/F;->n:Ljava/io/IOException;

    iput-boolean p5, p0, Lr0/F;->o:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lr0/H;

    .line 3
    .line 4
    iget-object p1, p0, Lr0/F;->k:Lg0/e;

    .line 5
    .line 6
    iget v1, p1, Lg0/e;->a:I

    .line 7
    .line 8
    iget-object v2, p1, Lg0/e;->b:Lr0/B;

    .line 9
    .line 10
    iget-object v3, p0, Lr0/F;->l:Lr0/t;

    .line 11
    .line 12
    iget-object v4, p0, Lr0/F;->m:Lo0/g;

    .line 13
    .line 14
    iget-object v5, p0, Lr0/F;->n:Ljava/io/IOException;

    .line 15
    .line 16
    iget-boolean v6, p0, Lr0/F;->o:Z

    .line 17
    .line 18
    invoke-interface/range {v0 .. v6}, Lr0/H;->e(ILr0/B;Lr0/t;Lo0/g;Ljava/io/IOException;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
