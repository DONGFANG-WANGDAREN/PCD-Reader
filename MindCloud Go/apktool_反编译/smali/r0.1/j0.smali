.class public final Lr0/j0;
.super Lr0/r;
.source "SourceFile"


# instance fields
.field public final c:LU/A;


# direct methods
.method public constructor <init>(LU/T;LU/A;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lr0/r;-><init>(LU/T;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lr0/j0;->c:LU/A;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final m(ILU/S;J)LU/S;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lr0/r;->m(ILU/S;J)LU/S;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lr0/j0;->c:LU/A;

    .line 5
    .line 6
    iput-object p1, p2, LU/S;->c:LU/A;

    .line 7
    .line 8
    iget-object p1, p1, LU/A;->b:LU/x;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p2, LU/S;->b:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p2
.end method
