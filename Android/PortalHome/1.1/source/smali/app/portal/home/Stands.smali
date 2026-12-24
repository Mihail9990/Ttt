.class final Lapp/portal/home/Stands;
.super Ljava/lang/Object;
.source "Stands.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lapp/portal/home/Stands$Face;
    }
.end annotation


# static fields
.field static final BLUE:[I

.field static final GAP:I = 0x48

.field static final GOLD:[I

.field static final ROSE:[I

.field static final SILVER:[I

.field static final names:[Ljava/lang/String;


# instance fields
.field final body:Landroid/graphics/Bitmap;

.field final depth:[F

.field final frost:Landroid/graphics/Bitmap;

.field final lateral:[F

.field final metal:[I

.field final model:I

.field final order:[I

.field final p:Landroid/graphics/Paint;

.field final path:Landroid/graphics/Path;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 8
    const-string v7, "\u041a\u0430\u0440\u0443\u0441\u0435\u043b\u044c"

    const-string v8, "\u041b\u0451\u0434"

    const-string v0, "\u041e\u0440\u0435\u0445"

    const-string v1, "\u0425\u0440\u0443\u0441\u0442\u0430\u043b\u044c"

    const-string v2, "\u041c\u0440\u0430\u043c\u043e\u0440"

    const-string v3, "\u041c\u0435\u0445\u0430\u043d\u0438\u043a\u0430"

    const-string v4, "\u041b\u043e\u0442\u043e\u0441"

    const-string v5, "\u041e\u043d\u0438\u043a\u0441"

    const-string v6, "\u0412\u0438\u043d\u0438\u043b"

    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lapp/portal/home/Stands;->names:[Ljava/lang/String;

    .line 10
    const/4 v0, 0x6

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lapp/portal/home/Stands;->GOLD:[I

    .line 11
    const/4 v0, -0x1

    const v1, -0xad9f89

    const v2, -0xcdbeab

    const v3, -0x1b0501

    const v4, -0x886e59

    filled-new-array {v2, v3, v4, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lapp/portal/home/Stands;->SILVER:[I

    .line 12
    const v0, -0x4b9cbf

    const/16 v1, -0x2e56

    const v2, -0x88c8da

    const/16 v3, -0x3e61

    const/16 v4, -0x152d

    filled-new-array {v2, v3, v4, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lapp/portal/home/Stands;->ROSE:[I

    .line 13
    const v0, -0x11130001

    const v1, -0x22a96a27

    const v2, -0x44bd7732

    const v3, -0x11310001

    const v4, -0x447c3e03

    filled-new-array {v2, v3, v4, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lapp/portal/home/Stands;->BLUE:[I

    return-void

    nop

    :array_0
    .array-data 4
        -0x9dcced
        -0x1959b5
        -0x1254
        -0x74b8f2
        -0xd48ac
        -0xa0cfee
    .end array-data
.end method

.method constructor <init>(II)V
    .locals 5

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    .line 17
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    .line 19
    const/4 v0, 0x5

    new-array v2, v0, [F

    iput-object v2, p0, Lapp/portal/home/Stands;->depth:[F

    new-array v2, v0, [F

    iput-object v2, p0, Lapp/portal/home/Stands;->lateral:[F

    .line 20
    new-array v0, v0, [I

    iput-object v0, p0, Lapp/portal/home/Stands;->order:[I

    .line 23
    iput p1, p0, Lapp/portal/home/Stands;->model:I

    .line 24
    const/4 v0, 0x2

    const/16 v2, 0x9

    if-eq p1, v0, :cond_3

    const/4 v0, 0x7

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    if-ne p1, v1, :cond_1

    sget-object v0, Lapp/portal/home/Stands;->ROSE:[I

    goto :goto_1

    :cond_1
    if-ne p1, v2, :cond_2

    sget-object v0, Lapp/portal/home/Stands;->BLUE:[I

    goto :goto_1

    :cond_2
    sget-object v0, Lapp/portal/home/Stands;->GOLD:[I

    goto :goto_1

    :cond_3
    :goto_0
    sget-object v0, Lapp/portal/home/Stands;->SILVER:[I

    :goto_1
    iput-object v0, p0, Lapp/portal/home/Stands;->metal:[I

    .line 25
    mul-int/lit16 v0, p2, 0x90

    mul-int/lit16 v1, p2, 0x130

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, Lapp/portal/home/Stands;->body:Landroid/graphics/Bitmap;

    .line 26
    new-instance v0, Landroid/graphics/Canvas;

    iget-object v1, p0, Lapp/portal/home/Stands;->body:Landroid/graphics/Bitmap;

    invoke-direct {v0, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    int-to-float v1, p2

    invoke-virtual {v0, v1, v1}, Landroid/graphics/Canvas;->scale(FF)V

    const/high16 v3, 0x42900000    # 72.0f

    const/high16 v4, 0x42a00000    # 80.0f

    invoke-virtual {v0, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 27
    invoke-virtual {p0, v0}, Lapp/portal/home/Stands;->build(Landroid/graphics/Canvas;)V

    .line 28
    if-ne p1, v2, :cond_4

    .line 29
    mul-int/lit16 p1, p2, 0x84

    mul-int/lit8 p2, p2, 0x44

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, p2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lapp/portal/home/Stands;->frost:Landroid/graphics/Bitmap;

    .line 30
    new-instance p1, Landroid/graphics/Canvas;

    iget-object p2, p0, Lapp/portal/home/Stands;->frost:Landroid/graphics/Bitmap;

    invoke-direct {p1, p2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p1, v1, v1}, Landroid/graphics/Canvas;->scale(FF)V

    const/high16 p2, 0x42840000    # 66.0f

    const/high16 v0, 0x42500000    # 52.0f

    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 31
    invoke-virtual {p0, p1}, Lapp/portal/home/Stands;->ice(Landroid/graphics/Canvas;)V

    goto :goto_2

    .line 32
    :cond_4
    const/4 p1, 0x0

    iput-object p1, p0, Lapp/portal/home/Stands;->frost:Landroid/graphics/Bitmap;

    .line 33
    :goto_2
    return-void
.end method


# virtual methods
.method build(Landroid/graphics/Canvas;)V
    .locals 24

    .line 55
    move-object/from16 v9, p0

    move-object/from16 v10, p1

    const/4 v11, 0x0

    move v0, v11

    :goto_0
    const/16 v12, 0xa

    if-ge v0, v12, :cond_0

    const/high16 v1, 0x20000000

    invoke-virtual {v9, v1}, Lapp/portal/home/Stands;->color(I)V

    mul-int/lit8 v1, v0, 0x3

    rsub-int/lit8 v1, v1, 0x41

    int-to-float v1, v1

    rsub-int/lit8 v2, v0, 0x11

    int-to-float v2, v2

    const/high16 v3, 0x43480000    # 200.0f

    invoke-virtual {v9, v10, v1, v3, v2}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 56
    :cond_0
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    aget v7, v0, v11

    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    const/4 v13, 0x1

    aget v8, v0, v13

    const/high16 v2, 0x421c0000    # 39.0f

    const/high16 v3, 0x433f0000    # 191.0f

    const/high16 v4, 0x41200000    # 10.0f

    const/high16 v5, 0x40c00000    # 6.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 57
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    aget v7, v0, v13

    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    aget v8, v0, v11

    const/high16 v2, 0x41c00000    # 24.0f

    const/high16 v3, 0x433a0000    # 186.0f

    const/high16 v4, 0x40e00000    # 7.0f

    const/high16 v5, 0x40800000    # 4.0f

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 58
    const/4 v4, 0x0

    iget-object v5, v9, Lapp/portal/home/Stands;->metal:[I

    const/high16 v1, -0x3f600000    # -5.0f

    const/4 v2, 0x0

    const/high16 v3, 0x40a00000    # 5.0f

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const/high16 v4, 0x433b0000    # 187.0f

    iget-object v5, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v2, -0x3dbc0000    # -49.0f

    move-object/from16 v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 59
    const/4 v15, 0x2

    :goto_1
    const/high16 v8, 0x40a00000    # 5.0f

    const/4 v7, 0x4

    const/16 v6, 0x8

    const/high16 v5, 0x41000000    # 8.0f

    const/16 v4, 0x9

    const/4 v3, 0x0

    const/4 v2, 0x5

    if-ltz v15, :cond_7

    .line 60
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    mul-int/lit8 v0, v15, 0x48

    int-to-float v0, v0

    invoke-virtual {v10, v3, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 61
    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    iget-object v1, v9, Lapp/portal/home/Stands;->metal:[I

    aget v17, v1, v11

    iget-object v1, v9, Lapp/portal/home/Stands;->metal:[I

    aget v18, v1, v13

    const/high16 v19, 0x41400000    # 12.0f

    const/high16 v20, 0x41800000    # 16.0f

    const/high16 v21, 0x40800000    # 4.0f

    const/high16 v22, 0x40c00000    # 6.0f

    move-object/from16 v16, v0

    const/4 v1, 0x6

    move-object/from16 v0, p0

    const/4 v12, 0x3

    move-object/from16 v1, p1

    move/from16 v2, v19

    move v12, v3

    move/from16 v3, v20

    move v14, v4

    move/from16 v4, v21

    move/from16 v5, v22

    move-object/from16 v6, v16

    move/from16 v7, v17

    move v13, v8

    move/from16 v8, v18

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 62
    iget v0, v9, Lapp/portal/home/Stands;->model:I

    const/high16 v17, 0x3f800000    # 1.0f

    const/high16 v18, 0x40800000    # 4.0f

    const/high16 v20, 0x41400000    # 12.0f

    packed-switch v0, :pswitch_data_0

    const/16 v21, 0xa

    goto/16 :goto_8

    .line 92
    :pswitch_0
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    const v7, -0x77a45001

    const v8, -0x22110001

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40800000    # 4.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    const/16 v21, 0xa

    goto/16 :goto_8

    .line 89
    :pswitch_1
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    const v7, -0x58d8e5

    const/16 v8, -0x49b5

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40e00000    # 7.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 90
    const/16 v0, -0x9

    :goto_2
    if-gt v0, v14, :cond_1

    const/16 v1, -0xf55

    invoke-virtual {v9, v1}, Lapp/portal/home/Stands;->color(I)V

    mul-int/lit8 v1, v0, 0x6

    int-to-float v1, v1

    mul-int v2, v0, v0

    int-to-float v2, v2

    const/high16 v3, 0x42c80000    # 100.0f

    div-float/2addr v2, v3

    sub-float v2, v17, v2

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    double-to-float v2, v2

    mul-float v2, v2, v20

    add-float v2, v2, v18

    const v3, 0x3fcccccd    # 1.6f

    iget-object v4, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v10, v1, v2, v3, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    .line 91
    :cond_1
    const/16 v21, 0xa

    goto/16 :goto_8

    .line 85
    :pswitch_2
    const v0, -0xa4aba4

    const v1, -0xeff1ed

    const v2, -0xf1f2ee

    filled-new-array {v2, v0, v1}, [I

    move-result-object v6

    const v7, -0xf8f8f5

    const v8, -0xaeb5ae

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40c00000    # 6.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 86
    const v0, 0x779c96a9

    invoke-virtual {v9, v0}, Lapp/portal/home/Stands;->color(I)V

    const/16 v0, 0x18

    move v6, v0

    :goto_3
    const/16 v0, 0x3d

    if-ge v6, v0, :cond_2

    int-to-float v2, v6

    const v0, 0x3e4ccccd    # 0.2f

    mul-float v4, v2, v0

    const v5, 0x3f19999a    # 0.6f

    const/4 v3, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->stroke(Landroid/graphics/Canvas;FFFF)V

    add-int/lit8 v6, v6, 0x3

    goto :goto_3

    .line 87
    :cond_2
    const v0, -0x24cbcc

    invoke-virtual {v9, v0}, Lapp/portal/home/Stands;->color(I)V

    const/high16 v0, 0x41b00000    # 22.0f

    invoke-virtual {v9, v10, v0, v12, v13}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    const/16 v21, 0xa

    goto/16 :goto_8

    .line 83
    :pswitch_3
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    const v7, -0xebf0ec

    const v8, -0xb8ced9

    const/high16 v2, 0x425c0000    # 55.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41200000    # 10.0f

    const/high16 v5, 0x40a00000    # 5.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    const/16 v21, 0xa

    goto/16 :goto_8

    .line 79
    :pswitch_4
    const v0, -0x3941b8

    const v1, -0xbb9ee7

    const v2, -0xc9acee

    filled-new-array {v2, v0, v1}, [I

    move-result-object v6

    const v7, -0xcfbdf8

    const v8, -0x6c51d8

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40800000    # 4.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 80
    const v0, -0x770a248e

    invoke-virtual {v9, v0}, Lapp/portal/home/Stands;->color(I)V

    iget-object v0, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const v1, 0x3f333333    # 0.7f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 81
    const-wide/16 v0, 0x0

    move-wide v6, v0

    :goto_4
    const-wide v0, 0x40191eb851eb851fL    # 6.28

    cmpg-double v0, v6, v0

    if-gez v0, :cond_3

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    double-to-float v0, v0

    const/high16 v1, 0x42700000    # 60.0f

    mul-float v3, v0, v1

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float v0, v0

    mul-float v4, v0, v20

    iget-object v5, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object/from16 v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    const-wide v0, 0x3fd0a3d70a3d70a4L    # 0.26

    add-double/2addr v6, v0

    goto :goto_4

    .line 82
    :cond_3
    const/16 v21, 0xa

    goto/16 :goto_8

    .line 77
    :pswitch_5
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    const v7, -0xe7edeb

    const v8, -0x7facce

    const/high16 v2, 0x42680000    # 58.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40e00000    # 7.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    const/16 v21, 0xa

    goto/16 :goto_8

    .line 73
    :pswitch_6
    const v0, -0x34434a

    const/16 v1, -0xd1b

    const v2, -0x526770

    const/16 v3, -0x20c

    filled-new-array {v2, v3, v0, v1}, [I

    move-result-object v6

    const/16 v7, -0x30a

    const v8, -0x314247

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x41100000    # 9.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 74
    const v0, 0x55988480

    invoke-virtual {v9, v0}, Lapp/portal/home/Stands;->color(I)V

    iget-object v0, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const v1, 0x3f4ccccd    # 0.8f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 75
    const/16 v0, -0x34

    :goto_5
    const/16 v1, 0x32

    if-ge v0, v1, :cond_4

    int-to-float v1, v0

    add-int/lit8 v2, v0, 0x9

    int-to-float v2, v2

    add-int/lit8 v3, v0, 0x7

    int-to-float v3, v3

    add-int/lit8 v4, v0, 0xe

    int-to-float v4, v4

    const/16 v5, 0xc

    new-array v5, v5, [F

    aput v1, v5, v11

    const/high16 v1, -0x3f800000    # -4.0f

    const/4 v6, 0x1

    aput v1, v5, v6

    const/4 v1, 0x2

    aput v2, v5, v1

    const/4 v1, 0x3

    aput v18, v5, v1

    const/4 v6, 0x4

    aput v2, v5, v6

    const/4 v7, 0x5

    aput v18, v5, v7

    const/4 v8, 0x6

    aput v3, v5, v8

    const/4 v1, 0x7

    const/high16 v2, 0x41000000    # 8.0f

    aput v2, v5, v1

    const/16 v12, 0x8

    aput v3, v5, v12

    aput v2, v5, v14

    const/16 v21, 0xa

    aput v4, v5, v21

    const/high16 v1, 0x41700000    # 15.0f

    const/16 v3, 0xb

    aput v1, v5, v3

    iget-object v1, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v10, v5, v1}, Landroid/graphics/Canvas;->drawLines([FLandroid/graphics/Paint;)V

    add-int/lit8 v0, v0, 0x17

    goto :goto_5

    .line 76
    :cond_4
    const/16 v21, 0xa

    goto/16 :goto_8

    .line 68
    :pswitch_7
    const/16 v21, 0xa

    const v0, -0x11050001

    const v1, 0x77597991

    const v2, -0x55000001

    const v3, 0x555e9ccd

    const v12, -0x44000001

    filled-new-array {v2, v3, v0, v1, v12}, [I

    move-result-object v6

    const v7, 0x55bbedff

    const v8, -0x66714a29

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40c00000    # 6.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 69
    invoke-virtual {v9, v12}, Lapp/portal/home/Stands;->color(I)V

    const/high16 v4, 0x41200000    # 10.0f

    const v5, 0x3f4ccccd    # 0.8f

    const/high16 v2, 0x42640000    # 57.0f

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->stroke(Landroid/graphics/Canvas;FFFF)V

    .line 70
    const/16 v0, -0x3c

    move v6, v0

    :goto_6
    const/16 v0, 0x3c

    if-gt v6, v0, :cond_5

    int-to-float v1, v6

    mul-int v0, v6, v6

    int-to-float v0, v0

    const/high16 v2, 0x45610000    # 3600.0f

    div-float/2addr v0, v2

    sub-float v0, v17, v0

    float-to-double v2, v0

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v4

    double-to-float v0, v4

    mul-float v4, v0, v20

    add-int/lit8 v0, v6, 0x1

    int-to-float v5, v0

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    double-to-float v0, v2

    mul-float v0, v0, v20

    const/high16 v2, 0x40c00000    # 6.0f

    add-float v7, v0, v2

    iget-object v8, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    move v2, v4

    move v3, v5

    move v4, v7

    move-object v5, v8

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    add-int/lit8 v6, v6, 0x6

    goto :goto_6

    .line 71
    :cond_5
    goto :goto_8

    .line 64
    :pswitch_8
    const/16 v12, 0x8

    const/16 v21, 0xa

    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    const v7, -0xcbebf0

    const v8, -0x539ed2

    const/high16 v2, 0x42740000    # 61.0f

    const/4 v3, 0x0

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x40c00000    # 6.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 65
    move v6, v11

    :goto_7
    if-ge v6, v12, :cond_6

    const v0, 0x4effca84

    invoke-virtual {v9, v0}, Lapp/portal/home/Stands;->color(I)V

    mul-int/lit8 v0, v6, 0x5

    add-int/lit8 v0, v0, 0x10

    int-to-float v2, v0

    add-int/lit8 v0, v6, 0x3

    int-to-float v4, v0

    const/high16 v5, 0x3f000000    # 0.5f

    const/4 v3, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->stroke(Landroid/graphics/Canvas;FFFF)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_7

    .line 66
    :cond_6
    nop

    .line 94
    :goto_8
    iget-object v6, v9, Lapp/portal/home/Stands;->metal:[I

    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    const/4 v1, 0x1

    aget v7, v0, v1

    iget-object v0, v9, Lapp/portal/home/Stands;->metal:[I

    aget v8, v0, v11

    const/high16 v2, 0x41200000    # 10.0f

    const/4 v3, 0x0

    const/high16 v4, 0x40400000    # 3.0f

    const/high16 v5, 0x40000000    # 2.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 59
    add-int/lit8 v15, v15, -0x1

    move/from16 v12, v21

    const/4 v13, 0x1

    goto/16 :goto_1

    .line 96
    :cond_7
    move v12, v3

    move v14, v4

    move v15, v6

    move v6, v7

    move v13, v8

    const/4 v8, 0x6

    move v7, v2

    move v2, v5

    const/4 v4, 0x0

    iget-object v5, v9, Lapp/portal/home/Stands;->metal:[I

    const/high16 v1, -0x3ef00000    # -9.0f

    const/4 v3, 0x0

    const/high16 v17, 0x41100000    # 9.0f

    move-object/from16 v0, p0

    move v14, v2

    move v2, v3

    move/from16 v3, v17

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const/high16 v0, -0x3db80000    # -50.0f

    iget-object v1, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v10, v12, v0, v14, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 97
    iget v0, v9, Lapp/portal/home/Stands;->model:I

    if-ne v0, v7, :cond_8

    const/4 v0, -0x3

    move v5, v0

    :goto_9
    const/4 v0, 0x3

    if-gt v5, v0, :cond_8

    .line 98
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    mul-int/lit8 v0, v5, 0x15

    int-to-float v0, v0

    const/high16 v1, -0x3dd00000    # -44.0f

    invoke-virtual {v10, v0, v12, v1}, Landroid/graphics/Canvas;->rotate(FFF)V

    const/16 v0, -0x1417

    const/16 v1, -0x41ab

    const/16 v2, -0x7c60

    filled-new-array {v2, v0, v1}, [I

    move-result-object v17

    const/4 v1, 0x0

    const/high16 v2, -0x3d760000    # -69.0f

    const/4 v3, 0x0

    const/high16 v4, -0x3dd00000    # -44.0f

    move-object/from16 v0, p0

    move/from16 v20, v5

    move-object/from16 v5, v17

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    .line 99
    const/high16 v0, -0x3da00000    # -56.0f

    const/high16 v1, 0x41500000    # 13.0f

    invoke-virtual {v9, v10, v13, v0, v1}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 97
    add-int/lit8 v5, v20, 0x1

    goto :goto_9

    .line 101
    :cond_8
    iget v0, v9, Lapp/portal/home/Stands;->model:I

    if-ne v0, v15, :cond_c

    .line 102
    const/4 v0, -0x4

    move v15, v0

    :goto_a
    const/high16 v5, -0x3d6c0000    # -74.0f

    if-ge v15, v6, :cond_b

    .line 103
    mul-int/lit8 v4, v15, 0x10

    int-to-float v3, v4

    add-int/lit8 v0, v4, 0x10

    int-to-float v2, v0

    rem-int/lit8 v0, v15, 0x2

    if-nez v0, :cond_9

    const v1, -0x66ecf2

    goto :goto_b

    :cond_9
    const v1, -0x1c539c

    :goto_b
    if-nez v0, :cond_a

    const v0, -0xaec0

    goto :goto_c

    :cond_a
    const/16 v0, -0x726

    :goto_c
    filled-new-array {v1, v0}, [I

    move-result-object v17

    const/high16 v20, -0x3db80000    # -50.0f

    const/high16 v21, -0x3dcc0000    # -45.0f

    move-object/from16 v0, p0

    move v1, v3

    move/from16 v22, v2

    move/from16 v2, v20

    move/from16 v20, v3

    move/from16 v3, v22

    move/from16 v23, v4

    move/from16 v4, v21

    move v13, v5

    move-object/from16 v5, v17

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    .line 104
    new-array v0, v8, [F

    aput v12, v0, v11

    const/4 v1, 0x1

    aput v13, v0, v1

    const/4 v1, 0x2

    aput v20, v0, v1

    const/high16 v1, -0x3dc80000    # -46.0f

    const/4 v2, 0x3

    aput v1, v0, v2

    aput v22, v0, v6

    aput v1, v0, v7

    invoke-virtual {v9, v10, v0}, Lapp/portal/home/Stands;->poly(Landroid/graphics/Canvas;[F)V

    add-int/lit8 v4, v23, 0x8

    int-to-float v0, v4

    iget-object v2, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v10, v0, v1, v14, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 102
    add-int/lit8 v15, v15, 0x1

    const/high16 v13, 0x40a00000    # 5.0f

    goto :goto_a

    .line 106
    :cond_b
    move v13, v5

    const/4 v4, 0x0

    iget-object v5, v9, Lapp/portal/home/Stands;->metal:[I

    const/high16 v1, -0x3f600000    # -5.0f

    const/4 v2, 0x0

    const/high16 v3, 0x40a00000    # 5.0f

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    iget-object v0, v9, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v1, 0x40a00000    # 5.0f

    invoke-virtual {v10, v12, v13, v1, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 108
    :cond_c
    iget v0, v9, Lapp/portal/home/Stands;->model:I

    const/16 v1, 0x9

    if-ne v0, v1, :cond_d

    .line 109
    const/4 v0, -0x1

    move v12, v0

    :goto_d
    const/4 v0, 0x1

    if-gt v12, v0, :cond_d

    mul-int/lit8 v13, v12, 0x6

    add-int/lit8 v0, v13, -0x5

    int-to-float v1, v0

    add-int/lit8 v0, v13, 0x5

    int-to-float v3, v0

    const/high16 v4, -0x3d880000    # -62.0f

    sget-object v5, Lapp/portal/home/Stands;->BLUE:[I

    const/high16 v2, -0x3dcc0000    # -45.0f

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    add-int/lit8 v0, v13, -0x6

    int-to-float v0, v0

    mul-int/lit8 v1, v12, 0x9

    int-to-float v1, v1

    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v2

    const/16 v3, 0x9

    mul-int/2addr v2, v3

    add-int/lit8 v2, v2, -0x45

    int-to-float v2, v2

    add-int/2addr v13, v8

    int-to-float v4, v13

    new-array v5, v8, [F

    aput v0, v5, v11

    const/high16 v0, -0x3dd40000    # -43.0f

    const/4 v13, 0x1

    aput v0, v5, v13

    const/4 v0, 0x2

    aput v1, v5, v0

    const/4 v1, 0x3

    aput v2, v5, v1

    aput v4, v5, v6

    const/high16 v2, -0x3dd40000    # -43.0f

    aput v2, v5, v7

    invoke-virtual {v9, v10, v5}, Lapp/portal/home/Stands;->poly(Landroid/graphics/Canvas;[F)V

    add-int/lit8 v12, v12, 0x1

    goto :goto_d

    .line 111
    :cond_d
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method cap(Landroid/graphics/Canvas;F)V
    .locals 10

    .line 127
    iget v0, p0, Lapp/portal/home/Stands;->model:I

    const/4 v1, 0x6

    const/high16 v9, -0x3de00000    # -40.0f

    if-ne v0, v1, :cond_2

    .line 128
    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->rewind()V

    .line 129
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x5

    if-ge v0, v1, :cond_1

    .line 130
    int-to-float v1, v0

    add-float/2addr v1, p2

    float-to-double v1, v1

    const-wide v3, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v1, v3

    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    mul-double/2addr v1, v3

    const-wide/high16 v3, 0x4014000000000000L    # 5.0

    div-double/2addr v1, v3

    .line 131
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    const/high16 v4, 0x42780000    # 62.0f

    mul-float/2addr v3, v4

    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    move-result-wide v1

    double-to-float v1, v1

    const/high16 v2, 0x41300000    # 11.0f

    mul-float/2addr v1, v2

    const/high16 v2, 0x42200000    # 40.0f

    sub-float/2addr v1, v2

    .line 132
    iget-object v2, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    if-nez v0, :cond_0

    invoke-virtual {v2, v3, v1}, Landroid/graphics/Path;->moveTo(FF)V

    goto :goto_1

    :cond_0
    invoke-virtual {v2, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 129
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 134
    :cond_1
    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    const v0, -0xa6b5c3

    const v1, -0xe7ece7

    const v2, -0xedf0eb

    filled-new-array {v2, v0, v1}, [I

    move-result-object v5

    const/high16 v1, -0x3d900000    # -60.0f

    const/4 v2, 0x0

    const/high16 v3, 0x42700000    # 60.0f

    const/4 v4, 0x0

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    iget-object v1, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 135
    sget-object v5, Lapp/portal/home/Stands;->GOLD:[I

    const/high16 v1, -0x3d900000    # -60.0f

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v1, 0x40000000    # 2.0f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 136
    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    iget-object v1, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    goto :goto_3

    .line 138
    :cond_2
    sget-object v6, Lapp/portal/home/Stands;->SILVER:[I

    const v7, -0xf7f8f2

    const v8, -0xa7a99e

    const/high16 v2, 0x42740000    # 61.0f

    const/high16 v3, -0x3de00000    # -40.0f

    const/high16 v4, 0x41300000    # 11.0f

    const/high16 v5, 0x40000000    # 2.0f

    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Stands;->disc(Landroid/graphics/Canvas;FFFF[III)V

    .line 139
    const v0, 0x66dbd5e6

    invoke-virtual {p0, v0}, Lapp/portal/home/Stands;->color(I)V

    .line 140
    const/16 v0, 0x18

    move v6, v0

    :goto_2
    const/16 v0, 0x3c

    if-gt v6, v0, :cond_3

    int-to-float v2, v6

    const v0, 0x3e3851ec    # 0.18f

    mul-float v4, v2, v0

    const v5, 0x3f0ccccd    # 0.55f

    const/high16 v3, -0x3de00000    # -40.0f

    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->stroke(Landroid/graphics/Canvas;FFFF)V

    add-int/lit8 v6, v6, 0x4

    goto :goto_2

    .line 141
    :cond_3
    const v0, -0x39d3ce

    invoke-virtual {p0, v0}, Lapp/portal/home/Stands;->color(I)V

    const/high16 v0, 0x41b00000    # 22.0f

    const/high16 v1, 0x40800000    # 4.0f

    invoke-virtual {p0, p1, v0, v9, v1}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    .line 143
    :goto_3
    const/4 v4, 0x0

    iget-object v5, p0, Lapp/portal/home/Stands;->metal:[I

    const/high16 v1, -0x3f600000    # -5.0f

    const/4 v2, 0x0

    const/high16 v3, 0x40a00000    # 5.0f

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const/high16 v4, -0x3de00000    # -40.0f

    iget-object v5, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v2, -0x3db00000    # -52.0f

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    const/high16 v0, 0x40a00000    # 5.0f

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1, v0, v9, v1}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    .line 144
    return-void
.end method

.method color(I)V
    .locals 2

    .line 34
    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method disc(Landroid/graphics/Canvas;FFFF[III)V
    .locals 11

    .line 44
    move-object v6, p0

    move v7, p2

    move v8, p4

    neg-float v9, v7

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move v1, v9

    move v3, p2

    move-object/from16 v5, p6

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    .line 45
    add-float v4, p3, p5

    move-object v10, p1

    invoke-virtual {p0, p1, p2, v4, p4}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    iget-object v5, v6, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    move-object v0, p1

    move v2, p3

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 46
    sub-float v2, p3, v8

    add-float v4, p3, v8

    move/from16 v0, p7

    move/from16 v1, p8

    filled-new-array {v0, v1, v0}, [I

    move-result-object v5

    move-object v0, p0

    move v1, v9

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    invoke-virtual {p0, p1, p2, p3, p4}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    .line 47
    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object/from16 v5, p6

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const v5, 0x3fa66666    # 1.3f

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->stroke(Landroid/graphics/Canvas;FFFF)V

    .line 48
    return-void
.end method

.method draw(Landroid/graphics/Canvas;[FILapp/portal/home/Stands$Face;)V
    .locals 40

    .line 146
    move-object/from16 v6, p0

    move-object/from16 v15, p1

    const/4 v14, -0x1

    invoke-virtual {v6, v14}, Lapp/portal/home/Stands;->color(I)V

    .line 147
    iget-object v0, v6, Lapp/portal/home/Stands;->body:Landroid/graphics/Bitmap;

    new-instance v1, Landroid/graphics/RectF;

    const/high16 v2, 0x42900000    # 72.0f

    const/high16 v3, 0x43600000    # 224.0f

    const/high16 v4, -0x3d700000    # -72.0f

    const/high16 v5, -0x3d600000    # -80.0f

    invoke-direct {v1, v4, v5, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v2, v6, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/4 v13, 0x0

    invoke-virtual {v15, v0, v13, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 148
    const/16 v16, 0x0

    move/from16 v12, v16

    :goto_0
    const/4 v11, 0x3

    if-ge v12, v11, :cond_10

    .line 149
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    mul-int/lit8 v0, v12, 0x48

    int-to-float v0, v0

    const/4 v10, 0x0

    invoke-virtual {v15, v10, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 150
    add-int v0, p3, v12

    aget v9, p2, v0

    .line 151
    iget v0, v6, Lapp/portal/home/Stands;->model:I

    const-wide v17, 0x400921fb54442d18L    # Math.PI

    const/4 v8, 0x4

    const/high16 v19, 0x40000000    # 2.0f

    if-ne v0, v8, :cond_0

    .line 152
    move/from16 v7, v16

    :goto_1
    const/16 v0, 0x28

    if-ge v7, v0, :cond_0

    .line 153
    int-to-float v0, v7

    const/high16 v1, 0x41000000    # 8.0f

    mul-float/2addr v1, v9

    add-float/2addr v0, v1

    float-to-double v0, v0

    mul-double v0, v0, v17

    const-wide/high16 v2, 0x4034000000000000L    # 20.0

    div-double/2addr v0, v2

    .line 154
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v2

    double-to-float v2, v2

    const/high16 v3, 0x42740000    # 61.0f

    mul-float v20, v2, v3

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    double-to-float v0, v0

    const/high16 v1, 0x41500000    # 13.0f

    mul-float v21, v0, v1

    .line 155
    sub-float v1, v20, v19

    add-float v3, v20, v19

    const/4 v4, 0x0

    sget-object v5, Lapp/portal/home/Stands;->GOLD:[I

    const/4 v2, 0x0

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const v0, 0x4019999a    # 2.4f

    sub-float v1, v20, v0

    add-float v3, v20, v0

    const/high16 v0, 0x40e00000    # 7.0f

    add-float v4, v21, v0

    iget-object v5, v6, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    move-object/from16 v0, p1

    move/from16 v2, v21

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 152
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 158
    :cond_0
    iget v0, v6, Lapp/portal/home/Stands;->model:I

    const/4 v7, 0x7

    const/4 v5, 0x6

    if-eq v0, v5, :cond_1

    iget v0, v6, Lapp/portal/home/Stands;->model:I

    if-ne v0, v7, :cond_2

    :cond_1
    invoke-virtual {v6, v15, v9}, Lapp/portal/home/Stands;->cap(Landroid/graphics/Canvas;F)V

    .line 160
    :cond_2
    move/from16 v0, v16

    :goto_2
    const-wide/high16 v20, 0x4014000000000000L    # 5.0

    const-wide/high16 v22, 0x4000000000000000L    # 2.0

    const/4 v4, 0x5

    if-ge v0, v4, :cond_4

    .line 161
    int-to-double v1, v0

    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    sub-double/2addr v1, v3

    float-to-double v3, v9

    add-double/2addr v1, v3

    mul-double v1, v1, v17

    mul-double v1, v1, v22

    div-double v1, v1, v20

    .line 162
    iget-object v3, v6, Lapp/portal/home/Stands;->depth:[F

    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    move-result-wide v13

    double-to-float v4, v13

    aput v4, v3, v0

    iget-object v3, v6, Lapp/portal/home/Stands;->lateral:[F

    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    move-result-wide v1

    double-to-float v1, v1

    aput v1, v3, v0

    .line 163
    move v1, v0

    .line 164
    :goto_3
    if-lez v1, :cond_3

    iget-object v2, v6, Lapp/portal/home/Stands;->depth:[F

    iget-object v3, v6, Lapp/portal/home/Stands;->order:[I

    add-int/lit8 v4, v1, -0x1

    aget v3, v3, v4

    aget v2, v2, v3

    iget-object v3, v6, Lapp/portal/home/Stands;->depth:[F

    aget v3, v3, v0

    cmpl-float v2, v2, v3

    if-lez v2, :cond_3

    iget-object v2, v6, Lapp/portal/home/Stands;->order:[I

    iget-object v3, v6, Lapp/portal/home/Stands;->order:[I

    aget v3, v3, v4

    aput v3, v2, v1

    add-int/lit8 v1, v1, -0x1

    goto :goto_3

    .line 165
    :cond_3
    iget-object v2, v6, Lapp/portal/home/Stands;->order:[I

    aput v0, v2, v1

    .line 160
    add-int/lit8 v0, v0, 0x1

    const/4 v13, 0x0

    const/4 v14, -0x1

    goto :goto_2

    .line 167
    :cond_4
    iget-object v14, v6, Lapp/portal/home/Stands;->order:[I

    array-length v13, v14

    move/from16 v3, v16

    :goto_4
    if-ge v3, v13, :cond_e

    aget v26, v14, v3

    .line 168
    iget-object v0, v6, Lapp/portal/home/Stands;->depth:[F

    aget v27, v0, v26

    iget-object v0, v6, Lapp/portal/home/Stands;->lateral:[F

    aget v0, v0, v26

    const/high16 v1, 0x42380000    # 46.0f

    mul-float/2addr v0, v1

    const/high16 v1, 0x41200000    # 10.0f

    mul-float v1, v1, v27

    const/high16 v2, -0x3e500000    # -22.0f

    add-float/2addr v2, v1

    .line 169
    const v28, -0x40c7ae14    # -0.72f

    cmpg-float v28, v27, v28

    if-ltz v28, :cond_d

    cmpg-float v28, v27, v10

    const/16 v4, 0x9

    if-gez v28, :cond_6

    iget v10, v6, Lapp/portal/home/Stands;->model:I

    if-eq v10, v5, :cond_5

    iget v10, v6, Lapp/portal/home/Stands;->model:I

    if-eq v10, v7, :cond_5

    iget v10, v6, Lapp/portal/home/Stands;->model:I

    if-ne v10, v4, :cond_6

    :cond_5
    move/from16 v32, v3

    move/from16 v33, v5

    move v3, v8

    move v4, v9

    move v5, v11

    move/from16 v28, v12

    move/from16 v25, v13

    move-object/from16 v24, v14

    const/4 v1, 0x0

    const/4 v2, -0x1

    const/16 v29, 0x5

    goto/16 :goto_8

    .line 170
    :cond_6
    const/high16 v10, 0x42000000    # 32.0f

    add-float/2addr v1, v10

    const v10, 0x3f0a3d71    # 0.54f

    invoke-static/range {v27 .. v27}, Ljava/lang/Math;->abs(F)F

    move-result v30

    mul-float v30, v30, v10

    const v10, 0x3eeb851f    # 0.46f

    add-float v10, v30, v10

    .line 171
    iget v8, v6, Lapp/portal/home/Stands;->model:I

    if-ne v8, v4, :cond_7

    const v4, 0x3fcccccd    # 1.6f

    mul-float v4, v4, v27

    invoke-static {v10, v4}, Ljava/lang/Math;->min(FF)F

    move-result v10

    .line 172
    :cond_7
    const v4, 0x3da3d70a    # 0.08f

    cmpg-float v4, v10, v4

    if-gez v4, :cond_8

    move/from16 v32, v3

    move/from16 v33, v5

    move v4, v9

    move v5, v11

    move/from16 v28, v12

    move/from16 v25, v13

    move-object/from16 v24, v14

    const/4 v1, 0x0

    const/4 v2, -0x1

    const/4 v3, 0x4

    const/16 v29, 0x5

    goto/16 :goto_8

    .line 173
    :cond_8
    iget v4, v6, Lapp/portal/home/Stands;->model:I

    if-eq v4, v5, :cond_a

    iget v4, v6, Lapp/portal/home/Stands;->model:I

    if-ne v4, v7, :cond_9

    goto :goto_5

    :cond_9
    move/from16 v27, v0

    move/from16 v38, v1

    move/from16 v36, v2

    move/from16 v32, v3

    move/from16 v33, v5

    move/from16 v37, v7

    move/from16 v39, v10

    move/from16 v34, v12

    move/from16 v35, v13

    const/16 v29, 0x5

    const/16 v30, 0x4

    const/16 v31, 0x3

    goto/16 :goto_6

    .line 174
    :cond_a
    :goto_5
    add-int/lit8 v0, v26, -0x1

    int-to-float v0, v0

    add-float/2addr v0, v9

    float-to-double v0, v0

    mul-double v0, v0, v17

    mul-double v0, v0, v22

    div-double v0, v0, v20

    const-wide v32, 0x3ff41b2f769cf0e0L    # 1.2566370614359172

    add-double v32, v0, v32

    .line 175
    move/from16 v34, v12

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v11

    double-to-float v2, v11

    const/high16 v4, 0x42780000    # 62.0f

    mul-float v11, v2, v4

    invoke-static/range {v32 .. v33}, Ljava/lang/Math;->sin(D)D

    move-result-wide v7

    double-to-float v2, v7

    mul-float v7, v2, v4

    .line 176
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    double-to-float v0, v0

    const/high16 v1, 0x41300000    # 11.0f

    mul-float v8, v0, v1

    move/from16 v35, v13

    invoke-static/range {v32 .. v33}, Ljava/lang/Math;->cos(D)D

    move-result-wide v12

    double-to-float v0, v12

    mul-float v13, v0, v1

    .line 177
    const/4 v4, 0x0

    iget-object v12, v6, Lapp/portal/home/Stands;->metal:[I

    const/4 v2, 0x0

    move-object/from16 v0, p0

    move v1, v11

    move/from16 v32, v3

    move v3, v7

    const/16 v29, 0x5

    move/from16 v33, v5

    move-object v5, v12

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const/high16 v0, 0x42200000    # 40.0f

    sub-float v1, v13, v0

    sub-float v0, v8, v0

    const/16 v2, 0x8

    new-array v3, v2, [F

    aput v11, v3, v16

    const/16 v37, 0x1

    aput v8, v3, v37

    const/16 v38, 0x2

    aput v7, v3, v38

    const/4 v2, 0x3

    aput v13, v3, v2

    const/4 v2, 0x4

    aput v7, v3, v2

    aput v1, v3, v29

    aput v11, v3, v33

    const/4 v1, 0x7

    aput v0, v3, v1

    invoke-virtual {v6, v15, v3}, Lapp/portal/home/Stands;->poly(Landroid/graphics/Canvas;[F)V

    .line 178
    const v0, -0xc6c8c0

    const v1, -0xf4f5f2

    const v2, -0xf4f5f2

    filled-new-array {v2, v0, v1}, [I

    move-result-object v5

    const/4 v2, 0x0

    move-object/from16 v0, p0

    move v1, v11

    move v3, v7

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    .line 179
    const/high16 v0, 0x3f800000    # 1.0f

    add-float v1, v11, v0

    sub-float v2, v8, v19

    sub-float v3, v7, v0

    sub-float v0, v13, v19

    const/high16 v4, 0x42180000    # 38.0f

    sub-float v4, v13, v4

    const/high16 v5, 0x42180000    # 38.0f

    sub-float v5, v8, v5

    const/16 v10, 0x8

    new-array v12, v10, [F

    aput v1, v12, v16

    aput v2, v12, v37

    aput v3, v12, v38

    const/16 v31, 0x3

    aput v0, v12, v31

    const/16 v30, 0x4

    aput v3, v12, v30

    aput v4, v12, v29

    aput v1, v12, v33

    const/16 v37, 0x7

    aput v5, v12, v37

    invoke-virtual {v6, v15, v12}, Lapp/portal/home/Stands;->poly(Landroid/graphics/Canvas;[F)V

    .line 180
    add-float/2addr v11, v7

    div-float v11, v11, v19

    add-float/2addr v8, v13

    div-float v8, v8, v19

    const/high16 v0, 0x41a00000    # 20.0f

    sub-float/2addr v8, v0

    const v0, 0x3fd33333    # 1.65f

    mul-float v0, v0, v27

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    .line 181
    const v1, 0x3e19999a    # 0.15f

    cmpg-float v1, v0, v1

    if-gez v1, :cond_b

    move v4, v9

    move-object/from16 v24, v14

    move/from16 v3, v30

    move/from16 v5, v31

    move/from16 v28, v34

    move/from16 v25, v35

    const/4 v1, 0x0

    const/4 v2, -0x1

    goto/16 :goto_8

    :cond_b
    const/high16 v1, 0x420c0000    # 35.0f

    move/from16 v39, v0

    move/from16 v38, v1

    move/from16 v36, v8

    move/from16 v27, v11

    .line 183
    :goto_6
    iget v0, v6, Lapp/portal/home/Stands;->model:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_c

    .line 184
    sub-float v1, v27, v19

    add-float v3, v27, v19

    const/4 v4, 0x0

    sget-object v5, Lapp/portal/home/Stands;->GOLD:[I

    const/4 v2, 0x0

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float v1, v27, v0

    add-float v3, v27, v0

    iget-object v5, v6, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v2, -0x3dcc0000    # -45.0f

    move-object/from16 v0, p1

    move/from16 v4, v36

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 185
    mul-float v0, v38, v39

    div-float v0, v0, v19

    sub-float v1, v27, v0

    sub-float v8, v1, v19

    div-float v1, v38, v19

    sub-float v2, v36, v1

    sub-float v2, v2, v19

    add-float v0, v27, v0

    add-float v10, v0, v19

    add-float v1, v36, v1

    add-float v11, v1, v19

    const/high16 v13, 0x40c00000    # 6.0f

    iget-object v0, v6, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v12, 0x40c00000    # 6.0f

    move/from16 v1, v37

    move-object/from16 v7, p1

    move/from16 v3, v30

    move v4, v9

    move v9, v2

    const/4 v2, 0x0

    move/from16 v5, v31

    move/from16 v28, v34

    move/from16 v25, v35

    const/4 v1, 0x0

    move-object/from16 v24, v14

    const/4 v2, -0x1

    move-object v14, v0

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    goto :goto_7

    .line 183
    :cond_c
    move v4, v9

    move-object/from16 v24, v14

    move/from16 v3, v30

    move/from16 v5, v31

    move/from16 v28, v34

    move/from16 v25, v35

    const/4 v1, 0x0

    const/4 v2, -0x1

    .line 187
    :goto_7
    mul-int/lit8 v12, v28, 0x5

    add-int v9, v12, v26

    move-object/from16 v7, p4

    move-object/from16 v8, p1

    move/from16 v10, v27

    move/from16 v11, v36

    move/from16 v12, v38

    move/from16 v13, v39

    invoke-interface/range {v7 .. v13}, Lapp/portal/home/Stands$Face;->draw(Landroid/graphics/Canvas;IFFFF)V

    goto :goto_8

    .line 169
    :cond_d
    move/from16 v32, v3

    move/from16 v29, v4

    move/from16 v33, v5

    move v3, v8

    move v4, v9

    move v5, v11

    move/from16 v28, v12

    move/from16 v25, v13

    move-object/from16 v24, v14

    const/4 v1, 0x0

    const/4 v2, -0x1

    .line 167
    :goto_8
    add-int/lit8 v0, v32, 0x1

    move v8, v3

    move v9, v4

    move v11, v5

    move-object/from16 v14, v24

    move/from16 v13, v25

    move/from16 v12, v28

    move/from16 v4, v29

    move/from16 v5, v33

    const/4 v7, 0x7

    const/4 v10, 0x0

    move v3, v0

    goto/16 :goto_4

    .line 189
    :cond_e
    move/from16 v28, v12

    const/4 v1, 0x0

    const/4 v2, -0x1

    invoke-virtual {v6, v2}, Lapp/portal/home/Stands;->color(I)V

    iget-object v0, v6, Lapp/portal/home/Stands;->frost:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_f

    iget-object v0, v6, Lapp/portal/home/Stands;->frost:Landroid/graphics/Bitmap;

    new-instance v3, Landroid/graphics/RectF;

    const/high16 v4, 0x42840000    # 66.0f

    const/high16 v5, 0x41800000    # 16.0f

    const/high16 v7, -0x3d7c0000    # -66.0f

    const/high16 v8, -0x3db00000    # -52.0f

    invoke-direct {v3, v7, v8, v4, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v4, v6, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v15, v0, v1, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 190
    :cond_f
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 148
    add-int/lit8 v12, v28, 0x1

    move-object v13, v1

    move v14, v2

    goto/16 :goto_0

    .line 192
    :cond_10
    return-void
.end method

.method varargs gradient(FFFF[I)V
    .locals 10

    .line 36
    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 37
    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    new-instance v9, Landroid/graphics/LinearGradient;

    const/4 v7, 0x0

    sget-object v8, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v1, v9

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v8}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {v0, v9}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 38
    return-void
.end method

.method ice(Landroid/graphics/Canvas;)V
    .locals 11

    .line 113
    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    new-instance v1, Landroid/graphics/RectF;

    const/high16 v2, 0x42740000    # 61.0f

    const/high16 v3, 0x41400000    # 12.0f

    const/high16 v4, -0x3d8c0000    # -61.0f

    const/high16 v5, -0x3de40000    # -39.0f

    invoke-direct {v1, v4, v5, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    const/high16 v2, 0x41100000    # 9.0f

    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v1, v2, v2, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 114
    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 115
    const v0, 0x33b2edff

    const v1, -0x447a3501

    const v2, -0x55572301    # -2.9996142E-13f

    const v3, 0x264988ce

    const v4, 0x174c9def

    filled-new-array {v2, v3, v4, v0, v1}, [I

    move-result-object v10

    const/4 v6, 0x0

    const/high16 v7, -0x3de40000    # -39.0f

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    move-object v5, p0

    invoke-virtual/range {v5 .. v10}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    .line 116
    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 117
    const v0, -0x66150001

    const v1, 0x5ffffff

    filled-new-array {v0, v1, v1, v1, v0}, [I

    move-result-object v7

    const/high16 v3, -0x3d8c0000    # -61.0f

    const/4 v4, 0x0

    const/high16 v5, 0x42740000    # 61.0f

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, Lapp/portal/home/Stands;->gradient(FFFF[I)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 118
    const v0, 0x33ffffff

    invoke-virtual {p0, v0}, Lapp/portal/home/Stands;->color(I)V

    const/16 v0, 0x8

    new-array v1, v0, [F

    fill-array-data v1, :array_0

    invoke-virtual {p0, p1, v1}, Lapp/portal/home/Stands;->poly(Landroid/graphics/Canvas;[F)V

    new-array v0, v0, [F

    fill-array-data v0, :array_1

    invoke-virtual {p0, p1, v0}, Lapp/portal/home/Stands;->poly(Landroid/graphics/Canvas;[F)V

    .line 119
    const v0, -0x44140001

    invoke-virtual {p0, v0}, Lapp/portal/home/Stands;->color(I)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const v1, 0x3f4ccccd    # 0.8f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 120
    const/16 v0, -0x3c

    :goto_0
    const/16 v1, 0x3d

    if-ge v0, v1, :cond_0

    .line 121
    int-to-float v1, v0

    add-int/lit8 v2, v0, 0x6

    int-to-float v8, v2

    const/high16 v6, 0x40800000    # 4.0f

    iget-object v7, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v4, 0x41300000    # 11.0f

    move-object v2, p1

    move v3, v1

    move v5, v8

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    add-int/lit8 v2, v0, 0x9

    int-to-float v6, v2

    const/high16 v7, 0x40e00000    # 7.0f

    iget-object v2, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v5, 0x40800000    # 4.0f

    move-object v3, p1

    move v4, v8

    move-object v8, v2

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 122
    add-int/lit8 v2, v0, -0x5

    int-to-float v5, v2

    const/high16 v6, -0x3df80000    # -34.0f

    iget-object v7, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const/high16 v4, -0x3de40000    # -39.0f

    move-object v2, p1

    move v3, v1

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 120
    add-int/lit8 v0, v0, 0xf

    goto :goto_0

    .line 124
    :cond_0
    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    const v1, 0x4019999a    # 2.4f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    iget-object v1, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object p1, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 125
    return-void

    nop

    :array_0
    .array-data 4
        -0x3da80000    # -54.0f
        0x41400000    # 12.0f
        -0x3e580000    # -21.0f
        -0x3de40000    # -39.0f
        -0x3f800000    # -4.0f
        -0x3de40000    # -39.0f
        -0x3dec0000    # -37.0f
        0x41400000    # 12.0f
    .end array-data

    :array_1
    .array-data 4
        0x41700000    # 15.0f
        0x41400000    # 12.0f
        0x42400000    # 48.0f
        -0x3de40000    # -39.0f
        0x42540000    # 53.0f
        -0x3de40000    # -39.0f
        0x41a00000    # 20.0f
        0x41400000    # 12.0f
    .end array-data
.end method

.method oval(Landroid/graphics/Canvas;FFF)V
    .locals 6

    .line 39
    neg-float v1, p2

    sub-float v2, p3, p4

    add-float v4, p3, p4

    iget-object v5, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    move-object v0, p1

    move v3, p2

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V

    return-void
.end method

.method varargs poly(Landroid/graphics/Canvas;[F)V
    .locals 4

    .line 50
    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->rewind()V

    iget-object v0, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    const/4 v1, 0x0

    aget v1, p2, v1

    const/4 v2, 0x1

    aget v2, p2, v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 51
    const/4 v0, 0x2

    :goto_0
    array-length v1, p2

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    aget v2, p2, v0

    add-int/lit8 v3, v0, 0x1

    aget v3, p2, v3

    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->lineTo(FF)V

    add-int/lit8 v0, v0, 0x2

    goto :goto_0

    .line 52
    :cond_0
    iget-object p2, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    invoke-virtual {p2}, Landroid/graphics/Path;->close()V

    iget-object p2, p0, Lapp/portal/home/Stands;->path:Landroid/graphics/Path;

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 53
    return-void
.end method

.method stroke(Landroid/graphics/Canvas;FFFF)V
    .locals 2

    .line 41
    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    invoke-virtual {v0, p5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0, p1, p2, p3, p4}, Lapp/portal/home/Stands;->oval(Landroid/graphics/Canvas;FFF)V

    iget-object p1, p0, Lapp/portal/home/Stands;->p:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 42
    return-void
.end method
