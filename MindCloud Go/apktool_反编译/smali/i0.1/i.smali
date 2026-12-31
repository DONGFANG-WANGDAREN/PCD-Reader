.class public final Li0/i;
.super Li0/j;
.source "SourceFile"


# instance fields
.field public final v:Ljava/lang/String;

.field public final w:Lv2/I;


# direct methods
.method public constructor <init>(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V
    .locals 19

    .line 1
    sget-object v0, Lv2/I;->l:Lv2/G;

    .line 2
    sget-object v18, Lv2/a0;->o:Lv2/a0;

    const/4 v3, 0x0

    .line 3
    const-string v4, ""

    const-wide/16 v5, 0x0

    const/4 v7, -0x1

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v10, 0x0

    const/16 v17, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v13, p2

    move-wide/from16 v15, p4

    move-object/from16 v11, p6

    move-object/from16 v12, p7

    invoke-direct/range {v1 .. v18}, Li0/i;-><init>(Ljava/lang/String;Li0/i;Ljava/lang/String;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZLjava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Li0/i;Ljava/lang/String;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZLjava/util/List;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-wide/from16 v3, p4

    move/from16 v5, p6

    move-wide/from16 v6, p7

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-wide/from16 v11, p12

    move-wide/from16 v13, p14

    move/from16 v15, p16

    .line 4
    invoke-direct/range {v0 .. v15}, Li0/j;-><init>(Ljava/lang/String;Li0/i;JIJLU/l;Ljava/lang/String;Ljava/lang/String;JJZ)V

    move-object/from16 v1, p3

    .line 5
    iput-object v1, v0, Li0/i;->v:Ljava/lang/String;

    .line 6
    invoke-static/range {p17 .. p17}, Lv2/I;->j(Ljava/util/Collection;)Lv2/I;

    move-result-object v1

    iput-object v1, v0, Li0/i;->w:Lv2/I;

    return-void
.end method
