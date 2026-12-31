.class public final synthetic LT0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/d;
.implements LY/v;


# instance fields
.field public final synthetic k:LT0/o;


# direct methods
.method public synthetic constructor <init>(LT0/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/l;->k:LT0/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(JLX/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, LT0/l;->k:LT0/o;

    .line 2
    .line 3
    iget-object v0, v0, LT0/o;->L:[Lz0/F;

    .line 4
    .line 5
    invoke-static {p1, p2, p3, v0}, Lz0/b;->f(JLX/s;[Lz0/F;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LT0/x;

    iget-object v0, p0, LT0/l;->k:LT0/o;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p1
.end method
