.class public final LX2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX2/b;


# instance fields
.field public final synthetic a:LX2/c;

.field public final synthetic b:LX2/i;


# direct methods
.method public constructor <init>(LX2/i;LX2/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX2/g;->b:LX2/i;

    .line 5
    .line 6
    iput-object p2, p0, LX2/g;->a:LX2/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LX2/g;->b:LX2/i;

    .line 2
    .line 3
    iget-object v0, v0, LX2/i;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, LX2/g;->a:LX2/c;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method
