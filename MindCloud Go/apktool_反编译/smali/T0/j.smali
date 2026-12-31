.class public abstract LT0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    const-string v1, "OpusHead"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LT0/j;->a:[B

    .line 12
    .line 13
    return-void
.end method

.method public static a(LX/s;)V
    .locals 3

    .line 1
    iget v0, p0, LX/s;->b:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {p0, v1}, LX/s;->N(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LX/s;->m()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const v2, 0x68646c72    # 4.3148E24f

    .line 12
    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x4

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0, v0}, LX/s;->M(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static b(LX/s;IIIILjava/lang/String;ZLU/l;LT0/g;I)V
    .locals 49

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p5

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    .line 1
    sget-object v7, Lz0/b;->f:[I

    sget-object v8, Lz0/b;->d:[I

    add-int/lit8 v9, v2, 0x10

    invoke-virtual {v0, v9}, LX/s;->M(I)V

    const/4 v9, 0x6

    const/16 v10, 0x8

    if-eqz p6, :cond_0

    .line 2
    invoke-virtual {v0}, LX/s;->G()I

    move-result v12

    .line 3
    invoke-virtual {v0, v9}, LX/s;->N(I)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, v10}, LX/s;->N(I)V

    const/4 v12, 0x0

    :goto_0
    const/16 v15, 0x18

    const/4 v14, 0x4

    const/4 v11, 0x2

    const/4 v9, 0x1

    const/16 v13, 0x10

    if-eqz v12, :cond_1

    if-ne v12, v9, :cond_2

    :cond_1
    move/from16 v22, v11

    move/from16 v20, v14

    goto/16 :goto_4

    :cond_2
    if-ne v12, v11, :cond_a5

    .line 5
    invoke-virtual {v0, v13}, LX/s;->N(I)V

    .line 6
    invoke-virtual {v0}, LX/s;->t()J

    move-result-wide v20

    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v20

    move/from16 v22, v11

    .line 7
    invoke-static/range {v20 .. v21}, Ljava/lang/Math;->round(D)J

    move-result-wide v11

    long-to-int v11, v11

    .line 8
    invoke-virtual {v0}, LX/s;->D()I

    move-result v12

    .line 9
    invoke-virtual {v0, v14}, LX/s;->N(I)V

    move/from16 v20, v14

    .line 10
    invoke-virtual {v0}, LX/s;->D()I

    move-result v14

    .line 11
    invoke-virtual {v0}, LX/s;->D()I

    move-result v21

    and-int/lit8 v23, v21, 0x1

    if-eqz v23, :cond_3

    move/from16 v23, v9

    goto :goto_1

    :cond_3
    const/16 v23, 0x0

    :goto_1
    and-int/lit8 v21, v21, 0x2

    if-eqz v21, :cond_4

    move/from16 v21, v9

    goto :goto_2

    :cond_4
    const/16 v21, 0x0

    :goto_2
    if-nez v23, :cond_b

    if-ne v14, v10, :cond_5

    const/4 v14, 0x3

    goto :goto_3

    :cond_5
    if-ne v14, v13, :cond_7

    if-eqz v21, :cond_6

    const/high16 v14, 0x10000000

    goto :goto_3

    :cond_6
    move/from16 v14, v22

    goto :goto_3

    :cond_7
    if-ne v14, v15, :cond_9

    if-eqz v21, :cond_8

    const/high16 v14, 0x50000000

    goto :goto_3

    :cond_8
    const/16 v14, 0x15

    goto :goto_3

    :cond_9
    const/16 v15, 0x20

    if-ne v14, v15, :cond_c

    if-eqz v21, :cond_a

    const/high16 v14, 0x60000000

    goto :goto_3

    :cond_a
    const/16 v14, 0x16

    goto :goto_3

    :cond_b
    const/16 v15, 0x20

    if-ne v14, v15, :cond_c

    move/from16 v14, v20

    goto :goto_3

    :cond_c
    const/4 v14, -0x1

    .line 12
    :goto_3
    invoke-virtual {v0, v10}, LX/s;->N(I)V

    move v15, v12

    move v12, v11

    move v11, v15

    const/4 v15, 0x0

    goto :goto_5

    .line 13
    :goto_4
    invoke-virtual {v0}, LX/s;->G()I

    move-result v11

    const/4 v14, 0x6

    .line 14
    invoke-virtual {v0, v14}, LX/s;->N(I)V

    .line 15
    invoke-virtual {v0}, LX/s;->A()I

    move-result v14

    .line 16
    iget v15, v0, LX/s;->b:I

    add-int/lit8 v15, v15, -0x4

    .line 17
    invoke-virtual {v0, v15}, LX/s;->M(I)V

    .line 18
    invoke-virtual {v0}, LX/s;->m()I

    move-result v15

    if-ne v12, v9, :cond_d

    .line 19
    invoke-virtual {v0, v13}, LX/s;->N(I)V

    :cond_d
    move v12, v14

    const/4 v14, -0x1

    :goto_5
    const v13, 0x73617762

    const v10, 0x73616d72

    const v9, 0x69616d66

    if-ne v1, v9, :cond_e

    const/4 v11, -0x1

    const/4 v12, -0x1

    goto :goto_7

    :cond_e
    if-ne v1, v10, :cond_f

    const/16 v11, 0x1f40

    :goto_6
    move v12, v11

    const/4 v11, 0x1

    goto :goto_7

    :cond_f
    if-ne v1, v13, :cond_10

    const/16 v11, 0x3e80

    goto :goto_6

    .line 20
    :cond_10
    :goto_7
    iget v9, v0, LX/s;->b:I

    const v13, 0x656e6361

    if-ne v1, v13, :cond_13

    .line 21
    invoke-static {v0, v2, v3}, LT0/j;->h(LX/s;II)Landroid/util/Pair;

    move-result-object v13

    if-eqz v13, :cond_12

    .line 22
    iget-object v1, v13, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v5, :cond_11

    const/4 v10, 0x0

    goto :goto_8

    .line 23
    :cond_11
    iget-object v10, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v10, LT0/y;

    iget-object v10, v10, LT0/y;->b:Ljava/lang/String;

    invoke-virtual {v5, v10}, LU/l;->a(Ljava/lang/String;)LU/l;

    move-result-object v5

    move-object v10, v5

    .line 24
    :goto_8
    iget-object v5, v6, LT0/g;->c:Ljava/lang/Object;

    check-cast v5, [LT0/y;

    iget-object v13, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v13, LT0/y;

    aput-object v13, v5, p9

    goto :goto_9

    :cond_12
    move-object v10, v5

    .line 25
    :goto_9
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    goto :goto_a

    :cond_13
    move-object v10, v5

    :goto_a
    const v5, 0x61632d33

    .line 26
    const-string v13, "audio/mhm1"

    const-string v29, "audio/ac4"

    const-string v30, "audio/eac3"

    const-string v31, "audio/ac3"

    const-string v32, "audio/raw"

    if-ne v1, v5, :cond_14

    move-object/from16 v5, v31

    goto/16 :goto_e

    :cond_14
    const v5, 0x65632d33

    if-ne v1, v5, :cond_15

    move-object/from16 v5, v30

    goto/16 :goto_e

    :cond_15
    const v5, 0x61632d34

    if-ne v1, v5, :cond_16

    move-object/from16 v5, v29

    goto/16 :goto_e

    :cond_16
    const v5, 0x64747363

    if-ne v1, v5, :cond_17

    .line 27
    const-string v5, "audio/vnd.dts"

    goto/16 :goto_e

    :cond_17
    const v5, 0x64747368

    if-eq v1, v5, :cond_2c

    const v5, 0x6474736c

    if-ne v1, v5, :cond_18

    goto/16 :goto_d

    :cond_18
    const v5, 0x64747365

    if-ne v1, v5, :cond_19

    .line 28
    const-string v5, "audio/vnd.dts.hd;profile=lbr"

    goto/16 :goto_e

    :cond_19
    const v5, 0x64747378

    if-ne v1, v5, :cond_1a

    .line 29
    const-string v5, "audio/vnd.dts.uhd;profile=p2"

    goto/16 :goto_e

    :cond_1a
    const v5, 0x73616d72

    if-ne v1, v5, :cond_1b

    .line 30
    const-string v5, "audio/3gpp"

    goto/16 :goto_e

    :cond_1b
    const v5, 0x73617762

    if-ne v1, v5, :cond_1c

    .line 31
    const-string v5, "audio/amr-wb"

    goto/16 :goto_e

    :cond_1c
    const v5, 0x736f7774

    if-ne v1, v5, :cond_1e

    :goto_b
    move/from16 v14, v22

    :cond_1d
    move-object/from16 v5, v32

    goto/16 :goto_e

    :cond_1e
    const v5, 0x74776f73

    if-ne v1, v5, :cond_1f

    move-object/from16 v5, v32

    const/high16 v14, 0x10000000

    goto/16 :goto_e

    :cond_1f
    const v5, 0x6c70636d

    if-ne v1, v5, :cond_20

    const/4 v5, -0x1

    if-ne v14, v5, :cond_1d

    goto :goto_b

    :cond_20
    const v5, 0x2e6d7032

    if-eq v1, v5, :cond_2b

    const v5, 0x2e6d7033

    if-ne v1, v5, :cond_21

    goto :goto_c

    :cond_21
    const v5, 0x6d686131

    if-ne v1, v5, :cond_22

    .line 32
    const-string v5, "audio/mha1"

    goto :goto_e

    :cond_22
    const v5, 0x6d686d31

    if-ne v1, v5, :cond_23

    move-object v5, v13

    goto :goto_e

    :cond_23
    const v5, 0x616c6163

    if-ne v1, v5, :cond_24

    .line 33
    const-string v5, "audio/alac"

    goto :goto_e

    :cond_24
    const v5, 0x616c6177

    if-ne v1, v5, :cond_25

    .line 34
    const-string v5, "audio/g711-alaw"

    goto :goto_e

    :cond_25
    const v5, 0x756c6177

    if-ne v1, v5, :cond_26

    .line 35
    const-string v5, "audio/g711-mlaw"

    goto :goto_e

    :cond_26
    const v5, 0x4f707573

    if-ne v1, v5, :cond_27

    .line 36
    const-string v5, "audio/opus"

    goto :goto_e

    :cond_27
    const v5, 0x664c6143

    if-ne v1, v5, :cond_28

    .line 37
    const-string v5, "audio/flac"

    goto :goto_e

    :cond_28
    const v5, 0x6d6c7061

    if-ne v1, v5, :cond_29

    .line 38
    const-string v5, "audio/true-hd"

    goto :goto_e

    :cond_29
    const v5, 0x69616d66

    if-ne v1, v5, :cond_2a

    .line 39
    const-string v5, "audio/iamf"

    goto :goto_e

    :cond_2a
    const/4 v5, 0x0

    goto :goto_e

    .line 40
    :cond_2b
    :goto_c
    const-string v5, "audio/mpeg"

    goto :goto_e

    .line 41
    :cond_2c
    :goto_d
    const-string v5, "audio/vnd.dts.hd"

    :goto_e
    move-object/from16 v16, v7

    move-object/from16 v26, v8

    const/16 p7, 0x0

    const/4 v2, 0x0

    const/4 v7, 0x0

    const/16 v33, 0x0

    :goto_f
    sub-int v8, v9, p2

    if-ge v8, v3, :cond_a2

    .line 42
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    .line 43
    invoke-virtual {v0}, LX/s;->m()I

    move-result v8

    if-lez v8, :cond_2d

    const/4 v3, 0x1

    :goto_10
    move/from16 v27, v14

    goto :goto_11

    :cond_2d
    const/4 v3, 0x0

    goto :goto_10

    .line 44
    :goto_11
    const-string v14, "childAtomSize must be positive"

    invoke-static {v14, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 45
    invoke-virtual {v0}, LX/s;->m()I

    move-result v3

    move-object/from16 v28, v2

    const v2, 0x6d686143

    if-ne v3, v2, :cond_30

    add-int/lit8 v2, v9, 0x8

    .line 46
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    const/4 v2, 0x1

    .line 47
    invoke-virtual {v0, v2}, LX/s;->N(I)V

    .line 48
    invoke-virtual {v0}, LX/s;->z()I

    move-result v3

    .line 49
    invoke-virtual {v0, v2}, LX/s;->N(I)V

    .line 50
    invoke-static {v5, v13}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2e

    .line 51
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "mhm1.%02X"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    goto :goto_12

    .line 52
    :cond_2e
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "mha1.%02X"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 53
    :goto_12
    invoke-virtual {v0}, LX/s;->G()I

    move-result v3

    .line 54
    new-array v14, v3, [B

    move-object/from16 p9, v2

    const/4 v2, 0x0

    .line 55
    invoke-virtual {v0, v14, v2, v3}, LX/s;->k([BII)V

    if-nez v7, :cond_2f

    .line 56
    invoke-static {v14}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v3

    move-object v7, v3

    goto :goto_13

    .line 57
    :cond_2f
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    invoke-static {v14, v3}, Lv2/I;->o(Ljava/lang/Object;Ljava/lang/Object;)Lv2/a0;

    move-result-object v2

    move-object v7, v2

    :goto_13
    move-object/from16 v2, p9

    move-object/from16 v38, v7

    move/from16 v39, v8

    move-object/from16 v35, v13

    :goto_14
    const/4 v14, 0x0

    const/16 v17, 0x3

    move-object/from16 v8, p7

    move v7, v1

    goto/16 :goto_63

    :cond_30
    const v2, 0x6d686150

    if-ne v3, v2, :cond_33

    add-int/lit8 v2, v9, 0x8

    .line 58
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 59
    invoke-virtual {v0}, LX/s;->z()I

    move-result v2

    if-lez v2, :cond_32

    .line 60
    new-array v3, v2, [B

    const/4 v14, 0x0

    .line 61
    invoke-virtual {v0, v3, v14, v2}, LX/s;->k([BII)V

    if-nez v7, :cond_31

    .line 62
    invoke-static {v3}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v7

    goto :goto_15

    .line 63
    :cond_31
    invoke-interface {v7, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    invoke-static {v2, v3}, Lv2/I;->o(Ljava/lang/Object;Ljava/lang/Object;)Lv2/a0;

    move-result-object v7

    :cond_32
    :goto_15
    move-object/from16 v38, v7

    move/from16 v39, v8

    move-object/from16 v35, v13

    move-object/from16 v2, v28

    goto :goto_14

    :cond_33
    const v2, 0x65736473

    if-eq v3, v2, :cond_34

    if-eqz p6, :cond_35

    const v2, 0x77617665

    if-ne v3, v2, :cond_35

    :cond_34
    move-object/from16 v36, v5

    move-object/from16 v38, v7

    move/from16 v39, v8

    move/from16 v43, v9

    move v2, v11

    move-object/from16 v35, v13

    move/from16 v13, v20

    const/4 v5, 0x6

    const/16 v8, 0x20

    const/16 v11, 0x10

    const/16 v17, 0x3

    move v7, v1

    const v1, 0x65736473

    goto/16 :goto_56

    :cond_35
    const v2, 0x62747274

    if-ne v3, v2, :cond_36

    add-int/lit8 v2, v9, 0x8

    .line 64
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    move/from16 v2, v20

    .line 65
    invoke-virtual {v0, v2}, LX/s;->N(I)V

    .line 66
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v2

    move-object/from16 v35, v13

    .line 67
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v13

    move-object/from16 v36, v5

    .line 68
    new-instance v5, LT0/b;

    invoke-direct {v5, v13, v14, v2, v3}, LT0/b;-><init>(JJ)V

    move-object/from16 v33, v5

    move-object/from16 v38, v7

    move/from16 v39, v8

    move-object/from16 v2, v28

    move-object/from16 v5, v36

    goto/16 :goto_14

    :cond_36
    move-object/from16 v36, v5

    move-object/from16 v35, v13

    const v2, 0x64616333

    if-ne v3, v2, :cond_38

    add-int/lit8 v2, v9, 0x8

    .line 69
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 70
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    .line 71
    new-instance v3, LX/r;

    invoke-direct {v3}, LX/r;-><init>()V

    .line 72
    invoke-virtual {v3, v0}, LX/r;->o(LX/s;)V

    move/from16 v13, v22

    .line 73
    invoke-virtual {v3, v13}, LX/r;->i(I)I

    move-result v14

    .line 74
    aget v13, v26, v14

    const/16 v14, 0x8

    .line 75
    invoke-virtual {v3, v14}, LX/r;->t(I)V

    const/4 v14, 0x3

    .line 76
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v34

    aget v14, v16, v34

    const/4 v5, 0x1

    .line 77
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v37

    if-eqz v37, :cond_37

    add-int/lit8 v14, v14, 0x1

    :cond_37
    const/4 v5, 0x5

    .line 78
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v5

    .line 79
    sget-object v34, Lz0/b;->g:[I

    aget v5, v34, v5

    mul-int/lit16 v5, v5, 0x3e8

    .line 80
    invoke-virtual {v3}, LX/r;->c()V

    .line 81
    invoke-virtual {v3}, LX/r;->f()I

    move-result v3

    invoke-virtual {v0, v3}, LX/s;->M(I)V

    .line 82
    new-instance v3, LU/o;

    invoke-direct {v3}, LU/o;-><init>()V

    .line 83
    iput-object v2, v3, LU/o;->a:Ljava/lang/String;

    .line 84
    invoke-static/range {v31 .. v31}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v3, LU/o;->m:Ljava/lang/String;

    .line 85
    iput v14, v3, LU/o;->E:I

    .line 86
    iput v13, v3, LU/o;->F:I

    .line 87
    iput-object v10, v3, LU/o;->q:LU/l;

    .line 88
    iput-object v4, v3, LU/o;->d:Ljava/lang/String;

    .line 89
    iput v5, v3, LU/o;->h:I

    .line 90
    iput v5, v3, LU/o;->i:I

    .line 91
    new-instance v2, LU/p;

    invoke-direct {v2, v3}, LU/p;-><init>(LU/o;)V

    .line 92
    iput-object v2, v6, LT0/g;->d:Ljava/lang/Object;

    move-object/from16 v38, v7

    move/from16 v39, v8

    move/from16 v43, v9

    move v2, v11

    const/4 v5, 0x6

    const/16 v8, 0x20

    const/16 v11, 0x10

    const/4 v13, 0x4

    const/16 v17, 0x3

    move v7, v1

    goto/16 :goto_55

    :cond_38
    const v2, 0x64656333

    const/16 v5, 0xa

    const/16 v13, 0xd

    if-ne v3, v2, :cond_3d

    add-int/lit8 v2, v9, 0x8

    .line 93
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 94
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    .line 95
    new-instance v3, LX/r;

    invoke-direct {v3}, LX/r;-><init>()V

    .line 96
    invoke-virtual {v3, v0}, LX/r;->o(LX/s;)V

    .line 97
    invoke-virtual {v3, v13}, LX/r;->i(I)I

    move-result v13

    mul-int/lit16 v13, v13, 0x3e8

    const/4 v14, 0x3

    .line 98
    invoke-virtual {v3, v14}, LX/r;->t(I)V

    const/4 v14, 0x2

    .line 99
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v34

    .line 100
    aget v14, v26, v34

    .line 101
    invoke-virtual {v3, v5}, LX/r;->t(I)V

    const/4 v5, 0x3

    .line 102
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v17

    aget v17, v16, v17

    const/4 v5, 0x1

    .line 103
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v25

    if-eqz v25, :cond_39

    add-int/lit8 v17, v17, 0x1

    :cond_39
    move/from16 v25, v17

    const/4 v5, 0x3

    .line 104
    invoke-virtual {v3, v5}, LX/r;->t(I)V

    const/4 v5, 0x4

    .line 105
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v38

    const/4 v5, 0x1

    .line 106
    invoke-virtual {v3, v5}, LX/r;->t(I)V

    if-lez v38, :cond_3b

    move-object/from16 v38, v7

    const/4 v7, 0x6

    .line 107
    invoke-virtual {v3, v7}, LX/r;->t(I)V

    .line 108
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v7

    if-eqz v7, :cond_3a

    add-int/lit8 v25, v25, 0x2

    .line 109
    :cond_3a
    invoke-virtual {v3, v5}, LX/r;->t(I)V

    :goto_16
    move/from16 v7, v25

    goto :goto_17

    :cond_3b
    move-object/from16 v38, v7

    goto :goto_16

    .line 110
    :goto_17
    invoke-virtual {v3}, LX/r;->b()I

    move-result v5

    move/from16 v39, v8

    const/4 v8, 0x7

    if-le v5, v8, :cond_3c

    .line 111
    invoke-virtual {v3, v8}, LX/r;->t(I)V

    const/4 v5, 0x1

    .line 112
    invoke-virtual {v3, v5}, LX/r;->i(I)I

    move-result v8

    if-eqz v8, :cond_3c

    .line 113
    const-string v5, "audio/eac3-joc"

    goto :goto_18

    :cond_3c
    move-object/from16 v5, v30

    .line 114
    :goto_18
    invoke-virtual {v3}, LX/r;->c()V

    .line 115
    invoke-virtual {v3}, LX/r;->f()I

    move-result v3

    invoke-virtual {v0, v3}, LX/s;->M(I)V

    .line 116
    new-instance v3, LU/o;

    invoke-direct {v3}, LU/o;-><init>()V

    .line 117
    iput-object v2, v3, LU/o;->a:Ljava/lang/String;

    .line 118
    invoke-static {v5}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v3, LU/o;->m:Ljava/lang/String;

    .line 119
    iput v7, v3, LU/o;->E:I

    .line 120
    iput v14, v3, LU/o;->F:I

    .line 121
    iput-object v10, v3, LU/o;->q:LU/l;

    .line 122
    iput-object v4, v3, LU/o;->d:Ljava/lang/String;

    .line 123
    iput v13, v3, LU/o;->i:I

    .line 124
    new-instance v2, LU/p;

    invoke-direct {v2, v3}, LU/p;-><init>(LU/o;)V

    .line 125
    iput-object v2, v6, LT0/g;->d:Ljava/lang/Object;

    move v7, v1

    move/from16 v43, v9

    move v2, v11

    const/4 v5, 0x6

    const/16 v8, 0x20

    const/16 v11, 0x10

    :goto_19
    const/4 v13, 0x4

    const/16 v17, 0x3

    goto/16 :goto_55

    :cond_3d
    move-object/from16 v38, v7

    move/from16 v39, v8

    const v2, 0x64616334

    const/16 v14, 0x9

    if-ne v3, v2, :cond_7a

    add-int/lit8 v2, v9, 0x8

    .line 126
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    .line 127
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    .line 128
    new-instance v3, LX/r;

    invoke-direct {v3}, LX/r;-><init>()V

    .line 129
    invoke-virtual {v3, v0}, LX/r;->o(LX/s;)V

    .line 130
    invoke-virtual {v3}, LX/r;->b()I

    move-result v40

    const/4 v13, 0x3

    .line 131
    invoke-virtual {v3, v13}, LX/r;->i(I)I

    move-result v5

    const/4 v13, 0x1

    if-gt v5, v13, :cond_79

    const/4 v7, 0x7

    .line 132
    invoke-virtual {v3, v7}, LX/r;->i(I)I

    move-result v8

    .line 133
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v7

    if-eqz v7, :cond_3e

    const v7, 0xbb80

    :goto_1a
    const/4 v13, 0x4

    goto :goto_1b

    :cond_3e
    const v7, 0xac44

    goto :goto_1a

    .line 134
    :goto_1b
    invoke-virtual {v3, v13}, LX/r;->t(I)V

    .line 135
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v13

    const/4 v14, 0x1

    if-le v8, v14, :cond_40

    if-eqz v5, :cond_3f

    .line 136
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v14

    if-eqz v14, :cond_40

    const/16 v14, 0x10

    .line 137
    invoke-virtual {v3, v14}, LX/r;->t(I)V

    .line 138
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v14

    if-eqz v14, :cond_40

    const/16 v14, 0x80

    .line 139
    invoke-virtual {v3, v14}, LX/r;->t(I)V

    goto :goto_1c

    .line 140
    :cond_3f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid AC-4 DSI version: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    :cond_40
    :goto_1c
    const/4 v14, 0x1

    if-ne v5, v14, :cond_42

    .line 141
    invoke-virtual {v3}, LX/r;->b()I

    move-result v14

    move/from16 v42, v8

    const/16 v8, 0x42

    if-lt v14, v8, :cond_41

    .line 142
    invoke-virtual {v3, v8}, LX/r;->t(I)V

    .line 143
    invoke-virtual {v3}, LX/r;->c()V

    goto :goto_1d

    .line 144
    :cond_41
    const-string v0, "Invalid AC-4 DSI bitrate."

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    :cond_42
    move/from16 v42, v8

    .line 145
    :goto_1d
    new-instance v8, Lz0/d;

    .line 146
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    const/4 v14, 0x1

    .line 147
    iput-boolean v14, v8, Lz0/d;->a:Z

    const/4 v14, -0x1

    .line 148
    iput v14, v8, Lz0/d;->b:I

    .line 149
    iput v14, v8, Lz0/d;->c:I

    const/4 v14, 0x1

    .line 150
    iput-boolean v14, v8, Lz0/d;->d:Z

    move/from16 v43, v9

    const/4 v9, 0x2

    .line 151
    iput v9, v8, Lz0/d;->e:I

    .line 152
    iput v14, v8, Lz0/d;->f:I

    const/4 v14, 0x0

    .line 153
    iput v14, v8, Lz0/d;->g:I

    const/4 v9, 0x0

    :goto_1e
    if-ge v9, v13, :cond_69

    if-nez v5, :cond_43

    .line 154
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v13

    const/4 v14, 0x5

    .line 155
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v41

    .line 156
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v44

    move/from16 v45, v12

    move/from16 p9, v13

    move/from16 v13, v41

    move/from16 v14, v44

    const/4 v12, 0x0

    const/16 v41, 0x0

    const/16 v44, 0x0

    goto :goto_22

    :cond_43
    move/from16 v44, v13

    const/16 v14, 0x8

    .line 157
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v13

    move/from16 v45, v12

    .line 158
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v12

    const/16 v14, 0xff

    if-ne v12, v14, :cond_44

    const/16 v14, 0x10

    .line 159
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v46

    add-int v46, v46, v12

    :goto_1f
    const/4 v14, 0x2

    goto :goto_20

    :cond_44
    move/from16 v46, v12

    goto :goto_1f

    :goto_20
    if-le v13, v14, :cond_45

    mul-int/lit8 v12, v46, 0x8

    .line 160
    invoke-virtual {v3, v12}, LX/r;->t(I)V

    add-int/lit8 v9, v9, 0x1

    move/from16 v13, v44

    move/from16 v12, v45

    goto :goto_1e

    .line 161
    :cond_45
    invoke-virtual {v3}, LX/r;->b()I

    move-result v12

    sub-int v12, v40, v12

    const/16 v24, 0x8

    div-int/lit8 v12, v12, 0x8

    move/from16 p9, v12

    const/4 v14, 0x5

    .line 162
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v12

    const/16 v14, 0x1f

    if-ne v12, v14, :cond_46

    const/4 v14, 0x1

    goto :goto_21

    :cond_46
    const/4 v14, 0x0

    :goto_21
    move/from16 v41, p9

    move/from16 v44, v14

    const/16 p9, 0x0

    move v14, v13

    move v13, v12

    move/from16 v12, v46

    .line 163
    :goto_22
    iput v14, v8, Lz0/d;->f:I

    move/from16 v46, v11

    if-nez p9, :cond_47

    if-nez v44, :cond_47

    const/4 v11, 0x6

    if-ne v13, v11, :cond_47

    move/from16 v47, v1

    move/from16 v48, v14

    const/4 v1, 0x1

    goto/16 :goto_35

    :cond_47
    move/from16 v47, v1

    const/4 v11, 0x3

    .line 164
    invoke-virtual {v3, v11}, LX/r;->i(I)I

    move-result v1

    iput v1, v8, Lz0/d;->g:I

    .line 165
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v1

    if-eqz v1, :cond_48

    const/4 v1, 0x5

    .line 166
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    :cond_48
    const/4 v1, 0x2

    .line 167
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    const/4 v11, 0x1

    if-ne v5, v11, :cond_49

    if-eq v14, v11, :cond_4a

    if-ne v14, v1, :cond_49

    goto :goto_24

    :cond_49
    :goto_23
    const/4 v1, 0x5

    goto :goto_25

    .line 168
    :cond_4a
    :goto_24
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    goto :goto_23

    .line 169
    :goto_25
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    const/16 v1, 0xa

    .line 170
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    if-ne v5, v11, :cond_51

    if-lez v14, :cond_4b

    .line 171
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v1

    iput-boolean v1, v8, Lz0/d;->a:Z

    .line 172
    :cond_4b
    iget-boolean v1, v8, Lz0/d;->a:Z

    if-eqz v1, :cond_50

    if-eq v14, v11, :cond_4c

    const/4 v1, 0x2

    if-ne v14, v1, :cond_4d

    :cond_4c
    const/4 v1, 0x5

    goto :goto_27

    :cond_4d
    :goto_26
    const/16 v11, 0x18

    goto :goto_28

    .line 173
    :goto_27
    invoke-virtual {v3, v1}, LX/r;->i(I)I

    move-result v11

    if-ltz v11, :cond_4e

    const/16 v1, 0xf

    if-gt v11, v1, :cond_4e

    .line 174
    iput v11, v8, Lz0/d;->b:I

    :cond_4e
    const/16 v1, 0xb

    if-lt v11, v1, :cond_4f

    const/16 v1, 0xe

    if-gt v11, v1, :cond_4f

    .line 175
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v1

    iput-boolean v1, v8, Lz0/d;->d:Z

    const/4 v1, 0x2

    .line 176
    invoke-virtual {v3, v1}, LX/r;->i(I)I

    move-result v11

    iput v11, v8, Lz0/d;->e:I

    goto :goto_26

    :cond_4f
    const/4 v1, 0x2

    goto :goto_26

    .line 177
    :goto_28
    invoke-virtual {v3, v11}, LX/r;->t(I)V

    const/4 v11, 0x1

    goto :goto_29

    :cond_50
    const/4 v1, 0x2

    :goto_29
    if-eq v14, v11, :cond_52

    if-ne v14, v1, :cond_51

    goto :goto_2a

    :cond_51
    move/from16 v48, v14

    goto :goto_2c

    .line 178
    :cond_52
    :goto_2a
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v11

    if-eqz v11, :cond_53

    .line 179
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v11

    if-eqz v11, :cond_53

    .line 180
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    .line 181
    :cond_53
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v1

    if-eqz v1, :cond_51

    .line 182
    invoke-virtual {v3}, LX/r;->s()V

    const/16 v1, 0x8

    .line 183
    invoke-virtual {v3, v1}, LX/r;->i(I)I

    move-result v11

    move/from16 v48, v14

    const/4 v14, 0x0

    :goto_2b
    if-ge v14, v11, :cond_54

    .line 184
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    add-int/lit8 v14, v14, 0x1

    const/16 v1, 0x8

    goto :goto_2b

    :cond_54
    :goto_2c
    if-nez p9, :cond_5c

    if-eqz v44, :cond_55

    goto/16 :goto_33

    .line 185
    :cond_55
    invoke-virtual {v3}, LX/r;->s()V

    if-eqz v13, :cond_5a

    const/4 v14, 0x1

    if-eq v13, v14, :cond_5a

    const/4 v1, 0x2

    if-eq v13, v1, :cond_5a

    const/4 v14, 0x3

    if-eq v13, v14, :cond_58

    const/4 v1, 0x4

    if-eq v13, v1, :cond_58

    const/4 v1, 0x5

    if-eq v13, v1, :cond_56

    const/4 v1, 0x7

    .line 186
    invoke-virtual {v3, v1}, LX/r;->i(I)I

    move-result v11

    const/4 v1, 0x0

    :goto_2d
    if-ge v1, v11, :cond_5e

    const/16 v14, 0x8

    .line 187
    invoke-virtual {v3, v14}, LX/r;->t(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2d

    :cond_56
    if-nez v48, :cond_57

    .line 188
    invoke-static {v3, v8}, Lz0/b;->t(LX/r;Lz0/d;)V

    goto :goto_34

    :cond_57
    const/4 v14, 0x3

    .line 189
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v1

    const/4 v11, 0x0

    :goto_2e
    const/16 v22, 0x2

    add-int/lit8 v13, v1, 0x2

    if-ge v11, v13, :cond_5e

    .line 190
    invoke-static {v3, v8}, Lz0/b;->u(LX/r;Lz0/d;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_2e

    :cond_58
    if-nez v48, :cond_59

    const/4 v1, 0x0

    const/4 v14, 0x3

    :goto_2f
    if-ge v1, v14, :cond_5e

    .line 191
    invoke-static {v3, v8}, Lz0/b;->t(LX/r;Lz0/d;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2f

    :cond_59
    const/4 v1, 0x0

    :goto_30
    const/4 v14, 0x3

    if-ge v1, v14, :cond_5e

    .line 192
    invoke-static {v3, v8}, Lz0/b;->u(LX/r;Lz0/d;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_30

    :cond_5a
    if-nez v48, :cond_5b

    const/4 v1, 0x0

    const/4 v14, 0x2

    :goto_31
    if-ge v1, v14, :cond_5e

    .line 193
    invoke-static {v3, v8}, Lz0/b;->t(LX/r;Lz0/d;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_31

    :cond_5b
    const/4 v1, 0x0

    :goto_32
    const/4 v14, 0x2

    if-ge v1, v14, :cond_5e

    .line 194
    invoke-static {v3, v8}, Lz0/b;->u(LX/r;Lz0/d;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_32

    :cond_5c
    :goto_33
    if-nez v48, :cond_5d

    .line 195
    invoke-static {v3, v8}, Lz0/b;->t(LX/r;Lz0/d;)V

    goto :goto_34

    .line 196
    :cond_5d
    invoke-static {v3, v8}, Lz0/b;->u(LX/r;Lz0/d;)V

    .line 197
    :cond_5e
    :goto_34
    invoke-virtual {v3}, LX/r;->s()V

    .line 198
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v1

    :goto_35
    if-eqz v1, :cond_5f

    const/4 v1, 0x7

    .line 199
    invoke-virtual {v3, v1}, LX/r;->i(I)I

    move-result v11

    const/4 v13, 0x0

    :goto_36
    if-ge v13, v11, :cond_60

    const/16 v14, 0xf

    .line 200
    invoke-virtual {v3, v14}, LX/r;->t(I)V

    add-int/lit8 v13, v13, 0x1

    goto :goto_36

    :cond_5f
    const/4 v1, 0x7

    :cond_60
    if-lez v48, :cond_65

    .line 201
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v11

    if-eqz v11, :cond_63

    .line 202
    invoke-virtual {v3}, LX/r;->b()I

    move-result v11

    const/16 v13, 0x42

    if-ge v11, v13, :cond_61

    const/4 v11, 0x0

    goto :goto_37

    .line 203
    :cond_61
    invoke-virtual {v3, v13}, LX/r;->t(I)V

    const/4 v11, 0x1

    :goto_37
    if-eqz v11, :cond_62

    goto :goto_38

    .line 204
    :cond_62
    const-string v0, "Can\'t parse bitrate DSI."

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    .line 205
    :cond_63
    :goto_38
    invoke-virtual {v3}, LX/r;->h()Z

    move-result v11

    if-eqz v11, :cond_65

    .line 206
    invoke-virtual {v3}, LX/r;->c()V

    const/16 v11, 0x10

    .line 207
    invoke-virtual {v3, v11}, LX/r;->i(I)I

    move-result v13

    .line 208
    invoke-virtual {v3, v13}, LX/r;->u(I)V

    const/4 v14, 0x5

    .line 209
    invoke-virtual {v3, v14}, LX/r;->i(I)I

    move-result v13

    const/4 v14, 0x0

    :goto_39
    if-ge v14, v13, :cond_64

    const/4 v1, 0x3

    .line 210
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    const/16 v1, 0x8

    .line 211
    invoke-virtual {v3, v1}, LX/r;->t(I)V

    add-int/lit8 v14, v14, 0x1

    const/4 v1, 0x7

    goto :goto_39

    :cond_64
    const/16 v1, 0x8

    goto :goto_3a

    :cond_65
    const/16 v1, 0x8

    const/16 v11, 0x10

    .line 212
    :goto_3a
    invoke-virtual {v3}, LX/r;->c()V

    const/4 v14, 0x1

    if-ne v5, v14, :cond_67

    .line 213
    invoke-virtual {v3}, LX/r;->b()I

    move-result v5

    sub-int v40, v40, v5

    div-int/lit8 v40, v40, 0x8

    sub-int v5, v40, v41

    if-lt v12, v5, :cond_66

    sub-int/2addr v12, v5

    .line 214
    invoke-virtual {v3, v12}, LX/r;->u(I)V

    goto :goto_3b

    .line 215
    :cond_66
    const-string v0, "pres_bytes is smaller than presentation bytes read."

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    .line 216
    :cond_67
    :goto_3b
    iget-boolean v3, v8, Lz0/d;->a:Z

    if-eqz v3, :cond_6a

    iget v3, v8, Lz0/d;->b:I

    const/4 v14, -0x1

    if-eq v3, v14, :cond_68

    goto :goto_3c

    .line 217
    :cond_68
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Can\'t determine channel mode of presentation "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    :cond_69
    move/from16 v47, v1

    move/from16 v46, v11

    move/from16 v45, v12

    const/16 v1, 0x8

    const/16 v11, 0x10

    .line 218
    :cond_6a
    :goto_3c
    iget-boolean v3, v8, Lz0/d;->a:Z

    const/16 v5, 0xc

    if-eqz v3, :cond_70

    .line 219
    iget v3, v8, Lz0/d;->b:I

    iget-boolean v9, v8, Lz0/d;->d:Z

    iget v12, v8, Lz0/d;->e:I

    packed-switch v3, :pswitch_data_0

    const/16 v13, 0xb

    const/16 v34, -0x1

    goto :goto_3e

    :pswitch_0
    const/16 v13, 0xb

    const/16 v34, 0x18

    goto :goto_3e

    :pswitch_1
    const/16 v13, 0xb

    const/16 v34, 0xe

    goto :goto_3e

    :pswitch_2
    const/16 v13, 0xb

    const/16 v34, 0xd

    goto :goto_3e

    :pswitch_3
    move/from16 v34, v5

    :goto_3d
    const/16 v13, 0xb

    goto :goto_3e

    :pswitch_4
    const/16 v13, 0xb

    const/16 v34, 0xb

    goto :goto_3e

    :pswitch_5
    move/from16 v34, v1

    goto :goto_3d

    :pswitch_6
    const/16 v13, 0xb

    const/16 v34, 0x7

    goto :goto_3e

    :pswitch_7
    const/16 v13, 0xb

    const/16 v34, 0x6

    goto :goto_3e

    :pswitch_8
    const/16 v13, 0xb

    const/16 v34, 0x5

    goto :goto_3e

    :pswitch_9
    const/16 v13, 0xb

    const/16 v34, 0x3

    goto :goto_3e

    :pswitch_a
    const/16 v13, 0xb

    const/16 v34, 0x2

    goto :goto_3e

    :pswitch_b
    const/16 v13, 0xb

    const/16 v34, 0x1

    :goto_3e
    if-eq v3, v13, :cond_6b

    if-eq v3, v5, :cond_6b

    const/16 v5, 0xd

    if-eq v3, v5, :cond_6b

    const/16 v5, 0xe

    if-ne v3, v5, :cond_6f

    :cond_6b
    if-nez v9, :cond_6c

    add-int/lit8 v34, v34, -0x2

    :cond_6c
    if-eqz v12, :cond_6e

    const/4 v14, 0x1

    if-eq v12, v14, :cond_6d

    goto :goto_3f

    :cond_6d
    add-int/lit8 v34, v34, -0x2

    goto :goto_3f

    :cond_6e
    add-int/lit8 v34, v34, -0x4

    :cond_6f
    :goto_3f
    move/from16 v3, v34

    goto :goto_40

    .line 220
    :cond_70
    iget v3, v8, Lz0/d;->c:I

    if-lez v3, :cond_71

    add-int/lit8 v3, v3, 0x1

    .line 221
    iget v5, v8, Lz0/d;->g:I

    const/4 v13, 0x4

    if-ne v5, v13, :cond_77

    const/16 v5, 0x11

    if-ne v3, v5, :cond_77

    const/16 v3, 0x15

    goto :goto_40

    .line 222
    :cond_71
    iget v3, v8, Lz0/d;->g:I

    if-eqz v3, :cond_72

    const/4 v14, 0x1

    if-eq v3, v14, :cond_76

    const/4 v14, 0x2

    if-eq v3, v14, :cond_75

    const/4 v14, 0x3

    if-eq v3, v14, :cond_74

    const/4 v13, 0x4

    if-eq v3, v13, :cond_73

    .line 223
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "AC-4 level "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v5, v8, Lz0/d;->g:I

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " has not been defined."

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v5, "Ac4Util"

    invoke-static {v5, v3}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_72
    const/4 v3, 0x2

    goto :goto_40

    :cond_73
    move v3, v5

    goto :goto_40

    :cond_74
    const/16 v3, 0xa

    goto :goto_40

    :cond_75
    move v3, v1

    goto :goto_40

    :cond_76
    const/4 v3, 0x6

    :cond_77
    :goto_40
    if-lez v3, :cond_78

    .line 224
    iget v5, v8, Lz0/d;->f:I

    iget v8, v8, Lz0/d;->g:I

    .line 225
    invoke-static/range {v42 .. v42}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v9, v5, v8}, [Ljava/lang/Object;

    move-result-object v5

    .line 226
    sget-object v8, LX/G;->a:Ljava/lang/String;

    .line 227
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v9, "ac-4.%02d.%02d.%02d"

    invoke-static {v8, v9, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 228
    new-instance v8, LU/o;

    invoke-direct {v8}, LU/o;-><init>()V

    .line 229
    iput-object v2, v8, LU/o;->a:Ljava/lang/String;

    .line 230
    invoke-static/range {v29 .. v29}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v8, LU/o;->m:Ljava/lang/String;

    .line 231
    iput v3, v8, LU/o;->E:I

    .line 232
    iput v7, v8, LU/o;->F:I

    .line 233
    iput-object v10, v8, LU/o;->q:LU/l;

    .line 234
    iput-object v4, v8, LU/o;->d:Ljava/lang/String;

    .line 235
    iput-object v5, v8, LU/o;->j:Ljava/lang/String;

    .line 236
    new-instance v2, LU/p;

    invoke-direct {v2, v8}, LU/p;-><init>(LU/o;)V

    .line 237
    iput-object v2, v6, LT0/g;->d:Ljava/lang/Object;

    move/from16 v12, v45

    move/from16 v2, v46

    move/from16 v7, v47

    const/4 v5, 0x6

    const/16 v8, 0x20

    goto/16 :goto_19

    .line 238
    :cond_78
    const-string v0, "Cannot determine channel count of presentation."

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    .line 239
    :cond_79
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unsupported AC-4 DSI version: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LU/H;->c(Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    :cond_7a
    move/from16 v47, v1

    move/from16 v43, v9

    move/from16 v46, v11

    move/from16 v45, v12

    const/16 v1, 0x8

    const/16 v11, 0x10

    const v2, 0x646d6c70

    if-ne v3, v2, :cond_7c

    if-lez v15, :cond_7b

    move-object/from16 v8, p7

    move v12, v15

    move-object/from16 v2, v28

    move-object/from16 v5, v36

    move/from16 v9, v43

    move/from16 v7, v47

    const/4 v11, 0x2

    :goto_41
    const/4 v14, 0x0

    const/16 v17, 0x3

    goto/16 :goto_63

    .line 240
    :cond_7b
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid sample rate for Dolby TrueHD MLP stream: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    :cond_7c
    const v2, 0x64647473

    if-eq v3, v2, :cond_7d

    const v2, 0x75647473

    if-ne v3, v2, :cond_7e

    :cond_7d
    move/from16 v7, v47

    const/4 v5, 0x6

    const/16 v8, 0x20

    const/4 v13, 0x4

    const/16 v17, 0x3

    goto/16 :goto_54

    :cond_7e
    const v2, 0x644f7073

    if-ne v3, v2, :cond_7f

    add-int/lit8 v8, v39, -0x8

    .line 241
    sget-object v2, LT0/j;->a:[B

    array-length v3, v2

    add-int/2addr v3, v8

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v3

    add-int/lit8 v9, v43, 0x8

    .line 242
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    .line 243
    array-length v2, v2

    invoke-virtual {v0, v3, v2, v8}, LX/s;->k([BII)V

    .line 244
    invoke-static {v3}, Lz0/b;->c([B)Ljava/util/ArrayList;

    move-result-object v7

    move-object/from16 v8, p7

    move-object/from16 v38, v7

    move-object/from16 v2, v28

    move-object/from16 v5, v36

    move/from16 v9, v43

    move/from16 v12, v45

    move/from16 v11, v46

    move/from16 v7, v47

    goto :goto_41

    :cond_7f
    const v2, 0x64664c61

    if-ne v3, v2, :cond_80

    add-int/lit8 v8, v39, -0xc

    add-int/lit8 v2, v39, -0x8

    .line 245
    new-array v2, v2, [B

    const/16 v3, 0x66

    const/16 v18, 0x0

    .line 246
    aput-byte v3, v2, v18

    const/16 v3, 0x4c

    const/16 v25, 0x1

    .line 247
    aput-byte v3, v2, v25

    const/16 v3, 0x61

    const/16 v22, 0x2

    .line 248
    aput-byte v3, v2, v22

    const/16 v3, 0x43

    const/16 v17, 0x3

    .line 249
    aput-byte v3, v2, v17

    add-int/lit8 v9, v43, 0xc

    .line 250
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    const/4 v13, 0x4

    .line 251
    invoke-virtual {v0, v2, v13, v8}, LX/s;->k([BII)V

    .line 252
    invoke-static {v2}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v7

    move-object/from16 v8, p7

    move-object/from16 v38, v7

    move-object/from16 v2, v28

    :goto_42
    move-object/from16 v5, v36

    move/from16 v9, v43

    move/from16 v12, v45

    move/from16 v11, v46

    move/from16 v7, v47

    :goto_43
    const/4 v14, 0x0

    goto/16 :goto_63

    :cond_80
    const v5, 0x616c6163

    const/16 v17, 0x3

    if-ne v3, v5, :cond_81

    add-int/lit8 v8, v39, -0xc

    .line 253
    new-array v2, v8, [B

    add-int/lit8 v9, v43, 0xc

    .line 254
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    const/4 v3, 0x0

    .line 255
    invoke-virtual {v0, v2, v3, v8}, LX/s;->k([BII)V

    .line 256
    sget-object v3, LX/d;->a:[B

    .line 257
    new-instance v3, LX/s;

    invoke-direct {v3, v2}, LX/s;-><init>([B)V

    const/4 v7, 0x5

    .line 258
    invoke-virtual {v3, v7}, LX/s;->M(I)V

    .line 259
    invoke-virtual {v3}, LX/s;->z()I

    move-result v7

    .line 260
    invoke-virtual {v3, v14}, LX/s;->M(I)V

    .line 261
    invoke-virtual {v3}, LX/s;->z()I

    move-result v8

    const/16 v9, 0x14

    .line 262
    invoke-virtual {v3, v9}, LX/s;->M(I)V

    .line 263
    invoke-virtual {v3}, LX/s;->D()I

    move-result v3

    .line 264
    filled-new-array {v3, v8, v7}, [I

    move-result-object v3

    const/16 v18, 0x0

    .line 265
    aget v7, v3, v18

    const/16 v25, 0x1

    .line 266
    aget v8, v3, v25

    const/16 v22, 0x2

    .line 267
    aget v3, v3, v22

    .line 268
    sget-object v9, LX/G;->a:Ljava/lang/String;

    .line 269
    sget-object v9, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-static {v3, v9}, LX/G;->B(ILjava/nio/ByteOrder;)I

    move-result v3

    .line 270
    invoke-static {v2}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v2

    move-object/from16 v38, v2

    move/from16 v27, v3

    move v12, v7

    move v11, v8

    move-object/from16 v2, v28

    move-object/from16 v5, v36

    move/from16 v9, v43

    move/from16 v7, v47

    const/4 v14, 0x0

    move-object/from16 v8, p7

    goto/16 :goto_63

    :cond_81
    const v2, 0x69616362

    if-ne v3, v2, :cond_90

    add-int/lit8 v9, v43, 0x9

    .line 271
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    .line 272
    invoke-virtual {v0}, LX/s;->E()I

    move-result v2

    .line 273
    new-array v3, v2, [B

    const/4 v14, 0x0

    .line 274
    invoke-virtual {v0, v3, v14, v2}, LX/s;->k([BII)V

    .line 275
    sget-object v2, LX/d;->a:[B

    .line 276
    new-instance v2, LX/s;

    invoke-direct {v2, v3}, LX/s;-><init>([B)V

    const/4 v7, 0x0

    const/4 v8, 0x0

    .line 277
    :goto_44
    invoke-virtual {v2}, LX/s;->a()I

    move-result v9

    if-lez v9, :cond_82

    if-eqz v7, :cond_83

    if-nez v8, :cond_82

    goto :goto_45

    :cond_82
    const/4 v5, 0x6

    const/4 v13, 0x4

    goto/16 :goto_4e

    .line 278
    :cond_83
    :goto_45
    invoke-virtual {v2}, LX/s;->z()I

    move-result v9

    shr-int/lit8 v12, v9, 0x3

    and-int/lit8 v13, v9, 0x2

    if-eqz v13, :cond_84

    const/4 v13, 0x1

    goto :goto_46

    :cond_84
    const/4 v13, 0x0

    :goto_46
    and-int/lit8 v9, v9, 0x1

    if-eqz v9, :cond_85

    const/4 v9, 0x1

    goto :goto_47

    :cond_85
    const/4 v9, 0x0

    .line 279
    :goto_47
    invoke-virtual {v2}, LX/s;->E()I

    move-result v14

    const/4 v1, 0x4

    if-le v12, v1, :cond_87

    const/16 v1, 0x18

    if-ge v12, v1, :cond_87

    if-eqz v13, :cond_87

    .line 280
    :goto_48
    invoke-virtual {v2}, LX/s;->z()I

    move-result v13

    const/16 v1, 0x80

    and-int/2addr v13, v1

    if-eqz v13, :cond_86

    const/16 v1, 0x18

    goto :goto_48

    .line 281
    :cond_86
    :goto_49
    invoke-virtual {v2}, LX/s;->z()I

    move-result v13

    and-int/2addr v13, v1

    if-eqz v13, :cond_87

    const/16 v1, 0x80

    goto :goto_49

    :cond_87
    if-eqz v9, :cond_88

    .line 282
    invoke-virtual {v2}, LX/s;->E()I

    move-result v1

    .line 283
    invoke-virtual {v2, v1}, LX/s;->N(I)V

    .line 284
    :cond_88
    iget v1, v2, LX/s;->b:I

    add-int/2addr v1, v14

    const/16 v14, 0x1f

    if-ne v12, v14, :cond_8a

    const/4 v13, 0x4

    .line 285
    invoke-virtual {v2, v13}, LX/s;->N(I)V

    .line 286
    invoke-virtual {v2}, LX/s;->z()I

    move-result v7

    .line 287
    invoke-virtual {v2}, LX/s;->z()I

    move-result v9

    .line 288
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v7, v9}, [Ljava/lang/Object;

    move-result-object v7

    sget-object v9, LX/G;->a:Ljava/lang/String;

    .line 289
    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v12, "iamf.%03X.%03X"

    invoke-static {v9, v12, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    :cond_89
    const/4 v5, 0x6

    const/4 v13, 0x4

    const/16 v14, 0x80

    goto :goto_4d

    :cond_8a
    if-nez v12, :cond_89

    .line 290
    :goto_4a
    invoke-virtual {v2}, LX/s;->z()I

    move-result v8

    const/16 v14, 0x80

    and-int/2addr v8, v14

    if-eqz v8, :cond_8b

    goto :goto_4a

    .line 291
    :cond_8b
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    const/4 v13, 0x4

    invoke-virtual {v2, v13, v8}, LX/s;->x(ILjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v8

    .line 292
    const-string v9, "mp4a"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_8e

    .line 293
    :goto_4b
    invoke-virtual {v2}, LX/s;->z()I

    move-result v9

    and-int/2addr v9, v14

    if-eqz v9, :cond_8c

    goto :goto_4b

    :cond_8c
    const/4 v9, 0x2

    .line 294
    invoke-virtual {v2, v9}, LX/s;->N(I)V

    .line 295
    new-instance v12, LX/r;

    invoke-direct {v12}, LX/r;-><init>()V

    .line 296
    invoke-virtual {v12, v2}, LX/r;->o(LX/s;)V

    const/4 v5, 0x5

    .line 297
    invoke-virtual {v12, v5}, LX/r;->i(I)I

    move-result v9

    const/16 v5, 0x1f

    if-ne v9, v5, :cond_8d

    const/4 v5, 0x6

    .line 298
    invoke-virtual {v12, v5}, LX/r;->i(I)I

    move-result v9

    const/16 v19, 0x20

    add-int/lit8 v9, v9, 0x20

    goto :goto_4c

    :cond_8d
    const/4 v5, 0x6

    .line 299
    :goto_4c
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ".40."

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_4d

    :cond_8e
    const/4 v5, 0x6

    .line 300
    :goto_4d
    invoke-virtual {v2, v1}, LX/s;->M(I)V

    const/16 v1, 0x8

    const v5, 0x616c6163

    goto/16 :goto_44

    :goto_4e
    if-eqz v7, :cond_8f

    if-eqz v8, :cond_8f

    .line 301
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object v2, v1

    goto :goto_4f

    :cond_8f
    const/4 v2, 0x0

    .line 302
    :goto_4f
    invoke-static {v3}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v7

    move-object/from16 v8, p7

    move-object/from16 v38, v7

    goto/16 :goto_42

    :cond_90
    const/4 v5, 0x6

    const/4 v13, 0x4

    const v1, 0x70636d43

    if-ne v3, v1, :cond_95

    add-int/lit8 v9, v43, 0xc

    .line 303
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    .line 304
    invoke-virtual {v0}, LX/s;->z()I

    move-result v1

    const/16 v25, 0x1

    and-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_91

    .line 305
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    goto :goto_50

    :cond_91
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 306
    :goto_50
    invoke-virtual {v0}, LX/s;->z()I

    move-result v2

    const v3, 0x6970636d

    move/from16 v7, v47

    if-ne v7, v3, :cond_92

    .line 307
    invoke-static {v2, v1}, LX/G;->B(ILjava/nio/ByteOrder;)I

    move-result v14

    const/4 v1, -0x1

    const/16 v8, 0x20

    goto :goto_52

    :cond_92
    const v3, 0x6670636d

    const/16 v8, 0x20

    if-ne v7, v3, :cond_93

    if-ne v2, v8, :cond_93

    .line 308
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 309
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_93

    move v14, v13

    :goto_51
    const/4 v1, -0x1

    goto :goto_52

    :cond_93
    move/from16 v14, v27

    goto :goto_51

    :goto_52
    move-object/from16 v8, p7

    move/from16 v27, v14

    move-object/from16 v2, v28

    if-eq v14, v1, :cond_94

    move-object/from16 v5, v32

    :goto_53
    move/from16 v9, v43

    move/from16 v12, v45

    move/from16 v11, v46

    goto/16 :goto_43

    :cond_94
    move-object/from16 v5, v36

    goto :goto_53

    :cond_95
    move/from16 v7, v47

    const/16 v8, 0x20

    move/from16 v12, v45

    move/from16 v2, v46

    goto :goto_55

    .line 310
    :goto_54
    new-instance v1, LU/o;

    invoke-direct {v1}, LU/o;-><init>()V

    .line 311
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, LU/o;->a:Ljava/lang/String;

    .line 312
    invoke-static/range {v36 .. v36}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, LU/o;->m:Ljava/lang/String;

    move/from16 v2, v46

    .line 313
    iput v2, v1, LU/o;->E:I

    move/from16 v12, v45

    .line 314
    iput v12, v1, LU/o;->F:I

    .line 315
    iput-object v10, v1, LU/o;->q:LU/l;

    .line 316
    iput-object v4, v1, LU/o;->d:Ljava/lang/String;

    .line 317
    new-instance v3, LU/p;

    invoke-direct {v3, v1}, LU/p;-><init>(LU/o;)V

    .line 318
    iput-object v3, v6, LT0/g;->d:Ljava/lang/Object;

    :goto_55
    move-object/from16 v8, p7

    move v11, v2

    move-object/from16 v2, v28

    move-object/from16 v5, v36

    move/from16 v9, v43

    goto/16 :goto_43

    :goto_56
    if-ne v3, v1, :cond_96

    move/from16 v5, v39

    move/from16 v1, v43

    move v9, v1

    :goto_57
    const/4 v14, -0x1

    goto :goto_5c

    .line 319
    :cond_96
    iget v1, v0, LX/s;->b:I

    move/from16 v9, v43

    if-lt v1, v9, :cond_97

    const/4 v3, 0x1

    :goto_58
    const/4 v5, 0x0

    goto :goto_59

    :cond_97
    const/4 v3, 0x0

    goto :goto_58

    .line 320
    :goto_59
    invoke-static {v5, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    :goto_5a
    sub-int v3, v1, v9

    move/from16 v5, v39

    if-ge v3, v5, :cond_9a

    .line 321
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 322
    invoke-virtual {v0}, LX/s;->m()I

    move-result v3

    if-lez v3, :cond_98

    const/4 v8, 0x1

    goto :goto_5b

    :cond_98
    const/4 v8, 0x0

    .line 323
    :goto_5b
    invoke-static {v14, v8}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 324
    invoke-virtual {v0}, LX/s;->m()I

    move-result v8

    const v11, 0x65736473

    if-ne v8, v11, :cond_99

    goto :goto_57

    :cond_99
    add-int/2addr v1, v3

    move/from16 v39, v5

    const/4 v5, 0x0

    const/16 v8, 0x20

    const/16 v11, 0x10

    goto :goto_5a

    :cond_9a
    const/4 v1, -0x1

    goto :goto_57

    :goto_5c
    if-eq v1, v14, :cond_a1

    .line 325
    invoke-static {v1, v0}, LT0/j;->c(ILX/s;)LT0/d;

    move-result-object v8

    .line 326
    iget-object v1, v8, LT0/d;->m:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    .line 327
    iget-object v3, v8, LT0/d;->n:Ljava/lang/Object;

    check-cast v3, [B

    if-eqz v3, :cond_a0

    .line 328
    const-string v11, "audio/vorbis"

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9e

    .line 329
    new-instance v11, LX/s;

    invoke-direct {v11, v3}, LX/s;-><init>([B)V

    const/4 v13, 0x1

    .line 330
    invoke-virtual {v11, v13}, LX/s;->N(I)V

    const/4 v14, 0x0

    .line 331
    :goto_5d
    invoke-virtual {v11}, LX/s;->a()I

    move-result v25

    if-lez v25, :cond_9b

    invoke-virtual {v11}, LX/s;->j()I

    move-result v13

    const/16 v0, 0xff

    if-ne v13, v0, :cond_9b

    add-int/lit16 v14, v14, 0xff

    const/4 v13, 0x1

    .line 332
    invoke-virtual {v11, v13}, LX/s;->N(I)V

    move-object/from16 v0, p0

    goto :goto_5d

    .line 333
    :cond_9b
    invoke-virtual {v11}, LX/s;->z()I

    move-result v0

    add-int/2addr v0, v14

    const/4 v13, 0x0

    .line 334
    :goto_5e
    invoke-virtual {v11}, LX/s;->a()I

    move-result v14

    if-lez v14, :cond_9d

    invoke-virtual {v11}, LX/s;->j()I

    move-result v14

    move/from16 v39, v5

    const/16 v5, 0xff

    if-ne v14, v5, :cond_9c

    add-int/lit16 v13, v13, 0xff

    const/4 v14, 0x1

    .line 335
    invoke-virtual {v11, v14}, LX/s;->N(I)V

    move/from16 v5, v39

    goto :goto_5e

    :cond_9c
    :goto_5f
    const/4 v14, 0x1

    goto :goto_60

    :cond_9d
    move/from16 v39, v5

    goto :goto_5f

    .line 336
    :goto_60
    invoke-virtual {v11}, LX/s;->z()I

    move-result v5

    add-int/2addr v5, v13

    .line 337
    new-array v13, v0, [B

    .line 338
    iget v11, v11, LX/s;->b:I

    const/4 v14, 0x0

    .line 339
    invoke-static {v3, v11, v13, v14, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v11, v0

    add-int/2addr v11, v5

    .line 340
    array-length v0, v3

    sub-int/2addr v0, v11

    .line 341
    new-array v5, v0, [B

    .line 342
    invoke-static {v3, v11, v5, v14, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 343
    invoke-static {v13, v5}, Lv2/I;->o(Ljava/lang/Object;Ljava/lang/Object;)Lv2/a0;

    move-result-object v0

    move-object/from16 v38, v0

    :goto_61
    move-object v5, v1

    move v11, v2

    move-object/from16 v2, v28

    goto :goto_63

    :cond_9e
    move/from16 v39, v5

    const/4 v14, 0x0

    .line 344
    const-string v0, "audio/mp4a-latm"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9f

    .line 345
    new-instance v0, LX/r;

    .line 346
    array-length v2, v3

    invoke-direct {v0, v3, v2}, LX/r;-><init>([BI)V

    .line 347
    invoke-static {v0, v14}, Lz0/b;->s(LX/r;Z)Lz0/a;

    move-result-object v0

    .line 348
    iget v12, v0, Lz0/a;->b:I

    .line 349
    iget v11, v0, Lz0/a;->c:I

    .line 350
    iget-object v2, v0, Lz0/a;->a:Ljava/lang/String;

    goto :goto_62

    :cond_9f
    move v11, v2

    move-object/from16 v2, v28

    .line 351
    :goto_62
    invoke-static {v3}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v0

    move-object/from16 v38, v0

    move-object v5, v1

    goto :goto_63

    :cond_a0
    move/from16 v39, v5

    const/4 v14, 0x0

    goto :goto_61

    :cond_a1
    move/from16 v39, v5

    const/4 v14, 0x0

    move-object/from16 v8, p7

    move v11, v2

    move-object/from16 v2, v28

    move-object/from16 v5, v36

    :goto_63
    add-int v9, v9, v39

    const/16 v20, 0x4

    const/16 v22, 0x2

    move-object/from16 v0, p0

    move/from16 v3, p3

    move v1, v7

    move-object/from16 p7, v8

    move/from16 v14, v27

    move-object/from16 v13, v35

    move-object/from16 v7, v38

    goto/16 :goto_f

    :cond_a2
    move-object/from16 v28, v2

    move-object/from16 v36, v5

    move-object/from16 v38, v7

    move v2, v11

    move/from16 v27, v14

    .line 352
    iget-object v0, v6, LT0/g;->d:Ljava/lang/Object;

    check-cast v0, LU/p;

    if-nez v0, :cond_a5

    if-eqz v36, :cond_a5

    .line 353
    new-instance v0, LU/o;

    invoke-direct {v0}, LU/o;-><init>()V

    .line 354
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LU/o;->a:Ljava/lang/String;

    .line 355
    invoke-static/range {v36 .. v36}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LU/o;->m:Ljava/lang/String;

    move-object/from16 v1, v28

    .line 356
    iput-object v1, v0, LU/o;->j:Ljava/lang/String;

    .line 357
    iput v2, v0, LU/o;->E:I

    .line 358
    iput v12, v0, LU/o;->F:I

    move/from16 v14, v27

    .line 359
    iput v14, v0, LU/o;->G:I

    move-object/from16 v1, v38

    .line 360
    iput-object v1, v0, LU/o;->p:Ljava/util/List;

    .line 361
    iput-object v10, v0, LU/o;->q:LU/l;

    .line 362
    iput-object v4, v0, LU/o;->d:Ljava/lang/String;

    if-eqz p7, :cond_a3

    move-object/from16 v8, p7

    .line 363
    iget-wide v1, v8, LT0/d;->k:J

    .line 364
    invoke-static {v1, v2}, Lw1/g;->m(J)I

    move-result v1

    .line 365
    iput v1, v0, LU/o;->h:I

    .line 366
    iget-wide v1, v8, LT0/d;->l:J

    .line 367
    invoke-static {v1, v2}, Lw1/g;->m(J)I

    move-result v1

    .line 368
    iput v1, v0, LU/o;->i:I

    goto :goto_64

    :cond_a3
    move-object/from16 v1, v33

    if-eqz v1, :cond_a4

    .line 369
    iget-wide v2, v1, LT0/b;->a:J

    .line 370
    invoke-static {v2, v3}, Lw1/g;->m(J)I

    move-result v2

    .line 371
    iput v2, v0, LU/o;->h:I

    .line 372
    iget-wide v1, v1, LT0/b;->b:J

    .line 373
    invoke-static {v1, v2}, Lw1/g;->m(J)I

    move-result v1

    .line 374
    iput v1, v0, LU/o;->i:I

    .line 375
    :cond_a4
    :goto_64
    new-instance v1, LU/p;

    invoke-direct {v1, v0}, LU/p;-><init>(LU/o;)V

    .line 376
    iput-object v1, v6, LT0/g;->d:Ljava/lang/Object;

    :cond_a5
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(ILX/s;)LT0/d;
    .locals 10

    .line 1
    add-int/lit8 p0, p0, 0xc

    .line 2
    .line 3
    invoke-virtual {p1, p0}, LX/s;->M(I)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    invoke-virtual {p1, p0}, LX/s;->N(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, LT0/j;->d(LX/s;)I

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-virtual {p1, v0}, LX/s;->N(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, LX/s;->z()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    and-int/lit16 v2, v1, 0x80

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LX/s;->N(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    and-int/lit8 v2, v1, 0x40

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, LX/s;->z()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p1, v2}, LX/s;->N(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    and-int/lit8 v1, v1, 0x20

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1, v0}, LX/s;->N(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1, p0}, LX/s;->N(I)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, LT0/j;->d(LX/s;)I

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, LX/s;->z()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, LU/G;->e(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v0, "audio/mpeg"

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    const-string v0, "audio/vnd.dts"

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_6

    .line 75
    .line 76
    const-string v0, "audio/vnd.dts.hd"

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    const/4 v0, 0x4

    .line 86
    invoke-virtual {p1, v0}, LX/s;->N(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, LX/s;->B()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    invoke-virtual {p1}, LX/s;->B()J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    invoke-virtual {p1, p0}, LX/s;->N(I)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, LT0/j;->d(LX/s;)I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    move-wide v4, v3

    .line 105
    new-array v3, p0, [B

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    invoke-virtual {p1, v3, v6, p0}, LX/s;->k([BII)V

    .line 109
    .line 110
    .line 111
    move-wide p0, v0

    .line 112
    new-instance v1, LT0/d;

    .line 113
    .line 114
    const-wide/16 v6, 0x0

    .line 115
    .line 116
    cmp-long v0, v4, v6

    .line 117
    .line 118
    const-wide/16 v8, -0x1

    .line 119
    .line 120
    if-lez v0, :cond_4

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    move-wide v4, v8

    .line 124
    :goto_0
    cmp-long v0, p0, v6

    .line 125
    .line 126
    if-lez v0, :cond_5

    .line 127
    .line 128
    move-wide v6, p0

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    move-wide v6, v8

    .line 131
    :goto_1
    invoke-direct/range {v1 .. v7}, LT0/d;-><init>(Ljava/lang/String;[BJJ)V

    .line 132
    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_6
    :goto_2
    new-instance v1, LT0/d;

    .line 136
    .line 137
    const-wide/16 v4, -0x1

    .line 138
    .line 139
    const-wide/16 v6, -0x1

    .line 140
    .line 141
    const/4 v3, 0x0

    .line 142
    invoke-direct/range {v1 .. v7}, LT0/d;-><init>(Ljava/lang/String;[BJJ)V

    .line 143
    .line 144
    .line 145
    return-object v1
.end method

.method public static d(LX/s;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, LX/s;->z()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x7f

    .line 6
    .line 7
    :goto_0
    const/16 v2, 0x80

    .line 8
    .line 9
    and-int/2addr v0, v2

    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LX/s;->z()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    shl-int/lit8 v1, v1, 0x7

    .line 17
    .line 18
    and-int/lit8 v2, v0, 0x7f

    .line 19
    .line 20
    or-int/2addr v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v1
.end method

.method public static e(I)I
    .locals 0

    .line 1
    shr-int/lit8 p0, p0, 0x18

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    return p0
.end method

.method public static f(LY/d;)LU/F;
    .locals 14

    .line 1
    const v0, 0x68646c72    # 4.3148E24f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, LY/d;->f(I)LY/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x6b657973

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, LY/d;->f(I)LY/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x696c7374

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, LY/d;->f(I)LY/e;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_8

    .line 24
    .line 25
    if-eqz v1, :cond_8

    .line 26
    .line 27
    if-eqz p0, :cond_8

    .line 28
    .line 29
    iget-object v0, v0, LY/e;->m:LX/s;

    .line 30
    .line 31
    const/16 v3, 0x10

    .line 32
    .line 33
    invoke-virtual {v0, v3}, LX/s;->M(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LX/s;->m()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const v3, 0x6d647461

    .line 41
    .line 42
    .line 43
    if-eq v0, v3, :cond_0

    .line 44
    .line 45
    goto/16 :goto_5

    .line 46
    .line 47
    :cond_0
    iget-object v0, v1, LY/e;->m:LX/s;

    .line 48
    .line 49
    const/16 v1, 0xc

    .line 50
    .line 51
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, LX/s;->m()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    new-array v3, v1, [Ljava/lang/String;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    move v5, v4

    .line 62
    :goto_0
    const/16 v6, 0x8

    .line 63
    .line 64
    if-ge v5, v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, LX/s;->m()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    const/4 v8, 0x4

    .line 71
    invoke-virtual {v0, v8}, LX/s;->N(I)V

    .line 72
    .line 73
    .line 74
    sub-int/2addr v7, v6

    .line 75
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 76
    .line 77
    invoke-virtual {v0, v7, v6}, LX/s;->x(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    aput-object v6, v3, v5

    .line 82
    .line 83
    add-int/lit8 v5, v5, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object p0, p0, LY/e;->m:LX/s;

    .line 87
    .line 88
    invoke-virtual {p0, v6}, LX/s;->M(I)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    :goto_1
    invoke-virtual {p0}, LX/s;->a()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-le v5, v6, :cond_6

    .line 101
    .line 102
    iget v5, p0, LX/s;->b:I

    .line 103
    .line 104
    invoke-virtual {p0}, LX/s;->m()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    invoke-virtual {p0}, LX/s;->m()I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    add-int/lit8 v8, v8, -0x1

    .line 113
    .line 114
    if-ltz v8, :cond_4

    .line 115
    .line 116
    if-ge v8, v1, :cond_4

    .line 117
    .line 118
    aget-object v8, v3, v8

    .line 119
    .line 120
    add-int v9, v5, v7

    .line 121
    .line 122
    :goto_2
    iget v10, p0, LX/s;->b:I

    .line 123
    .line 124
    if-ge v10, v9, :cond_3

    .line 125
    .line 126
    invoke-virtual {p0}, LX/s;->m()I

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    invoke-virtual {p0}, LX/s;->m()I

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    const v13, 0x64617461

    .line 135
    .line 136
    .line 137
    if-ne v12, v13, :cond_2

    .line 138
    .line 139
    invoke-virtual {p0}, LX/s;->m()I

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    invoke-virtual {p0}, LX/s;->m()I

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    add-int/lit8 v11, v11, -0x10

    .line 148
    .line 149
    new-array v12, v11, [B

    .line 150
    .line 151
    invoke-virtual {p0, v12, v4, v11}, LX/s;->k([BII)V

    .line 152
    .line 153
    .line 154
    new-instance v11, LY/b;

    .line 155
    .line 156
    invoke-direct {v11, v8, v12, v10, v9}, LY/b;-><init>(Ljava/lang/String;[BII)V

    .line 157
    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_2
    add-int/2addr v10, v11

    .line 161
    invoke-virtual {p0, v10}, LX/s;->M(I)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    move-object v11, v2

    .line 166
    :goto_3
    if-eqz v11, :cond_5

    .line 167
    .line 168
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_4
    const-string v9, "BoxParsers"

    .line 173
    .line 174
    const-string v10, "Skipped metadata with unknown key index: "

    .line 175
    .line 176
    invoke-static {v10, v8, v9}, LA2/j;->s(Ljava/lang/String;ILjava/lang/String;)V

    .line 177
    .line 178
    .line 179
    :cond_5
    :goto_4
    add-int/2addr v5, v7

    .line 180
    invoke-virtual {p0, v5}, LX/s;->M(I)V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    if-eqz p0, :cond_7

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_7
    new-instance p0, LU/F;

    .line 192
    .line 193
    invoke-direct {p0, v0}, LU/F;-><init>(Ljava/util/List;)V

    .line 194
    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_8
    :goto_5
    return-object v2
.end method

.method public static g(LX/s;)LY/h;
    .locals 11

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LX/s;->M(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LX/s;->m()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, LT0/j;->e(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, LX/s;->B()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p0}, LX/s;->B()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    :goto_0
    move-wide v5, v0

    .line 25
    move-wide v7, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, LX/s;->t()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p0}, LX/s;->t()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    goto :goto_0

    .line 36
    :goto_1
    invoke-virtual {p0}, LX/s;->B()J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    new-instance v4, LY/h;

    .line 41
    .line 42
    invoke-direct/range {v4 .. v10}, LY/h;-><init>(JJJ)V

    .line 43
    .line 44
    .line 45
    return-object v4
.end method

.method public static h(LX/s;II)Landroid/util/Pair;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LX/s;->b:I

    .line 4
    .line 5
    :goto_0
    sub-int v2, v1, p1

    .line 6
    .line 7
    move/from16 v4, p2

    .line 8
    .line 9
    if-ge v2, v4, :cond_10

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LX/s;->m()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-lez v2, :cond_0

    .line 21
    .line 22
    move v7, v6

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move v7, v5

    .line 25
    :goto_1
    const-string v8, "childAtomSize must be positive"

    .line 26
    .line 27
    invoke-static {v8, v7}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LX/s;->m()I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    const v8, 0x73696e66

    .line 35
    .line 36
    .line 37
    if-ne v7, v8, :cond_f

    .line 38
    .line 39
    add-int/lit8 v7, v1, 0x8

    .line 40
    .line 41
    const/4 v8, -0x1

    .line 42
    move v12, v5

    .line 43
    move v9, v8

    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    :goto_2
    sub-int v13, v7, v1

    .line 47
    .line 48
    const/4 v14, 0x4

    .line 49
    if-ge v13, v2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0, v7}, LX/s;->M(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, LX/s;->m()I

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    invoke-virtual {v0}, LX/s;->m()I

    .line 59
    .line 60
    .line 61
    move-result v15

    .line 62
    const/16 v16, 0x0

    .line 63
    .line 64
    const v3, 0x66726d61

    .line 65
    .line 66
    .line 67
    if-ne v15, v3, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0}, LX/s;->m()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    goto :goto_3

    .line 78
    :cond_1
    const v3, 0x7363686d

    .line 79
    .line 80
    .line 81
    if-ne v15, v3, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0, v14}, LX/s;->N(I)V

    .line 84
    .line 85
    .line 86
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 87
    .line 88
    invoke-virtual {v0, v14, v3}, LX/s;->x(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    const v3, 0x73636869

    .line 94
    .line 95
    .line 96
    if-ne v15, v3, :cond_3

    .line 97
    .line 98
    move v9, v7

    .line 99
    move v12, v13

    .line 100
    :cond_3
    :goto_3
    add-int/2addr v7, v13

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    const/16 v16, 0x0

    .line 103
    .line 104
    const-string v3, "cenc"

    .line 105
    .line 106
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_6

    .line 111
    .line 112
    const-string v3, "cbc1"

    .line 113
    .line 114
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_6

    .line 119
    .line 120
    const-string v3, "cens"

    .line 121
    .line 122
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_6

    .line 127
    .line 128
    const-string v3, "cbcs"

    .line 129
    .line 130
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_5

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_5
    move-object/from16 v3, v16

    .line 138
    .line 139
    goto/16 :goto_b

    .line 140
    .line 141
    :cond_6
    :goto_4
    if-eqz v10, :cond_7

    .line 142
    .line 143
    move v3, v6

    .line 144
    goto :goto_5

    .line 145
    :cond_7
    move v3, v5

    .line 146
    :goto_5
    const-string v7, "frma atom is mandatory"

    .line 147
    .line 148
    invoke-static {v7, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    if-eq v9, v8, :cond_8

    .line 152
    .line 153
    move v3, v6

    .line 154
    goto :goto_6

    .line 155
    :cond_8
    move v3, v5

    .line 156
    :goto_6
    const-string v7, "schi atom is mandatory"

    .line 157
    .line 158
    invoke-static {v7, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 159
    .line 160
    .line 161
    add-int/lit8 v3, v9, 0x8

    .line 162
    .line 163
    :goto_7
    sub-int v7, v3, v9

    .line 164
    .line 165
    if-ge v7, v12, :cond_d

    .line 166
    .line 167
    invoke-virtual {v0, v3}, LX/s;->M(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, LX/s;->m()I

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    invoke-virtual {v0}, LX/s;->m()I

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    const v13, 0x74656e63

    .line 179
    .line 180
    .line 181
    if-ne v8, v13, :cond_c

    .line 182
    .line 183
    invoke-virtual {v0}, LX/s;->m()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    invoke-static {v3}, LT0/j;->e(I)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-virtual {v0, v6}, LX/s;->N(I)V

    .line 192
    .line 193
    .line 194
    if-nez v3, :cond_9

    .line 195
    .line 196
    invoke-virtual {v0, v6}, LX/s;->N(I)V

    .line 197
    .line 198
    .line 199
    move v14, v5

    .line 200
    move v15, v14

    .line 201
    goto :goto_8

    .line 202
    :cond_9
    invoke-virtual {v0}, LX/s;->z()I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    and-int/lit16 v7, v3, 0xf0

    .line 207
    .line 208
    shr-int/2addr v7, v14

    .line 209
    and-int/lit8 v3, v3, 0xf

    .line 210
    .line 211
    move v15, v3

    .line 212
    move v14, v7

    .line 213
    :goto_8
    invoke-virtual {v0}, LX/s;->z()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-ne v3, v6, :cond_a

    .line 218
    .line 219
    move-object v3, v10

    .line 220
    move v10, v6

    .line 221
    goto :goto_9

    .line 222
    :cond_a
    move-object v3, v10

    .line 223
    move v10, v5

    .line 224
    :goto_9
    invoke-virtual {v0}, LX/s;->z()I

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    const/16 v7, 0x10

    .line 229
    .line 230
    new-array v13, v7, [B

    .line 231
    .line 232
    invoke-virtual {v0, v13, v5, v7}, LX/s;->k([BII)V

    .line 233
    .line 234
    .line 235
    if-eqz v10, :cond_b

    .line 236
    .line 237
    if-nez v12, :cond_b

    .line 238
    .line 239
    invoke-virtual {v0}, LX/s;->z()I

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    new-array v8, v7, [B

    .line 244
    .line 245
    invoke-virtual {v0, v8, v5, v7}, LX/s;->k([BII)V

    .line 246
    .line 247
    .line 248
    move-object/from16 v16, v8

    .line 249
    .line 250
    :cond_b
    new-instance v9, LT0/y;

    .line 251
    .line 252
    move-object v8, v3

    .line 253
    invoke-direct/range {v9 .. v16}, LT0/y;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 254
    .line 255
    .line 256
    move-object v3, v9

    .line 257
    goto :goto_a

    .line 258
    :cond_c
    move-object v8, v10

    .line 259
    add-int/2addr v3, v7

    .line 260
    goto :goto_7

    .line 261
    :cond_d
    move-object v8, v10

    .line 262
    move-object/from16 v3, v16

    .line 263
    .line 264
    :goto_a
    if-eqz v3, :cond_e

    .line 265
    .line 266
    move v5, v6

    .line 267
    :cond_e
    const-string v6, "tenc atom is mandatory"

    .line 268
    .line 269
    invoke-static {v6, v5}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 270
    .line 271
    .line 272
    sget-object v5, LX/G;->a:Ljava/lang/String;

    .line 273
    .line 274
    invoke-static {v8, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    :goto_b
    if-eqz v3, :cond_f

    .line 279
    .line 280
    return-object v3

    .line 281
    :cond_f
    add-int/2addr v1, v2

    .line 282
    goto/16 :goto_0

    .line 283
    .line 284
    :cond_10
    const/16 v16, 0x0

    .line 285
    .line 286
    return-object v16
.end method

.method public static i(LX/s;LT0/i;Ljava/lang/String;LU/l;Z)LT0/g;
    .locals 68

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move-object/from16 v5, p2

    .line 1
    iget v11, v10, LT0/i;->a:I

    const/16 v12, 0xc

    invoke-virtual {v0, v12}, LX/s;->M(I)V

    .line 2
    invoke-virtual {v0}, LX/s;->m()I

    move-result v13

    .line 3
    new-instance v8, LT0/g;

    .line 4
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 5
    new-array v1, v13, [LT0/y;

    iput-object v1, v8, LT0/g;->c:Ljava/lang/Object;

    const/4 v14, 0x0

    .line 6
    iput v14, v8, LT0/g;->b:I

    move v9, v14

    :goto_0
    if-ge v9, v13, :cond_87

    .line 7
    iget v2, v0, LX/s;->b:I

    .line 8
    invoke-virtual {v0}, LX/s;->m()I

    move-result v3

    if-lez v3, :cond_0

    const/4 v4, 0x1

    goto :goto_1

    :cond_0
    move v4, v14

    .line 9
    :goto_1
    const-string v6, "childAtomSize must be positive"

    invoke-static {v6, v4}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 10
    invoke-virtual {v0}, LX/s;->m()I

    move-result v4

    const v7, 0x61766331

    const/16 v17, 0x3

    const/16 v18, 0x8

    const v15, 0x48323633

    const v1, 0x6d317620

    const v14, 0x656e6376

    if-eq v4, v7, :cond_1

    const v7, 0x61766333

    if-eq v4, v7, :cond_1

    if-eq v4, v14, :cond_1

    if-eq v4, v1, :cond_1

    const v7, 0x6d703476

    if-eq v4, v7, :cond_1

    const v7, 0x68766331

    if-eq v4, v7, :cond_1

    const v7, 0x68657631

    if-eq v4, v7, :cond_1

    const v7, 0x73323633

    if-eq v4, v7, :cond_1

    if-eq v4, v15, :cond_1

    const v7, 0x68323633

    if-eq v4, v7, :cond_1

    const v7, 0x76703038

    if-eq v4, v7, :cond_1

    const v7, 0x76703039

    if-eq v4, v7, :cond_1

    const v7, 0x61763031

    if-eq v4, v7, :cond_1

    const v7, 0x64766176

    if-eq v4, v7, :cond_1

    const v7, 0x64766131

    if-eq v4, v7, :cond_1

    const v7, 0x64766865

    if-eq v4, v7, :cond_1

    const v7, 0x64766831

    if-eq v4, v7, :cond_1

    const v7, 0x61707631

    if-ne v4, v7, :cond_2

    :cond_1
    move-object/from16 v7, p3

    goto/16 :goto_c

    :cond_2
    const v1, 0x6d703461

    if-eq v4, v1, :cond_3

    const v1, 0x656e6361

    if-eq v4, v1, :cond_3

    const v1, 0x61632d33

    if-eq v4, v1, :cond_3

    const v1, 0x65632d33

    if-eq v4, v1, :cond_3

    const v1, 0x61632d34

    if-eq v4, v1, :cond_3

    const v1, 0x6d6c7061

    if-eq v4, v1, :cond_3

    const v1, 0x64747363

    if-eq v4, v1, :cond_3

    const v1, 0x64747365

    if-eq v4, v1, :cond_3

    const v1, 0x64747368

    if-eq v4, v1, :cond_3

    const v1, 0x6474736c

    if-eq v4, v1, :cond_3

    const v1, 0x64747378

    if-eq v4, v1, :cond_3

    const v1, 0x73616d72

    if-eq v4, v1, :cond_3

    const v1, 0x73617762

    if-eq v4, v1, :cond_3

    const v1, 0x6c70636d

    if-eq v4, v1, :cond_3

    const v1, 0x736f7774

    if-eq v4, v1, :cond_3

    const v1, 0x74776f73

    if-eq v4, v1, :cond_3

    const v1, 0x2e6d7032

    if-eq v4, v1, :cond_3

    const v1, 0x2e6d7033

    if-eq v4, v1, :cond_3

    const v1, 0x6d686131

    if-eq v4, v1, :cond_3

    const v1, 0x6d686d31

    if-eq v4, v1, :cond_3

    const v1, 0x616c6163

    if-eq v4, v1, :cond_3

    const v1, 0x616c6177

    if-eq v4, v1, :cond_3

    const v1, 0x756c6177

    if-eq v4, v1, :cond_3

    const v1, 0x4f707573

    if-eq v4, v1, :cond_3

    const v1, 0x664c6143

    if-eq v4, v1, :cond_3

    const v1, 0x69616d66

    if-eq v4, v1, :cond_3

    const v1, 0x6970636d

    if-eq v4, v1, :cond_3

    const v1, 0x6670636d

    if-ne v4, v1, :cond_4

    :cond_3
    move/from16 v21, v2

    move v1, v4

    goto/16 :goto_b

    :cond_4
    const v1, 0x6d703473

    const v6, 0x63363038

    const v7, 0x73747070

    const v14, 0x77767474

    const v15, 0x74783367

    const v12, 0x54544d4c

    if-eq v4, v12, :cond_8

    if-eq v4, v15, :cond_8

    if-eq v4, v14, :cond_8

    if-eq v4, v7, :cond_8

    if-eq v4, v6, :cond_8

    if-ne v4, v1, :cond_5

    goto :goto_3

    :cond_5
    const v1, 0x6d657474

    if-ne v4, v1, :cond_7

    add-int/lit8 v6, v2, 0x10

    .line 11
    invoke-virtual {v0, v6}, LX/s;->M(I)V

    if-ne v4, v1, :cond_6

    .line 12
    invoke-virtual {v0}, LX/s;->u()Ljava/lang/String;

    .line 13
    invoke-virtual {v0}, LX/s;->u()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 14
    new-instance v4, LU/o;

    invoke-direct {v4}, LU/o;-><init>()V

    .line 15
    invoke-static {v11}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v4, LU/o;->a:Ljava/lang/String;

    .line 16
    invoke-static {v1}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v4, LU/o;->m:Ljava/lang/String;

    .line 17
    new-instance v1, LU/p;

    invoke-direct {v1, v4}, LU/p;-><init>(LU/o;)V

    .line 18
    iput-object v1, v8, LT0/g;->d:Ljava/lang/Object;

    :cond_6
    :goto_2
    move/from16 v27, v2

    move/from16 v49, v3

    move/from16 v28, v9

    move/from16 v30, v11

    move/from16 v31, v13

    const/4 v15, 0x0

    const/16 v16, 0xc

    goto/16 :goto_5c

    :cond_7
    const v1, 0x63616d6d

    if-ne v4, v1, :cond_6

    .line 19
    new-instance v1, LU/o;

    invoke-direct {v1}, LU/o;-><init>()V

    .line 20
    invoke-static {v11}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, LU/o;->a:Ljava/lang/String;

    .line 21
    const-string v4, "application/x-camera-motion"

    .line 22
    invoke-static {v4}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, LU/o;->m:Ljava/lang/String;

    .line 23
    new-instance v4, LU/p;

    invoke-direct {v4, v1}, LU/p;-><init>(LU/o;)V

    .line 24
    iput-object v4, v8, LT0/g;->d:Ljava/lang/Object;

    goto :goto_2

    :cond_8
    :goto_3
    add-int/lit8 v1, v2, 0x10

    .line 25
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 26
    const-string v1, "application/ttml+xml"

    const-wide v26, 0x7fffffffffffffffL

    if-ne v4, v12, :cond_9

    :goto_4
    move/from16 v21, v2

    move-wide/from16 v6, v26

    const/4 v15, 0x0

    goto/16 :goto_9

    :cond_9
    if-ne v4, v15, :cond_a

    add-int/lit8 v1, v3, -0x10

    .line 27
    new-array v4, v1, [B

    const/4 v6, 0x0

    .line 28
    invoke-virtual {v0, v4, v6, v1}, LX/s;->k([BII)V

    .line 29
    invoke-static {v4}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v15

    .line 30
    const-string v1, "application/x-quicktime-tx3g"

    move/from16 v21, v2

    :goto_5
    move-wide/from16 v6, v26

    goto/16 :goto_9

    :cond_a
    if-ne v4, v14, :cond_b

    .line 31
    const-string v1, "application/x-mp4-vtt"

    goto :goto_4

    :cond_b
    if-ne v4, v7, :cond_c

    const-wide/16 v26, 0x0

    goto :goto_4

    :cond_c
    if-ne v4, v6, :cond_d

    const/4 v1, 0x1

    .line 32
    iput v1, v8, LT0/g;->b:I

    const-string v1, "application/x-mp4-cea-608"

    goto :goto_4

    :cond_d
    const v1, 0x6d703473

    if-ne v4, v1, :cond_14

    .line 33
    iget v1, v0, LX/s;->b:I

    const/4 v4, 0x4

    .line 34
    invoke-virtual {v0, v4}, LX/s;->N(I)V

    .line 35
    invoke-virtual {v0}, LX/s;->m()I

    move-result v4

    const v6, 0x65736473

    if-ne v4, v6, :cond_12

    .line 36
    invoke-static {v1, v0}, LT0/j;->c(ILX/s;)LT0/d;

    move-result-object v1

    .line 37
    iget-object v1, v1, LT0/d;->n:Ljava/lang/Object;

    check-cast v1, [B

    if-eqz v1, :cond_e

    .line 38
    array-length v4, v1

    const/16 v6, 0x40

    if-eq v4, v6, :cond_f

    :cond_e
    move/from16 v21, v2

    goto/16 :goto_a

    .line 39
    :cond_f
    iget v4, v10, LT0/i;->d:I

    .line 40
    iget v7, v10, LT0/i;->e:I

    .line 41
    array-length v12, v1

    if-ne v12, v6, :cond_10

    const/16 v22, 0x1

    goto :goto_6

    :cond_10
    const/16 v22, 0x0

    :goto_6
    invoke-static/range {v22 .. v22}, La/a;->u(Z)V

    .line 42
    new-instance v6, Ljava/util/ArrayList;

    const/16 v12, 0x10

    invoke-direct {v6, v12}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v12, 0x0

    .line 43
    :goto_7
    array-length v14, v1

    add-int/lit8 v14, v14, -0x3

    if-ge v12, v14, :cond_11

    .line 44
    aget-byte v14, v1, v12

    add-int/lit8 v15, v12, 0x1

    aget-byte v15, v1, v15

    add-int/lit8 v19, v12, 0x2

    aget-byte v0, v1, v19

    add-int/lit8 v19, v12, 0x3

    move-object/from16 v20, v1

    aget-byte v1, v20, v19

    invoke-static {v14, v15, v0, v1}, Lw1/g;->h(BBBB)I

    move-result v0

    shr-int/lit8 v1, v0, 0x10

    const/16 v14, 0xff

    and-int/2addr v1, v14

    shr-int/lit8 v15, v0, 0x8

    and-int/2addr v15, v14

    and-int/2addr v0, v14

    add-int/lit8 v15, v15, -0x80

    mul-int/lit16 v14, v15, 0x36fb

    .line 45
    div-int/lit16 v14, v14, 0x2710

    add-int/2addr v14, v1

    add-int/lit8 v0, v0, -0x80

    move/from16 v21, v1

    mul-int/lit16 v1, v0, 0xd7f

    .line 46
    div-int/lit16 v1, v1, 0x2710

    sub-int v1, v21, v1

    mul-int/lit16 v15, v15, 0x1c01

    div-int/lit16 v15, v15, 0x2710

    sub-int/2addr v1, v15

    mul-int/lit16 v0, v0, 0x457e

    .line 47
    div-int/lit16 v0, v0, 0x2710

    add-int v0, v0, v21

    move/from16 v21, v2

    const/16 v2, 0xff

    const/4 v15, 0x0

    .line 48
    invoke-static {v14, v15, v2}, LX/G;->j(III)I

    move-result v14

    const/16 v25, 0x10

    shl-int/lit8 v14, v14, 0x10

    .line 49
    invoke-static {v1, v15, v2}, LX/G;->j(III)I

    move-result v1

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v1, v14

    .line 50
    invoke-static {v0, v15, v2}, LX/G;->j(III)I

    move-result v0

    or-int/2addr v0, v1

    .line 51
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "%06x"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v12, v12, 0x4

    move-object/from16 v0, p0

    move-object/from16 v1, v20

    move/from16 v2, v21

    goto :goto_7

    :cond_11
    move/from16 v21, v2

    .line 52
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "x"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "\npalette: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    new-instance v1, LY/a;

    const-string v2, ", "

    invoke-direct {v1, v2}, LY/a;-><init>(Ljava/lang/String;)V

    .line 54
    invoke-virtual {v1, v6}, LY/a;->b(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 55
    sget-object v1, LX/G;->a:Ljava/lang/String;

    .line 56
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    .line 57
    invoke-static {v0}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v15

    const-string v0, "application/vobsub"

    goto :goto_8

    :cond_12
    move/from16 v21, v2

    const/4 v0, 0x0

    const/4 v15, 0x0

    :goto_8
    move-object v1, v0

    goto/16 :goto_5

    :goto_9
    if-eqz v1, :cond_13

    .line 58
    new-instance v0, LU/o;

    invoke-direct {v0}, LU/o;-><init>()V

    .line 59
    invoke-static {v11}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, LU/o;->a:Ljava/lang/String;

    .line 60
    invoke-static {v1}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LU/o;->m:Ljava/lang/String;

    .line 61
    iput-object v5, v0, LU/o;->d:Ljava/lang/String;

    .line 62
    iput-wide v6, v0, LU/o;->r:J

    .line 63
    iput-object v15, v0, LU/o;->p:Ljava/util/List;

    .line 64
    new-instance v1, LU/p;

    invoke-direct {v1, v0}, LU/p;-><init>(LU/o;)V

    .line 65
    iput-object v1, v8, LT0/g;->d:Ljava/lang/Object;

    :cond_13
    :goto_a
    const/4 v15, 0x0

    const/16 v16, 0xc

    move-object/from16 v0, p0

    move/from16 v49, v3

    move/from16 v28, v9

    move/from16 v30, v11

    move/from16 v31, v13

    move/from16 v27, v21

    goto/16 :goto_5c

    .line 66
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    .line 67
    :goto_b
    iget v4, v10, LT0/i;->a:I

    move-object/from16 v0, p0

    move-object/from16 v7, p3

    move/from16 v6, p4

    move/from16 v2, v21

    .line 68
    invoke-static/range {v0 .. v9}, LT0/j;->b(LX/s;IIIILjava/lang/String;ZLU/l;LT0/g;I)V

    move-object/from16 v5, p2

    goto/16 :goto_2

    .line 69
    :goto_c
    iget v12, v10, LT0/i;->c:I

    add-int/lit8 v15, v2, 0x10

    .line 70
    invoke-virtual {v0, v15}, LX/s;->M(I)V

    const/16 v15, 0x10

    .line 71
    invoke-virtual {v0, v15}, LX/s;->N(I)V

    .line 72
    invoke-virtual {v0}, LX/s;->G()I

    move-result v15

    .line 73
    invoke-virtual {v0}, LX/s;->G()I

    move-result v1

    const/16 v14, 0x32

    .line 74
    invoke-virtual {v0, v14}, LX/s;->N(I)V

    .line 75
    iget v14, v0, LX/s;->b:I

    move/from16 v28, v9

    const v9, 0x656e6376

    if-ne v4, v9, :cond_17

    .line 76
    invoke-static {v0, v2, v3}, LT0/j;->h(LX/s;II)Landroid/util/Pair;

    move-result-object v9

    if-eqz v9, :cond_16

    .line 77
    iget-object v4, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-nez v7, :cond_15

    move/from16 v27, v2

    const/16 v29, 0x0

    goto :goto_d

    :cond_15
    move/from16 v27, v2

    .line 78
    iget-object v2, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, LT0/y;

    iget-object v2, v2, LT0/y;->b:Ljava/lang/String;

    invoke-virtual {v7, v2}, LU/l;->a(Ljava/lang/String;)LU/l;

    move-result-object v2

    move-object/from16 v29, v2

    .line 79
    :goto_d
    iget-object v2, v8, LT0/g;->c:Ljava/lang/Object;

    check-cast v2, [LT0/y;

    iget-object v9, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v9, LT0/y;

    aput-object v9, v2, v28

    goto :goto_e

    :cond_16
    move/from16 v27, v2

    move-object/from16 v29, v7

    .line 80
    :goto_e
    invoke-virtual {v0, v14}, LX/s;->M(I)V

    move-object/from16 v2, v29

    goto :goto_f

    :cond_17
    move/from16 v27, v2

    move-object v2, v7

    .line 81
    :goto_f
    const-string v9, "video/3gpp"

    const v7, 0x6d317620

    if-ne v4, v7, :cond_18

    .line 82
    const-string v7, "video/mpeg"

    move-object/from16 v25, v7

    goto :goto_10

    :cond_18
    const v7, 0x48323633

    if-ne v4, v7, :cond_19

    move-object/from16 v25, v9

    goto :goto_10

    :cond_19
    const/16 v25, 0x0

    :goto_10
    const/high16 v26, 0x3f800000    # 1.0f

    move/from16 v42, v1

    move-object/from16 v34, v2

    move/from16 v30, v11

    move/from16 v38, v12

    move/from16 v31, v13

    move/from16 v43, v15

    move/from16 v1, v18

    move v2, v1

    move-object/from16 v7, v25

    move/from16 v39, v26

    const/4 v5, -0x1

    const/4 v10, -0x1

    const/4 v12, -0x1

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v35, -0x1

    const/16 v36, -0x1

    const/16 v37, 0x0

    const/16 v40, -0x1

    const/16 v41, -0x1

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    move-object/from16 v26, v9

    move v9, v14

    const/4 v14, -0x1

    :goto_11
    sub-int v11, v9, v27

    if-ge v11, v3, :cond_1a

    .line 83
    invoke-virtual {v0, v9}, LX/s;->M(I)V

    .line 84
    iget v11, v0, LX/s;->b:I

    move/from16 v47, v9

    .line 85
    invoke-virtual {v0}, LX/s;->m()I

    move-result v9

    move/from16 v48, v11

    if-nez v9, :cond_1b

    .line 86
    iget v11, v0, LX/s;->b:I

    sub-int v11, v11, v27

    if-ne v11, v3, :cond_1b

    :cond_1a
    move/from16 v55, v1

    move/from16 v57, v2

    move/from16 v49, v3

    move v1, v5

    move-object/from16 v59, v7

    move-object/from16 v64, v8

    move/from16 v60, v10

    const/4 v7, 0x0

    const/4 v15, 0x0

    const/16 v16, 0xc

    goto/16 :goto_58

    :cond_1b
    if-lez v9, :cond_1c

    const/4 v11, 0x1

    goto :goto_12

    :cond_1c
    const/4 v11, 0x0

    .line 87
    :goto_12
    invoke-static {v6, v11}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 88
    invoke-virtual {v0}, LX/s;->m()I

    move-result v11

    move/from16 v49, v3

    const v3, 0x61766343

    if-ne v11, v3, :cond_1f

    if-nez v7, :cond_1d

    const/4 v1, 0x1

    :goto_13
    const/4 v2, 0x0

    goto :goto_14

    :cond_1d
    const/4 v1, 0x0

    goto :goto_13

    .line 89
    :goto_14
    invoke-static {v2, v1}, Lz0/b;->e(Ljava/lang/String;Z)V

    add-int/lit8 v11, v48, 0x8

    .line 90
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    .line 91
    invoke-static {v0}, Lz0/e;->a(LX/s;)Lz0/e;

    move-result-object v1

    .line 92
    iget-object v13, v1, Lz0/e;->a:Ljava/util/ArrayList;

    .line 93
    iget v2, v1, Lz0/e;->b:I

    iput v2, v8, LT0/g;->a:I

    if-nez v33, :cond_1e

    .line 94
    iget v10, v1, Lz0/e;->k:F

    goto :goto_15

    :cond_1e
    move/from16 v10, v39

    .line 95
    :goto_15
    iget-object v2, v1, Lz0/e;->l:Ljava/lang/String;

    .line 96
    iget v3, v1, Lz0/e;->j:I

    .line 97
    iget v12, v1, Lz0/e;->g:I

    .line 98
    iget v7, v1, Lz0/e;->h:I

    .line 99
    iget v14, v1, Lz0/e;->i:I

    .line 100
    iget v11, v1, Lz0/e;->e:I

    .line 101
    iget v1, v1, Lz0/e;->f:I

    .line 102
    const-string v32, "video/avc"

    move/from16 v36, v3

    move/from16 v50, v4

    move v3, v5

    move-object/from16 v51, v6

    move-object/from16 v64, v8

    move/from16 v39, v10

    move-object/from16 v61, v15

    move/from16 v8, v18

    move-object/from16 v59, v32

    const/4 v4, 0x4

    const/4 v5, -0x1

    const v6, 0x65736473

    const/4 v15, 0x0

    const/16 v16, 0xc

    const v24, 0x76703038

    move-object/from16 v32, v2

    move v10, v7

    move v2, v11

    :goto_16
    const/4 v7, 0x0

    goto/16 :goto_57

    :cond_1f
    const v3, 0x68766343

    move/from16 v50, v4

    const-string v4, "video/hevc"

    if-ne v11, v3, :cond_23

    if-nez v7, :cond_20

    const/4 v1, 0x1

    :goto_17
    const/4 v2, 0x0

    goto :goto_18

    :cond_20
    const/4 v1, 0x0

    goto :goto_17

    .line 103
    :goto_18
    invoke-static {v2, v1}, Lz0/b;->e(Ljava/lang/String;Z)V

    add-int/lit8 v11, v48, 0x8

    .line 104
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    const/4 v15, 0x0

    .line 105
    invoke-static {v0, v15, v2}, Lz0/v;->a(LX/s;ZLB2/b;)Lz0/v;

    move-result-object v1

    .line 106
    iget-object v13, v1, Lz0/v;->a:Ljava/util/List;

    .line 107
    iget v2, v1, Lz0/v;->b:I

    iput v2, v8, LT0/g;->a:I

    if-nez v33, :cond_21

    .line 108
    iget v10, v1, Lz0/v;->l:F

    goto :goto_19

    :cond_21
    move/from16 v10, v39

    .line 109
    :goto_19
    iget v2, v1, Lz0/v;->m:I

    .line 110
    iget v3, v1, Lz0/v;->c:I

    .line 111
    iget-object v7, v1, Lz0/v;->n:Ljava/lang/String;

    .line 112
    iget v11, v1, Lz0/v;->k:I

    const/4 v12, -0x1

    if-eq v11, v12, :cond_22

    move v5, v11

    .line 113
    :cond_22
    iget v11, v1, Lz0/v;->d:I

    .line 114
    iget v14, v1, Lz0/v;->e:I

    .line 115
    iget v12, v1, Lz0/v;->h:I

    .line 116
    iget v15, v1, Lz0/v;->i:I

    move/from16 v32, v2

    .line 117
    iget v2, v1, Lz0/v;->j:I

    move/from16 v35, v2

    .line 118
    iget v2, v1, Lz0/v;->f:I

    move/from16 v36, v2

    .line 119
    iget v2, v1, Lz0/v;->g:I

    .line 120
    iget-object v1, v1, Lz0/v;->o:LB2/b;

    move-object/from16 v61, v1

    move v1, v2

    move-object/from16 v59, v4

    move-object/from16 v51, v6

    move-object/from16 v64, v8

    move/from16 v39, v10

    move/from16 v41, v11

    move/from16 v40, v14

    move v10, v15

    move/from16 v8, v18

    move/from16 v14, v35

    move/from16 v2, v36

    const/4 v4, 0x4

    const v6, 0x65736473

    const/4 v15, 0x0

    const/16 v16, 0xc

    const v24, 0x76703038

    move/from16 v35, v3

    move v3, v5

    move/from16 v36, v32

    const/4 v5, -0x1

    move-object/from16 v32, v7

    goto :goto_16

    :cond_23
    const v3, 0x6c687643

    move/from16 v51, v5

    const/4 v5, 0x2

    if-ne v11, v3, :cond_2f

    .line 121
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const-string v4, "lhvC must follow hvcC atom"

    .line 122
    invoke-static {v4, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    if-eqz v15, :cond_24

    .line 123
    iget-object v3, v15, LB2/b;->l:Ljava/lang/Object;

    check-cast v3, Lv2/I;

    .line 124
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    move-result v3

    if-lt v3, v5, :cond_24

    const/4 v3, 0x1

    goto :goto_1a

    :cond_24
    const/4 v3, 0x0

    :goto_1a
    const-string v4, "must have at least two layers"

    .line 125
    invoke-static {v4, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    add-int/lit8 v11, v48, 0x8

    .line 126
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    .line 127
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x1

    .line 128
    invoke-static {v0, v3, v15}, Lz0/v;->a(LX/s;ZLB2/b;)Lz0/v;

    move-result-object v4

    .line 129
    iget v3, v8, LT0/g;->a:I

    iget v5, v4, Lz0/v;->b:I

    if-ne v3, v5, :cond_25

    const/4 v3, 0x1

    goto :goto_1b

    :cond_25
    const/4 v3, 0x0

    :goto_1b
    const-string v5, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms"

    invoke-static {v5, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 130
    iget v3, v4, Lz0/v;->h:I

    const/4 v5, -0x1

    if-eq v3, v5, :cond_27

    if-ne v12, v3, :cond_26

    const/4 v3, 0x1

    goto :goto_1c

    :cond_26
    const/4 v3, 0x0

    .line 131
    :goto_1c
    const-string v7, "colorSpace must be the same for both views"

    invoke-static {v7, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 132
    :cond_27
    iget v3, v4, Lz0/v;->i:I

    if-eq v3, v5, :cond_29

    if-ne v10, v3, :cond_28

    const/4 v3, 0x1

    goto :goto_1d

    :cond_28
    const/4 v3, 0x0

    .line 133
    :goto_1d
    const-string v7, "colorRange must be the same for both views"

    invoke-static {v7, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 134
    :cond_29
    iget v3, v4, Lz0/v;->j:I

    if-eq v3, v5, :cond_2b

    if-ne v14, v3, :cond_2a

    const/4 v3, 0x1

    goto :goto_1e

    :cond_2a
    const/4 v3, 0x0

    .line 135
    :goto_1e
    const-string v5, "colorTransfer must be the same for both views"

    invoke-static {v5, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 136
    :cond_2b
    iget v3, v4, Lz0/v;->f:I

    if-ne v2, v3, :cond_2c

    const/4 v3, 0x1

    goto :goto_1f

    :cond_2c
    const/4 v3, 0x0

    :goto_1f
    const-string v5, "bitdepthLuma must be the same for both views"

    invoke-static {v5, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 137
    iget v3, v4, Lz0/v;->g:I

    if-ne v1, v3, :cond_2d

    const/4 v3, 0x1

    goto :goto_20

    :cond_2d
    const/4 v3, 0x0

    :goto_20
    const-string v5, "bitdepthChroma must be the same for both views"

    invoke-static {v5, v3}, Lz0/b;->e(Ljava/lang/String;Z)V

    if-eqz v13, :cond_2e

    .line 138
    invoke-static {}, Lv2/I;->i()Lv2/F;

    move-result-object v3

    .line 139
    invoke-virtual {v3, v13}, Lv2/C;->c(Ljava/lang/Iterable;)V

    .line 140
    iget-object v5, v4, Lz0/v;->a:Ljava/util/List;

    .line 141
    invoke-virtual {v3, v5}, Lv2/C;->c(Ljava/lang/Iterable;)V

    .line 142
    invoke-virtual {v3}, Lv2/F;->f()Lv2/a0;

    move-result-object v13

    goto :goto_21

    .line 143
    :cond_2e
    const-string v3, "initializationData must be already set from hvcC atom"

    const/4 v5, 0x0

    invoke-static {v3, v5}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 144
    :goto_21
    iget-object v3, v4, Lz0/v;->n:Ljava/lang/String;

    .line 145
    const-string v4, "video/mv-hevc"

    move-object/from16 v32, v3

    move-object/from16 v59, v4

    move-object/from16 v64, v8

    move-object/from16 v61, v15

    move/from16 v8, v18

    move/from16 v3, v51

    const/4 v4, 0x4

    const/4 v5, -0x1

    const/4 v7, 0x0

    const/4 v15, 0x0

    const/16 v16, 0xc

    const v24, 0x76703038

    move-object/from16 v51, v6

    const v6, 0x65736473

    goto/16 :goto_57

    :cond_2f
    const v3, 0x76657875

    if-ne v11, v3, :cond_3f

    add-int/lit8 v11, v48, 0x8

    .line 146
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    .line 147
    iget v3, v0, LX/s;->b:I

    const/4 v11, 0x0

    const/16 v53, 0x5

    :goto_22
    sub-int v4, v3, v48

    if-ge v4, v9, :cond_38

    .line 148
    invoke-virtual {v0, v3}, LX/s;->M(I)V

    .line 149
    invoke-virtual {v0}, LX/s;->m()I

    move-result v4

    if-lez v4, :cond_30

    const/4 v5, 0x1

    goto :goto_23

    :cond_30
    const/4 v5, 0x0

    .line 150
    :goto_23
    invoke-static {v6, v5}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 151
    invoke-virtual {v0}, LX/s;->m()I

    move-result v5

    move/from16 v55, v1

    const v1, 0x65796573

    if-ne v5, v1, :cond_37

    add-int/lit8 v1, v3, 0x8

    .line 152
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 153
    iget v1, v0, LX/s;->b:I

    :goto_24
    sub-int v5, v1, v3

    if-ge v5, v4, :cond_36

    .line 154
    invoke-virtual {v0, v1}, LX/s;->M(I)V

    .line 155
    invoke-virtual {v0}, LX/s;->m()I

    move-result v5

    if-lez v5, :cond_31

    const/4 v11, 0x1

    goto :goto_25

    :cond_31
    const/4 v11, 0x0

    .line 156
    :goto_25
    invoke-static {v6, v11}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 157
    invoke-virtual {v0}, LX/s;->m()I

    move-result v11

    move/from16 v56, v1

    const v1, 0x73747269

    if-ne v11, v1, :cond_35

    const/4 v1, 0x4

    .line 158
    invoke-virtual {v0, v1}, LX/s;->N(I)V

    .line 159
    invoke-virtual {v0}, LX/s;->z()I

    move-result v1

    .line 160
    new-instance v5, LC1/l;

    new-instance v11, LT0/f;

    move/from16 v56, v1

    and-int/lit8 v1, v56, 0x1

    move/from16 v57, v2

    const/4 v2, 0x1

    if-ne v1, v2, :cond_32

    const/4 v1, 0x1

    goto :goto_26

    :cond_32
    const/4 v1, 0x0

    :goto_26
    and-int/lit8 v2, v56, 0x2

    move/from16 v58, v3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_33

    const/4 v2, 0x1

    goto :goto_27

    :cond_33
    const/4 v2, 0x0

    :goto_27
    and-int/lit8 v3, v56, 0x8

    move/from16 v59, v4

    move/from16 v4, v18

    if-ne v3, v4, :cond_34

    const/4 v3, 0x1

    goto :goto_28

    :cond_34
    const/4 v3, 0x0

    .line 161
    :goto_28
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 162
    iput-boolean v1, v11, LT0/f;->a:Z

    .line 163
    iput-boolean v2, v11, LT0/f;->b:Z

    .line 164
    iput-boolean v3, v11, LT0/f;->c:Z

    const/16 v1, 0x11

    .line 165
    invoke-direct {v5, v1, v11}, LC1/l;-><init>(ILjava/lang/Object;)V

    goto :goto_29

    :cond_35
    move/from16 v57, v2

    move/from16 v58, v3

    move/from16 v59, v4

    add-int v1, v56, v5

    const/16 v18, 0x8

    goto :goto_24

    :cond_36
    move/from16 v57, v2

    move/from16 v58, v3

    move/from16 v59, v4

    const/4 v5, 0x0

    :goto_29
    move-object v11, v5

    goto :goto_2a

    :cond_37
    move/from16 v57, v2

    move/from16 v58, v3

    move/from16 v59, v4

    :goto_2a
    add-int v3, v58, v59

    move/from16 v1, v55

    move/from16 v2, v57

    const/4 v5, 0x2

    const/16 v18, 0x8

    goto/16 :goto_22

    :cond_38
    move/from16 v55, v1

    move/from16 v57, v2

    if-nez v11, :cond_39

    const/4 v1, 0x0

    goto :goto_2b

    .line 166
    :cond_39
    new-instance v1, LC1/l;

    const/16 v2, 0x12

    invoke-direct {v1, v2, v11}, LC1/l;-><init>(ILjava/lang/Object;)V

    :goto_2b
    if-eqz v1, :cond_3b

    .line 167
    iget-object v1, v1, LC1/l;->l:Ljava/lang/Object;

    check-cast v1, LC1/l;

    iget-object v1, v1, LC1/l;->l:Ljava/lang/Object;

    check-cast v1, LT0/f;

    iget-boolean v2, v1, LT0/f;->c:Z

    if-eqz v15, :cond_3c

    .line 168
    iget-object v3, v15, LB2/b;->l:Ljava/lang/Object;

    check-cast v3, Lv2/I;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    move-result v3

    const/4 v4, 0x2

    if-lt v3, v4, :cond_3c

    .line 169
    iget-boolean v3, v1, LT0/f;->a:Z

    if-eqz v3, :cond_3a

    .line 170
    iget-boolean v1, v1, LT0/f;->b:Z

    if-eqz v1, :cond_3a

    const/4 v1, 0x1

    goto :goto_2c

    :cond_3a
    const/4 v1, 0x0

    .line 171
    :goto_2c
    const-string v3, "both eye views must be marked as available"

    .line 172
    invoke-static {v3, v1}, Lz0/b;->e(Ljava/lang/String;Z)V

    xor-int/lit8 v1, v2, 0x1

    .line 173
    const-string v2, "for MV-HEVC, eye_views_reversed must be set to false"

    .line 174
    invoke-static {v2, v1}, Lz0/b;->e(Ljava/lang/String;Z)V

    :cond_3b
    move/from16 v1, v51

    goto :goto_2e

    :cond_3c
    move/from16 v1, v51

    const/4 v5, -0x1

    if-ne v1, v5, :cond_3e

    if-eqz v2, :cond_3d

    goto :goto_2d

    :cond_3d
    const/16 v53, 0x4

    :goto_2d
    move/from16 v5, v53

    goto :goto_2f

    :cond_3e
    :goto_2e
    move v5, v1

    :goto_2f
    move v3, v5

    move-object/from16 v51, v6

    move-object/from16 v59, v7

    move-object/from16 v64, v8

    move-object/from16 v61, v15

    move/from16 v1, v55

    move/from16 v2, v57

    :goto_30
    const/4 v4, 0x4

    const/4 v5, -0x1

    const v6, 0x65736473

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v15, 0x0

    const/16 v16, 0xc

    const v24, 0x76703038

    goto/16 :goto_57

    :cond_3f
    move/from16 v55, v1

    move/from16 v57, v2

    move/from16 v1, v51

    const/16 v53, 0x5

    const v2, 0x64766343

    if-eq v11, v2, :cond_40

    const v2, 0x64767643

    if-eq v11, v2, :cond_40

    const v2, 0x64767743

    if-ne v11, v2, :cond_41

    :cond_40
    move-object/from16 v51, v6

    move-object/from16 v59, v7

    move-object/from16 v64, v8

    move/from16 v60, v10

    move-object/from16 v61, v15

    const/4 v4, 0x4

    const/4 v5, -0x1

    const v6, 0x65736473

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v15, 0x0

    const/16 v16, 0xc

    const v24, 0x76703038

    goto/16 :goto_56

    :cond_41
    const v2, 0x76706343

    const/4 v5, 0x7

    const/16 v51, 0xa

    const/4 v4, 0x6

    if-ne v11, v2, :cond_47

    if-nez v7, :cond_42

    const/4 v2, 0x1

    :goto_31
    const/4 v7, 0x0

    goto :goto_32

    :cond_42
    const/4 v2, 0x0

    goto :goto_31

    .line 175
    :goto_32
    invoke-static {v7, v2}, Lz0/b;->e(Ljava/lang/String;Z)V

    .line 176
    const-string v2, "video/x-vnd.on2.vp9"

    move/from16 v7, v50

    const v10, 0x76703038

    if-ne v7, v10, :cond_43

    const-string v11, "video/x-vnd.on2.vp8"

    goto :goto_33

    :cond_43
    move-object v11, v2

    :goto_33
    add-int/lit8 v12, v48, 0xc

    .line 177
    invoke-virtual {v0, v12}, LX/s;->M(I)V

    .line 178
    invoke-virtual {v0}, LX/s;->z()I

    move-result v12

    int-to-byte v12, v12

    .line 179
    invoke-virtual {v0}, LX/s;->z()I

    move-result v14

    int-to-byte v14, v14

    .line 180
    invoke-virtual {v0}, LX/s;->z()I

    move-result v24

    shr-int/lit8 v10, v24, 0x4

    shr-int/lit8 v48, v24, 0x1

    const/16 v56, 0xb

    and-int/lit8 v3, v48, 0x7

    int-to-byte v3, v3

    .line 181
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_44

    int-to-byte v2, v10

    .line 182
    sget-object v13, LX/d;->a:[B

    move/from16 v58, v5

    const/16 v13, 0xc

    .line 183
    new-array v5, v13, [B

    const/16 v22, 0x1

    const/16 v23, 0x0

    aput-byte v22, v5, v23

    aput-byte v22, v5, v22

    const/16 v54, 0x2

    aput-byte v12, v5, v54

    aput-byte v54, v5, v17

    const/16 v21, 0x4

    aput-byte v22, v5, v21

    aput-byte v14, v5, v53

    aput-byte v17, v5, v4

    aput-byte v22, v5, v58

    const/16 v18, 0x8

    aput-byte v2, v5, v18

    const/16 v2, 0x9

    aput-byte v21, v5, v2

    aput-byte v22, v5, v51

    aput-byte v3, v5, v56

    invoke-static {v5}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v13

    :cond_44
    and-int/lit8 v2, v24, 0x1

    if-eqz v2, :cond_45

    const/4 v2, 0x1

    goto :goto_34

    :cond_45
    const/4 v2, 0x0

    .line 184
    :goto_34
    invoke-virtual {v0}, LX/s;->z()I

    move-result v3

    .line 185
    invoke-virtual {v0}, LX/s;->z()I

    move-result v4

    .line 186
    invoke-static {v3}, LU/g;->f(I)I

    move-result v12

    if-eqz v2, :cond_46

    const/16 v54, 0x1

    goto :goto_35

    :cond_46
    const/16 v54, 0x2

    .line 187
    :goto_35
    invoke-static {v4}, LU/g;->g(I)I

    move-result v14

    move v3, v1

    move-object/from16 v51, v6

    move/from16 v50, v7

    move-object/from16 v64, v8

    move v1, v10

    move v2, v1

    move-object/from16 v59, v11

    move-object/from16 v61, v15

    move/from16 v10, v54

    goto/16 :goto_30

    :cond_47
    move/from16 v58, v5

    const v24, 0x76703038

    const/16 v56, 0xb

    const v2, 0x61763143

    .line 188
    const-string v3, "BoxParsers"

    if-ne v11, v2, :cond_60

    add-int/lit8 v2, v9, -0x8

    .line 189
    new-array v5, v2, [B

    const/4 v7, 0x0

    .line 190
    invoke-virtual {v0, v5, v7, v2}, LX/s;->k([BII)V

    .line 191
    invoke-static {v5}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v13

    add-int/lit8 v11, v48, 0x8

    .line 192
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    .line 193
    new-instance v2, LX/r;

    .line 194
    iget-object v5, v0, LX/s;->a:[B

    .line 195
    array-length v7, v5

    invoke-direct {v2, v5, v7}, LX/r;-><init>([BI)V

    .line 196
    iget v5, v0, LX/s;->b:I

    const/16 v18, 0x8

    mul-int/lit8 v5, v5, 0x8

    .line 197
    invoke-virtual {v2, v5}, LX/r;->q(I)V

    const/4 v5, 0x1

    .line 198
    invoke-virtual {v2, v5}, LX/r;->u(I)V

    move/from16 v5, v17

    .line 199
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v7

    .line 200
    invoke-virtual {v2, v4}, LX/r;->t(I)V

    .line 201
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v4

    .line 202
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    const/16 v60, -0x1

    const/4 v10, 0x2

    if-ne v7, v10, :cond_4a

    if-eqz v4, :cond_4a

    if-eqz v5, :cond_48

    const/16 v4, 0xc

    goto :goto_36

    :cond_48
    move/from16 v4, v51

    :goto_36
    if-eqz v5, :cond_49

    const/16 v51, 0xc

    :cond_49
    move/from16 v64, v4

    :goto_37
    move/from16 v65, v51

    goto :goto_3a

    :cond_4a
    if-gt v7, v10, :cond_4d

    if-eqz v4, :cond_4b

    move/from16 v5, v51

    goto :goto_38

    :cond_4b
    const/16 v5, 0x8

    :goto_38
    if-eqz v4, :cond_4c

    goto :goto_39

    :cond_4c
    const/16 v51, 0x8

    :goto_39
    move/from16 v64, v5

    goto :goto_37

    :cond_4d
    move/from16 v64, v60

    move/from16 v65, v64

    :goto_3a
    const/16 v4, 0xd

    .line 203
    invoke-virtual {v2, v4}, LX/r;->t(I)V

    .line 204
    invoke-virtual {v2}, LX/r;->s()V

    const/4 v5, 0x4

    .line 205
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v7

    const/16 v63, 0x0

    const/4 v5, 0x1

    if-eq v7, v5, :cond_4e

    .line 206
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported obu_type: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    new-instance v59, LU/g;

    move/from16 v61, v60

    move/from16 v62, v60

    invoke-direct/range {v59 .. v65}, LU/g;-><init>(III[BII)V

    :goto_3b
    move-object/from16 v2, v59

    const/16 v11, 0xc

    goto/16 :goto_43

    .line 208
    :cond_4e
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    if-eqz v5, :cond_4f

    .line 209
    const-string v2, "Unsupported obu_extension_flag"

    invoke-static {v3, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    new-instance v59, LU/g;

    move/from16 v61, v60

    move/from16 v62, v60

    invoke-direct/range {v59 .. v65}, LU/g;-><init>(III[BII)V

    goto :goto_3b

    .line 211
    :cond_4f
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    .line 212
    invoke-virtual {v2}, LX/r;->s()V

    if-eqz v5, :cond_50

    const/16 v5, 0x8

    .line 213
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v7

    const/16 v5, 0x7f

    if-le v7, v5, :cond_50

    .line 214
    const-string v2, "Excessive obu_size"

    invoke-static {v3, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 215
    new-instance v59, LU/g;

    move/from16 v61, v60

    move/from16 v62, v60

    invoke-direct/range {v59 .. v65}, LU/g;-><init>(III[BII)V

    goto :goto_3b

    :cond_50
    const/4 v5, 0x3

    .line 216
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v7

    .line 217
    invoke-virtual {v2}, LX/r;->s()V

    .line 218
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    if-eqz v5, :cond_51

    .line 219
    const-string v2, "Unsupported reduced_still_picture_header"

    invoke-static {v3, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    new-instance v59, LU/g;

    move/from16 v61, v60

    move/from16 v62, v60

    invoke-direct/range {v59 .. v65}, LU/g;-><init>(III[BII)V

    goto :goto_3b

    .line 221
    :cond_51
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    if-eqz v5, :cond_52

    .line 222
    const-string v2, "Unsupported timing_info_present_flag"

    invoke-static {v3, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    new-instance v59, LU/g;

    move/from16 v61, v60

    move/from16 v62, v60

    invoke-direct/range {v59 .. v65}, LU/g;-><init>(III[BII)V

    goto :goto_3b

    .line 224
    :cond_52
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    if-eqz v5, :cond_53

    .line 225
    const-string v2, "Unsupported initial_display_delay_present_flag"

    invoke-static {v3, v2}, LX/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    new-instance v59, LU/g;

    move/from16 v61, v60

    move/from16 v62, v60

    invoke-direct/range {v59 .. v65}, LU/g;-><init>(III[BII)V

    goto/16 :goto_3b

    :cond_53
    move/from16 v3, v53

    .line 227
    invoke-virtual {v2, v3}, LX/r;->i(I)I

    move-result v5

    const/4 v10, 0x0

    :goto_3c
    if-gt v10, v5, :cond_55

    const/16 v11, 0xc

    .line 228
    invoke-virtual {v2, v11}, LX/r;->t(I)V

    .line 229
    invoke-virtual {v2, v3}, LX/r;->i(I)I

    move-result v12

    move/from16 v3, v58

    if-le v12, v3, :cond_54

    .line 230
    invoke-virtual {v2}, LX/r;->s()V

    :cond_54
    add-int/lit8 v10, v10, 0x1

    const/4 v3, 0x5

    const/16 v58, 0x7

    goto :goto_3c

    :cond_55
    const/4 v3, 0x4

    const/16 v11, 0xc

    .line 231
    invoke-virtual {v2, v3}, LX/r;->i(I)I

    move-result v5

    .line 232
    invoke-virtual {v2, v3}, LX/r;->i(I)I

    move-result v10

    const/16 v22, 0x1

    add-int/lit8 v5, v5, 0x1

    .line 233
    invoke-virtual {v2, v5}, LX/r;->t(I)V

    add-int/lit8 v10, v10, 0x1

    .line 234
    invoke-virtual {v2, v10}, LX/r;->t(I)V

    .line 235
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v3

    if-eqz v3, :cond_56

    const/4 v3, 0x7

    .line 236
    invoke-virtual {v2, v3}, LX/r;->t(I)V

    goto :goto_3d

    :cond_56
    const/4 v3, 0x7

    .line 237
    :goto_3d
    invoke-virtual {v2, v3}, LX/r;->t(I)V

    .line 238
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v3

    if-eqz v3, :cond_57

    const/4 v10, 0x2

    .line 239
    invoke-virtual {v2, v10}, LX/r;->t(I)V

    .line 240
    :cond_57
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    if-eqz v5, :cond_58

    const/4 v5, 0x1

    const/4 v10, 0x2

    goto :goto_3e

    :cond_58
    const/4 v5, 0x1

    .line 241
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v10

    :goto_3e
    if-lez v10, :cond_59

    .line 242
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v10

    if-nez v10, :cond_59

    .line 243
    invoke-virtual {v2, v5}, LX/r;->t(I)V

    :cond_59
    const/4 v5, 0x3

    if-eqz v3, :cond_5a

    .line 244
    invoke-virtual {v2, v5}, LX/r;->t(I)V

    .line 245
    :cond_5a
    invoke-virtual {v2, v5}, LX/r;->t(I)V

    .line 246
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v3

    const/4 v10, 0x2

    if-ne v7, v10, :cond_5b

    if-eqz v3, :cond_5b

    .line 247
    invoke-virtual {v2}, LX/r;->s()V

    :cond_5b
    const/4 v5, 0x1

    if-eq v7, v5, :cond_5c

    .line 248
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v3

    if-eqz v3, :cond_5c

    const/4 v3, 0x1

    goto :goto_3f

    :cond_5c
    const/4 v3, 0x0

    .line 249
    :goto_3f
    invoke-virtual {v2}, LX/r;->h()Z

    move-result v5

    if-eqz v5, :cond_5f

    const/16 v5, 0x8

    .line 250
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v7

    .line 251
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v10

    .line 252
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v12

    const/4 v5, 0x1

    if-nez v3, :cond_5d

    if-ne v7, v5, :cond_5d

    if-ne v10, v4, :cond_5d

    if-nez v12, :cond_5d

    move v2, v5

    goto :goto_40

    .line 253
    :cond_5d
    invoke-virtual {v2, v5}, LX/r;->i(I)I

    move-result v22

    move/from16 v2, v22

    .line 254
    :goto_40
    invoke-static {v7}, LU/g;->f(I)I

    move-result v60

    if-ne v2, v5, :cond_5e

    const/16 v54, 0x1

    goto :goto_41

    :cond_5e
    const/16 v54, 0x2

    .line 255
    :goto_41
    invoke-static {v10}, LU/g;->g(I)I

    move-result v2

    move/from16 v62, v60

    move/from16 v66, v64

    move/from16 v64, v2

    move/from16 v60, v54

    goto :goto_42

    :cond_5f
    move/from16 v62, v60

    move/from16 v66, v64

    move/from16 v64, v62

    .line 256
    :goto_42
    new-instance v61, LU/g;

    move/from16 v67, v65

    move-object/from16 v65, v63

    move/from16 v63, v60

    invoke-direct/range {v61 .. v67}, LU/g;-><init>(III[BII)V

    move-object/from16 v2, v61

    .line 257
    :goto_43
    const-string v3, "video/av01"

    iget v4, v2, LU/g;->e:I

    iget v5, v2, LU/g;->f:I

    iget v12, v2, LU/g;->a:I

    iget v10, v2, LU/g;->b:I

    iget v14, v2, LU/g;->c:I

    move-object/from16 v59, v3

    move v2, v4

    move-object/from16 v51, v6

    move-object/from16 v64, v8

    move/from16 v16, v11

    move-object/from16 v61, v15

    const/4 v4, 0x4

    const v6, 0x65736473

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v15, 0x0

    move v3, v1

    move v1, v5

    const/4 v5, -0x1

    goto/16 :goto_57

    :cond_60
    const/16 v16, 0xc

    const v2, 0x636c6c69

    const/16 v5, 0x19

    if-ne v11, v2, :cond_62

    if-nez v29, :cond_61

    .line 258
    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v29

    :cond_61
    move-object/from16 v2, v29

    const/16 v3, 0x15

    .line 259
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 260
    invoke-virtual {v0}, LX/s;->w()S

    move-result v3

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 261
    invoke-virtual {v0}, LX/s;->w()S

    move-result v3

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move v3, v1

    move-object/from16 v29, v2

    move-object/from16 v51, v6

    move-object/from16 v59, v7

    move-object/from16 v64, v8

    move-object/from16 v61, v15

    move/from16 v1, v55

    move/from16 v2, v57

    :goto_44
    const/4 v4, 0x4

    const/4 v5, -0x1

    const v6, 0x65736473

    const/4 v7, 0x0

    :goto_45
    const/16 v8, 0x8

    const/4 v15, 0x0

    goto/16 :goto_57

    :cond_62
    const v2, 0x6d646376

    if-ne v11, v2, :cond_64

    if-nez v29, :cond_63

    .line 262
    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v29

    :cond_63
    move-object/from16 v2, v29

    .line 263
    invoke-virtual {v0}, LX/s;->w()S

    move-result v3

    .line 264
    invoke-virtual {v0}, LX/s;->w()S

    move-result v4

    .line 265
    invoke-virtual {v0}, LX/s;->w()S

    move-result v5

    .line 266
    invoke-virtual {v0}, LX/s;->w()S

    move-result v11

    move-object/from16 v51, v6

    .line 267
    invoke-virtual {v0}, LX/s;->w()S

    move-result v6

    move-object/from16 v59, v7

    .line 268
    invoke-virtual {v0}, LX/s;->w()S

    move-result v7

    move/from16 v60, v10

    .line 269
    invoke-virtual {v0}, LX/s;->w()S

    move-result v10

    move-object/from16 v61, v15

    .line 270
    invoke-virtual {v0}, LX/s;->w()S

    move-result v15

    .line 271
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v52

    .line 272
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v62

    move-object/from16 v64, v8

    const/4 v8, 0x1

    .line 273
    invoke-virtual {v2, v8}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 274
    invoke-virtual {v2, v6}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 275
    invoke-virtual {v2, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 276
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 277
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 278
    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 279
    invoke-virtual {v2, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 280
    invoke-virtual {v2, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 281
    invoke-virtual {v2, v15}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const-wide/16 v3, 0x2710

    .line 282
    div-long v5, v52, v3

    long-to-int v5, v5

    int-to-short v5, v5

    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 283
    div-long v3, v62, v3

    long-to-int v3, v3

    int-to-short v3, v3

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move v3, v1

    move-object/from16 v29, v2

    move/from16 v1, v55

    move/from16 v2, v57

    move/from16 v10, v60

    goto/16 :goto_44

    :cond_64
    move-object/from16 v51, v6

    move-object/from16 v59, v7

    move-object/from16 v64, v8

    move/from16 v60, v10

    move-object/from16 v61, v15

    const v2, 0x64323633

    if-ne v11, v2, :cond_66

    if-nez v59, :cond_65

    const/4 v2, 0x1

    :goto_46
    const/4 v7, 0x0

    goto :goto_47

    :cond_65
    const/4 v2, 0x0

    goto :goto_46

    .line 284
    :goto_47
    invoke-static {v7, v2}, Lz0/b;->e(Ljava/lang/String;Z)V

    move v3, v1

    move-object/from16 v59, v26

    move/from16 v1, v55

    move/from16 v2, v57

    move/from16 v10, v60

    const/4 v4, 0x4

    const/4 v5, -0x1

    const v6, 0x65736473

    goto/16 :goto_45

    :cond_66
    const v6, 0x65736473

    const/4 v7, 0x0

    if-ne v11, v6, :cond_69

    if-nez v59, :cond_67

    const/4 v2, 0x1

    goto :goto_48

    :cond_67
    const/4 v2, 0x0

    .line 285
    :goto_48
    invoke-static {v7, v2}, Lz0/b;->e(Ljava/lang/String;Z)V

    move/from16 v2, v48

    .line 286
    invoke-static {v2, v0}, LT0/j;->c(ILX/s;)LT0/d;

    move-result-object v2

    .line 287
    iget-object v3, v2, LT0/d;->m:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    .line 288
    iget-object v4, v2, LT0/d;->n:Ljava/lang/Object;

    check-cast v4, [B

    if-eqz v4, :cond_68

    .line 289
    invoke-static {v4}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v13

    :cond_68
    move-object/from16 v46, v2

    move-object/from16 v59, v3

    move/from16 v2, v57

    move/from16 v10, v60

    const/4 v4, 0x4

    const/4 v5, -0x1

    const/16 v8, 0x8

    const/4 v15, 0x0

    move v3, v1

    move/from16 v1, v55

    goto/16 :goto_57

    :cond_69
    move/from16 v2, v48

    const v5, 0x62747274

    if-ne v11, v5, :cond_6a

    add-int/lit8 v11, v2, 0x8

    .line 290
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    const/4 v3, 0x4

    .line 291
    invoke-virtual {v0, v3}, LX/s;->N(I)V

    .line 292
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v2

    .line 293
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v4

    .line 294
    new-instance v8, LT0/b;

    invoke-direct {v8, v4, v5, v2, v3}, LT0/b;-><init>(JJ)V

    move v3, v1

    move-object/from16 v45, v8

    :goto_49
    move/from16 v1, v55

    move/from16 v2, v57

    move/from16 v10, v60

    const/4 v4, 0x4

    const/4 v5, -0x1

    goto/16 :goto_45

    :cond_6a
    const v5, 0x70617370

    if-ne v11, v5, :cond_6b

    add-int/lit8 v11, v2, 0x8

    .line 295
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    .line 296
    invoke-virtual {v0}, LX/s;->D()I

    move-result v2

    .line 297
    invoke-virtual {v0}, LX/s;->D()I

    move-result v3

    int-to-float v2, v2

    int-to-float v3, v3

    div-float/2addr v2, v3

    move v3, v1

    move/from16 v39, v2

    move/from16 v1, v55

    move/from16 v2, v57

    move/from16 v10, v60

    const/4 v4, 0x4

    const/4 v5, -0x1

    const/16 v8, 0x8

    const/4 v15, 0x0

    const/16 v33, 0x1

    goto/16 :goto_57

    :cond_6b
    const v5, 0x73763364

    if-ne v11, v5, :cond_6e

    add-int/lit8 v11, v2, 0x8

    :goto_4a
    sub-int v3, v11, v2

    if-ge v3, v9, :cond_6d

    .line 298
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    .line 299
    invoke-virtual {v0}, LX/s;->m()I

    move-result v3

    .line 300
    invoke-virtual {v0}, LX/s;->m()I

    move-result v4

    const v5, 0x70726f6a

    if-ne v4, v5, :cond_6c

    .line 301
    iget-object v2, v0, LX/s;->a:[B

    add-int/2addr v3, v11

    .line 302
    invoke-static {v2, v11, v3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v2

    goto :goto_4b

    :cond_6c
    add-int/2addr v11, v3

    goto :goto_4a

    :cond_6d
    move-object v2, v7

    :goto_4b
    move v3, v1

    move-object/from16 v37, v2

    goto :goto_49

    :cond_6e
    const v5, 0x73743364

    if-ne v11, v5, :cond_74

    .line 303
    invoke-virtual {v0}, LX/s;->z()I

    move-result v2

    const/4 v5, 0x3

    .line 304
    invoke-virtual {v0, v5}, LX/s;->N(I)V

    if-nez v2, :cond_73

    .line 305
    invoke-virtual {v0}, LX/s;->z()I

    move-result v2

    if-eqz v2, :cond_72

    const/4 v3, 0x1

    if-eq v2, v3, :cond_71

    const/4 v10, 0x2

    if-eq v2, v10, :cond_70

    if-eq v2, v5, :cond_6f

    goto :goto_4c

    :cond_6f
    move v1, v5

    goto :goto_4c

    :cond_70
    const/4 v1, 0x2

    goto :goto_4c

    :cond_71
    const/4 v1, 0x1

    goto :goto_4c

    :cond_72
    const/4 v1, 0x0

    :cond_73
    :goto_4c
    move v3, v1

    goto/16 :goto_49

    :cond_74
    const/4 v5, 0x3

    const v8, 0x61707643

    if-ne v11, v8, :cond_7b

    add-int/lit8 v3, v9, -0xc

    .line 306
    new-array v8, v3, [B

    add-int/lit8 v11, v2, 0xc

    .line 307
    invoke-virtual {v0, v11}, LX/s;->M(I)V

    const/4 v15, 0x0

    .line 308
    invoke-virtual {v0, v8, v15, v3}, LX/s;->k([BII)V

    .line 309
    sget-object v2, LX/d;->a:[B

    const/16 v2, 0x11

    if-lt v3, v2, :cond_75

    const/4 v2, 0x1

    goto :goto_4d

    :cond_75
    move v2, v15

    .line 310
    :goto_4d
    const-string v10, "Invalid APV CSD length: %s"

    invoke-static {v3, v10, v2}, La/a;->g(ILjava/lang/String;Z)V

    .line 311
    aget-byte v2, v8, v15

    const/4 v10, 0x1

    if-ne v2, v10, :cond_76

    const/4 v10, 0x1

    goto :goto_4e

    :cond_76
    move v10, v15

    :goto_4e
    const-string v11, "Invalid APV CSD version: %s"

    invoke-static {v2, v11, v10}, La/a;->g(ILjava/lang/String;Z)V

    const/16 v53, 0x5

    .line 312
    aget-byte v2, v8, v53

    .line 313
    aget-byte v10, v8, v4

    const/16 v58, 0x7

    .line 314
    aget-byte v11, v8, v58

    .line 315
    sget-object v12, LX/G;->a:Ljava/lang/String;

    .line 316
    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "apv1.apvf"

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 317
    const-string v2, ".apvl"

    .line 318
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 319
    const-string v2, ".apvb"

    .line 320
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v32

    .line 321
    invoke-static {v8}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    move-result-object v13

    .line 322
    new-instance v2, LX/s;

    invoke-direct {v2, v8}, LX/s;-><init>([B)V

    .line 323
    new-instance v10, LX/r;

    .line 324
    invoke-direct {v10, v8, v3}, LX/r;-><init>([BI)V

    .line 325
    iget v2, v2, LX/s;->b:I

    const/16 v8, 0x8

    mul-int/2addr v2, v8

    .line 326
    invoke-virtual {v10, v2}, LX/r;->q(I)V

    const/4 v2, 0x1

    .line 327
    invoke-virtual {v10, v2}, LX/r;->u(I)V

    .line 328
    invoke-virtual {v10, v8}, LX/r;->i(I)I

    move-result v3

    move v14, v15

    const/4 v11, -0x1

    const/4 v12, -0x1

    const/16 v17, -0x1

    const/16 v18, -0x1

    const/16 v19, -0x1

    :goto_4f
    if-ge v14, v3, :cond_7a

    .line 329
    invoke-virtual {v10, v2}, LX/r;->u(I)V

    .line 330
    invoke-virtual {v10, v8}, LX/r;->i(I)I

    move-result v5

    move/from16 v22, v19

    move/from16 v19, v18

    move/from16 v18, v17

    move/from16 v17, v12

    move v12, v11

    move v11, v15

    :goto_50
    if-ge v11, v5, :cond_79

    .line 331
    invoke-virtual {v10, v4}, LX/r;->t(I)V

    .line 332
    invoke-virtual {v10}, LX/r;->h()Z

    move-result v12

    .line 333
    invoke-virtual {v10}, LX/r;->s()V

    move/from16 v4, v56

    .line 334
    invoke-virtual {v10, v4}, LX/r;->u(I)V

    const/4 v4, 0x4

    .line 335
    invoke-virtual {v10, v4}, LX/r;->t(I)V

    .line 336
    invoke-virtual {v10, v4}, LX/r;->i(I)I

    move-result v17

    add-int/lit8 v17, v17, 0x8

    .line 337
    invoke-virtual {v10, v2}, LX/r;->u(I)V

    if-eqz v12, :cond_78

    .line 338
    invoke-virtual {v10, v8}, LX/r;->i(I)I

    move-result v12

    .line 339
    invoke-virtual {v10, v8}, LX/r;->i(I)I

    move-result v18

    .line 340
    invoke-virtual {v10, v2}, LX/r;->u(I)V

    .line 341
    invoke-virtual {v10}, LX/r;->h()Z

    move-result v19

    .line 342
    invoke-static {v12}, LU/g;->f(I)I

    move-result v12

    if-eqz v19, :cond_77

    move/from16 v19, v2

    goto :goto_51

    :cond_77
    const/16 v19, 0x2

    .line 343
    :goto_51
    invoke-static/range {v18 .. v18}, LU/g;->g(I)I

    move-result v18

    move/from16 v22, v18

    move/from16 v18, v19

    move/from16 v19, v12

    :cond_78
    add-int/lit8 v11, v11, 0x1

    move/from16 v12, v17

    const/4 v4, 0x6

    const/16 v56, 0xb

    goto :goto_50

    :cond_79
    const/4 v4, 0x4

    add-int/lit8 v14, v14, 0x1

    move v11, v12

    move/from16 v12, v17

    move/from16 v17, v18

    move/from16 v18, v19

    move/from16 v19, v22

    const/4 v4, 0x6

    const/4 v5, 0x3

    const/16 v56, 0xb

    goto :goto_4f

    :cond_7a
    const/4 v4, 0x4

    .line 344
    new-instance v3, LU/g;

    .line 345
    const-string v3, "video/apv"

    move-object/from16 v59, v3

    move v2, v12

    move/from16 v10, v17

    move/from16 v12, v18

    move/from16 v14, v19

    const/4 v5, -0x1

    move v3, v1

    move v1, v11

    goto/16 :goto_57

    :cond_7b
    const/4 v2, 0x1

    const/4 v4, 0x4

    const/16 v8, 0x8

    const/4 v15, 0x0

    const v5, 0x636f6c72

    if-ne v11, v5, :cond_80

    const/4 v5, -0x1

    if-ne v12, v5, :cond_81

    if-ne v14, v5, :cond_81

    .line 346
    invoke-virtual {v0}, LX/s;->m()I

    move-result v10

    const v11, 0x6e636c78

    if-eq v10, v11, :cond_7d

    const v11, 0x6e636c63

    if-ne v10, v11, :cond_7c

    goto :goto_52

    .line 347
    :cond_7c
    new-instance v11, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported color type: "

    invoke-direct {v11, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v10}, LY/f;->c(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_54

    .line 348
    :cond_7d
    :goto_52
    invoke-virtual {v0}, LX/s;->G()I

    move-result v2

    .line 349
    invoke-virtual {v0}, LX/s;->G()I

    move-result v3

    const/4 v10, 0x2

    .line 350
    invoke-virtual {v0, v10}, LX/s;->N(I)V

    const/16 v11, 0x13

    if-ne v9, v11, :cond_7e

    .line 351
    invoke-virtual {v0}, LX/s;->z()I

    move-result v11

    and-int/lit16 v11, v11, 0x80

    if-eqz v11, :cond_7e

    const/4 v11, 0x1

    goto :goto_53

    :cond_7e
    move v11, v15

    .line 352
    :goto_53
    invoke-static {v2}, LU/g;->f(I)I

    move-result v12

    if-eqz v11, :cond_7f

    const/4 v10, 0x1

    .line 353
    :cond_7f
    invoke-static {v3}, LU/g;->g(I)I

    move-result v14

    move v3, v1

    move/from16 v1, v55

    move/from16 v2, v57

    goto :goto_57

    :cond_80
    const/4 v5, -0x1

    :cond_81
    :goto_54
    move v3, v1

    :goto_55
    move/from16 v1, v55

    move/from16 v2, v57

    move/from16 v10, v60

    goto :goto_57

    .line 354
    :goto_56
    invoke-static {v0}, LY/a;->c(LX/s;)LY/a;

    move-result-object v11

    move v3, v1

    move-object/from16 v44, v11

    goto :goto_55

    :goto_57
    add-int v9, v47, v9

    move v5, v3

    move/from16 v18, v8

    move/from16 v3, v49

    move/from16 v4, v50

    move-object/from16 v6, v51

    move-object/from16 v7, v59

    move-object/from16 v15, v61

    move-object/from16 v8, v64

    const/16 v17, 0x3

    goto/16 :goto_11

    :goto_58
    if-eqz v44, :cond_82

    move-object/from16 v2, v44

    .line 355
    iget-object v2, v2, LY/a;->b:Ljava/lang/String;

    const-string v3, "video/dolby-vision"

    move-object/from16 v59, v3

    goto :goto_59

    :cond_82
    move-object/from16 v2, v32

    :goto_59
    if-nez v59, :cond_83

    move-object/from16 v5, p2

    move-object/from16 v8, v64

    goto/16 :goto_5c

    .line 356
    :cond_83
    new-instance v3, LU/o;

    invoke-direct {v3}, LU/o;-><init>()V

    .line 357
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v3, LU/o;->a:Ljava/lang/String;

    .line 358
    invoke-static/range {v59 .. v59}, LU/G;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v3, LU/o;->m:Ljava/lang/String;

    .line 359
    iput-object v2, v3, LU/o;->j:Ljava/lang/String;

    move/from16 v2, v43

    .line 360
    iput v2, v3, LU/o;->t:I

    move/from16 v2, v42

    .line 361
    iput v2, v3, LU/o;->u:I

    move/from16 v2, v41

    .line 362
    iput v2, v3, LU/o;->v:I

    move/from16 v2, v40

    .line 363
    iput v2, v3, LU/o;->w:I

    move/from16 v2, v39

    .line 364
    iput v2, v3, LU/o;->z:F

    move/from16 v2, v38

    .line 365
    iput v2, v3, LU/o;->y:I

    move-object/from16 v2, v37

    .line 366
    iput-object v2, v3, LU/o;->A:[B

    .line 367
    iput v1, v3, LU/o;->B:I

    .line 368
    iput-object v13, v3, LU/o;->p:Ljava/util/List;

    move/from16 v1, v36

    .line 369
    iput v1, v3, LU/o;->o:I

    move/from16 v1, v35

    .line 370
    iput v1, v3, LU/o;->D:I

    move-object/from16 v1, v34

    .line 371
    iput-object v1, v3, LU/o;->q:LU/l;

    move-object/from16 v5, p2

    .line 372
    iput-object v5, v3, LU/o;->d:Ljava/lang/String;

    if-eqz v29, :cond_84

    .line 373
    invoke-virtual/range {v29 .. v29}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    move-object/from16 v42, v1

    goto :goto_5a

    :cond_84
    move-object/from16 v42, v7

    .line 374
    :goto_5a
    new-instance v38, LU/g;

    move/from16 v39, v12

    move/from16 v41, v14

    move/from16 v44, v55

    move/from16 v43, v57

    move/from16 v40, v60

    invoke-direct/range {v38 .. v44}, LU/g;-><init>(III[BII)V

    move-object/from16 v1, v38

    .line 375
    iput-object v1, v3, LU/o;->C:LU/g;

    move-object/from16 v1, v45

    if-eqz v1, :cond_85

    .line 376
    iget-wide v6, v1, LT0/b;->a:J

    .line 377
    invoke-static {v6, v7}, Lw1/g;->m(J)I

    move-result v2

    .line 378
    iput v2, v3, LU/o;->h:I

    .line 379
    iget-wide v1, v1, LT0/b;->b:J

    .line 380
    invoke-static {v1, v2}, Lw1/g;->m(J)I

    move-result v1

    .line 381
    iput v1, v3, LU/o;->i:I

    goto :goto_5b

    :cond_85
    move-object/from16 v1, v46

    if-eqz v1, :cond_86

    .line 382
    iget-wide v6, v1, LT0/d;->k:J

    .line 383
    invoke-static {v6, v7}, Lw1/g;->m(J)I

    move-result v2

    .line 384
    iput v2, v3, LU/o;->h:I

    .line 385
    iget-wide v1, v1, LT0/d;->l:J

    .line 386
    invoke-static {v1, v2}, Lw1/g;->m(J)I

    move-result v1

    .line 387
    iput v1, v3, LU/o;->i:I

    .line 388
    :cond_86
    :goto_5b
    new-instance v1, LU/p;

    invoke-direct {v1, v3}, LU/p;-><init>(LU/o;)V

    move-object/from16 v8, v64

    .line 389
    iput-object v1, v8, LT0/g;->d:Ljava/lang/Object;

    :goto_5c
    add-int v2, v27, v49

    .line 390
    invoke-virtual {v0, v2}, LX/s;->M(I)V

    add-int/lit8 v9, v28, 0x1

    move-object/from16 v10, p1

    move v14, v15

    move/from16 v12, v16

    move/from16 v11, v30

    move/from16 v13, v31

    goto/16 :goto_0

    :cond_87
    return-object v8
.end method

.method public static j(LY/d;Lz0/u;JLU/l;ZZLu2/d;Z)Ljava/util/ArrayList;
    .locals 53

    move-object/from16 v0, p0

    .line 1
    iget-object v2, v0, LY/d;->o:Ljava/util/ArrayList;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v5, 0x0

    .line 2
    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_7b

    .line 3
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LY/d;

    .line 4
    iget v7, v6, LY/f;->l:I

    const v8, 0x7472616b

    if-eq v7, v8, :cond_0

    move-object/from16 v42, v2

    move-object v1, v3

    move/from16 v37, v5

    const/16 v16, 0x0

    goto/16 :goto_59

    :cond_0
    const v7, 0x6d766864

    .line 5
    invoke-virtual {v0, v7}, LY/d;->f(I)LY/e;

    move-result-object v7

    .line 6
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v8, 0x6d646961

    .line 7
    invoke-virtual {v6, v8}, LY/d;->e(I)LY/d;

    move-result-object v9

    .line 8
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v10, 0x68646c72    # 4.3148E24f

    .line 9
    invoke-virtual {v9, v10}, LY/d;->f(I)LY/e;

    move-result-object v10

    .line 10
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v10, v10, LY/e;->m:LX/s;

    const/16 v11, 0x10

    .line 12
    invoke-virtual {v10, v11}, LX/s;->M(I)V

    .line 13
    invoke-virtual {v10}, LX/s;->m()I

    move-result v10

    const v12, 0x736f756e

    const/4 v14, -0x1

    const/16 v16, 0x0

    if-ne v10, v12, :cond_1

    const/4 v10, 0x1

    goto :goto_2

    :cond_1
    const v12, 0x76696465

    if-ne v10, v12, :cond_2

    const/4 v10, 0x2

    goto :goto_2

    :cond_2
    const v12, 0x74657874

    if-eq v10, v12, :cond_5

    const v12, 0x7362746c

    if-eq v10, v12, :cond_5

    const v12, 0x73756274

    if-eq v10, v12, :cond_5

    const v12, 0x636c6370

    if-eq v10, v12, :cond_5

    const v12, 0x73756270

    if-ne v10, v12, :cond_3

    goto :goto_1

    :cond_3
    const v12, 0x6d657461

    if-ne v10, v12, :cond_4

    const/4 v10, 0x5

    goto :goto_2

    :cond_4
    move v10, v14

    goto :goto_2

    :cond_5
    :goto_1
    const/4 v10, 0x3

    .line 14
    :goto_2
    const-string v12, "BoxParsers"

    const/16 v35, 0x1

    const/4 v13, 0x4

    move/from16 v37, v5

    if-ne v10, v14, :cond_6

    move-object/from16 v42, v2

    const/4 v0, 0x0

    const-wide/16 v38, 0x0

    move-object/from16 v2, p7

    goto/16 :goto_20

    :cond_6
    const-wide/16 v38, 0x0

    const v4, 0x746b6864

    .line 15
    invoke-virtual {v6, v4}, LY/d;->f(I)LY/e;

    move-result-object v4

    .line 16
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iget-object v4, v4, LY/e;->m:LX/s;

    const/16 v5, 0x8

    .line 18
    invoke-virtual {v4, v5}, LX/s;->M(I)V

    .line 19
    invoke-virtual {v4}, LX/s;->m()I

    move-result v18

    .line 20
    invoke-static/range {v18 .. v18}, LT0/j;->e(I)I

    move-result v18

    if-nez v18, :cond_7

    goto :goto_3

    :cond_7
    move v5, v11

    .line 21
    :goto_3
    invoke-virtual {v4, v5}, LX/s;->N(I)V

    .line 22
    invoke-virtual {v4}, LX/s;->m()I

    move-result v5

    .line 23
    invoke-virtual {v4, v13}, LX/s;->N(I)V

    .line 24
    iget v8, v4, LX/s;->b:I

    if-nez v18, :cond_8

    move v15, v13

    goto :goto_4

    :cond_8
    const/16 v15, 0x8

    :goto_4
    move/from16 v11, v16

    :goto_5
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v11, v15, :cond_b

    .line 25
    iget-object v13, v4, LX/s;->a:[B

    add-int v23, v8, v11

    .line 26
    aget-byte v13, v13, v23

    if-eq v13, v14, :cond_a

    if-nez v18, :cond_9

    .line 27
    invoke-virtual {v4}, LX/s;->B()J

    move-result-wide v23

    goto :goto_6

    :cond_9
    invoke-virtual {v4}, LX/s;->F()J

    move-result-wide v23

    :goto_6
    cmp-long v8, v23, v38

    if-nez v8, :cond_c

    :goto_7
    move-wide/from16 v23, v21

    goto :goto_8

    :cond_a
    add-int/lit8 v11, v11, 0x1

    const/4 v13, 0x4

    goto :goto_5

    .line 28
    :cond_b
    invoke-virtual {v4, v15}, LX/s;->N(I)V

    goto :goto_7

    :cond_c
    :goto_8
    const/16 v8, 0xa

    .line 29
    invoke-virtual {v4, v8}, LX/s;->N(I)V

    .line 30
    invoke-virtual {v4}, LX/s;->G()I

    move-result v8

    const/4 v11, 0x4

    .line 31
    invoke-virtual {v4, v11}, LX/s;->N(I)V

    .line 32
    invoke-virtual {v4}, LX/s;->m()I

    move-result v13

    .line 33
    invoke-virtual {v4}, LX/s;->m()I

    move-result v15

    .line 34
    invoke-virtual {v4, v11}, LX/s;->N(I)V

    .line 35
    invoke-virtual {v4}, LX/s;->m()I

    move-result v11

    .line 36
    invoke-virtual {v4}, LX/s;->m()I

    move-result v14

    const/high16 v0, 0x10000

    if-nez v13, :cond_e

    if-ne v15, v0, :cond_e

    move-object/from16 v42, v2

    const/high16 v2, -0x10000

    if-eq v11, v2, :cond_d

    if-ne v11, v0, :cond_f

    :cond_d
    if-nez v14, :cond_f

    const/16 v0, 0x5a

    :goto_9
    const/16 v2, 0x10

    goto :goto_a

    :cond_e
    move-object/from16 v42, v2

    :cond_f
    const/high16 v2, -0x10000

    if-nez v13, :cond_11

    if-ne v15, v2, :cond_11

    if-eq v11, v0, :cond_10

    if-ne v11, v2, :cond_11

    :cond_10
    if-nez v14, :cond_11

    const/16 v0, 0x10e

    goto :goto_9

    :cond_11
    if-eq v13, v2, :cond_12

    if-ne v13, v0, :cond_13

    :cond_12
    if-nez v15, :cond_13

    if-nez v11, :cond_13

    if-ne v14, v2, :cond_13

    const/16 v0, 0xb4

    goto :goto_9

    :cond_13
    move/from16 v0, v16

    goto :goto_9

    .line 37
    :goto_a
    invoke-virtual {v4, v2}, LX/s;->N(I)V

    .line 38
    invoke-virtual {v4}, LX/s;->w()S

    move-result v11

    const/4 v13, 0x2

    .line 39
    invoke-virtual {v4, v13}, LX/s;->N(I)V

    .line 40
    invoke-virtual {v4}, LX/s;->w()S

    move-result v4

    .line 41
    new-instance v13, LT0/i;

    .line 42
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 43
    iput v5, v13, LT0/i;->a:I

    .line 44
    iput v8, v13, LT0/i;->b:I

    .line 45
    iput v0, v13, LT0/i;->c:I

    .line 46
    iput v11, v13, LT0/i;->d:I

    .line 47
    iput v4, v13, LT0/i;->e:I

    cmp-long v0, p2, v21

    if-nez v0, :cond_14

    move-wide/from16 v25, v23

    goto :goto_b

    :cond_14
    move-wide/from16 v25, p2

    .line 48
    :goto_b
    iget-object v0, v7, LY/e;->m:LX/s;

    invoke-static {v0}, LT0/j;->g(LX/s;)LY/h;

    move-result-object v0

    iget-wide v4, v0, LY/h;->c:J

    cmp-long v0, v25, v21

    if-nez v0, :cond_15

    move-wide/from16 v29, v4

    move-wide/from16 v24, v21

    :goto_c
    const v0, 0x6d696e66

    goto :goto_d

    .line 49
    :cond_15
    sget-object v0, LX/G;->a:Ljava/lang/String;

    .line 50
    sget-object v31, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v27, 0xf4240

    move-wide/from16 v29, v4

    invoke-static/range {v25 .. v31}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v4

    move-wide/from16 v24, v4

    goto :goto_c

    .line 51
    :goto_d
    invoke-virtual {v9, v0}, LY/d;->e(I)LY/d;

    move-result-object v4

    .line 52
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, 0x7374626c

    .line 53
    invoke-virtual {v4, v0}, LY/d;->e(I)LY/d;

    move-result-object v4

    .line 54
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, 0x6d646864

    .line 55
    invoke-virtual {v9, v0}, LY/d;->f(I)LY/e;

    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    iget-object v0, v0, LY/e;->m:LX/s;

    const/16 v5, 0x8

    .line 58
    invoke-virtual {v0, v5}, LX/s;->M(I)V

    .line 59
    invoke-virtual {v0}, LX/s;->m()I

    move-result v5

    .line 60
    invoke-static {v5}, LT0/j;->e(I)I

    move-result v5

    if-nez v5, :cond_16

    const/16 v11, 0x8

    goto :goto_e

    :cond_16
    move v11, v2

    .line 61
    :goto_e
    invoke-virtual {v0, v11}, LX/s;->N(I)V

    .line 62
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v47

    .line 63
    iget v2, v0, LX/s;->b:I

    if-nez v5, :cond_17

    const/4 v11, 0x4

    goto :goto_f

    :cond_17
    const/16 v11, 0x8

    :goto_f
    move/from16 v7, v16

    :goto_10
    if-ge v7, v11, :cond_1b

    .line 64
    iget-object v8, v0, LX/s;->a:[B

    add-int v9, v2, v7

    .line 65
    aget-byte v8, v8, v9

    const/4 v9, -0x1

    if-eq v8, v9, :cond_1a

    if-nez v5, :cond_18

    .line 66
    invoke-virtual {v0}, LX/s;->B()J

    move-result-wide v7

    :goto_11
    move-wide/from16 v43, v7

    goto :goto_12

    :cond_18
    invoke-virtual {v0}, LX/s;->F()J

    move-result-wide v7

    goto :goto_11

    :goto_12
    cmp-long v2, v43, v38

    if-nez v2, :cond_19

    :goto_13
    move-wide/from16 v26, v21

    goto :goto_14

    .line 67
    :cond_19
    sget-object v2, LX/G;->a:Ljava/lang/String;

    .line 68
    sget-object v49, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v45, 0xf4240

    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v21

    goto :goto_13

    :cond_1a
    add-int/lit8 v7, v7, 0x1

    goto :goto_10

    .line 69
    :cond_1b
    invoke-virtual {v0, v11}, LX/s;->N(I)V

    goto :goto_13

    .line 70
    :goto_14
    invoke-virtual {v0}, LX/s;->G()I

    move-result v0

    shr-int/lit8 v2, v0, 0xa

    and-int/lit8 v2, v2, 0x1f

    add-int/lit8 v2, v2, 0x60

    int-to-char v2, v2

    shr-int/lit8 v5, v0, 0x5

    and-int/lit8 v5, v5, 0x1f

    add-int/lit8 v5, v5, 0x60

    int-to-char v5, v5

    and-int/lit8 v0, v0, 0x1f

    add-int/lit8 v0, v0, 0x60

    int-to-char v0, v0

    const/4 v7, 0x3

    .line 71
    new-array v8, v7, [C

    aput-char v2, v8, v16

    aput-char v5, v8, v35

    const/16 v40, 0x2

    aput-char v0, v8, v40

    move/from16 v0, v16

    :goto_15
    if-ge v0, v7, :cond_1e

    .line 72
    aget-char v2, v8, v0

    const/16 v5, 0x61

    if-lt v2, v5, :cond_1d

    const/16 v5, 0x7a

    if-le v2, v5, :cond_1c

    goto :goto_16

    :cond_1c
    add-int/lit8 v0, v0, 0x1

    goto :goto_15

    :cond_1d
    :goto_16
    const/4 v0, 0x0

    goto :goto_17

    .line 73
    :cond_1e
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v8}, Ljava/lang/String;-><init>([C)V

    :goto_17
    const v2, 0x73747364

    .line 74
    invoke-virtual {v4, v2}, LY/d;->f(I)LY/e;

    move-result-object v2

    if-nez v2, :cond_1f

    .line 75
    const-string v0, "Ignoring track where sample table (stbl) box is missing a sample description (stsd)."

    invoke-static {v12, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_18
    move-object/from16 v2, p7

    const/4 v0, 0x0

    goto/16 :goto_20

    .line 76
    :cond_1f
    iget-object v2, v2, LY/e;->m:LX/s;

    move-object/from16 v4, p4

    move/from16 v5, p6

    invoke-static {v2, v13, v0, v4, v5}, LT0/j;->i(LX/s;LT0/i;Ljava/lang/String;LU/l;Z)LT0/g;

    move-result-object v0

    if-nez p5, :cond_25

    const v2, 0x65647473

    .line 77
    invoke-virtual {v6, v2}, LY/d;->e(I)LY/d;

    move-result-object v2

    if-eqz v2, :cond_25

    const v7, 0x656c7374

    .line 78
    invoke-virtual {v2, v7}, LY/d;->f(I)LY/e;

    move-result-object v2

    if-nez v2, :cond_20

    const/4 v2, 0x0

    goto :goto_1c

    .line 79
    :cond_20
    iget-object v2, v2, LY/e;->m:LX/s;

    const/16 v7, 0x8

    .line 80
    invoke-virtual {v2, v7}, LX/s;->M(I)V

    .line 81
    invoke-virtual {v2}, LX/s;->m()I

    move-result v7

    .line 82
    invoke-static {v7}, LT0/j;->e(I)I

    move-result v7

    .line 83
    invoke-virtual {v2}, LX/s;->D()I

    move-result v8

    .line 84
    new-array v9, v8, [J

    .line 85
    new-array v11, v8, [J

    move/from16 v14, v16

    :goto_19
    if-ge v14, v8, :cond_24

    move/from16 v15, v35

    if-ne v7, v15, :cond_21

    .line 86
    invoke-virtual {v2}, LX/s;->F()J

    move-result-wide v17

    goto :goto_1a

    :cond_21
    invoke-virtual {v2}, LX/s;->B()J

    move-result-wide v17

    :goto_1a
    aput-wide v17, v9, v14

    if-ne v7, v15, :cond_22

    .line 87
    invoke-virtual {v2}, LX/s;->t()J

    move-result-wide v17

    goto :goto_1b

    :cond_22
    invoke-virtual {v2}, LX/s;->m()I

    move-result v15

    int-to-long v4, v15

    move-wide/from16 v17, v4

    :goto_1b
    aput-wide v17, v11, v14

    .line 88
    invoke-virtual {v2}, LX/s;->w()S

    move-result v4

    const/4 v15, 0x1

    if-ne v4, v15, :cond_23

    const/4 v4, 0x2

    .line 89
    invoke-virtual {v2, v4}, LX/s;->N(I)V

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v4, p4

    move/from16 v5, p6

    const/16 v35, 0x1

    goto :goto_19

    .line 90
    :cond_23
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unsupported media rate."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 91
    :cond_24
    invoke-static {v9, v11}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v2

    :goto_1c
    if-eqz v2, :cond_25

    .line 92
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, [J

    .line 93
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, [J

    move-object/from16 v33, v2

    move-object/from16 v32, v4

    goto :goto_1d

    :cond_25
    const/16 v32, 0x0

    const/16 v33, 0x0

    .line 94
    :goto_1d
    iget-object v2, v0, LT0/g;->d:Ljava/lang/Object;

    check-cast v2, LU/p;

    if-nez v2, :cond_26

    goto/16 :goto_18

    .line 95
    :cond_26
    iget v4, v13, LT0/i;->b:I

    if-eqz v4, :cond_28

    .line 96
    new-instance v5, LY/c;

    .line 97
    invoke-direct {v5, v4}, LY/c;-><init>(I)V

    .line 98
    invoke-virtual {v2}, LU/p;->a()LU/o;

    move-result-object v2

    .line 99
    iget-object v4, v0, LT0/g;->d:Ljava/lang/Object;

    check-cast v4, LU/p;

    iget-object v4, v4, LU/p;->l:LU/F;

    if-eqz v4, :cond_27

    const/4 v15, 0x1

    .line 100
    new-array v7, v15, [LU/E;

    aput-object v5, v7, v16

    invoke-virtual {v4, v7}, LU/F;->a([LU/E;)LU/F;

    move-result-object v4

    goto :goto_1e

    :cond_27
    const/4 v15, 0x1

    .line 101
    new-instance v4, LU/F;

    new-array v7, v15, [LU/E;

    aput-object v5, v7, v16

    invoke-direct {v4, v7}, LU/F;-><init>([LU/E;)V

    .line 102
    :goto_1e
    iput-object v4, v2, LU/o;->k:LU/F;

    .line 103
    new-instance v4, LU/p;

    invoke-direct {v4, v2}, LU/p;-><init>(LU/o;)V

    move-object/from16 v28, v4

    goto :goto_1f

    :cond_28
    move-object/from16 v28, v2

    .line 104
    :goto_1f
    new-instance v17, LT0/x;

    .line 105
    iget v2, v13, LT0/i;->a:I

    .line 106
    iget v4, v0, LT0/g;->b:I

    iget-object v5, v0, LT0/g;->c:Ljava/lang/Object;

    check-cast v5, [LT0/y;

    iget v0, v0, LT0/g;->a:I

    move/from16 v31, v0

    move/from16 v18, v2

    move/from16 v19, v10

    move-wide/from16 v22, v29

    move-wide/from16 v20, v47

    move/from16 v29, v4

    move-object/from16 v30, v5

    invoke-direct/range {v17 .. v33}, LT0/x;-><init>(IIJJJJLU/p;I[LT0/y;I[J[J)V

    move-object/from16 v2, p7

    move-object/from16 v0, v17

    .line 107
    :goto_20
    invoke-interface {v2, v0}, Lu2/d;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT0/x;

    if-nez v0, :cond_29

    move-object v1, v3

    goto/16 :goto_59

    .line 108
    :cond_29
    iget-object v4, v0, LT0/x;->g:LU/p;

    const v5, 0x6d646961

    .line 109
    invoke-virtual {v6, v5}, LY/d;->e(I)LY/d;

    move-result-object v5

    .line 110
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v6, 0x6d696e66

    .line 111
    invoke-virtual {v5, v6}, LY/d;->e(I)LY/d;

    move-result-object v5

    .line 112
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v6, 0x7374626c

    .line 113
    invoke-virtual {v5, v6}, LY/d;->e(I)LY/d;

    move-result-object v5

    .line 114
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v6, 0x7374737a

    .line 115
    invoke-virtual {v5, v6}, LY/d;->f(I)LY/e;

    move-result-object v6

    const/16 v7, 0xc

    if-eqz v6, :cond_2a

    .line 116
    new-instance v8, LG1/a;

    invoke-direct {v8, v6, v4}, LG1/a;-><init>(LY/e;LU/p;)V

    goto :goto_21

    :cond_2a
    const v6, 0x73747a32

    .line 117
    invoke-virtual {v5, v6}, LY/d;->f(I)LY/e;

    move-result-object v6

    if-eqz v6, :cond_7a

    .line 118
    new-instance v8, LT0/h;

    .line 119
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 120
    iget-object v6, v6, LY/e;->m:LX/s;

    iput-object v6, v8, LT0/h;->e:Ljava/lang/Object;

    .line 121
    invoke-virtual {v6, v7}, LX/s;->M(I)V

    .line 122
    invoke-virtual {v6}, LX/s;->D()I

    move-result v9

    and-int/lit16 v9, v9, 0xff

    iput v9, v8, LT0/h;->b:I

    .line 123
    invoke-virtual {v6}, LX/s;->D()I

    move-result v6

    iput v6, v8, LT0/h;->a:I

    .line 124
    :goto_21
    invoke-interface {v8}, LT0/e;->b()I

    move-result v6

    if-nez v6, :cond_2b

    .line 125
    new-instance v17, LT0/A;

    move/from16 v4, v16

    new-array v5, v4, [J

    new-array v6, v4, [I

    new-array v7, v4, [J

    new-array v8, v4, [I

    new-array v9, v4, [I

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v21, 0x0

    const/16 v25, 0x0

    move-object/from16 v18, v0

    move-object/from16 v19, v5

    move-object/from16 v20, v6

    move-object/from16 v22, v7

    move-object/from16 v23, v8

    move-object/from16 v24, v9

    invoke-direct/range {v17 .. v28}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    move-object v1, v3

    move-object/from16 v0, v17

    :goto_22
    const/16 v16, 0x0

    goto/16 :goto_58

    .line 126
    :cond_2b
    iget v9, v0, LT0/x;->b:I

    const/4 v13, 0x2

    if-ne v9, v13, :cond_2c

    iget-wide v9, v0, LT0/x;->f:J

    cmp-long v11, v9, v38

    if-lez v11, :cond_2c

    int-to-float v11, v6

    long-to-float v9, v9

    const v10, 0x49742400    # 1000000.0f

    div-float/2addr v9, v10

    div-float/2addr v11, v9

    .line 127
    invoke-virtual {v4}, LU/p;->a()LU/o;

    move-result-object v4

    .line 128
    iput v11, v4, LU/o;->x:F

    .line 129
    new-instance v9, LU/p;

    invoke-direct {v9, v4}, LU/p;-><init>(LU/o;)V

    .line 130
    invoke-virtual {v0, v9}, LT0/x;->a(LU/p;)LT0/x;

    move-result-object v0

    .line 131
    :cond_2c
    iget-object v4, v0, LT0/x;->g:LU/p;

    const v9, 0x7374636f

    invoke-virtual {v5, v9}, LY/d;->f(I)LY/e;

    move-result-object v9

    if-nez v9, :cond_2d

    const v9, 0x636f3634

    .line 132
    invoke-virtual {v5, v9}, LY/d;->f(I)LY/e;

    move-result-object v9

    .line 133
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v10, 0x1

    goto :goto_23

    :cond_2d
    const/4 v10, 0x0

    .line 134
    :goto_23
    iget-object v9, v9, LY/e;->m:LX/s;

    const v11, 0x73747363

    .line 135
    invoke-virtual {v5, v11}, LY/d;->f(I)LY/e;

    move-result-object v11

    .line 136
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    iget-object v11, v11, LY/e;->m:LX/s;

    const v13, 0x73747473

    .line 138
    invoke-virtual {v5, v13}, LY/d;->f(I)LY/e;

    move-result-object v13

    .line 139
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    iget-object v13, v13, LY/e;->m:LX/s;

    const v14, 0x73747373

    .line 141
    invoke-virtual {v5, v14}, LY/d;->f(I)LY/e;

    move-result-object v14

    if-eqz v14, :cond_2e

    .line 142
    iget-object v14, v14, LY/e;->m:LX/s;

    goto :goto_24

    :cond_2e
    const/4 v14, 0x0

    :goto_24
    const v15, 0x63747473

    .line 143
    invoke-virtual {v5, v15}, LY/d;->f(I)LY/e;

    move-result-object v5

    if-eqz v5, :cond_2f

    .line 144
    iget-object v5, v5, LY/e;->m:LX/s;

    goto :goto_25

    :cond_2f
    const/4 v5, 0x0

    .line 145
    :goto_25
    new-instance v15, LT0/c;

    invoke-direct {v15, v11, v9, v10}, LT0/c;-><init>(LX/s;LX/s;Z)V

    .line 146
    invoke-virtual {v13, v7}, LX/s;->M(I)V

    .line 147
    invoke-virtual {v13}, LX/s;->D()I

    move-result v9

    const/16 v35, 0x1

    add-int/lit8 v9, v9, -0x1

    .line 148
    invoke-virtual {v13}, LX/s;->D()I

    move-result v10

    .line 149
    invoke-virtual {v13}, LX/s;->D()I

    move-result v11

    if-eqz v5, :cond_30

    .line 150
    invoke-virtual {v5, v7}, LX/s;->M(I)V

    .line 151
    invoke-virtual {v5}, LX/s;->D()I

    move-result v17

    goto :goto_26

    :cond_30
    const/16 v17, 0x0

    :goto_26
    if-eqz v14, :cond_32

    .line 152
    invoke-virtual {v14, v7}, LX/s;->M(I)V

    .line 153
    invoke-virtual {v14}, LX/s;->D()I

    move-result v7

    if-lez v7, :cond_31

    .line 154
    invoke-virtual {v14}, LX/s;->D()I

    move-result v18

    const/16 v35, 0x1

    add-int/lit8 v18, v18, -0x1

    goto :goto_28

    :cond_31
    const/4 v14, 0x0

    :goto_27
    const/16 v18, -0x1

    goto :goto_28

    :cond_32
    const/4 v7, 0x0

    goto :goto_27

    .line 155
    :goto_28
    invoke-interface {v8}, LT0/e;->a()I

    move-result v2

    move-object/from16 v19, v5

    .line 156
    iget-object v5, v4, LU/p;->n:Ljava/lang/String;

    move-object/from16 v20, v4

    const/4 v4, -0x1

    if-eq v2, v4, :cond_34

    .line 157
    const-string v4, "audio/raw"

    .line 158
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_33

    const-string v4, "audio/g711-mlaw"

    .line 159
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_33

    const-string v4, "audio/g711-alaw"

    .line 160
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_34

    :cond_33
    if-nez v9, :cond_34

    if-nez v17, :cond_34

    if-nez v7, :cond_34

    const/4 v4, 0x1

    goto :goto_29

    :cond_34
    const/4 v4, 0x0

    .line 161
    :goto_29
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    if-nez v14, :cond_35

    const/16 v29, 0x1

    goto :goto_2a

    :cond_35
    const/16 v29, 0x0

    :goto_2a
    if-eqz v4, :cond_3e

    .line 162
    iget v4, v15, LT0/c;->a:I

    new-array v6, v4, [J

    .line 163
    new-array v7, v4, [I

    .line 164
    :goto_2b
    invoke-virtual {v15}, LT0/c;->a()Z

    move-result v8

    if-eqz v8, :cond_36

    .line 165
    iget v8, v15, LT0/c;->b:I

    iget-wide v9, v15, LT0/c;->d:J

    aput-wide v9, v6, v8

    .line 166
    iget v9, v15, LT0/c;->c:I

    aput v9, v7, v8

    goto :goto_2b

    :cond_36
    int-to-long v8, v11

    const/16 v10, 0x2000

    .line 167
    div-int/2addr v10, v2

    const/4 v11, 0x0

    const/4 v12, 0x0

    :goto_2c
    if-ge v11, v4, :cond_37

    .line 168
    aget v13, v7, v11

    .line 169
    invoke-static {v13, v10}, LX/G;->g(II)I

    move-result v13

    add-int/2addr v12, v13

    add-int/lit8 v11, v11, 0x1

    goto :goto_2c

    .line 170
    :cond_37
    new-array v11, v12, [J

    .line 171
    new-array v13, v12, [I

    .line 172
    new-array v14, v12, [J

    .line 173
    new-array v15, v12, [I

    move/from16 v21, v2

    move-object/from16 v17, v6

    move-object/from16 v19, v7

    const/4 v2, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x0

    :goto_2d
    if-ge v2, v4, :cond_39

    .line 174
    aget v23, v19, v2

    .line 175
    aget-wide v24, v17, v2

    move/from16 v52, v22

    move/from16 v22, v2

    move/from16 v2, v18

    move/from16 v18, v52

    move/from16 v52, v23

    move/from16 v23, v4

    move/from16 v4, v52

    :goto_2e
    if-lez v4, :cond_38

    .line 176
    invoke-static {v10, v4}, Ljava/lang/Math;->min(II)I

    move-result v26

    .line 177
    aput-wide v24, v11, v18

    move/from16 v27, v4

    mul-int v4, v21, v26

    .line 178
    aput v4, v13, v18

    add-int/2addr v7, v4

    .line 179
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    move v4, v7

    move-wide/from16 v30, v8

    int-to-long v7, v6

    mul-long v8, v30, v7

    .line 180
    aput-wide v8, v14, v18

    const/16 v35, 0x1

    .line 181
    aput v35, v15, v18

    .line 182
    aget v7, v13, v18

    int-to-long v7, v7

    add-long v24, v24, v7

    add-int v6, v6, v26

    sub-int v7, v27, v26

    add-int/lit8 v18, v18, 0x1

    move v8, v7

    move v7, v4

    move v4, v8

    move-wide/from16 v8, v30

    goto :goto_2e

    :cond_38
    move-wide/from16 v30, v8

    add-int/lit8 v4, v22, 0x1

    move/from16 v22, v18

    move/from16 v18, v2

    move v2, v4

    move/from16 v4, v23

    goto :goto_2d

    :cond_39
    move-wide/from16 v30, v8

    int-to-long v8, v6

    mul-long v8, v8, v30

    int-to-long v6, v7

    const/4 v4, 0x0

    if-eqz p8, :cond_3a

    .line 183
    new-array v11, v4, [J

    :cond_3a
    if-eqz p8, :cond_3b

    .line 184
    new-array v13, v4, [I

    :cond_3b
    if-eqz p8, :cond_3c

    .line 185
    new-array v14, v4, [J

    :cond_3c
    if-eqz p8, :cond_3d

    .line 186
    new-array v15, v4, [I

    :cond_3d
    move-object/from16 v33, v3

    move-object/from16 v23, v11

    move/from16 v32, v12

    move/from16 v25, v18

    :goto_2f
    move-object/from16 v24, v13

    move-object v1, v14

    move-object/from16 v27, v15

    goto/16 :goto_3e

    :cond_3e
    const/4 v4, 0x0

    if-eqz p8, :cond_3f

    .line 187
    new-array v2, v4, [J

    goto :goto_30

    :cond_3f
    new-array v2, v6, [J

    :goto_30
    move/from16 v21, v7

    if-eqz p8, :cond_40

    .line 188
    new-array v7, v4, [I

    goto :goto_31

    :cond_40
    new-array v7, v6, [I

    :goto_31
    move-object/from16 v22, v8

    if-eqz p8, :cond_41

    .line 189
    new-array v8, v4, [J

    goto :goto_32

    :cond_41
    new-array v8, v6, [J

    :goto_32
    move/from16 v23, v9

    if-eqz p8, :cond_42

    .line 190
    new-array v9, v4, [I

    goto :goto_33

    :cond_42
    new-array v9, v6, [I

    :goto_33
    move-object/from16 v33, v3

    move/from16 v24, v17

    move/from16 v4, v21

    move/from16 v25, v23

    move-wide/from16 v26, v38

    move-wide/from16 v30, v26

    move-wide/from16 v43, v30

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    move-object/from16 v17, v13

    move v13, v11

    move v11, v10

    move/from16 v10, v18

    move-object/from16 v18, v14

    const/4 v14, 0x0

    :goto_34
    if-ge v14, v6, :cond_4f

    const/16 v28, 0x1

    :goto_35
    if-nez v21, :cond_43

    .line 191
    invoke-virtual {v15}, LT0/c;->a()Z

    move-result v28

    if-eqz v28, :cond_43

    move/from16 v34, v3

    move/from16 v32, v4

    .line 192
    iget-wide v3, v15, LT0/c;->d:J

    move-wide/from16 v43, v3

    .line 193
    iget v3, v15, LT0/c;->c:I

    move/from16 v21, v3

    move/from16 v4, v32

    move/from16 v3, v34

    goto :goto_35

    :cond_43
    move/from16 v34, v3

    move/from16 v32, v4

    if-nez v28, :cond_45

    .line 194
    const-string v3, "Unexpected end of chunk data"

    invoke-static {v12, v3}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    if-nez p8, :cond_44

    .line 195
    invoke-static {v2, v14}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v2

    .line 196
    invoke-static {v7, v14}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    .line 197
    invoke-static {v8, v14}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v4

    .line 198
    invoke-static {v9, v14}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v6

    move-object v13, v3

    move-object v15, v6

    move v6, v14

    move/from16 v3, v21

    move-object v14, v4

    move/from16 v4, v34

    goto/16 :goto_3a

    :cond_44
    move-object v13, v7

    move-object v15, v9

    move v6, v14

    move/from16 v3, v21

    move/from16 v4, v34

    move-object v14, v8

    goto/16 :goto_3a

    :cond_45
    move/from16 v3, v34

    if-eqz v19, :cond_47

    :goto_36
    if-nez v23, :cond_46

    if-lez v24, :cond_46

    .line 199
    invoke-virtual/range {v19 .. v19}, LX/s;->D()I

    move-result v23

    .line 200
    invoke-virtual/range {v19 .. v19}, LX/s;->m()I

    move-result v3

    add-int/lit8 v24, v24, -0x1

    goto :goto_36

    :cond_46
    add-int/lit8 v23, v23, -0x1

    .line 201
    :cond_47
    invoke-interface/range {v22 .. v22}, LT0/e;->c()I

    move-result v4

    move/from16 v28, v6

    move-object/from16 v36, v7

    int-to-long v6, v4

    add-long v30, v30, v6

    if-le v4, v1, :cond_48

    move v1, v4

    :cond_48
    if-nez p8, :cond_4a

    .line 202
    aput-wide v43, v2, v14

    .line 203
    aput v4, v36, v14

    move/from16 v34, v1

    move-object v4, v2

    int-to-long v1, v3

    add-long v1, v26, v1

    .line 204
    aput-wide v1, v8, v14

    if-nez v18, :cond_49

    const/4 v1, 0x1

    goto :goto_37

    :cond_49
    const/4 v1, 0x0

    .line 205
    :goto_37
    aput v1, v9, v14

    if-ne v14, v10, :cond_4b

    const/16 v35, 0x1

    .line 206
    aput v35, v9, v14

    .line 207
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_38

    :cond_4a
    move/from16 v34, v1

    move-object v4, v2

    :cond_4b
    :goto_38
    if-eqz v18, :cond_4d

    if-ne v14, v10, :cond_4d

    add-int/lit8 v1, v32, -0x1

    if-lez v1, :cond_4c

    .line 208
    invoke-virtual/range {v18 .. v18}, LX/s;->D()I

    move-result v2

    const/16 v35, 0x1

    add-int/lit8 v2, v2, -0x1

    move/from16 v32, v1

    move v10, v2

    goto :goto_39

    :cond_4c
    move/from16 v32, v1

    :cond_4d
    :goto_39
    int-to-long v1, v13

    add-long v26, v26, v1

    add-int/lit8 v11, v11, -0x1

    if-nez v11, :cond_4e

    if-lez v25, :cond_4e

    .line 209
    invoke-virtual/range {v17 .. v17}, LX/s;->D()I

    move-result v1

    .line 210
    invoke-virtual/range {v17 .. v17}, LX/s;->m()I

    move-result v2

    add-int/lit8 v25, v25, -0x1

    move v11, v1

    move v13, v2

    :cond_4e
    add-long v43, v43, v6

    add-int/lit8 v21, v21, -0x1

    add-int/lit8 v14, v14, 0x1

    move-object v2, v4

    move/from16 v6, v28

    move/from16 v4, v32

    move/from16 v1, v34

    move-object/from16 v7, v36

    goto/16 :goto_34

    :cond_4f
    move/from16 v32, v4

    move/from16 v28, v6

    move-object/from16 v36, v7

    move-object v4, v2

    move-object v14, v8

    move-object v15, v9

    move-object/from16 v13, v36

    move v4, v3

    move/from16 v3, v21

    :goto_3a
    int-to-long v7, v4

    add-long v8, v26, v7

    if-eqz v19, :cond_51

    :goto_3b
    if-lez v24, :cond_51

    .line 211
    invoke-virtual/range {v19 .. v19}, LX/s;->D()I

    move-result v4

    if-eqz v4, :cond_50

    const/4 v4, 0x0

    goto :goto_3c

    .line 212
    :cond_50
    invoke-virtual/range {v19 .. v19}, LX/s;->m()I

    add-int/lit8 v24, v24, -0x1

    goto :goto_3b

    :cond_51
    const/4 v4, 0x1

    :goto_3c
    if-nez v32, :cond_52

    if-nez v11, :cond_52

    if-nez v3, :cond_52

    if-nez v25, :cond_52

    if-nez v23, :cond_52

    if-nez v4, :cond_54

    .line 213
    :cond_52
    new-instance v7, Ljava/lang/StringBuilder;

    const-string v10, "Inconsistent stbl box for track "

    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v10, v0, LT0/x;->a:I

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, ": remainingSynchronizationSamples "

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v10, v32

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, ", remainingSamplesAtTimestampDelta "

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, ", remainingSamplesInChunk "

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", remainingTimestampDeltaChanges "

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v3, v25

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", remainingSamplesAtTimestampOffset "

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v3, v23

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-nez v4, :cond_53

    .line 214
    const-string v3, ", ctts invalid"

    goto :goto_3d

    :cond_53
    const-string v3, ""

    :goto_3d
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 215
    invoke-static {v12, v3}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_54
    move/from16 v25, v1

    move-object/from16 v23, v2

    move/from16 v32, v6

    move-wide/from16 v6, v30

    goto/16 :goto_2f

    .line 216
    :goto_3e
    iget-wide v2, v0, LT0/x;->f:J

    cmp-long v4, v2, v38

    const-wide/32 v17, 0x7fffffff

    if-lez v4, :cond_55

    const-wide/16 v10, 0x8

    mul-long v43, v6, v10

    const-wide/32 v45, 0xf4240

    .line 217
    sget-object v49, Ljava/math/RoundingMode;->HALF_DOWN:Ljava/math/RoundingMode;

    move-wide/from16 v47, v2

    .line 218
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v2

    cmp-long v4, v2, v38

    if-lez v4, :cond_55

    cmp-long v4, v2, v17

    if-gez v4, :cond_55

    .line 219
    invoke-virtual/range {v20 .. v20}, LU/p;->a()LU/o;

    move-result-object v4

    long-to-int v2, v2

    .line 220
    iput v2, v4, LU/o;->h:I

    .line 221
    new-instance v2, LU/p;

    invoke-direct {v2, v4}, LU/p;-><init>(LU/o;)V

    .line 222
    invoke-virtual {v0, v2}, LT0/x;->a(LU/p;)LT0/x;

    move-result-object v0

    .line 223
    :cond_55
    iget v2, v0, LT0/x;->b:I

    iget-wide v12, v0, LT0/x;->c:J

    iget-object v3, v0, LT0/x;->g:LU/p;

    iget-object v4, v0, LT0/x;->j:[J

    iget-object v6, v0, LT0/x;->i:[J

    .line 224
    sget-object v49, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v10, 0xf4240

    move-object/from16 v14, v49

    invoke-static/range {v8 .. v14}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v30

    .line 225
    invoke-static {v5}, Lw1/g;->o(Ljava/util/Collection;)[I

    move-result-object v28

    if-nez v6, :cond_57

    if-nez p8, :cond_56

    .line 226
    invoke-static {v1, v12, v13}, LX/G;->T([JJ)V

    .line 227
    :cond_56
    new-instance v21, LT0/A;

    move-object/from16 v22, v0

    move-object/from16 v26, v1

    invoke-direct/range {v21 .. v32}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    :goto_3f
    move-object/from16 v0, v21

    move-object/from16 v1, v33

    goto/16 :goto_22

    :cond_57
    move-object/from16 v26, v1

    const-wide/16 v10, -0x1

    if-eqz p8, :cond_5b

    .line 228
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    array-length v1, v6

    const/4 v15, 0x1

    if-ne v1, v15, :cond_58

    const/16 v16, 0x0

    aget-wide v1, v6, v16

    cmp-long v1, v1, v38

    if-nez v1, :cond_58

    .line 230
    aget-wide v1, v4, v16

    sub-long v43, v8, v1

    const-wide/32 v45, 0xf4240

    .line 231
    iget-wide v1, v0, LT0/x;->c:J

    move-wide/from16 v47, v1

    .line 232
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v1

    :goto_40
    move-wide/from16 v30, v1

    goto :goto_42

    :cond_58
    move-object v7, v4

    move-wide/from16 v3, v38

    const/4 v1, 0x0

    .line 233
    :goto_41
    array-length v2, v6

    if-ge v1, v2, :cond_5a

    .line 234
    aget-wide v8, v7, v1

    cmp-long v2, v8, v10

    if-eqz v2, :cond_59

    .line 235
    aget-wide v8, v6, v1

    add-long/2addr v3, v8

    :cond_59
    add-int/lit8 v1, v1, 0x1

    goto :goto_41

    .line 236
    :cond_5a
    iget-wide v7, v0, LT0/x;->d:J

    .line 237
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v5, 0xf4240

    invoke-static/range {v3 .. v9}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v1

    goto :goto_40

    .line 238
    :goto_42
    new-instance v21, LT0/A;

    move-object/from16 v22, v0

    invoke-direct/range {v21 .. v32}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    goto :goto_3f

    :cond_5b
    move-object v7, v4

    move-object/from16 v14, v26

    .line 239
    array-length v1, v6

    const/4 v15, 0x1

    if-ne v1, v15, :cond_60

    if-ne v2, v15, :cond_60

    array-length v1, v14

    const/4 v4, 0x2

    if-lt v1, v4, :cond_60

    .line 240
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    .line 241
    aget-wide v19, v7, v4

    .line 242
    aget-wide v43, v6, v4

    move-wide/from16 v21, v10

    iget-wide v10, v0, LT0/x;->c:J

    move-object v1, v5

    iget-wide v4, v0, LT0/x;->d:J

    move-wide/from16 v47, v4

    move-wide/from16 v45, v10

    .line 243
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v4

    add-long v4, v19, v4

    .line 244
    array-length v10, v14

    sub-int/2addr v10, v15

    const/4 v11, 0x4

    const/4 v15, 0x0

    .line 245
    invoke-static {v11, v15, v10}, LX/G;->j(III)I

    move-result v26

    move/from16 v41, v11

    .line 246
    array-length v11, v14

    add-int/lit8 v11, v11, -0x4

    .line 247
    invoke-static {v11, v15, v10}, LX/G;->j(III)I

    move-result v10

    .line 248
    aget-wide v30, v14, v15

    cmp-long v11, v30, v19

    if-gtz v11, :cond_5c

    aget-wide v30, v14, v26

    cmp-long v11, v19, v30

    if-gez v11, :cond_5c

    aget-wide v10, v14, v10

    cmp-long v10, v10, v4

    if-gez v10, :cond_5c

    const-wide/16 v10, 0x2

    add-long/2addr v10, v8

    cmp-long v10, v4, v10

    if-gtz v10, :cond_5c

    const/4 v10, 0x1

    goto :goto_43

    :cond_5c
    const/4 v10, 0x0

    :goto_43
    if-eqz v10, :cond_5f

    sub-long v4, v8, v4

    move-wide/from16 v10, v38

    .line 249
    invoke-static {v10, v11, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    const/16 v16, 0x0

    .line 250
    aget-wide v30, v14, v16

    sub-long v43, v19, v30

    iget v15, v3, LU/p;->G:I

    int-to-long v10, v15

    move-wide/from16 v19, v4

    iget-wide v4, v0, LT0/x;->c:J

    move-wide/from16 v47, v4

    move-wide/from16 v45, v10

    .line 251
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v4

    .line 252
    iget v10, v3, LU/p;->G:I

    int-to-long v10, v10

    move-wide/from16 v30, v8

    move-object v9, v7

    iget-wide v7, v0, LT0/x;->c:J

    move-wide/from16 v47, v7

    move-wide/from16 v45, v10

    move-wide/from16 v43, v19

    .line 253
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v7

    cmp-long v10, v4, v38

    if-nez v10, :cond_5e

    cmp-long v10, v7, v38

    if-eqz v10, :cond_5d

    goto :goto_44

    :cond_5d
    move-object/from16 v4, p1

    goto :goto_46

    :cond_5e
    :goto_44
    cmp-long v10, v4, v17

    if-gtz v10, :cond_5d

    cmp-long v10, v7, v17

    if-gtz v10, :cond_5d

    long-to-int v1, v4

    move-object/from16 v4, p1

    .line 254
    iput v1, v4, Lz0/u;->a:I

    long-to-int v1, v7

    .line 255
    iput v1, v4, Lz0/u;->b:I

    .line 256
    invoke-static {v14, v12, v13}, LX/G;->T([JJ)V

    const/16 v16, 0x0

    .line 257
    aget-wide v43, v6, v16

    const-wide/32 v45, 0xf4240

    iget-wide v1, v0, LT0/x;->d:J

    move-wide/from16 v47, v1

    .line 258
    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v30

    .line 259
    new-instance v21, LT0/A;

    move-object/from16 v22, v0

    move-object/from16 v26, v14

    invoke-direct/range {v21 .. v32}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    goto/16 :goto_3f

    :cond_5f
    move-object/from16 v4, p1

    move-wide/from16 v30, v8

    :goto_45
    move-object v9, v7

    goto :goto_46

    :cond_60
    move-object/from16 v4, p1

    move-object v1, v5

    move-wide/from16 v30, v8

    move-wide/from16 v21, v10

    goto :goto_45

    .line 260
    :goto_46
    array-length v5, v6

    const/4 v15, 0x1

    if-ne v5, v15, :cond_62

    const/16 v16, 0x0

    aget-wide v7, v6, v16

    const-wide/16 v38, 0x0

    cmp-long v5, v7, v38

    if-nez v5, :cond_62

    .line 261
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    aget-wide v1, v9, v16

    const/4 v3, 0x0

    .line 263
    :goto_47
    array-length v5, v14

    if-ge v3, v5, :cond_61

    .line 264
    aget-wide v5, v14, v3

    sub-long v7, v5, v1

    iget-wide v11, v0, LT0/x;->c:J

    .line 265
    sget-object v13, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v9, 0xf4240

    invoke-static/range {v7 .. v13}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v5

    .line 266
    aput-wide v5, v14, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_47

    :cond_61
    sub-long v5, v30, v1

    .line 267
    iget-wide v9, v0, LT0/x;->c:J

    .line 268
    sget-object v11, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v7, 0xf4240

    invoke-static/range {v5 .. v11}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v30

    .line 269
    new-instance v21, LT0/A;

    move-object/from16 v22, v0

    move-object/from16 v26, v14

    invoke-direct/range {v21 .. v32}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    goto/16 :goto_3f

    :cond_62
    move-object/from16 v11, v23

    move-object/from16 v13, v24

    move-object/from16 v15, v27

    move/from16 v12, v32

    const/4 v5, 0x1

    if-ne v2, v5, :cond_63

    const/4 v2, 0x1

    goto :goto_48

    :cond_63
    const/4 v2, 0x0

    .line 270
    :goto_48
    array-length v5, v6

    new-array v5, v5, [I

    .line 271
    array-length v7, v6

    new-array v7, v7, [I

    .line 272
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v17, v1

    move-object/from16 v18, v5

    const/4 v1, 0x0

    const/4 v4, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    .line 273
    :goto_49
    array-length v5, v6

    if-ge v8, v5, :cond_6c

    move-object v5, v7

    move/from16 v19, v8

    .line 274
    aget-wide v7, v9, v19

    cmp-long v20, v7, v21

    if-eqz v20, :cond_6b

    .line 275
    aget-wide v43, v6, v19

    move-object/from16 v20, v9

    move/from16 v23, v10

    iget-wide v9, v0, LT0/x;->c:J

    move-wide/from16 v45, v9

    iget-wide v9, v0, LT0/x;->d:J

    .line 276
    sget-object v49, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    move-wide/from16 v47, v9

    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v9

    add-long/2addr v9, v7

    move-object/from16 v24, v5

    const/4 v5, 0x1

    .line 277
    invoke-static {v14, v7, v8, v5}, LX/G;->f([JJZ)I

    move-result v7

    aput v7, v18, v19

    .line 278
    invoke-static {v14, v9, v10, v2}, LX/G;->b([JJZ)I

    move-result v5

    add-int/lit8 v7, v5, -0x1

    move/from16 v26, v2

    move v8, v7

    move v7, v5

    const/4 v5, 0x0

    .line 279
    :goto_4a
    array-length v2, v14

    if-ge v7, v2, :cond_66

    .line 280
    aget-wide v27, v14, v7

    cmp-long v2, v27, v9

    if-gez v2, :cond_64

    move v8, v7

    goto :goto_4b

    :cond_64
    add-int/lit8 v5, v5, 0x1

    .line 281
    iget v2, v3, LU/p;->p:I

    if-le v5, v2, :cond_65

    goto :goto_4c

    :cond_65
    :goto_4b
    add-int/lit8 v7, v7, 0x1

    goto :goto_4a

    :cond_66
    :goto_4c
    add-int/lit8 v8, v8, 0x1

    .line 282
    aput v8, v24, v19

    .line 283
    aget v2, v18, v19

    .line 284
    :goto_4d
    aget v5, v18, v19

    if-lez v5, :cond_67

    aget v7, v15, v5

    const/16 v35, 0x1

    and-int/lit8 v7, v7, 0x1

    if-nez v7, :cond_68

    add-int/lit8 v5, v5, -0x1

    .line 285
    aput v5, v18, v19

    goto :goto_4d

    :cond_67
    const/16 v35, 0x1

    :cond_68
    const/16 v16, 0x0

    if-nez v5, :cond_69

    .line 286
    aget v5, v15, v16

    and-int/lit8 v5, v5, 0x1

    if-nez v5, :cond_69

    .line 287
    aput v2, v18, v19

    .line 288
    :goto_4e
    aget v2, v18, v19

    aget v5, v24, v19

    if-ge v2, v5, :cond_69

    aget v5, v15, v2

    and-int/lit8 v5, v5, 0x1

    if-nez v5, :cond_69

    add-int/lit8 v2, v2, 0x1

    .line 289
    aput v2, v18, v19

    const/16 v35, 0x1

    goto :goto_4e

    .line 290
    :cond_69
    aget v2, v24, v19

    aget v5, v18, v19

    sub-int v7, v2, v5

    add-int/2addr v7, v1

    if-eq v4, v5, :cond_6a

    const/4 v1, 0x1

    goto :goto_4f

    :cond_6a
    move/from16 v1, v16

    :goto_4f
    or-int v1, v23, v1

    move v10, v1

    move v4, v2

    move v1, v7

    goto :goto_50

    :cond_6b
    move/from16 v26, v2

    move-object/from16 v24, v5

    move-object/from16 v20, v9

    move/from16 v23, v10

    const/16 v16, 0x0

    :goto_50
    add-int/lit8 v8, v19, 0x1

    move-object/from16 v9, v20

    move-object/from16 v7, v24

    move/from16 v2, v26

    goto/16 :goto_49

    :cond_6c
    move-object/from16 v24, v7

    move-object/from16 v20, v9

    move/from16 v23, v10

    const/16 v16, 0x0

    if-eq v1, v12, :cond_6d

    const/4 v2, 0x1

    goto :goto_51

    :cond_6d
    move/from16 v2, v16

    :goto_51
    or-int v2, v23, v2

    if-eqz v2, :cond_6e

    .line 291
    new-array v4, v1, [J

    goto :goto_52

    :cond_6e
    move-object v4, v11

    :goto_52
    if-eqz v2, :cond_6f

    .line 292
    new-array v5, v1, [I

    goto :goto_53

    :cond_6f
    move-object v5, v13

    :goto_53
    if-eqz v2, :cond_70

    move/from16 v25, v16

    :cond_70
    if-eqz v2, :cond_71

    .line 293
    new-array v7, v1, [I

    goto :goto_54

    :cond_71
    move-object v7, v15

    :goto_54
    if-eqz v2, :cond_72

    .line 294
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    goto :goto_55

    :cond_72
    move-object/from16 v8, v17

    .line 295
    :goto_55
    new-array v1, v1, [J

    move-object/from16 v26, v1

    move/from16 v9, v16

    move v10, v9

    move v12, v10

    const-wide/16 v43, 0x0

    .line 296
    :goto_56
    array-length v1, v6

    if-ge v9, v1, :cond_78

    .line 297
    aget-wide v21, v20, v9

    .line 298
    aget v1, v18, v9

    move/from16 v17, v2

    .line 299
    aget v2, v24, v9

    move-object/from16 v19, v3

    if-eqz v17, :cond_73

    sub-int v3, v2, v1

    .line 300
    invoke-static {v11, v1, v4, v12, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 301
    invoke-static {v13, v1, v5, v12, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 302
    invoke-static {v15, v1, v7, v12, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_73
    move/from16 v3, v25

    :goto_57
    if-ge v1, v2, :cond_77

    move/from16 v25, v1

    move/from16 v23, v2

    .line 303
    iget-wide v1, v0, LT0/x;->d:J

    .line 304
    sget-object v49, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v45, 0xf4240

    move-wide/from16 v47, v1

    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v1

    .line 305
    aget-wide v27, v14, v25

    sub-long v45, v27, v21

    const-wide/32 v47, 0xf4240

    move-wide/from16 v27, v1

    iget-wide v1, v0, LT0/x;->c:J

    move-object/from16 v51, v49

    move-wide/from16 v49, v1

    .line 306
    invoke-static/range {v45 .. v51}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v1

    const-wide/16 v38, 0x0

    cmp-long v30, v1, v38

    if-gez v30, :cond_74

    const/4 v10, 0x1

    :cond_74
    add-long v1, v27, v1

    .line 307
    aput-wide v1, v26, v12

    if-eqz v17, :cond_75

    .line 308
    aget v1, v5, v12

    if-le v1, v3, :cond_75

    .line 309
    aget v3, v13, v25

    :cond_75
    if-eqz v17, :cond_76

    if-nez v29, :cond_76

    .line 310
    aget v1, v7, v12

    const/16 v35, 0x1

    and-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_76

    .line 311
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_76
    add-int/lit8 v12, v12, 0x1

    add-int/lit8 v1, v25, 0x1

    move/from16 v2, v23

    goto :goto_57

    :cond_77
    const-wide/16 v38, 0x0

    .line 312
    aget-wide v1, v6, v9

    add-long v43, v43, v1

    add-int/lit8 v9, v9, 0x1

    move/from16 v25, v3

    move/from16 v2, v17

    move-object/from16 v3, v19

    goto :goto_56

    :cond_78
    move-object/from16 v19, v3

    .line 313
    iget-wide v1, v0, LT0/x;->d:J

    .line 314
    sget-object v49, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v45, 0xf4240

    move-wide/from16 v47, v1

    invoke-static/range {v43 .. v49}, LX/G;->U(JJJLjava/math/RoundingMode;)J

    move-result-wide v30

    if-eqz v10, :cond_79

    .line 315
    invoke-virtual/range {v19 .. v19}, LU/p;->a()LU/o;

    move-result-object v1

    const/4 v15, 0x1

    .line 316
    iput-boolean v15, v1, LU/o;->s:Z

    .line 317
    new-instance v2, LU/p;

    invoke-direct {v2, v1}, LU/p;-><init>(LU/o;)V

    .line 318
    invoke-virtual {v0, v2}, LT0/x;->a(LU/p;)LT0/x;

    move-result-object v0

    :cond_79
    move-object/from16 v22, v0

    .line 319
    new-instance v21, LT0/A;

    .line 320
    invoke-static {v8}, Lw1/g;->o(Ljava/util/Collection;)[I

    move-result-object v28

    array-length v0, v4

    move/from16 v32, v0

    move-object/from16 v23, v4

    move-object/from16 v24, v5

    move-object/from16 v27, v7

    invoke-direct/range {v21 .. v32}, LT0/A;-><init>(LT0/x;[J[II[J[I[IZJI)V

    move-object/from16 v0, v21

    move-object/from16 v1, v33

    .line 321
    :goto_58
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_59
    add-int/lit8 v5, v37, 0x1

    move-object/from16 v0, p0

    move-object v3, v1

    move-object/from16 v2, v42

    goto/16 :goto_0

    .line 322
    :cond_7a
    const-string v0, "Track has no sample table size information"

    const/4 v1, 0x0

    invoke-static {v1, v0}, LU/H;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)LU/H;

    move-result-object v0

    throw v0

    :cond_7b
    move-object v1, v3

    return-object v1
.end method

.method public static k(LY/e;)LU/F;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LY/e;->m:LX/s;

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LX/s;->M(I)V

    .line 8
    .line 9
    .line 10
    new-instance v2, LU/F;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    new-array v4, v3, [LU/E;

    .line 14
    .line 15
    invoke-direct {v2, v4}, LU/F;-><init>([LU/E;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {v1}, LX/s;->a()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-lt v4, v0, :cond_3d

    .line 23
    .line 24
    iget v4, v1, LX/s;->b:I

    .line 25
    .line 26
    invoke-virtual {v1}, LX/s;->m()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-virtual {v1}, LX/s;->m()I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const v7, 0x6d657461

    .line 35
    .line 36
    .line 37
    const/4 v11, 0x1

    .line 38
    const/4 v12, 0x0

    .line 39
    if-ne v6, v7, :cond_2e

    .line 40
    .line 41
    invoke-virtual {v1, v4}, LX/s;->M(I)V

    .line 42
    .line 43
    .line 44
    add-int v6, v4, v5

    .line 45
    .line 46
    invoke-virtual {v1, v0}, LX/s;->N(I)V

    .line 47
    .line 48
    .line 49
    invoke-static {v1}, LT0/j;->a(LX/s;)V

    .line 50
    .line 51
    .line 52
    :goto_1
    iget v7, v1, LX/s;->b:I

    .line 53
    .line 54
    if-ge v7, v6, :cond_2a

    .line 55
    .line 56
    invoke-virtual {v1}, LX/s;->m()I

    .line 57
    .line 58
    .line 59
    move-result v13

    .line 60
    invoke-virtual {v1}, LX/s;->m()I

    .line 61
    .line 62
    .line 63
    move-result v14

    .line 64
    const v15, 0x696c7374

    .line 65
    .line 66
    .line 67
    if-ne v14, v15, :cond_2c

    .line 68
    .line 69
    invoke-virtual {v1, v7}, LX/s;->M(I)V

    .line 70
    .line 71
    .line 72
    add-int/2addr v7, v13

    .line 73
    invoke-virtual {v1, v0}, LX/s;->N(I)V

    .line 74
    .line 75
    .line 76
    new-instance v6, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 79
    .line 80
    .line 81
    :goto_2
    iget v13, v1, LX/s;->b:I

    .line 82
    .line 83
    if-ge v13, v7, :cond_29

    .line 84
    .line 85
    const-string v14, "Skipped unknown metadata entry: "

    .line 86
    .line 87
    invoke-virtual {v1}, LX/s;->m()I

    .line 88
    .line 89
    .line 90
    move-result v15

    .line 91
    add-int/2addr v15, v13

    .line 92
    invoke-virtual {v1}, LX/s;->m()I

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    shr-int/lit8 v0, v13, 0x18

    .line 97
    .line 98
    and-int/lit16 v0, v0, 0xff

    .line 99
    .line 100
    const/16 v10, 0xa9

    .line 101
    .line 102
    const-string v9, "MetadataUtil"

    .line 103
    .line 104
    const-string v8, "TCON"

    .line 105
    .line 106
    if-eq v0, v10, :cond_0

    .line 107
    .line 108
    const/16 v10, 0xfd

    .line 109
    .line 110
    if-ne v0, v10, :cond_1

    .line 111
    .line 112
    :cond_0
    const/4 v3, -0x1

    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_1
    const v0, 0x676e7265

    .line 116
    .line 117
    .line 118
    if-ne v13, v0, :cond_3

    .line 119
    .line 120
    :try_start_0
    invoke-static {v1}, LT0/w;->g(LX/s;)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    sub-int/2addr v0, v11

    .line 125
    invoke-static {v0}, LN0/j;->a(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_2

    .line 130
    .line 131
    new-instance v9, LN0/n;

    .line 132
    .line 133
    invoke-static {v0}, Lv2/I;->n(Ljava/lang/Object;)Lv2/a0;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-direct {v9, v8, v12, v0}, LN0/n;-><init>(Ljava/lang/String;Ljava/lang/String;Lv2/a0;)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_2
    const-string v0, "Failed to parse standard genre code"

    .line 142
    .line 143
    invoke-static {v9, v0}, LX/a;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    .line 145
    .line 146
    move-object v9, v12

    .line 147
    :goto_3
    invoke-virtual {v1, v15}, LX/s;->M(I)V

    .line 148
    .line 149
    .line 150
    const/4 v3, -0x1

    .line 151
    goto/16 :goto_c

    .line 152
    .line 153
    :cond_3
    const v0, 0x6469736b

    .line 154
    .line 155
    .line 156
    if-ne v13, v0, :cond_4

    .line 157
    .line 158
    :try_start_1
    const-string v0, "TPOS"

    .line 159
    .line 160
    invoke-static {v13, v1, v0}, LT0/w;->f(ILX/s;Ljava/lang/String;)LN0/n;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    goto :goto_3

    .line 165
    :catchall_0
    move-exception v0

    .line 166
    goto/16 :goto_d

    .line 167
    .line 168
    :cond_4
    const v0, 0x74726b6e

    .line 169
    .line 170
    .line 171
    if-ne v13, v0, :cond_5

    .line 172
    .line 173
    const-string v0, "TRCK"

    .line 174
    .line 175
    invoke-static {v13, v1, v0}, LT0/w;->f(ILX/s;Ljava/lang/String;)LN0/n;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    goto :goto_3

    .line 180
    :cond_5
    const v0, 0x746d706f

    .line 181
    .line 182
    .line 183
    if-ne v13, v0, :cond_6

    .line 184
    .line 185
    const-string v0, "TBPM"

    .line 186
    .line 187
    invoke-static {v13, v0, v1, v11, v3}, LT0/w;->h(ILjava/lang/String;LX/s;ZZ)LN0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    goto :goto_3

    .line 192
    :cond_6
    const v0, 0x6370696c

    .line 193
    .line 194
    .line 195
    if-ne v13, v0, :cond_7

    .line 196
    .line 197
    const-string v0, "TCMP"

    .line 198
    .line 199
    invoke-static {v13, v0, v1, v11, v11}, LT0/w;->h(ILjava/lang/String;LX/s;ZZ)LN0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    goto :goto_3

    .line 204
    :cond_7
    const v0, 0x636f7672

    .line 205
    .line 206
    .line 207
    if-ne v13, v0, :cond_8

    .line 208
    .line 209
    invoke-static {v1}, LT0/w;->e(LX/s;)LN0/a;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    goto :goto_3

    .line 214
    :cond_8
    const v0, 0x61415254

    .line 215
    .line 216
    .line 217
    if-ne v13, v0, :cond_9

    .line 218
    .line 219
    const-string v0, "TPE2"

    .line 220
    .line 221
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    goto :goto_3

    .line 226
    :cond_9
    const v0, 0x736f6e6d

    .line 227
    .line 228
    .line 229
    if-ne v13, v0, :cond_a

    .line 230
    .line 231
    const-string v0, "TSOT"

    .line 232
    .line 233
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    goto :goto_3

    .line 238
    :cond_a
    const v0, 0x736f616c

    .line 239
    .line 240
    .line 241
    if-ne v13, v0, :cond_b

    .line 242
    .line 243
    const-string v0, "TSOA"

    .line 244
    .line 245
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    goto :goto_3

    .line 250
    :cond_b
    const v0, 0x736f6172

    .line 251
    .line 252
    .line 253
    if-ne v13, v0, :cond_c

    .line 254
    .line 255
    const-string v0, "TSOP"

    .line 256
    .line 257
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    goto :goto_3

    .line 262
    :cond_c
    const v0, 0x736f6161

    .line 263
    .line 264
    .line 265
    if-ne v13, v0, :cond_d

    .line 266
    .line 267
    const-string v0, "TSO2"

    .line 268
    .line 269
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 270
    .line 271
    .line 272
    move-result-object v9

    .line 273
    goto :goto_3

    .line 274
    :cond_d
    const v0, 0x736f636f

    .line 275
    .line 276
    .line 277
    if-ne v13, v0, :cond_e

    .line 278
    .line 279
    const-string v0, "TSOC"

    .line 280
    .line 281
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    goto/16 :goto_3

    .line 286
    .line 287
    :cond_e
    const v0, 0x72746e67

    .line 288
    .line 289
    .line 290
    if-ne v13, v0, :cond_f

    .line 291
    .line 292
    const-string v0, "ITUNESADVISORY"

    .line 293
    .line 294
    invoke-static {v13, v0, v1, v3, v3}, LT0/w;->h(ILjava/lang/String;LX/s;ZZ)LN0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    goto/16 :goto_3

    .line 299
    .line 300
    :cond_f
    const v0, 0x70676170

    .line 301
    .line 302
    .line 303
    if-ne v13, v0, :cond_10

    .line 304
    .line 305
    const-string v0, "ITUNESGAPLESS"

    .line 306
    .line 307
    invoke-static {v13, v0, v1, v3, v11}, LT0/w;->h(ILjava/lang/String;LX/s;ZZ)LN0/i;

    .line 308
    .line 309
    .line 310
    move-result-object v9

    .line 311
    goto/16 :goto_3

    .line 312
    .line 313
    :cond_10
    const v0, 0x736f736e

    .line 314
    .line 315
    .line 316
    if-ne v13, v0, :cond_11

    .line 317
    .line 318
    const-string v0, "TVSHOWSORT"

    .line 319
    .line 320
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    goto/16 :goto_3

    .line 325
    .line 326
    :cond_11
    const v0, 0x74767368

    .line 327
    .line 328
    .line 329
    if-ne v13, v0, :cond_12

    .line 330
    .line 331
    const-string v0, "TVSHOW"

    .line 332
    .line 333
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 334
    .line 335
    .line 336
    move-result-object v9

    .line 337
    goto/16 :goto_3

    .line 338
    .line 339
    :cond_12
    const v0, 0x2d2d2d2d

    .line 340
    .line 341
    .line 342
    if-ne v13, v0, :cond_19

    .line 343
    .line 344
    move-object v0, v12

    .line 345
    move-object v8, v0

    .line 346
    const/4 v9, -0x1

    .line 347
    const/4 v10, -0x1

    .line 348
    :goto_4
    iget v13, v1, LX/s;->b:I

    .line 349
    .line 350
    if-ge v13, v15, :cond_16

    .line 351
    .line 352
    invoke-virtual {v1}, LX/s;->m()I

    .line 353
    .line 354
    .line 355
    move-result v14

    .line 356
    invoke-virtual {v1}, LX/s;->m()I

    .line 357
    .line 358
    .line 359
    move-result v12

    .line 360
    const/4 v3, 0x4

    .line 361
    invoke-virtual {v1, v3}, LX/s;->N(I)V

    .line 362
    .line 363
    .line 364
    const v3, 0x6d65616e

    .line 365
    .line 366
    .line 367
    if-ne v12, v3, :cond_13

    .line 368
    .line 369
    add-int/lit8 v14, v14, -0xc

    .line 370
    .line 371
    invoke-virtual {v1, v14}, LX/s;->v(I)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    goto :goto_5

    .line 376
    :cond_13
    const v3, 0x6e616d65

    .line 377
    .line 378
    .line 379
    if-ne v12, v3, :cond_14

    .line 380
    .line 381
    add-int/lit8 v14, v14, -0xc

    .line 382
    .line 383
    invoke-virtual {v1, v14}, LX/s;->v(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v8

    .line 387
    goto :goto_5

    .line 388
    :cond_14
    const v3, 0x64617461

    .line 389
    .line 390
    .line 391
    if-ne v12, v3, :cond_15

    .line 392
    .line 393
    move v9, v13

    .line 394
    move v10, v14

    .line 395
    :cond_15
    add-int/lit8 v14, v14, -0xc

    .line 396
    .line 397
    invoke-virtual {v1, v14}, LX/s;->N(I)V

    .line 398
    .line 399
    .line 400
    :goto_5
    const/4 v3, 0x0

    .line 401
    const/4 v12, 0x0

    .line 402
    goto :goto_4

    .line 403
    :cond_16
    if-eqz v0, :cond_18

    .line 404
    .line 405
    if-eqz v8, :cond_18

    .line 406
    .line 407
    const/4 v3, -0x1

    .line 408
    if-ne v9, v3, :cond_17

    .line 409
    .line 410
    goto :goto_6

    .line 411
    :cond_17
    invoke-virtual {v1, v9}, LX/s;->M(I)V

    .line 412
    .line 413
    .line 414
    const/16 v9, 0x10

    .line 415
    .line 416
    invoke-virtual {v1, v9}, LX/s;->N(I)V

    .line 417
    .line 418
    .line 419
    add-int/lit8 v10, v10, -0x10

    .line 420
    .line 421
    invoke-virtual {v1, v10}, LX/s;->v(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    new-instance v10, LN0/k;

    .line 426
    .line 427
    invoke-direct {v10, v0, v8, v9}, LN0/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 428
    .line 429
    .line 430
    move-object v9, v10

    .line 431
    goto :goto_7

    .line 432
    :cond_18
    const/4 v3, -0x1

    .line 433
    :goto_6
    const/4 v9, 0x0

    .line 434
    :goto_7
    invoke-virtual {v1, v15}, LX/s;->M(I)V

    .line 435
    .line 436
    .line 437
    goto/16 :goto_c

    .line 438
    .line 439
    :cond_19
    const/4 v3, -0x1

    .line 440
    goto/16 :goto_9

    .line 441
    .line 442
    :goto_8
    const v0, 0xffffff

    .line 443
    .line 444
    .line 445
    and-int/2addr v0, v13

    .line 446
    const v10, 0x636d74

    .line 447
    .line 448
    .line 449
    if-ne v0, v10, :cond_1a

    .line 450
    .line 451
    :try_start_2
    invoke-static {v13, v1}, LT0/w;->d(ILX/s;)LN0/e;

    .line 452
    .line 453
    .line 454
    move-result-object v9

    .line 455
    goto :goto_7

    .line 456
    :cond_1a
    const v10, 0x6e616d

    .line 457
    .line 458
    .line 459
    if-eq v0, v10, :cond_27

    .line 460
    .line 461
    const v10, 0x74726b

    .line 462
    .line 463
    .line 464
    if-ne v0, v10, :cond_1b

    .line 465
    .line 466
    goto/16 :goto_b

    .line 467
    .line 468
    :cond_1b
    const v10, 0x636f6d

    .line 469
    .line 470
    .line 471
    if-eq v0, v10, :cond_26

    .line 472
    .line 473
    const v10, 0x777274

    .line 474
    .line 475
    .line 476
    if-ne v0, v10, :cond_1c

    .line 477
    .line 478
    goto/16 :goto_a

    .line 479
    .line 480
    :cond_1c
    const v10, 0x646179

    .line 481
    .line 482
    .line 483
    if-ne v0, v10, :cond_1d

    .line 484
    .line 485
    const-string v0, "TDRC"

    .line 486
    .line 487
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 488
    .line 489
    .line 490
    move-result-object v9

    .line 491
    goto :goto_7

    .line 492
    :cond_1d
    const v10, 0x415254

    .line 493
    .line 494
    .line 495
    if-ne v0, v10, :cond_1e

    .line 496
    .line 497
    const-string v0, "TPE1"

    .line 498
    .line 499
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 500
    .line 501
    .line 502
    move-result-object v9

    .line 503
    goto :goto_7

    .line 504
    :cond_1e
    const v10, 0x746f6f

    .line 505
    .line 506
    .line 507
    if-ne v0, v10, :cond_1f

    .line 508
    .line 509
    const-string v0, "TSSE"

    .line 510
    .line 511
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 512
    .line 513
    .line 514
    move-result-object v9

    .line 515
    goto :goto_7

    .line 516
    :cond_1f
    const v10, 0x616c62

    .line 517
    .line 518
    .line 519
    if-ne v0, v10, :cond_20

    .line 520
    .line 521
    const-string v0, "TALB"

    .line 522
    .line 523
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 524
    .line 525
    .line 526
    move-result-object v9

    .line 527
    goto :goto_7

    .line 528
    :cond_20
    const v10, 0x6c7972

    .line 529
    .line 530
    .line 531
    if-ne v0, v10, :cond_21

    .line 532
    .line 533
    const-string v0, "USLT"

    .line 534
    .line 535
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 536
    .line 537
    .line 538
    move-result-object v9

    .line 539
    goto :goto_7

    .line 540
    :cond_21
    const v10, 0x67656e

    .line 541
    .line 542
    .line 543
    if-ne v0, v10, :cond_22

    .line 544
    .line 545
    invoke-static {v13, v1, v8}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 546
    .line 547
    .line 548
    move-result-object v9

    .line 549
    goto :goto_7

    .line 550
    :cond_22
    const v8, 0x677270

    .line 551
    .line 552
    .line 553
    if-ne v0, v8, :cond_23

    .line 554
    .line 555
    const-string v0, "TIT1"

    .line 556
    .line 557
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 558
    .line 559
    .line 560
    move-result-object v9

    .line 561
    goto :goto_7

    .line 562
    :cond_23
    const v8, 0x6d766e

    .line 563
    .line 564
    .line 565
    if-ne v0, v8, :cond_24

    .line 566
    .line 567
    const-string v0, "MVNM"

    .line 568
    .line 569
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 570
    .line 571
    .line 572
    move-result-object v9

    .line 573
    goto/16 :goto_7

    .line 574
    .line 575
    :cond_24
    const v8, 0x6d7669

    .line 576
    .line 577
    .line 578
    if-ne v0, v8, :cond_25

    .line 579
    .line 580
    const-string v0, "MVIN"

    .line 581
    .line 582
    const/4 v8, 0x0

    .line 583
    invoke-static {v13, v0, v1, v11, v8}, LT0/w;->h(ILjava/lang/String;LX/s;ZZ)LN0/i;

    .line 584
    .line 585
    .line 586
    move-result-object v9

    .line 587
    goto/16 :goto_7

    .line 588
    .line 589
    :cond_25
    :goto_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 590
    .line 591
    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    invoke-static {v13}, LY/f;->c(I)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v8

    .line 598
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    invoke-static {v9, v0}, LX/a;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 606
    .line 607
    .line 608
    invoke-virtual {v1, v15}, LX/s;->M(I)V

    .line 609
    .line 610
    .line 611
    const/4 v9, 0x0

    .line 612
    goto :goto_c

    .line 613
    :cond_26
    :goto_a
    :try_start_3
    const-string v0, "TCOM"

    .line 614
    .line 615
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 616
    .line 617
    .line 618
    move-result-object v9

    .line 619
    goto/16 :goto_7

    .line 620
    .line 621
    :cond_27
    :goto_b
    const-string v0, "TIT2"

    .line 622
    .line 623
    invoke-static {v13, v1, v0}, LT0/w;->j(ILX/s;Ljava/lang/String;)LN0/n;

    .line 624
    .line 625
    .line 626
    move-result-object v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 627
    goto/16 :goto_7

    .line 628
    .line 629
    :goto_c
    if-eqz v9, :cond_28

    .line 630
    .line 631
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    :cond_28
    const/16 v0, 0x8

    .line 635
    .line 636
    const/4 v3, 0x0

    .line 637
    const/4 v12, 0x0

    .line 638
    goto/16 :goto_2

    .line 639
    .line 640
    :goto_d
    invoke-virtual {v1, v15}, LX/s;->M(I)V

    .line 641
    .line 642
    .line 643
    throw v0

    .line 644
    :cond_29
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 645
    .line 646
    .line 647
    move-result v0

    .line 648
    if-eqz v0, :cond_2b

    .line 649
    .line 650
    :cond_2a
    const/4 v12, 0x0

    .line 651
    goto :goto_e

    .line 652
    :cond_2b
    new-instance v12, LU/F;

    .line 653
    .line 654
    invoke-direct {v12, v6}, LU/F;-><init>(Ljava/util/List;)V

    .line 655
    .line 656
    .line 657
    goto :goto_e

    .line 658
    :cond_2c
    const/4 v3, -0x1

    .line 659
    add-int/2addr v7, v13

    .line 660
    invoke-virtual {v1, v7}, LX/s;->M(I)V

    .line 661
    .line 662
    .line 663
    const/16 v0, 0x8

    .line 664
    .line 665
    const/4 v3, 0x0

    .line 666
    const/4 v12, 0x0

    .line 667
    goto/16 :goto_1

    .line 668
    .line 669
    :goto_e
    invoke-virtual {v2, v12}, LU/F;->b(LU/F;)LU/F;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    move-object v2, v0

    .line 674
    const/16 v13, 0x8

    .line 675
    .line 676
    :cond_2d
    :goto_f
    const/16 v16, 0x0

    .line 677
    .line 678
    goto/16 :goto_1a

    .line 679
    .line 680
    :cond_2e
    const/4 v3, -0x1

    .line 681
    const v0, 0x736d7461

    .line 682
    .line 683
    .line 684
    const/4 v7, 0x2

    .line 685
    if-ne v6, v0, :cond_3c

    .line 686
    .line 687
    invoke-virtual {v1, v4}, LX/s;->M(I)V

    .line 688
    .line 689
    .line 690
    add-int v0, v4, v5

    .line 691
    .line 692
    const/16 v6, 0xc

    .line 693
    .line 694
    invoke-virtual {v1, v6}, LX/s;->N(I)V

    .line 695
    .line 696
    .line 697
    :goto_10
    iget v8, v1, LX/s;->b:I

    .line 698
    .line 699
    if-ge v8, v0, :cond_3b

    .line 700
    .line 701
    invoke-virtual {v1}, LX/s;->m()I

    .line 702
    .line 703
    .line 704
    move-result v9

    .line 705
    invoke-virtual {v1}, LX/s;->m()I

    .line 706
    .line 707
    .line 708
    move-result v10

    .line 709
    const v12, 0x73617574

    .line 710
    .line 711
    .line 712
    if-ne v10, v12, :cond_3a

    .line 713
    .line 714
    const/16 v10, 0x10

    .line 715
    .line 716
    if-ge v9, v10, :cond_2f

    .line 717
    .line 718
    const/4 v12, 0x0

    .line 719
    const/16 v13, 0x8

    .line 720
    .line 721
    goto/16 :goto_17

    .line 722
    .line 723
    :cond_2f
    const/4 v12, 0x4

    .line 724
    invoke-virtual {v1, v12}, LX/s;->N(I)V

    .line 725
    .line 726
    .line 727
    move v9, v3

    .line 728
    const/4 v3, 0x0

    .line 729
    const/4 v8, 0x0

    .line 730
    :goto_11
    if-ge v3, v7, :cond_32

    .line 731
    .line 732
    invoke-virtual {v1}, LX/s;->z()I

    .line 733
    .line 734
    .line 735
    move-result v10

    .line 736
    invoke-virtual {v1}, LX/s;->z()I

    .line 737
    .line 738
    .line 739
    move-result v12

    .line 740
    if-nez v10, :cond_30

    .line 741
    .line 742
    move v9, v12

    .line 743
    goto :goto_12

    .line 744
    :cond_30
    if-ne v10, v11, :cond_31

    .line 745
    .line 746
    move v8, v12

    .line 747
    :cond_31
    :goto_12
    add-int/lit8 v3, v3, 0x1

    .line 748
    .line 749
    goto :goto_11

    .line 750
    :cond_32
    const v3, -0x7fffffff

    .line 751
    .line 752
    .line 753
    if-ne v9, v6, :cond_33

    .line 754
    .line 755
    const/16 v0, 0xf0

    .line 756
    .line 757
    :goto_13
    const/16 v13, 0x8

    .line 758
    .line 759
    goto :goto_15

    .line 760
    :cond_33
    const/16 v7, 0xd

    .line 761
    .line 762
    if-ne v9, v7, :cond_34

    .line 763
    .line 764
    const/16 v0, 0x78

    .line 765
    .line 766
    goto :goto_13

    .line 767
    :cond_34
    const/16 v7, 0x15

    .line 768
    .line 769
    if-eq v9, v7, :cond_35

    .line 770
    .line 771
    move v0, v3

    .line 772
    goto :goto_13

    .line 773
    :cond_35
    invoke-virtual {v1}, LX/s;->a()I

    .line 774
    .line 775
    .line 776
    move-result v7

    .line 777
    const/16 v13, 0x8

    .line 778
    .line 779
    if-lt v7, v13, :cond_38

    .line 780
    .line 781
    iget v7, v1, LX/s;->b:I

    .line 782
    .line 783
    add-int/2addr v7, v13

    .line 784
    if-le v7, v0, :cond_36

    .line 785
    .line 786
    goto :goto_14

    .line 787
    :cond_36
    invoke-virtual {v1}, LX/s;->m()I

    .line 788
    .line 789
    .line 790
    move-result v0

    .line 791
    invoke-virtual {v1}, LX/s;->m()I

    .line 792
    .line 793
    .line 794
    move-result v7

    .line 795
    if-lt v0, v6, :cond_38

    .line 796
    .line 797
    const v0, 0x73726672

    .line 798
    .line 799
    .line 800
    if-eq v7, v0, :cond_37

    .line 801
    .line 802
    goto :goto_14

    .line 803
    :cond_37
    invoke-virtual {v1}, LX/s;->A()I

    .line 804
    .line 805
    .line 806
    move-result v0

    .line 807
    goto :goto_15

    .line 808
    :cond_38
    :goto_14
    move v0, v3

    .line 809
    :goto_15
    if-ne v0, v3, :cond_39

    .line 810
    .line 811
    :goto_16
    const/4 v12, 0x0

    .line 812
    goto :goto_17

    .line 813
    :cond_39
    new-instance v12, LU/F;

    .line 814
    .line 815
    new-instance v3, LO0/c;

    .line 816
    .line 817
    int-to-float v0, v0

    .line 818
    invoke-direct {v3, v0, v8}, LO0/c;-><init>(FI)V

    .line 819
    .line 820
    .line 821
    new-array v0, v11, [LU/E;

    .line 822
    .line 823
    const/16 v16, 0x0

    .line 824
    .line 825
    aput-object v3, v0, v16

    .line 826
    .line 827
    invoke-direct {v12, v0}, LU/F;-><init>([LU/E;)V

    .line 828
    .line 829
    .line 830
    goto :goto_17

    .line 831
    :cond_3a
    const/16 v10, 0x10

    .line 832
    .line 833
    const/4 v12, 0x4

    .line 834
    const/16 v13, 0x8

    .line 835
    .line 836
    add-int/2addr v8, v9

    .line 837
    invoke-virtual {v1, v8}, LX/s;->M(I)V

    .line 838
    .line 839
    .line 840
    goto/16 :goto_10

    .line 841
    .line 842
    :cond_3b
    const/16 v13, 0x8

    .line 843
    .line 844
    goto :goto_16

    .line 845
    :goto_17
    invoke-virtual {v2, v12}, LU/F;->b(LU/F;)LU/F;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    move-object v2, v0

    .line 850
    goto/16 :goto_f

    .line 851
    .line 852
    :cond_3c
    const/16 v13, 0x8

    .line 853
    .line 854
    const v0, -0x56878686

    .line 855
    .line 856
    .line 857
    if-ne v6, v0, :cond_2d

    .line 858
    .line 859
    invoke-virtual {v1}, LX/s;->w()S

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    invoke-virtual {v1, v7}, LX/s;->N(I)V

    .line 864
    .line 865
    .line 866
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 867
    .line 868
    invoke-virtual {v1, v0, v3}, LX/s;->x(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v0

    .line 872
    const/16 v3, 0x2b

    .line 873
    .line 874
    invoke-virtual {v0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 875
    .line 876
    .line 877
    move-result v3

    .line 878
    const/16 v6, 0x2d

    .line 879
    .line 880
    invoke-virtual {v0, v6}, Ljava/lang/String;->lastIndexOf(I)I

    .line 881
    .line 882
    .line 883
    move-result v6

    .line 884
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 885
    .line 886
    .line 887
    move-result v3

    .line 888
    const/4 v8, 0x0

    .line 889
    :try_start_4
    invoke-virtual {v0, v8, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v6
    :try_end_4
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_1

    .line 893
    :try_start_5
    invoke-static {v6}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 894
    .line 895
    .line 896
    move-result v6

    .line 897
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 898
    .line 899
    .line 900
    move-result v7

    .line 901
    sub-int/2addr v7, v11

    .line 902
    invoke-virtual {v0, v3, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 907
    .line 908
    .line 909
    move-result v0

    .line 910
    new-instance v3, LU/F;

    .line 911
    .line 912
    new-instance v7, LY/g;

    .line 913
    .line 914
    invoke-direct {v7, v6, v0}, LY/g;-><init>(FF)V

    .line 915
    .line 916
    .line 917
    new-array v0, v11, [LU/E;
    :try_end_5
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_0

    .line 918
    .line 919
    const/16 v16, 0x0

    .line 920
    .line 921
    :try_start_6
    aput-object v7, v0, v16

    .line 922
    .line 923
    invoke-direct {v3, v0}, LU/F;-><init>([LU/E;)V
    :try_end_6
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/lang/NumberFormatException; {:try_start_6 .. :try_end_6} :catch_2

    .line 924
    .line 925
    .line 926
    move-object v12, v3

    .line 927
    goto :goto_19

    .line 928
    :catch_0
    const/16 v16, 0x0

    .line 929
    .line 930
    goto :goto_18

    .line 931
    :catch_1
    move/from16 v16, v8

    .line 932
    .line 933
    :catch_2
    :goto_18
    const/4 v12, 0x0

    .line 934
    :goto_19
    invoke-virtual {v2, v12}, LU/F;->b(LU/F;)LU/F;

    .line 935
    .line 936
    .line 937
    move-result-object v0

    .line 938
    move-object v2, v0

    .line 939
    :goto_1a
    add-int/2addr v4, v5

    .line 940
    invoke-virtual {v1, v4}, LX/s;->M(I)V

    .line 941
    .line 942
    .line 943
    move v0, v13

    .line 944
    move/from16 v3, v16

    .line 945
    .line 946
    goto/16 :goto_0

    .line 947
    .line 948
    :cond_3d
    return-object v2
.end method
