.class public LU2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onAttachedToEngine(Ld3/a;)V
    .locals 2

    .line 1
    iget-object v0, p1, Ld3/a;->d:Lio/flutter/plugin/platform/o;

    .line 2
    .line 3
    new-instance v1, LL2/h;

    .line 4
    .line 5
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 6
    .line 7
    invoke-direct {v1, p1}, LL2/h;-><init>(Lh3/f;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "plugins.endigo.io/pdfview"

    .line 11
    .line 12
    invoke-virtual {v0, p1, v1}, Lio/flutter/plugin/platform/o;->c(Ljava/lang/String;Lio/flutter/plugin/platform/h;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 0

    .line 1
    return-void
.end method
