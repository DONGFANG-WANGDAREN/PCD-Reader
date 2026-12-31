.class public final Lr0/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/A;


# instance fields
.field public final a:LZ/g;

.field public final b:Lio/sentry/util/b;

.field public final c:La3/b;

.field public final d:Ln0/K;

.field public final e:I


# direct methods
.method public constructor <init>(LZ/g;Lz0/m;)V
    .locals 2

    .line 1
    new-instance v0, Lio/sentry/util/b;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1, p2}, Lio/sentry/util/b;-><init>(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    new-instance p2, La3/b;

    .line 8
    .line 9
    invoke-direct {p2}, La3/b;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ln0/K;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lr0/V;->a:LZ/g;

    .line 21
    .line 22
    iput-object v0, p0, Lr0/V;->b:Lio/sentry/util/b;

    .line 23
    .line 24
    iput-object p2, p0, Lr0/V;->c:La3/b;

    .line 25
    .line 26
    iput-object v1, p0, Lr0/V;->d:Ln0/K;

    .line 27
    .line 28
    const/high16 p1, 0x100000

    .line 29
    .line 30
    iput p1, p0, Lr0/V;->e:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final d(LU/A;)Lr0/a;
    .locals 9

    .line 1
    iget-object v0, p1, LU/A;->b:LU/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lr0/W;

    .line 7
    .line 8
    iget-object v0, p0, Lr0/V;->c:La3/b;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, La3/b;->h(LU/A;)Lg0/i;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget v7, p0, Lr0/V;->e:I

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    iget-object v3, p0, Lr0/V;->a:LZ/g;

    .line 18
    .line 19
    iget-object v4, p0, Lr0/V;->b:Lio/sentry/util/b;

    .line 20
    .line 21
    iget-object v6, p0, Lr0/V;->d:Ln0/K;

    .line 22
    .line 23
    move-object v2, p1

    .line 24
    invoke-direct/range {v1 .. v8}, Lr0/W;-><init>(LU/A;LZ/g;Lio/sentry/util/b;Lg0/i;Ln0/K;ILU/p;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method
