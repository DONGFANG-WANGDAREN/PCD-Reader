.class public final LG3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS3/b;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG3/j;LL2/j0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LG3/j;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LG3/j;->b:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, LG3/j;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LG3/j;->a:I

    sget-object v0, LG3/k;->k:LG3/k;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LG3/j;->b:Ljava/lang/Object;

    .line 3
    iput-object v0, p0, LG3/j;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    iget v0, p0, LG3/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LG3/h;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, LG3/h;-><init>(LG3/j;B)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :pswitch_0
    new-instance v0, LG3/h;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LG3/h;-><init>(LG3/j;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
