.class public final LW/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lv2/q;


# instance fields
.field public final a:Lv2/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lv2/Y;->l:Lv2/Y;

    .line 2
    .line 3
    new-instance v1, LA0/a;

    .line 4
    .line 5
    const/16 v2, 0xb

    .line 6
    .line 7
    invoke-direct {v1, v2}, LA0/a;-><init>(I)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lv2/q;

    .line 11
    .line 12
    invoke-direct {v2, v1, v0}, Lv2/q;-><init>(Lu2/d;Lv2/Z;)V

    .line 13
    .line 14
    .line 15
    sput-object v2, LW/c;->b:Lv2/q;

    .line 16
    .line 17
    new-instance v0, LW/c;

    .line 18
    .line 19
    sget-object v1, Lv2/I;->l:Lv2/G;

    .line 20
    .line 21
    sget-object v1, Lv2/a0;->o:Lv2/a0;

    .line 22
    .line 23
    invoke-direct {v0, v1}, LW/c;-><init>(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-static {v0}, LX/G;->G(I)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-static {v0}, LX/G;->G(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LW/c;->b:Lv2/q;

    .line 5
    .line 6
    invoke-static {v0, p1}, Lv2/I;->p(Ljava/util/Comparator;Ljava/util/List;)Lv2/a0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LW/c;->a:Lv2/a0;

    .line 11
    .line 12
    return-void
.end method
