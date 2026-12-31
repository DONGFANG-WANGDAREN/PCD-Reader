.class public final Lv2/B;
.super Lv2/J;
.source "SourceFile"


# static fields
.field public static final o:Lv2/B;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lv2/B;

    .line 2
    .line 3
    sget-object v1, Lv2/f0;->q:Lv2/f0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lv2/J;-><init>(Lv2/f0;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lv2/B;->o:Lv2/B;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lv2/J;->n:Lv2/f0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lv2/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lv2/J;->n:Lv2/f0;

    .line 2
    .line 3
    return-object v0
.end method
