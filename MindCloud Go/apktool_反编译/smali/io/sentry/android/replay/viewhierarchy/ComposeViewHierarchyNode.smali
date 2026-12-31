.class public final Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "UseRequiresApi"
    }
.end annotation

.annotation build Landroid/annotation/TargetApi;
    value = 0x1a
.end annotation

.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;

.field private static _rootCoordinates:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/compose/ui/layout/LayoutCoordinates;",
            ">;"
        }
    .end annotation
.end field

.field private static final getCollapsedSemanticsMethod$delegate:Lw3/a;

.field private static semanticsRetrievalErrorLogged:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;

    .line 7
    .line 8
    sget-object v0, Lw3/b;->k:[Lw3/b;

    .line 9
    .line 10
    sget-object v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode$getCollapsedSemanticsMethod$2;

    .line 11
    .line 12
    invoke-static {v0}, Lw/k;->g(LJ3/a;)Lw3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->getCollapsedSemanticsMethod$delegate:Lw3/a;

    .line 17
    .line 18
    const/16 v0, 0x8

    .line 19
    .line 20
    sput v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->$stable:I

    .line 21
    .line 22
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final fromComposeNode(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;IZLio/sentry/SentryMaskingOptions;Lio/sentry/ILogger;)Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->isPlaced()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_1c

    .line 14
    .line 15
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->isAttached()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1c

    .line 20
    .line 21
    if-eqz p4, :cond_0

    .line 22
    .line 23
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getCoordinates()Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-static {v5}, Landroidx/compose/ui/layout/LayoutCoordinatesKt;->findRootCoordinates(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-direct {v3, v5}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sput-object v3, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->_rootCoordinates:Ljava/lang/ref/WeakReference;

    .line 37
    .line 38
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getCoordinates()Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    sget-object v5, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->_rootCoordinates:Ljava/lang/ref/WeakReference;

    .line 43
    .line 44
    if-eqz v5, :cond_1

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    check-cast v5, Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v5, 0x0

    .line 54
    :goto_0
    invoke-static {v3, v5}, Lio/sentry/android/replay/util/NodesKt;->boundsInWindow(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroid/graphics/Rect;

    .line 55
    .line 56
    .line 57
    move-result-object v13

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x1

    .line 60
    :try_start_0
    invoke-static {v2}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->retrieveSemanticsConfiguration$sentry_android_replay_release(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 61
    .line 62
    .line 63
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    sget-object v8, Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;

    .line 65
    .line 66
    invoke-virtual {v8, v2}, Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;->isTransparent(Landroidx/compose/ui/node/LayoutNode;)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-nez v8, :cond_3

    .line 71
    .line 72
    if-eqz v7, :cond_2

    .line 73
    .line 74
    sget-object v8, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 75
    .line 76
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/SemanticsProperties;->getInvisibleToUser()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v7, v8}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    if-nez v8, :cond_3

    .line 85
    .line 86
    :cond_2
    invoke-virtual {v13}, Landroid/graphics/Rect;->height()I

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-lez v8, :cond_3

    .line 91
    .line 92
    invoke-virtual {v13}, Landroid/graphics/Rect;->width()I

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-lez v8, :cond_3

    .line 97
    .line 98
    move v12, v6

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move v12, v5

    .line 101
    :goto_1
    if-eqz v7, :cond_4

    .line 102
    .line 103
    sget-object v8, Landroidx/compose/ui/semantics/SemanticsActions;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsActions;

    .line 104
    .line 105
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/SemanticsActions;->getSetText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-virtual {v7, v8}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-ne v8, v6, :cond_4

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    if-eqz v7, :cond_5

    .line 117
    .line 118
    sget-object v8, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 119
    .line 120
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/SemanticsProperties;->getEditableText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-virtual {v7, v8}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-ne v8, v6, :cond_5

    .line 129
    .line 130
    :goto_2
    move v8, v6

    .line 131
    goto :goto_3

    .line 132
    :cond_5
    move v8, v5

    .line 133
    :goto_3
    if-eqz v7, :cond_6

    .line 134
    .line 135
    sget-object v10, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 136
    .line 137
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/SemanticsProperties;->getText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-virtual {v7, v10}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    if-ne v10, v6, :cond_6

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_6
    if-eqz v8, :cond_11

    .line 149
    .line 150
    :goto_4
    if-eqz v12, :cond_7

    .line 151
    .line 152
    invoke-direct {v1, v7, v5, v0}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->shouldMask(Landroidx/compose/ui/semantics/SemanticsConfiguration;ZLio/sentry/SentryMaskingOptions;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_7

    .line 157
    .line 158
    move v14, v6

    .line 159
    goto :goto_5

    .line 160
    :cond_7
    move v14, v5

    .line 161
    :goto_5
    if-eqz v9, :cond_8

    .line 162
    .line 163
    invoke-virtual {v9, v6}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->setImportantForCaptureToAncestors(Z)V

    .line 164
    .line 165
    .line 166
    :cond_8
    new-instance v0, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    if-eqz v7, :cond_9

    .line 172
    .line 173
    sget-object v6, Landroidx/compose/ui/semantics/SemanticsActions;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsActions;

    .line 174
    .line 175
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/SemanticsActions;->getGetTextLayoutResult()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    invoke-static {v7, v6}, Landroidx/compose/ui/semantics/SemanticsConfigurationKt;->getOrNull(Landroidx/compose/ui/semantics/SemanticsConfiguration;Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    check-cast v6, Landroidx/compose/ui/semantics/AccessibilityAction;

    .line 184
    .line 185
    if-eqz v6, :cond_9

    .line 186
    .line 187
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/AccessibilityAction;->getAction()Lkotlin/Function;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 192
    .line 193
    if-eqz v6, :cond_9

    .line 194
    .line 195
    invoke-interface {v6, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    check-cast v6, Ljava/lang/Boolean;

    .line 200
    .line 201
    :cond_9
    invoke-static {v0}, Lx3/g;->t(Ljava/util/List;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Landroidx/compose/ui/text/TextLayoutResult;

    .line 206
    .line 207
    if-eqz v0, :cond_a

    .line 208
    .line 209
    invoke-virtual {v0}, Landroidx/compose/ui/text/TextLayoutResult;->getLayoutInput()Landroidx/compose/ui/text/TextLayoutInput;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    if-eqz v6, :cond_a

    .line 214
    .line 215
    invoke-virtual {v6}, Landroidx/compose/ui/text/TextLayoutInput;->getStyle()Landroidx/compose/ui/text/TextStyle;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    if-eqz v6, :cond_a

    .line 220
    .line 221
    invoke-virtual {v6}, Landroidx/compose/ui/text/TextStyle;->getColor-0d7_KjU()J

    .line 222
    .line 223
    .line 224
    move-result-wide v6

    .line 225
    invoke-static {v6, v7}, Landroidx/compose/ui/graphics/Color;->box-impl(J)Landroidx/compose/ui/graphics/Color;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    goto :goto_6

    .line 230
    :cond_a
    const/4 v6, 0x0

    .line 231
    :goto_6
    if-eqz v6, :cond_b

    .line 232
    .line 233
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 234
    .line 235
    .line 236
    move-result-wide v10

    .line 237
    const-wide/16 v15, 0x10

    .line 238
    .line 239
    cmp-long v7, v10, v15

    .line 240
    .line 241
    if-nez v7, :cond_b

    .line 242
    .line 243
    invoke-static {v2}, Lio/sentry/android/replay/util/NodesKt;->findTextColor(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/graphics/Color;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    :cond_b
    if-eqz v0, :cond_c

    .line 248
    .line 249
    invoke-virtual {v0}, Landroidx/compose/ui/text/TextLayoutResult;->getLayoutInput()Landroidx/compose/ui/text/TextLayoutInput;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    if-eqz v7, :cond_c

    .line 254
    .line 255
    invoke-virtual {v7}, Landroidx/compose/ui/text/TextLayoutInput;->getStyle()Landroidx/compose/ui/text/TextStyle;

    .line 256
    .line 257
    .line 258
    move-result-object v7

    .line 259
    if-eqz v7, :cond_c

    .line 260
    .line 261
    invoke-virtual {v7}, Landroidx/compose/ui/text/TextStyle;->getFontSize-XSAIIZE()J

    .line 262
    .line 263
    .line 264
    move-result-wide v10

    .line 265
    invoke-static {v10, v11}, Landroidx/compose/ui/unit/TextUnit;->box-impl(J)Landroidx/compose/ui/unit/TextUnit;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    goto :goto_7

    .line 270
    :cond_c
    const/4 v7, 0x0

    .line 271
    :goto_7
    sget-object v10, Landroidx/compose/ui/unit/TextUnit;->Companion:Landroidx/compose/ui/unit/TextUnit$Companion;

    .line 272
    .line 273
    invoke-virtual {v10}, Landroidx/compose/ui/unit/TextUnit$Companion;->getUnspecified-XSAIIZE()J

    .line 274
    .line 275
    .line 276
    move-result-wide v10

    .line 277
    const/4 v15, 0x0

    .line 278
    if-nez v7, :cond_d

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_d
    invoke-virtual {v7}, Landroidx/compose/ui/unit/TextUnit;->unbox-impl()J

    .line 282
    .line 283
    .line 284
    move-result-wide v3

    .line 285
    invoke-static {v3, v4, v10, v11}, Landroidx/compose/ui/unit/TextUnit;->equals-impl0(JJ)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    :goto_8
    new-instance v2, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$TextViewHierarchyNode;

    .line 290
    .line 291
    if-eqz v0, :cond_e

    .line 292
    .line 293
    if-nez v8, :cond_e

    .line 294
    .line 295
    if-nez v5, :cond_e

    .line 296
    .line 297
    new-instance v4, Lio/sentry/android/replay/util/ComposeTextLayout;

    .line 298
    .line 299
    invoke-direct {v4, v0}, Lio/sentry/android/replay/util/ComposeTextLayout;-><init>(Landroidx/compose/ui/text/TextLayoutResult;)V

    .line 300
    .line 301
    .line 302
    goto :goto_9

    .line 303
    :cond_e
    move-object v4, v15

    .line 304
    :goto_9
    if-eqz v6, :cond_f

    .line 305
    .line 306
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 307
    .line 308
    .line 309
    move-result-wide v5

    .line 310
    invoke-static {v5, v6}, Landroidx/compose/ui/graphics/ColorKt;->toArgb-8_81llA(J)I

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    invoke-static {v0}, Lio/sentry/android/replay/util/ViewsKt;->toOpaque(I)I

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    move-object v3, v4

    .line 323
    move-object v4, v0

    .line 324
    :goto_a
    move-object/from16 v8, p1

    .line 325
    .line 326
    goto :goto_b

    .line 327
    :cond_f
    move-object v3, v4

    .line 328
    move-object v4, v15

    .line 329
    goto :goto_a

    .line 330
    :goto_b
    iget v0, v13, Landroid/graphics/Rect;->left:I

    .line 331
    .line 332
    int-to-float v7, v0

    .line 333
    iget v0, v13, Landroid/graphics/Rect;->top:I

    .line 334
    .line 335
    int-to-float v0, v0

    .line 336
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 337
    .line 338
    .line 339
    move-result v9

    .line 340
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 341
    .line 342
    .line 343
    move-result v10

    .line 344
    if-eqz p2, :cond_10

    .line 345
    .line 346
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->getElevation()F

    .line 347
    .line 348
    .line 349
    move-result v5

    .line 350
    move v11, v5

    .line 351
    goto :goto_c

    .line 352
    :cond_10
    const/4 v11, 0x0

    .line 353
    :goto_c
    const/16 v18, 0xc

    .line 354
    .line 355
    const/16 v19, 0x0

    .line 356
    .line 357
    const/4 v5, 0x0

    .line 358
    const/4 v6, 0x0

    .line 359
    const/4 v15, 0x1

    .line 360
    move v8, v0

    .line 361
    move/from16 v16, v12

    .line 362
    .line 363
    move-object/from16 v17, v13

    .line 364
    .line 365
    move-object/from16 v13, p2

    .line 366
    .line 367
    move/from16 v12, p3

    .line 368
    .line 369
    invoke-direct/range {v2 .. v19}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$TextViewHierarchyNode;-><init>(Lio/sentry/android/replay/util/TextLayout;Ljava/lang/Integer;IIFFIIFILio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;ZZZLandroid/graphics/Rect;ILK3/f;)V

    .line 370
    .line 371
    .line 372
    return-object v2

    .line 373
    :cond_11
    move-object v8, v2

    .line 374
    invoke-static {v8}, Lio/sentry/android/replay/util/NodesKt;->findPainter(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/graphics/painter/Painter;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    if-eqz v2, :cond_16

    .line 379
    .line 380
    if-eqz v12, :cond_12

    .line 381
    .line 382
    invoke-direct {v1, v7, v6, v0}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->shouldMask(Landroidx/compose/ui/semantics/SemanticsConfiguration;ZLio/sentry/SentryMaskingOptions;)Z

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    if-eqz v0, :cond_12

    .line 387
    .line 388
    move v0, v6

    .line 389
    goto :goto_d

    .line 390
    :cond_12
    move v0, v5

    .line 391
    :goto_d
    if-eqz v9, :cond_13

    .line 392
    .line 393
    invoke-virtual {v9, v6}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->setImportantForCaptureToAncestors(Z)V

    .line 394
    .line 395
    .line 396
    :cond_13
    iget v3, v13, Landroid/graphics/Rect;->left:I

    .line 397
    .line 398
    int-to-float v3, v3

    .line 399
    iget v4, v13, Landroid/graphics/Rect;->top:I

    .line 400
    .line 401
    int-to-float v4, v4

    .line 402
    move v10, v5

    .line 403
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    move v11, v6

    .line 408
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    if-eqz v9, :cond_14

    .line 413
    .line 414
    invoke-virtual {v9}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->getElevation()F

    .line 415
    .line 416
    .line 417
    move-result v7

    .line 418
    goto :goto_e

    .line 419
    :cond_14
    const/4 v7, 0x0

    .line 420
    :goto_e
    if-eqz v0, :cond_15

    .line 421
    .line 422
    invoke-static {v2}, Lio/sentry/android/replay/util/NodesKt;->isMaskable(Landroidx/compose/ui/graphics/painter/Painter;)Z

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    if-eqz v0, :cond_15

    .line 427
    .line 428
    move v10, v11

    .line 429
    :cond_15
    new-instance v2, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$ImageViewHierarchyNode;

    .line 430
    .line 431
    const/4 v11, 0x1

    .line 432
    move/from16 v8, p3

    .line 433
    .line 434
    invoke-direct/range {v2 .. v13}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$ImageViewHierarchyNode;-><init>(FFIIFILio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;ZZZLandroid/graphics/Rect;)V

    .line 435
    .line 436
    .line 437
    return-object v2

    .line 438
    :cond_16
    move v10, v5

    .line 439
    move v11, v6

    .line 440
    if-eqz v12, :cond_17

    .line 441
    .line 442
    invoke-direct {v1, v7, v10, v0}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->shouldMask(Landroidx/compose/ui/semantics/SemanticsConfiguration;ZLio/sentry/SentryMaskingOptions;)Z

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    if-eqz v0, :cond_17

    .line 447
    .line 448
    move v10, v11

    .line 449
    :cond_17
    new-instance v2, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$GenericViewHierarchyNode;

    .line 450
    .line 451
    iget v0, v13, Landroid/graphics/Rect;->left:I

    .line 452
    .line 453
    int-to-float v3, v0

    .line 454
    iget v0, v13, Landroid/graphics/Rect;->top:I

    .line 455
    .line 456
    int-to-float v4, v0

    .line 457
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 462
    .line 463
    .line 464
    move-result v6

    .line 465
    if-eqz p2, :cond_18

    .line 466
    .line 467
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->getElevation()F

    .line 468
    .line 469
    .line 470
    move-result v0

    .line 471
    move v7, v0

    .line 472
    goto :goto_f

    .line 473
    :cond_18
    const/4 v7, 0x0

    .line 474
    :goto_f
    const/4 v11, 0x0

    .line 475
    move-object/from16 v9, p2

    .line 476
    .line 477
    move/from16 v8, p3

    .line 478
    .line 479
    invoke-direct/range {v2 .. v13}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$GenericViewHierarchyNode;-><init>(FFIIFILio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;ZZZLandroid/graphics/Rect;)V

    .line 480
    .line 481
    .line 482
    return-object v2

    .line 483
    :catchall_0
    move-exception v0

    .line 484
    move-object v8, v2

    .line 485
    move v10, v5

    .line 486
    move v11, v6

    .line 487
    sget-boolean v2, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->semanticsRetrievalErrorLogged:Z

    .line 488
    .line 489
    if-nez v2, :cond_19

    .line 490
    .line 491
    sput-boolean v11, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->semanticsRetrievalErrorLogged:Z

    .line 492
    .line 493
    sget-object v2, Lio/sentry/SentryLevel;->ERROR:Lio/sentry/SentryLevel;

    .line 494
    .line 495
    const-string v3, "Error retrieving semantics information from Compose tree. Most likely you\'re using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.10.2.\nIf you\'re using a newer version, please open a github issue with the version\nyou\'re using, so we can add support for it."

    .line 496
    .line 497
    new-array v4, v10, [Ljava/lang/Object;

    .line 498
    .line 499
    move-object/from16 v5, p6

    .line 500
    .line 501
    invoke-interface {v5, v2, v0, v3, v4}, Lio/sentry/ILogger;->log(Lio/sentry/SentryLevel;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    :cond_19
    new-instance v2, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$GenericViewHierarchyNode;

    .line 505
    .line 506
    iget v0, v13, Landroid/graphics/Rect;->left:I

    .line 507
    .line 508
    int-to-float v3, v0

    .line 509
    iget v0, v13, Landroid/graphics/Rect;->top:I

    .line 510
    .line 511
    int-to-float v4, v0

    .line 512
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 513
    .line 514
    .line 515
    move-result v5

    .line 516
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 517
    .line 518
    .line 519
    move-result v6

    .line 520
    if-eqz p2, :cond_1a

    .line 521
    .line 522
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->getElevation()F

    .line 523
    .line 524
    .line 525
    move-result v0

    .line 526
    move v7, v0

    .line 527
    goto :goto_10

    .line 528
    :cond_1a
    const/4 v7, 0x0

    .line 529
    :goto_10
    sget-object v0, Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;

    .line 530
    .line 531
    invoke-virtual {v0, v8}, Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;->isTransparent(Landroidx/compose/ui/node/LayoutNode;)Z

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    if-nez v0, :cond_1b

    .line 536
    .line 537
    invoke-virtual {v13}, Landroid/graphics/Rect;->height()I

    .line 538
    .line 539
    .line 540
    move-result v0

    .line 541
    if-lez v0, :cond_1b

    .line 542
    .line 543
    invoke-virtual {v13}, Landroid/graphics/Rect;->width()I

    .line 544
    .line 545
    .line 546
    move-result v0

    .line 547
    if-lez v0, :cond_1b

    .line 548
    .line 549
    move v12, v11

    .line 550
    goto :goto_11

    .line 551
    :cond_1b
    move v12, v10

    .line 552
    :goto_11
    const/4 v10, 0x1

    .line 553
    const/4 v11, 0x0

    .line 554
    move-object/from16 v9, p2

    .line 555
    .line 556
    move/from16 v8, p3

    .line 557
    .line 558
    invoke-direct/range {v2 .. v13}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$GenericViewHierarchyNode;-><init>(FFIIFILio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;ZZZLandroid/graphics/Rect;)V

    .line 559
    .line 560
    .line 561
    return-object v2

    .line 562
    :cond_1c
    const/4 v15, 0x0

    .line 563
    return-object v15
.end method

.method private final getGetCollapsedSemanticsMethod()Ljava/lang/reflect/Method;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->getCollapsedSemanticsMethod$delegate:Lw3/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lw3/a;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/reflect/Method;

    .line 8
    .line 9
    return-object v0
.end method

.method private final getProxyClassName(ZLandroidx/compose/ui/semantics/SemanticsConfiguration;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p1, "android.widget.ImageView"

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    if-eqz p2, :cond_2

    .line 7
    .line 8
    sget-object p1, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/SemanticsProperties;->getText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p2, p1}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    sget-object p1, Landroidx/compose/ui/semantics/SemanticsActions;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsActions;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/SemanticsActions;->getSetText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p2, p1}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    sget-object p1, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/SemanticsProperties;->getEditableText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p2, p1}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    :cond_1
    const-string p1, "android.widget.TextView"

    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_2
    const-string p1, "android.view.View"

    .line 48
    .line 49
    return-object p1
.end method

.method private static synthetic get_rootCoordinates$annotations()V
    .locals 0

    return-void
.end method

.method public static final retrieveSemanticsConfiguration$sentry_android_replay_release(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/semantics/SemanticsConfiguration;
    .locals 2

    .line 1
    const-string v0, "node"

    .line 2
    .line 3
    invoke-static {p0, v0}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getSemanticsConfiguration()Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 7
    .line 8
    .line 9
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    return-object p0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    sget-object v1, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;

    .line 13
    .line 14
    invoke-direct {v1}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->getGetCollapsedSemanticsMethod()Ljava/lang/reflect/Method;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    sget-object v0, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;

    .line 21
    .line 22
    invoke-direct {v0}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->getGetCollapsedSemanticsMethod()Ljava/lang/reflect/Method;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, LK3/i;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_0
    throw v0
.end method

.method private final shouldMask(Landroidx/compose/ui/semantics/SemanticsConfiguration;ZLio/sentry/SentryMaskingOptions;)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Lio/sentry/android/replay/SentryReplayModifiers;->INSTANCE:Lio/sentry/android/replay/SentryReplayModifiers;

    .line 4
    .line 5
    invoke-virtual {v0}, Lio/sentry/android/replay/SentryReplayModifiers;->getSentryPrivacy()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/SemanticsConfigurationKt;->getOrNull(Landroidx/compose/ui/semantics/SemanticsConfiguration;Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    const-string v1, "unmask"

    .line 18
    .line 19
    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p3}, Lio/sentry/SentryMaskingOptions;->trackCustomMasking()V

    .line 27
    .line 28
    .line 29
    return v2

    .line 30
    :cond_1
    const-string v1, "mask"

    .line 31
    .line 32
    invoke-static {v0, v1}, LK3/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p3}, Lio/sentry/SentryMaskingOptions;->trackCustomMasking()V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_2
    invoke-direct {p0, p2, p1}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->getProxyClassName(ZLandroidx/compose/ui/semantics/SemanticsConfiguration;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p3}, Lio/sentry/SentryMaskingOptions;->getUnmaskViewClasses()Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-eqz p2, :cond_3

    .line 56
    .line 57
    return v2

    .line 58
    :cond_3
    invoke-virtual {p3}, Lio/sentry/SentryMaskingOptions;->getMaskViewClasses()Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    return p1
.end method

.method private final traverse(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;ZLio/sentry/SentryMaskingOptions;Lio/sentry/ILogger;)V
    .locals 13

    .line 1
    sget-object v0, Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;->INSTANCE:Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/android/replay/viewhierarchy/SentryLayoutNodeHelper;->getChildren(Landroidx/compose/ui/node/LayoutNode;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    move v6, v2

    .line 29
    :goto_0
    if-ge v6, v1, :cond_2

    .line 30
    .line 31
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    move-object v4, v2

    .line 36
    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    .line 37
    .line 38
    move-object v3, p0

    .line 39
    move-object v5, p2

    .line 40
    move/from16 v7, p3

    .line 41
    .line 42
    move-object/from16 v8, p4

    .line 43
    .line 44
    move-object/from16 v9, p5

    .line 45
    .line 46
    invoke-direct/range {v3 .. v9}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->fromComposeNode(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;IZLio/sentry/SentryMaskingOptions;Lio/sentry/ILogger;)Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    const/4 v10, 0x0

    .line 56
    move-object v7, p0

    .line 57
    move-object/from16 v11, p4

    .line 58
    .line 59
    move-object/from16 v12, p5

    .line 60
    .line 61
    move-object v9, v2

    .line 62
    move-object v8, v4

    .line 63
    invoke-direct/range {v7 .. v12}, Lio/sentry/android/replay/viewhierarchy/ComposeViewHierarchyNode;->traverse(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;ZLio/sentry/SentryMaskingOptions;Lio/sentry/ILogger;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p2, v0}, Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;->setChildren(Ljava/util/List;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final fromView(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;Lio/sentry/SentryMaskingOptions;Lio/sentry/ILogger;)Z
    .locals 0

    .line 1
    const-string p2, "view"

    .line 2
    .line 3
    invoke-static {p1, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "options"

    .line 7
    .line 8
    invoke-static {p3, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "logger"

    .line 12
    .line 13
    invoke-static {p4, p2}, LK3/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string p2, "AndroidComposeView"

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-static {p1, p2, p3}, LT3/o;->R(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 28
    .line 29
    .line 30
    return p3
.end method
