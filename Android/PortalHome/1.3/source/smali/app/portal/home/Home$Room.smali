.class Lapp/portal/home/Home$Room;
.super Landroid/view/View;
.source "Home.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lapp/portal/home/Home;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "Room"
.end annotation


# instance fields
.field final angle:[F

.field base:F

.field final bg:Landroid/graphics/Bitmap;

.field down:I

.field drag:I

.field final fog:Landroid/graphics/Canvas;

.field final glass:Landroid/graphics/RectF;

.field held:Z

.field final hit:[Landroid/graphics/RectF;

.field final hold:Ljava/lang/Runnable;

.field inFlight:Z

.field final mask:Landroid/graphics/Path;

.field final mist:Landroid/graphics/Bitmap;

.field moving:Z

.field final p:Landroid/graphics/Paint;

.field phase:F

.field ring:I

.field final rub:Landroid/graphics/Paint;

.field scene:I

.field final spin:[Landroid/animation/ValueAnimator;

.field stand:Lapp/portal/home/Stands;

.field sx:F

.field sy:F

.field final synthetic this$0:Lapp/portal/home/Home;

.field final views:[Landroid/graphics/Bitmap;

.field wiping:Z

.field x:F

.field y:F


# direct methods
.method constructor <init>(Lapp/portal/home/Home;)V
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 249
    iput-object p1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    .line 250
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 236
    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    const-string v1, "room.png"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lapp/portal/home/Home;->asset(Ljava/lang/String;I)Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, Lapp/portal/home/Home$Room;->bg:Landroid/graphics/Bitmap;

    .line 237
    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    const-string v1, "winter.jpg"

    const/4 v3, 0x2

    invoke-virtual {v0, v1, v3}, Lapp/portal/home/Home;->asset(Ljava/lang/String;I)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    const-string v4, "island.jpg"

    invoke-virtual {v1, v4, v3}, Lapp/portal/home/Home;->asset(Ljava/lang/String;I)Landroid/graphics/Bitmap;

    move-result-object v1

    const/4 v3, 0x0

    filled-new-array {v3, v0, v1}, [Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, Lapp/portal/home/Home$Room;->views:[Landroid/graphics/Bitmap;

    .line 238
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    .line 239
    const/16 v0, 0x2a

    new-array v3, v0, [Landroid/graphics/RectF;

    iput-object v3, p0, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    .line 240
    const/4 v3, 0x6

    new-array v4, v3, [F

    iput-object v4, p0, Lapp/portal/home/Home$Room;->angle:[F

    .line 241
    new-array v4, v3, [Landroid/animation/ValueAnimator;

    iput-object v4, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    .line 242
    new-instance v4, Landroid/graphics/RectF;

    const/4 v5, 0x0

    const v6, 0x42a20000

    const/high16 v7, 0x43c80000    # 400.0f

    const v8, 0x43ab0000

    invoke-direct {v4, v5, v6, v7, v8}, Landroid/graphics/RectF;-><init>(FFFF)V

    iput-object v4, p0, Lapp/portal/home/Home$Room;->glass:Landroid/graphics/RectF;

    .line 243
    new-instance v4, Landroid/graphics/Path;

    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    iput-object v4, p0, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    .line 244
    const/16 v4, 0x1b8

    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v10, 0x320

    invoke-static {v10, v4, v9}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v4

    iput-object v4, p0, Lapp/portal/home/Home$Room;->mist:Landroid/graphics/Bitmap;

    .line 245
    new-instance v4, Landroid/graphics/Canvas;

    iget-object v9, p0, Lapp/portal/home/Home$Room;->mist:Landroid/graphics/Bitmap;

    invoke-direct {v4, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object v4, p0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    .line 246
    iget-object v4, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v4, v4, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    const-string v9, "place"

    const/4 v10, 0x0

    invoke-interface {v4, v9, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    iput v4, p0, Lapp/portal/home/Home$Room;->scene:I

    const/4 v4, -0x1

    iput v4, p0, Lapp/portal/home/Home$Room;->drag:I

    iput v4, p0, Lapp/portal/home/Home$Room;->down:I

    iput v4, p0, Lapp/portal/home/Home$Room;->ring:I

    .line 326
    new-instance v4, Lapp/portal/home/Stands;

    iget-object v9, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v9, v9, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    const-string v11, "stand"

    invoke-interface {v9, v11, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    invoke-direct {v4, v2, v1}, Lapp/portal/home/Stands;-><init>(II)V

    iput-object v4, p0, Lapp/portal/home/Home$Room;->stand:Lapp/portal/home/Stands;

    .line 415
    new-instance v1, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0}, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda1;-><init>(Lapp/portal/home/Home$Room;)V

    iput-object v1, p0, Lapp/portal/home/Home$Room;->hold:Ljava/lang/Runnable;

    .line 251
    move v1, v10

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    aput-object v4, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 252
    :cond_0
    move v0, v10

    :goto_1
    if-ge v0, v3, :cond_1

    iget-object v1, p0, Lapp/portal/home/Home$Room;->angle:[F

    iget-object v2, p1, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "ring"

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    int-to-float v2, v2

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 253
    :cond_1
    iget-object p1, p0, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    invoke-virtual {p1, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object p1, p0, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    invoke-virtual {p1, v7, v6}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p1, p0, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    invoke-virtual {p1, v7, v8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 254
    iget-object v0, p0, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    const/4 v5, 0x0

    const v6, 0x43ab0000

    const/high16 v1, 0x43a00000    # 320.0f

    const v2, 0x43950000

    const/high16 v3, 0x42a00000    # 80.0f

    const v4, 0x43950000

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    iget-object p1, p0, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 255
    iget-object p1, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/PorterDuffXfermode;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 256
    iget-object p1, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    const/high16 v0, 0x42b40000    # 90.0f

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object p1, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 257
    iget-object p1, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/BlurMaskFilter;

    const/high16 v1, 0x41100000    # 9.0f

    sget-object v2, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    invoke-direct {v0, v1, v2}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 258
    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->frost()V

    .line 259
    return-void
.end method


# virtual methods
.method button()Z
    .locals 2

    .line 414
    iget v0, p0, Lapp/portal/home/Home$Room;->sx:F

    const/high16 v1, 0x43480000    # 200.0f

    sub-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/high16 v1, 0x42380000    # 46.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_0

    iget v0, p0, Lapp/portal/home/Home$Room;->sy:F

    const v1, 559.0f

    sub-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/high16 v1, 0x421c0000    # 39.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method carousel(Landroid/graphics/Canvas;I)V
    .locals 5

    .line 328
    if-nez p2, :cond_0

    const v0, 81.0f    # 75.0f

    goto :goto_0

    :cond_0
    const v0, 319.0f    # 325.0f

    .line 329
    :goto_0
    mul-int/lit8 v1, p2, 0xf

    add-int/lit8 v1, v1, 0xc

    .line 330
    move v2, v1

    :goto_1
    add-int/lit8 v3, v1, 0xf

    if-ge v2, v3, :cond_1

    iget-object v3, p0, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Landroid/graphics/RectF;->setEmpty()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 331
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    const v2, 0x43f10000

    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->translate(FF)V

    const v2, 1.16f
    const v3, 1.09f
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->scale(FF)V
    .line 332
    iget-object v2, p0, Lapp/portal/home/Home$Room;->stand:Lapp/portal/home/Stands;

    iget-object v3, p0, Lapp/portal/home/Home$Room;->angle:[F

    mul-int/lit8 p2, p2, 0x3

    new-instance v4, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0, v1, v0}, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;-><init>(Lapp/portal/home/Home$Room;IF)V

    invoke-virtual {v2, p1, v3, p2, v4}, Lapp/portal/home/Stands;->draw(Landroid/graphics/Canvas;[FILapp/portal/home/Stands$Face;)V

    .line 342
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 343
    return-void
.end method

.method drawApp(Landroid/graphics/Canvas;IFFFFI)V
    .locals 6

    .line 312
    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, v1, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    move v5, p2
    aget-object p2, v1, p2

    invoke-virtual {v0, p2}, Lapp/portal/home/Home;->icon(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p2

    .line 313
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p1, p3, p4}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {p1, p6}, Landroid/graphics/Canvas;->rotate(F)V

    const/4 v0, 4
    if-lt v5, v0, :flat
    const/16 v0, 12
    if-ge v5, v0, :flat
    const v0, 425.0f
    cmpl-float v0, p4, v0
    if-gtz v0, :flat
    new-instance v0, Landroid/graphics/Camera;
    invoke-direct {v0}, Landroid/graphics/Camera;-><init>()V
    const v1, 18.0f
    invoke-virtual {v0, v1}, Landroid/graphics/Camera;->rotateX(F)V
    invoke-virtual {v0, p1}, Landroid/graphics/Camera;->applyToCanvas(Landroid/graphics/Canvas;)V
    :flat
    .line 314
    if-nez p2, :cond_1

    .line 315
    iget-object p2, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    iget p3, p0, Lapp/portal/home/Home$Room;->drag:I

    if-ltz p3, :cond_0

    const p3, -0x66c93a13

    goto :goto_0

    :cond_0
    const p3, 0x393b4863

    :goto_0
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    const p2, 0x3f5c28f6    # 0.86f

    mul-float/2addr p2, p5

    iget-object p3, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 p4, 0x0

    invoke-virtual {p1, p4, p4, p2, p3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 316
    iget-object p2, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const p3, -0x55000001

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p2, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const p3, 0x3fb33333    # 1.4f

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 317
    neg-float p2, p5

    const p3, 0x3ea8f5c3    # 0.33f

    mul-float/2addr p2, p3

    mul-float/2addr p3, p5

    const/4 v4, 0x0

    iget-object v5, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object v0, p1

    move v1, p2

    move v3, p3

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    const/4 v3, 0x0

    iget-object v5, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 v1, 0x0

    move v2, p2

    move v4, p3

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    goto :goto_1

    .line 319
    :cond_1
    iget-object p3, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/high16 p4, -0x7d000000

    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setColor(I)V

    neg-float p3, p5

    const p4, 0x3f3851ec    # 0.72f

    mul-float v2, p5, p4

    const p4, 0x3fa66666    # 1.3f

    mul-float v4, p5, p4

    iget-object v5, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    move-object v0, p1

    move v1, p3

    move v3, p5

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V

    .line 320
    iget-object p4, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 p6, -0x1

    invoke-virtual {p4, p6}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p4, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {p4, p7}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 321
    new-instance p4, Landroid/graphics/RectF;

    invoke-direct {p4, p3, p3, p5, p5}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object p3, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 p5, 0x0

    invoke-virtual {p1, p2, p5, p4, p3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 322
    iget-object p2, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/16 p3, 0xff

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 324
    :goto_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 325
    return-void
.end method

.method find(FF)I
    .locals 8

    .line 390
    nop

    .line 391
    const/4 v0, -0x1

    const v1, 0x3fb0a3d7    # 1.38f

    const/4 v2, 0x0

    :goto_0
    const/16 v3, 0x2a

    if-ge v2, v3, :cond_2

    .line 392
    iget-object v3, p0, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Landroid/graphics/RectF;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    .line 393
    :cond_0
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerX()F

    move-result v4

    sub-float v4, p1, v4

    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    move-result v5

    div-float/2addr v4, v5

    float-to-double v4, v4

    invoke-virtual {v3}, Landroid/graphics/RectF;->centerY()F

    move-result v6

    sub-float v6, p2, v6

    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    move-result v3

    div-float/2addr v6, v3

    float-to-double v6, v6

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v3

    double-to-float v3, v3

    const/high16 v4, 0x40000000    # 2.0f

    mul-float/2addr v3, v4

    .line 394
    cmpg-float v4, v3, v1

    if-gez v4, :cond_1

    move v0, v2

    move v1, v3

    .line 391
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 396
    :cond_2
    return v0
.end method

.method frost()V
    .locals 23

    .line 261
    move-object/from16 v0, p0

    iget-object v1, v0, Lapp/portal/home/Home$Room;->mist:Landroid/graphics/Bitmap;

    iget v2, v0, Lapp/portal/home/Home$Room;->scene:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    const v2, -0x25442711

    goto :goto_0

    :cond_0
    const v2, -0x4049342d

    :goto_0
    invoke-virtual {v1, v2}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 262
    new-instance v1, Ljava/util/Random;

    const-wide/16 v4, 0x22

    invoke-direct {v1, v4, v5}, Ljava/util/Random;-><init>(J)V

    .line 263
    const/4 v2, 0x0

    move v4, v2

    :goto_1
    const/16 v5, 0x578

    if-ge v4, v5, :cond_4

    .line 264
    const/16 v5, 0x320

    invoke-virtual {v1, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v5

    int-to-float v5, v5

    const/16 v6, 0x1b8

    invoke-virtual {v1, v6}, Ljava/util/Random;->nextInt(I)I

    move-result v6

    int-to-float v12, v6

    invoke-virtual {v1}, Ljava/util/Random;->nextFloat()F

    move-result v6

    const/high16 v7, 0x40800000    # 4.0f

    mul-float/2addr v6, v7

    const/high16 v7, 0x3f800000    # 1.0f

    add-float v13, v6, v7

    .line 265
    iget v6, v0, Lapp/portal/home/Home$Room;->scene:I

    if-ne v6, v3, :cond_2

    .line 266
    iget-object v6, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const v8, 0x68ffffff

    invoke-virtual {v6, v8}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v6, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 267
    move v14, v2

    :goto_2
    const/4 v6, 0x6

    if-ge v14, v6, :cond_3

    .line 268
    int-to-double v6, v14

    const-wide v8, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v6, v8

    const-wide/high16 v8, 0x4008000000000000L    # 3.0

    div-double/2addr v6, v8

    .line 269
    const/high16 v8, 0x40400000    # 3.0f

    mul-float/2addr v8, v13

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v9

    double-to-float v9, v9

    mul-float v15, v8, v9

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v6

    double-to-float v6, v6

    mul-float v16, v8, v6

    .line 270
    iget-object v6, v0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    add-float v9, v5, v15

    add-float v10, v12, v16

    iget-object v11, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    move v7, v5

    move v8, v12

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 271
    const/4 v6, -0x1

    :goto_3
    if-gt v6, v3, :cond_1

    .line 272
    iget-object v7, v0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    const/high16 v8, 0x3f000000    # 0.5f

    mul-float v9, v15, v8

    add-float v18, v5, v9

    mul-float v8, v8, v16

    add-float v19, v12, v8

    const/high16 v8, 0x3f400000    # 0.75f

    mul-float v9, v15, v8

    add-float/2addr v9, v5

    int-to-float v10, v6

    mul-float v11, v10, v16

    const v17, 0x3e6b851f    # 0.23f

    mul-float v11, v11, v17

    add-float v20, v9, v11

    mul-float v8, v8, v16

    add-float/2addr v8, v12

    mul-float/2addr v10, v15

    mul-float v10, v10, v17

    sub-float v21, v8, v10

    iget-object v8, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    move-object/from16 v17, v7

    move-object/from16 v22, v8

    invoke-virtual/range {v17 .. v22}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 271
    add-int/lit8 v6, v6, 0x2

    goto :goto_3

    .line 267
    :cond_1
    add-int/lit8 v14, v14, 0x1

    goto :goto_2

    .line 275
    :cond_2
    iget-object v6, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const v7, 0x48344b60    # 184621.5f

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v6, v0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    iget-object v7, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v6, v5, v12, v13, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 276
    iget-object v6, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const v7, -0x50000001

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v6, v0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    const v7, 0x3e8a3d71    # 0.27f

    mul-float/2addr v7, v13

    sub-float/2addr v5, v7

    const v7, 0x3ecccccd    # 0.4f

    mul-float/2addr v13, v7

    add-float/2addr v12, v13

    iget-object v7, v0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v6, v5, v12, v13, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 263
    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    .line 279
    :cond_4
    return-void
.end method

.method glow(Landroid/graphics/Canvas;FFFI)V
    .locals 9

    .line 294
    iget-object v0, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    new-instance v8, Landroid/graphics/RadialGradient;

    const/4 v6, 0x0

    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v1, v8

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-direct/range {v1 .. v7}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    invoke-virtual {v0, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 295
    iget-object p5, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    iget-object p1, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 296
    return-void
.end method

.method synthetic lambda$carousel$1$app-portal-home-Home$Room(IFLandroid/graphics/Canvas;IFFFF)V
    .locals 12

    .line 333
    move-object v8, p0

    move/from16 v3, p5

    move/from16 v4, p6

    move/from16 v0, p8

    add-int v2, p1, p4

    .line 334
    const/high16 v1, 0x40000000    # 2.0f

    div-float v5, p7, v1

    mul-float v1, v5, v0

    .line 335
    div-int/lit8 v6, p4, 0x5

    mul-int/lit8 v6, v6, 0x48



    int-to-float v6, v6

    add-float/2addr v6, v4

    const v7, 1.09f
    mul-float/2addr v6, v7
    const v9, 482.0f
    add-float/2addr v6, v9
    const v7, 1.16f
    mul-float/2addr v3, v7
    mul-float/2addr v1, v7
    .line 336
    iget-object v7, v8, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    aget-object v7, v7, v2

    add-float v9, p2, v3

    sub-float v10, v9, v1

    sub-float v11, v6, v5

    add-float/2addr v9, v1

    add-float/2addr v6, v5

    invoke-virtual {v7, v10, v11, v9, v6}, Landroid/graphics/RectF;->set(FFFF)V

    move/from16 v3, p5
    .line 337
    iget v1, v8, Lapp/portal/home/Home$Room;->drag:I

    if-eq v2, v1, :cond_0

    .line 338
    invoke-virtual {p3}, Landroid/graphics/Canvas;->save()I
    const v1, -22.0f
    cmpg-float v1, v4, v1
    if-gez v1, :frontFace
    const v6, -5.6f
    const v7, -57.0f
    const v9, 5.6f
    const v10, 0.0f
    invoke-virtual {p3, v6, v7, v9, v10}, Landroid/graphics/Canvas;->clipOutRect(FFFF)Z
    :frontFace

    const/high16 v1, 0x3f800000    # 1.0f

    move-object v9, p3

    invoke-virtual {p3, v0, v1, v3, v4}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 339
    const/4 v6, 0x0

    const/16 v7, 0xff

    move-object v0, p0

    move-object v1, p3

    move/from16 v3, p5

    move/from16 v4, p6

    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->drawApp(Landroid/graphics/Canvas;IFFFFI)V

    invoke-virtual {p3}, Landroid/graphics/Canvas;->restore()V

    .line 341
    :cond_0
    return-void
.end method

.method synthetic lambda$new$3$app-portal-home-Home$Room(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 419
    invoke-virtual {p0, p2}, Lapp/portal/home/Home$Room;->teleport(I)V

    return-void
.end method

.method synthetic lambda$new$4$app-portal-home-Home$Room(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 419
    iget-object p1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    invoke-virtual {p1}, Lapp/portal/home/Home;->settings()V

    return-void
.end method

.method synthetic lambda$new$5$app-portal-home-Home$Room()V
    .locals 4

    .line 416
    const/4 v0, 0x1

    iput-boolean v0, p0, Lapp/portal/home/Home$Room;->held:Z

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lapp/portal/home/Home$Room;->performHapticFeedback(I)Z

    .line 417
    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->button()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 418
    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    new-instance v1, Landroid/app/AlertDialog$Builder;

    iget-object v2, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    invoke-direct {v1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v2, "\u041c\u0435\u0441\u0442\u043e \u043d\u0430\u0437\u043d\u0430\u0447\u0435\u043d\u0438\u044f"

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    iget-object v2, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v2, v2, Lapp/portal/home/Home;->places:[Ljava/lang/String;

    new-instance v3, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda3;

    invoke-direct {v3, p0}, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda3;-><init>(Lapp/portal/home/Home$Room;)V

    .line 419
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    new-instance v2, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda4;

    invoke-direct {v2, p0}, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda4;-><init>(Lapp/portal/home/Home$Room;)V

    const-string v3, "\u041a\u043d\u043e\u043f\u043a\u0430 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430"

    invoke-virtual {v1, v3, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object v1

    iput-object v1, v0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    goto :goto_0

    .line 420
    :cond_0
    iget v0, p0, Lapp/portal/home/Home$Room;->down:I

    if-ltz v0, :cond_1

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    iget-object v1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, v1, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget v2, p0, Lapp/portal/home/Home$Room;->down:I

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 421
    iget v0, p0, Lapp/portal/home/Home$Room;->down:I

    iput v0, p0, Lapp/portal/home/Home$Room;->drag:I

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    goto :goto_0

    .line 422
    :cond_1
    iget-boolean v0, p0, Lapp/portal/home/Home$Room;->wiping:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v0}, Lapp/portal/home/Home;->settings()V

    .line 423
    :cond_2
    :goto_0
    return-void
.end method

.method synthetic lambda$snap$2$app-portal-home-Home$Room(ILandroid/animation/ValueAnimator;)V
    .locals 1

    .line 411
    iget-object v0, p0, Lapp/portal/home/Home$Room;->angle:[F

    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    aput p2, v0, p1

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    return-void
.end method

.method synthetic lambda$teleport$0$app-portal-home-Home$Room(ILandroid/animation/ValueAnimator;)V
    .locals 1

    .line 285
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    iput p2, p0, Lapp/portal/home/Home$Room;->phase:F

    .line 286
    iget p2, p0, Lapp/portal/home/Home$Room;->phase:F

    const/high16 v0, 0x3f000000    # 0.5f

    cmpl-float p2, p2, v0

    if-ltz p2, :cond_0

    iget p2, p0, Lapp/portal/home/Home$Room;->scene:I

    if-eq p2, p1, :cond_0

    .line 287
    iput p1, p0, Lapp/portal/home/Home$Room;->scene:I

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->frost()V

    iget-object p2, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object p2, p2, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "place"

    invoke-interface {p2, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 289
    :cond_0
    iget p1, p0, Lapp/portal/home/Home$Room;->phase:F

    const/high16 p2, 0x3f800000    # 1.0f

    cmpl-float p1, p1, p2

    if-ltz p1, :cond_1

    const/4 p1, 0x0

    iput-boolean p1, p0, Lapp/portal/home/Home$Room;->inFlight:Z

    .line 290
    :cond_1
    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    .line 291
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    .line 461
    iget-object v0, p0, Lapp/portal/home/Home$Room;->hold:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Lapp/portal/home/Home$Room;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 17

    .line 345
    move-object/from16 v8, p0

    move-object/from16 v9, p1

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual/range {p0 .. p0}, Lapp/portal/home/Home$Room;->getWidth()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x43c80000    # 400.0f

    div-float/2addr v0, v1

    invoke-virtual/range {p0 .. p0}, Lapp/portal/home/Home$Room;->getHeight()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x44480000    # 800.0f

    div-float/2addr v2, v3

    invoke-virtual {v9, v0, v2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 346
    iget-object v0, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 v10, -0x1

    invoke-virtual {v0, v10}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, v8, Lapp/portal/home/Home$Room;->bg:Landroid/graphics/Bitmap;

    new-instance v2, Landroid/graphics/RectF;

    const/4 v4, 0x0

    invoke-direct {v2, v4, v4, v1, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v3, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 v11, 0x0

    invoke-virtual {v9, v0, v11, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 347
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget-object v0, v8, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    invoke-virtual {v9, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 348
    iget v0, v8, Lapp/portal/home/Home$Room;->scene:I

    const/4 v12, 0x2

    const/4 v13, 0x0

    if-eqz v0, :cond_0

    .line 349
    iget-object v0, v8, Lapp/portal/home/Home$Room;->views:[Landroid/graphics/Bitmap;

    iget v2, v8, Lapp/portal/home/Home$Room;->scene:I

    aget-object v0, v0, v2

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    int-to-double v2, v2

    const-wide v5, 0x3fe0f5c28f5c28f6L    # 0.53

    mul-double/2addr v2, v5

    double-to-int v2, v2

    .line 350
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    sub-int/2addr v3, v2

    div-int/2addr v3, v12

    .line 351
    new-instance v5, Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    add-int/2addr v2, v3

    invoke-direct {v5, v13, v3, v6, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    iget-object v2, v8, Lapp/portal/home/Home$Room;->glass:Landroid/graphics/RectF;

    iget-object v3, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v9, v0, v5, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 353
    :cond_0
    iget-object v0, v8, Lapp/portal/home/Home$Room;->mist:Landroid/graphics/Bitmap;

    new-instance v2, Landroid/graphics/RectF;

    const v3, 0x42a20000

    const v5, 0x43af0000

    invoke-direct {v2, v4, v3, v1, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v1, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v9, v0, v11, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 354
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 355
    move v14, v13

    :goto_0
    const/4 v0, 0x4

    if-ge v14, v0, :cond_1

    .line 356
    mul-int/lit8 v0, v14, 0x56

    add-int/lit8 v0, v0, 0x47

    int-to-float v3, v0

    const/4 v6, 0x0

    const/16 v7, 0xff

    const v4, 0x443b0000

    const/high16 v5, 0x42780000    # 62.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move v2, v14

    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->tile(Landroid/graphics/Canvas;IFFFFI)V

    .line 357
    add-int/lit8 v2, v14, 0x4

    mul-int/lit8 v0, v14, 0x37

    add-int/lit8 v0, v0, 0x76

    int-to-float v3, v0

    const/4 v6, 0x0
    const v4, 348.0f
    const v5, 46.0f
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->tile(Landroid/graphics/Canvas;IFFFFI)V

    .line 355
    add-int/lit8 v14, v14, 0x1

    goto :goto_0

    .line 359
    :cond_1
    move v14, v13

    :goto_1
    if-ge v14, v12, :cond_3

    .line 360
    if-nez v14, :cond_2

    move v15, v10

    goto :goto_2

    :cond_2
    const/4 v0, 0x1

    move v15, v0

    .line 361
    :goto_2
    mul-int/lit8 v16, v14, 0x2

    add-int/lit8 v2, v16, 0x8


    add-int/lit8 v2, v16, 8
    mul-int/lit8 v0, v14, 110
    add-int/lit16 v0, v0, 114
    int-to-float v3, v0
    const/4 v6, 0x0
    const/16 v7, 0xff
    const v4, 396.0f
    const v5, 48.0f
    move-object/from16 v0, p0
    move-object/from16 v1, p1
    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->tile(Landroid/graphics/Canvas;IFFFFI)V

    add-int/lit8 v2, v16, 9
    mul-int/lit8 v0, v14, 110
    add-int/lit16 v0, v0, 171
    int-to-float v3, v0
    const/4 v6, 0x0
    const/16 v7, 0xff
    const v4, 396.0f
    const v5, 48.0f
    move-object/from16 v0, p0
    move-object/from16 v1, p1
    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->tile(Landroid/graphics/Canvas;IFFFFI)V
    .line 363
    invoke-virtual {v8, v9, v14}, Lapp/portal/home/Home$Room;->carousel(Landroid/graphics/Canvas;I)V

    .line 359
    add-int/lit8 v14, v14, 0x1

    goto :goto_1

    :cond_3
    iget-object v0, v8, Lapp/portal/home/Home$Room;->stand:Lapp/portal/home/Stands;
    iget v0, v0, Lapp/portal/home/Stands;->model:I
    invoke-static {v9, v0}, Lapp/portal/home/Home$Room;->base(Landroid/graphics/Canvas;I)V
    iget-object v0, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->colors:[I

    iget-object v1, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v1, v1, Lapp/portal/home/Home;->style:I

    aget v0, v0, v1

    const v1, -0x66000001

    and-int v5, v0, v1

    const/high16 v2, 0x43480000    # 200.0f

    const v3, 0x440c4000

    const/high16 v4, 0x42680000    # 58.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Home$Room;->glow(Landroid/graphics/Canvas;FFFI)V

    .line 367
    iget-object v0, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v0, v10}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->buttons:[Landroid/graphics/Bitmap;

    iget-object v1, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v1, v1, Lapp/portal/home/Home;->style:I

    aget-object v0, v0, v1

    new-instance v1, Landroid/graphics/RectF;

    const/high16 v2, 0x43730000    # 243.0f

    const v3, 588.0f

    const/high16 v4, 0x431d0000    # 157.0f

    const v5, 524.0f

    invoke-direct {v1, v4, v5, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v2, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v9, v0, v11, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 368
    iget-boolean v0, v8, Lapp/portal/home/Home$Room;->inFlight:Z

    if-eqz v0, :cond_7

    .line 369
    iget v0, v8, Lapp/portal/home/Home$Room;->phase:F

    float-to-double v0, v0

    const-wide v2, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float v6, v0

    .line 370
    move v7, v13

    :goto_3
    const/16 v0, 0x30

    const/high16 v11, 0x40000000    # 2.0f

    const/high16 v1, 0x3f800000    # 1.0f

    const/high16 v2, 0x43480000    # 200.0f

    if-ge v7, v0, :cond_4

    .line 371
    iget v0, v8, Lapp/portal/home/Home$Room;->phase:F

    mul-float/2addr v0, v11

    int-to-float v3, v7

    const/high16 v4, 0x42400000    # 48.0f

    div-float/2addr v3, v4

    add-float/2addr v0, v3

    rem-float/2addr v0, v1

    .line 372
    const/high16 v1, 0x41500000    # 13.0f

    mul-float/2addr v1, v6

    const/high16 v3, 0x41a00000    # 20.0f

    mul-float/2addr v3, v0

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    mul-float/2addr v1, v3

    add-float/2addr v2, v1

    const/high16 v1, 0x439b0000    # 310.0f

    mul-float/2addr v0, v1

    const v1, 0x440c0000

    sub-float v3, v1, v0

    const/high16 v0, 0x40a00000    # 5.0f

    mul-float/2addr v0, v6

    const v1, 0x3dcccccd    # 0.1f

    add-float v4, v0, v1

    iget-object v0, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->colors:[I

    iget-object v1, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v1, v1, Lapp/portal/home/Home;->style:I

    aget v5, v0, v1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Home$Room;->glow(Landroid/graphics/Canvas;FFFI)V

    .line 370
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    .line 374
    :cond_4
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget-object v0, v8, Lapp/portal/home/Home$Room;->mask:Landroid/graphics/Path;

    invoke-virtual {v9, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    const/high16 v0, 0x43260000    # 166.0f

    invoke-virtual {v9, v2, v0}, Landroid/graphics/Canvas;->translate(FF)V

    iget v0, v8, Lapp/portal/home/Home$Room;->phase:F

    const v2, 0x44228000    # 650.0f

    mul-float/2addr v0, v2

    invoke-virtual {v9, v0}, Landroid/graphics/Canvas;->rotate(F)V

    .line 375
    const/high16 v0, 0x43700000    # 240.0f

    mul-float/2addr v0, v6

    add-float v4, v0, v1

    iget-object v0, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->colors:[I

    iget-object v1, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v1, v1, Lapp/portal/home/Home;->style:I

    aget v5, v0, v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Home$Room;->glow(Landroid/graphics/Canvas;FFFI)V

    .line 376
    nop

    :goto_4
    const/16 v0, 0xf0

    if-ge v13, v0, :cond_6

    .line 377
    int-to-double v0, v13

    const-wide v2, 0x3fbc28f5c28f5c29L    # 0.11

    mul-double/2addr v0, v2

    .line 378
    rem-int/lit8 v2, v13, 0x50

    int-to-float v2, v2

    mul-float/2addr v2, v6

    const/high16 v3, 0x40200000    # 2.5f

    mul-float/2addr v2, v3

    .line 379
    iget-object v3, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    rem-int/lit8 v4, v13, 0x3

    if-nez v4, :cond_5

    move v4, v10

    goto :goto_5

    :cond_5
    iget-object v4, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v4, v4, Lapp/portal/home/Home;->colors:[I

    iget-object v5, v8, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v5, v5, Lapp/portal/home/Home;->style:I

    aget v4, v4, v5

    :goto_5
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    double-to-float v3, v3

    mul-float/2addr v3, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float v0, v0

    mul-float/2addr v2, v0

    mul-float v0, v6, v11

    iget-object v1, v8, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    invoke-virtual {v9, v3, v2, v0, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 376
    add-int/lit8 v13, v13, 0x1

    goto :goto_4

    .line 380
    :cond_6
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 382
    :cond_7
    iget v0, v8, Lapp/portal/home/Home$Room;->drag:I

    if-ltz v0, :cond_9

    .line 383
    iget v0, v8, Lapp/portal/home/Home$Room;->x:F

    iget v1, v8, Lapp/portal/home/Home$Room;->y:F

    invoke-virtual {v8, v0, v1}, Lapp/portal/home/Home$Room;->find(FF)I

    move-result v0

    .line 384
    if-ltz v0, :cond_8

    iget-object v1, v8, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroid/graphics/RectF;->centerX()F

    move-result v2

    iget-object v1, v8, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    aget-object v0, v1, v0

    invoke-virtual {v0}, Landroid/graphics/RectF;->centerY()F

    move-result v3

    const/high16 v4, 0x41d00000    # 26.0f

    const/high16 v5, 0x41d00000    # 26.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v5}, Lapp/portal/home/Home$Room;->ringLine(Landroid/graphics/Canvas;FFFF)V

    .line 385
    :cond_8
    iget v2, v8, Lapp/portal/home/Home$Room;->drag:I

    iget v3, v8, Lapp/portal/home/Home$Room;->x:F

    iget v0, v8, Lapp/portal/home/Home$Room;->y:F

    const/high16 v1, 0x41900000    # 18.0f

    sub-float v4, v0, v1

    const/4 v6, 0x0

    const/16 v7, 0xff

    const/high16 v5, 0x41f00000    # 30.0f

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->drawApp(Landroid/graphics/Canvas;IFFFFI)V

    .line 387
    :cond_9
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 388
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 14

    .line 425
    iget v0, p0, Lapp/portal/home/Home$Room;->x:F

    iget v1, p0, Lapp/portal/home/Home$Room;->y:F

    .line 426
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    const/high16 v3, 0x43c80000    # 400.0f

    mul-float/2addr v2, v3

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->getWidth()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v2, v3

    iput v2, p0, Lapp/portal/home/Home$Room;->x:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    const/high16 v3, 0x44480000    # 800.0f

    mul-float/2addr v2, v3

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v2, v3

    iput v2, p0, Lapp/portal/home/Home$Room;->y:F

    .line 427
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    .line 428
    const/4 v2, 0x2

    const/4 v3, 0x3

    const v4, 0x42a20000

    const/4 v5, -0x1

    const/4 v6, 0x1

    if-nez p1, :cond_8

    .line 429
    iget-boolean p1, p0, Lapp/portal/home/Home$Room;->inFlight:Z

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    return v0

    .line 430
    :cond_0
    iget p1, p0, Lapp/portal/home/Home$Room;->x:F

    iput p1, p0, Lapp/portal/home/Home$Room;->sx:F

    iget p1, p0, Lapp/portal/home/Home$Room;->y:F

    iput p1, p0, Lapp/portal/home/Home$Room;->sy:F

    iget p1, p0, Lapp/portal/home/Home$Room;->x:F

    iget v1, p0, Lapp/portal/home/Home$Room;->y:F

    invoke-virtual {p0, p1, v1}, Lapp/portal/home/Home$Room;->find(FF)I

    move-result p1

    iput p1, p0, Lapp/portal/home/Home$Room;->down:I

    iput-boolean v0, p0, Lapp/portal/home/Home$Room;->moving:Z

    iput-boolean v0, p0, Lapp/portal/home/Home$Room;->held:Z

    iput v5, p0, Lapp/portal/home/Home$Room;->drag:I

    .line 431
    iget p1, p0, Lapp/portal/home/Home$Room;->sy:F

    cmpl-float p1, p1, v4

    const/high16 v1, 0x43480000    # 200.0f

    if-lez p1, :cond_1

    iget p1, p0, Lapp/portal/home/Home$Room;->sy:F

    float-to-double v7, p1

    iget p1, p0, Lapp/portal/home/Home$Room;->sx:F

    sub-float/2addr p1, v1

    div-float/2addr p1, v1

    float-to-double v9, p1

    const-wide/high16 v11, 0x4000000000000000L    # 2.0

    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v9

    const-wide/high16 v11, 0x4039000000000000L    # 25.0

    mul-double/2addr v9, v11

    const-wide v11, 0x406fe00000000000L    # 255.0

    add-double/2addr v9, v11

    cmpg-double p1, v7, v9

    if-gez p1, :cond_1

    iget p1, p0, Lapp/portal/home/Home$Room;->down:I

    if-gez p1, :cond_1

    move p1, v6

    goto :goto_0

    :cond_1
    move p1, v0

    :goto_0
    iput-boolean p1, p0, Lapp/portal/home/Home$Room;->wiping:Z

    .line 432
    iget p1, p0, Lapp/portal/home/Home$Room;->down:I

    const/16 v4, 0xc

    if-lt p1, v4, :cond_2

    iget p1, p0, Lapp/portal/home/Home$Room;->down:I

    sub-int/2addr p1, v4

    div-int/lit8 v5, p1, 0x5

    goto :goto_1

    :cond_2
    iget p1, p0, Lapp/portal/home/Home$Room;->sx:F

    const/high16 v4, 0x430d0000    # 141.0f

    cmpg-float p1, p1, v4

    if-ltz p1, :cond_3

    iget p1, p0, Lapp/portal/home/Home$Room;->sx:F

    const v4, 0x43818000    # 259.0f

    cmpl-float p1, p1, v4

    if-lez p1, :cond_5

    :cond_3
    iget p1, p0, Lapp/portal/home/Home$Room;->sy:F

    const v4, 0x43d30000

    cmpl-float p1, p1, v4

    if-ltz p1, :cond_5

    iget p1, p0, Lapp/portal/home/Home$Room;->sy:F

    const v4, 663.0f

    cmpg-float p1, p1, v4

    if-gez p1, :cond_5

    iget p1, p0, Lapp/portal/home/Home$Room;->sx:F

    cmpg-float p1, p1, v1

    if-gez p1, :cond_4

    move v3, v0

    :cond_4
    iget p1, p0, Lapp/portal/home/Home$Room;->sy:F

    const v0, 422.0f

    sub-float/2addr p1, v0

    const v0, 78.48f

    div-float/2addr p1, v0

    float-to-int p1, p1

    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    add-int v5, v3, p1

    :cond_5
    :goto_1
    iput v5, p0, Lapp/portal/home/Home$Room;->ring:I

    .line 433
    iget p1, p0, Lapp/portal/home/Home$Room;->ring:I

    if-ltz p1, :cond_7

    iget-object p1, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    aget-object p1, p1, v0

    if-eqz p1, :cond_6

    iget-object p1, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    aget-object p1, p1, v0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_6
    iget-object p1, p0, Lapp/portal/home/Home$Room;->angle:[F

    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    aget p1, p1, v0

    iput p1, p0, Lapp/portal/home/Home$Room;->base:F

    .line 434
    :cond_7
    iget-boolean p1, p0, Lapp/portal/home/Home$Room;->wiping:Z

    if-nez p1, :cond_19

    iget-object p1, p0, Lapp/portal/home/Home$Room;->hold:Ljava/lang/Runnable;

    const-wide/16 v0, 0x1d6

    invoke-virtual {p0, p1, v0, v1}, Lapp/portal/home/Home$Room;->postDelayed(Ljava/lang/Runnable;J)Z

    goto/16 :goto_5

    .line 435
    :cond_8
    const/high16 v7, 0x40000000    # 2.0f

    if-ne p1, v2, :cond_c

    .line 436
    iget p1, p0, Lapp/portal/home/Home$Room;->x:F

    iget v2, p0, Lapp/portal/home/Home$Room;->sx:F

    sub-float/2addr p1, v2

    float-to-double v2, p1

    iget p1, p0, Lapp/portal/home/Home$Room;->y:F

    iget v5, p0, Lapp/portal/home/Home$Room;->sy:F

    sub-float/2addr p1, v5

    float-to-double v8, p1

    invoke-static {v2, v3, v8, v9}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v2

    const-wide/high16 v8, 0x401c000000000000L    # 7.0

    cmpl-double p1, v2, v8

    if-lez p1, :cond_9

    iput-boolean v6, p0, Lapp/portal/home/Home$Room;->moving:Z

    iget-object p1, p0, Lapp/portal/home/Home$Room;->hold:Ljava/lang/Runnable;

    invoke-virtual {p0, p1}, Lapp/portal/home/Home$Room;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 437
    :cond_9
    iget-boolean p1, p0, Lapp/portal/home/Home$Room;->wiping:Z

    if-eqz p1, :cond_a

    iget-object v8, p0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    mul-float v9, v0, v7

    sub-float/2addr v1, v4

    mul-float v10, v1, v7

    iget p1, p0, Lapp/portal/home/Home$Room;->x:F

    mul-float v11, p1, v7

    iget p1, p0, Lapp/portal/home/Home$Room;->y:F

    sub-float/2addr p1, v4

    mul-float v12, p1, v7

    iget-object v13, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    invoke-virtual/range {v8 .. v13}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    goto/16 :goto_5

    .line 438
    :cond_a
    iget p1, p0, Lapp/portal/home/Home$Room;->drag:I

    if-ltz p1, :cond_b

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    goto/16 :goto_5

    .line 439
    :cond_b
    iget-boolean p1, p0, Lapp/portal/home/Home$Room;->held:Z

    if-nez p1, :cond_19

    iget-boolean p1, p0, Lapp/portal/home/Home$Room;->moving:Z

    if-eqz p1, :cond_19

    iget p1, p0, Lapp/portal/home/Home$Room;->ring:I

    if-ltz p1, :cond_19

    iget-object p1, p0, Lapp/portal/home/Home$Room;->angle:[F

    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    iget v1, p0, Lapp/portal/home/Home$Room;->base:F

    iget v2, p0, Lapp/portal/home/Home$Room;->x:F

    iget v3, p0, Lapp/portal/home/Home$Room;->sx:F

    sub-float/2addr v2, v3

    const/high16 v3, 0x425c0000    # 55.0f

    div-float/2addr v2, v3

    add-float/2addr v1, v2

    aput v1, p1, v0

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    goto/16 :goto_5

    .line 440
    :cond_c
    if-eq p1, v6, :cond_d

    if-ne p1, v3, :cond_19

    .line 441
    :cond_d
    iget-object v0, p0, Lapp/portal/home/Home$Room;->hold:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Lapp/portal/home/Home$Room;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 442
    if-ne p1, v6, :cond_16

    .line 443
    iget-boolean v0, p0, Lapp/portal/home/Home$Room;->wiping:Z

    if-eqz v0, :cond_e

    iget-object v0, p0, Lapp/portal/home/Home$Room;->fog:Landroid/graphics/Canvas;

    iget v1, p0, Lapp/portal/home/Home$Room;->x:F

    mul-float/2addr v1, v7

    iget v2, p0, Lapp/portal/home/Home$Room;->y:F

    sub-float/2addr v2, v4

    mul-float/2addr v2, v7

    iget-object v4, p0, Lapp/portal/home/Home$Room;->rub:Landroid/graphics/Paint;

    invoke-virtual {v0, v1, v2, v4}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    goto/16 :goto_3

    .line 444
    :cond_e
    iget v0, p0, Lapp/portal/home/Home$Room;->drag:I

    if-ltz v0, :cond_10

    .line 445
    iget v0, p0, Lapp/portal/home/Home$Room;->x:F

    iget v1, p0, Lapp/portal/home/Home$Room;->y:F

    invoke-virtual {p0, v0, v1}, Lapp/portal/home/Home$Room;->find(FF)I

    move-result v0

    .line 446
    iget-boolean v1, p0, Lapp/portal/home/Home$Room;->moving:Z

    if-nez v1, :cond_f

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v1, p0, Lapp/portal/home/Home$Room;->drag:I

    invoke-virtual {v0, v1}, Lapp/portal/home/Home;->menu(I)V

    goto/16 :goto_2

    .line 447
    :cond_f
    if-ltz v0, :cond_15

    iget-object v1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, v1, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aget-object v1, v1, v0

    iget-object v2, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v2, v2, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget-object v4, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v4, v4, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget v7, p0, Lapp/portal/home/Home$Room;->drag:I

    aget-object v4, v4, v7

    aput-object v4, v2, v0

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget v2, p0, Lapp/portal/home/Home$Room;->drag:I

    aput-object v1, v0, v2

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v0}, Lapp/portal/home/Home;->save()V

    goto/16 :goto_2

    .line 448
    :cond_10
    iget-boolean v0, p0, Lapp/portal/home/Home$Room;->held:Z

    if-nez v0, :cond_15

    .line 449
    iget-boolean v0, p0, Lapp/portal/home/Home$Room;->moving:Z

    if-eqz v0, :cond_11

    .line 450
    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    if-gez v0, :cond_16

    iget v0, p0, Lapp/portal/home/Home$Room;->sy:F

    iget v1, p0, Lapp/portal/home/Home$Room;->y:F

    sub-float/2addr v0, v1

    const/high16 v1, 0x42340000    # 45.0f

    cmpl-float v0, v0, v1

    if-lez v0, :cond_16

    iget v0, p0, Lapp/portal/home/Home$Room;->x:F

    iget v1, p0, Lapp/portal/home/Home$Room;->sx:F

    sub-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    iget v1, p0, Lapp/portal/home/Home$Room;->sy:F

    iget v2, p0, Lapp/portal/home/Home$Room;->y:F

    sub-float/2addr v1, v2

    cmpg-float v0, v0, v1

    if-gez v0, :cond_16

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->drawer(I)V

    goto :goto_3

    .line 451
    :cond_11
    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->button()Z

    move-result v0

    if-eqz v0, :cond_12

    iget v0, p0, Lapp/portal/home/Home$Room;->scene:I

    add-int/2addr v0, v6

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/2addr v0, v1

    rem-int/2addr v0, v3

    invoke-virtual {p0, v0}, Lapp/portal/home/Home$Room;->teleport(I)V

    goto :goto_3

    .line 452
    :cond_12
    iget v0, p0, Lapp/portal/home/Home$Room;->down:I

    if-ltz v0, :cond_14

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    iget-object v1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, v1, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget v2, p0, Lapp/portal/home/Home$Room;->down:I

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v1, v1, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget v2, p0, Lapp/portal/home/Home$Room;->down:I

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Lapp/portal/home/Home;->launch(Ljava/lang/String;)V

    goto :goto_3

    :cond_13
    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget v1, p0, Lapp/portal/home/Home$Room;->down:I

    invoke-virtual {v0, v1}, Lapp/portal/home/Home;->drawer(I)V

    goto :goto_3

    .line 453
    :cond_14
    iget v0, p0, Lapp/portal/home/Home$Room;->y:F

    const/high16 v1, 0x44200000    # 640.0f

    cmpl-float v0, v0, v1

    if-lez v0, :cond_16

    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->drawer(I)V

    goto :goto_3

    .line 448
    :cond_15
    :goto_2
    nop

    .line 456
    :cond_16
    :goto_3
    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    if-ltz v0, :cond_18

    iget v0, p0, Lapp/portal/home/Home$Room;->ring:I

    if-ne p1, v3, :cond_17

    iget p1, p0, Lapp/portal/home/Home$Room;->base:F

    goto :goto_4

    :cond_17
    iget-object p1, p0, Lapp/portal/home/Home$Room;->angle:[F

    iget v1, p0, Lapp/portal/home/Home$Room;->ring:I

    aget p1, p1, v1

    :goto_4
    invoke-virtual {p0, v0, p1}, Lapp/portal/home/Home$Room;->snap(IF)V

    .line 457
    :cond_18
    iput v5, p0, Lapp/portal/home/Home$Room;->drag:I

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    .line 459
    :cond_19
    :goto_5
    return v6
.end method

.method reveal(I)V
    .locals 3

    .line 399
    const/16 v0, 0xc

    if-ge p1, v0, :cond_0

    return-void

    .line 400
    :cond_0
    sub-int/2addr p1, v0

    div-int/lit8 v0, p1, 0x5

    .line 401
    iget-object v1, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object v1, v1, v0

    if-eqz v1, :cond_1

    iget-object v1, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object v1, v1, v0

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 402
    :cond_1
    iget-object v1, p0, Lapp/portal/home/Home$Room;->angle:[F

    rem-int/lit8 p1, p1, 0x5

    neg-int p1, p1

    int-to-float p1, p1

    aput p1, v1, v0

    .line 403
    iget-object p1, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object p1, p1, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ring"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lapp/portal/home/Home$Room;->angle:[F

    aget v0, v2, v0

    float-to-int v0, v0

    invoke-interface {p1, v1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {p0}, Lapp/portal/home/Home$Room;->invalidate()V

    .line 404
    return-void
.end method

.method ringLine(Landroid/graphics/Canvas;FFFF)V
    .locals 9

    .line 298
    iget-object v0, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 299
    const/4 v0, 0x3

    :goto_0
    if-lez v0, :cond_2

    .line 300
    iget-object v1, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    const v3, -0x520001

    goto :goto_1

    :cond_0
    const v3, 0x4500dfff    # 2061.9998f

    :goto_1
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v1, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    if-ne v0, v2, :cond_1

    const v2, 0x3fb33333    # 1.4f

    goto :goto_2

    :cond_1
    mul-int v2, v0, v0

    int-to-float v2, v2

    :goto_2
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 301
    sub-float v4, p2, p4

    sub-float v5, p3, p5

    add-float v6, p2, p4

    add-float v7, p3, p5

    iget-object v8, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    move-object v3, p1

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V

    .line 299
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    .line 303
    :cond_2
    iget-object p1, p0, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 304
    return-void
.end method

.method snap(IF)V
    .locals 4

    .line 406
    iget-object v0, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object v0, v0, p1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object v0, v0, p1

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 407
    :cond_0
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 408
    iget-object v0, p0, Lapp/portal/home/Home$Room;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ring"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    rem-int/lit8 v2, p2, 0x5

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 409
    iget-object v0, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    iget-object v1, p0, Lapp/portal/home/Home$Room;->angle:[F

    aget v1, v1, p1

    int-to-float p2, p2

    const/4 v2, 0x2

    new-array v2, v2, [F

    const/4 v3, 0x0

    aput v1, v2, v3

    const/4 v1, 0x1

    aput p2, v2, v1

    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p2

    aput-object p2, v0, p1

    .line 410
    iget-object p2, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object p2, p2, p1

    const-wide/16 v0, 0x104

    invoke-virtual {p2, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 411
    iget-object p2, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object p2, p2, p1

    new-instance v0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda5;

    invoke-direct {v0, p0, p1}, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda5;-><init>(Lapp/portal/home/Home$Room;I)V

    invoke-virtual {p2, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 412
    iget-object p2, p0, Lapp/portal/home/Home$Room;->spin:[Landroid/animation/ValueAnimator;

    aget-object p1, p2, p1

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 413
    return-void
.end method

.method teleport(I)V
    .locals 3

    .line 281
    iget-boolean v0, p0, Lapp/portal/home/Home$Room;->inFlight:Z

    if-eqz v0, :cond_0

    return-void

    .line 282
    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lapp/portal/home/Home$Room;->inFlight:Z

    .line 283
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    const-wide/16 v1, 0x5dc

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 284
    new-instance v1, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0, p1}, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;-><init>(Lapp/portal/home/Home$Room;I)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 291
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 292
    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method tile(Landroid/graphics/Canvas;IFFFFI)V
    .locals 9

    .line 306
    move-object v8, p0

    move v2, p2

    iget-object v0, v8, Lapp/portal/home/Home$Room;->hit:[Landroid/graphics/RectF;

    aget-object v0, v0, v2

    const/high16 v1, 0x40000000    # 2.0f

    div-float v5, p5, v1

    .line 307
    sub-float v1, p3, v5

    sub-float v3, p4, v5

    add-float v4, p3, v5

    add-float v6, p4, v5

    invoke-virtual {v0, v1, v3, v4, v6}, Landroid/graphics/RectF;->set(FFFF)V

    .line 308
    iget v0, v8, Lapp/portal/home/Home$Room;->drag:I

    if-ne v2, v0, :cond_0

    return-void

    .line 309
    :cond_0
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v6, p6

    move/from16 v7, p7

    invoke-virtual/range {v0 .. v7}, Lapp/portal/home/Home$Room;->drawApp(Landroid/graphics/Canvas;IFFFFI)V

    .line 310
    return-void
.end method


.method static base(Landroid/graphics/Canvas;I)V
    .locals 7
    move-object v0, p0
    new-instance v5, Landroid/graphics/Paint;
    const/4 v6, 1
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43140000
    const v2, 0x4427c000
    const v3, 0x437c0000
    const v4, 0x442f8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43160000
    const v2, 0x44280000
    const v3, 0x437a0000
    const v4, 0x442f4000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43180000
    const v2, 0x44284000
    const v3, 0x43780000
    const v4, 0x442f0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431a0000
    const v2, 0x44288000
    const v3, 0x43760000
    const v4, 0x442ec000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431c0000
    const v2, 0x4428c000
    const v3, 0x43740000
    const v4, 0x442e8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431e0000
    const v2, 0x44290000
    const v3, 0x43720000
    const v4, 0x442e4000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43200000
    const v2, 0x44294000
    const v3, 0x43700000
    const v4, 0x442e0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43220000
    const v2, 0x44298000
    const v3, 0x436e0000
    const v4, 0x442dc000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x2512040c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x4429c000
    const v3, 0x436c0000
    const v4, 0x442d8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const/4 v6, 2
    if-eq p1, v6, :silver
    const/4 v6, 7
    if-eq p1, v6, :silver
    const/4 v6, 4
    if-eq p1, v6, :dark
    const/4 v6, 6
    if-eq p1, v6, :dark
    const/16 v6, 9
    if-eq p1, v6, :dark
    const v6, 0xff834417
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44284000
    const v3, 0x436d0000
    const v4, 0x442cc000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff834417
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x4428c000
    const v3, 0x436d0000
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff834417
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44290000
    const v3, 0x436d0000
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xfffcb849
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432f5555
    const v2, 0x4428c000
    const v3, 0x4360aaab
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xfffcb849
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432f5555
    const v2, 0x44290000
    const v3, 0x4360aaab
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffffe198
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433baaab
    const v2, 0x4428c000
    const v3, 0x43545555
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffffe198
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433baaab
    const v2, 0x44290000
    const v3, 0x43545555
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff58281a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44264000
    const v3, 0x436d0000
    const v4, 0x442b0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff30140e
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43270000
    const v2, 0x44264000
    const v3, 0x43690000
    const v4, 0x442ac000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff30140e
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43270000
    const v2, 0x44118000
    const v3, 0x43690000
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff30140e
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43270000
    const v2, 0x44270000
    const v3, 0x43690000
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff58281a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d999a
    const v2, 0x44118000
    const v3, 0x43626666
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff58281a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d999a
    const v2, 0x44270000
    const v3, 0x43626666
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff783e22
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43343333
    const v2, 0x44118000
    const v3, 0x435bcccd
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff783e22
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43343333
    const v2, 0x44270000
    const v3, 0x435bcccd
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff884f2c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433acccd
    const v2, 0x44118000
    const v3, 0x43553333
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff884f2c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433acccd
    const v2, 0x44270000
    const v3, 0x43553333
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff985935
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43416666
    const v2, 0x44118000
    const v3, 0x434e999a
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff985935
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43416666
    const v2, 0x44270000
    const v3, 0x434e999a
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43296666
    const v2, 0x44148000
    const v3, 0x432a999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d6666
    const v2, 0x44148000
    const v3, 0x432e999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43316666
    const v2, 0x44148000
    const v3, 0x4332999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43356666
    const v2, 0x44148000
    const v3, 0x4336999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43396666
    const v2, 0x44148000
    const v3, 0x433a999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433d6666
    const v2, 0x44148000
    const v3, 0x433e999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43416666
    const v2, 0x44148000
    const v3, 0x4342999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43456666
    const v2, 0x44148000
    const v3, 0x4346999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43496666
    const v2, 0x44148000
    const v3, 0x434a999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x434d6666
    const v2, 0x44148000
    const v3, 0x434e999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43516666
    const v2, 0x44148000
    const v3, 0x4352999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43556666
    const v2, 0x44148000
    const v3, 0x4356999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43596666
    const v2, 0x44148000
    const v3, 0x435a999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x435d6666
    const v2, 0x44148000
    const v3, 0x435e999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43616666
    const v2, 0x44148000
    const v3, 0x4362999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0x40180402
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43656666
    const v2, 0x44148000
    const v3, 0x4366999a
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff30140e
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x44100000
    const v3, 0x43750000
    const v4, 0x44148000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff30140e
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x4410c000
    const v3, 0x43750000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff30140e
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x4410c000
    const v3, 0x43750000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff58281a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x4410c000
    const v3, 0x436c0000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff58281a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x4410c000
    const v3, 0x436c0000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff783e22
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d0000
    const v2, 0x4410c000
    const v3, 0x43630000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff783e22
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d0000
    const v2, 0x4410c000
    const v3, 0x43630000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff884f2c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43360000
    const v2, 0x4410c000
    const v3, 0x435a0000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff884f2c
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43360000
    const v2, 0x4410c000
    const v3, 0x435a0000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff985935
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433f0000
    const v2, 0x4410c000
    const v3, 0x43510000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff985935
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433f0000
    const v2, 0x4410c000
    const v3, 0x43510000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xfffcb849
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431a0000
    const v2, 0x440dc000
    const v3, 0x43760000
    const v4, 0x44144000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff783e22
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x440d8000
    const v3, 0x43750000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff58281a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431e0000
    const v2, 0x440e0000
    const v3, 0x43720000
    const v4, 0x44138000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x99120913
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x440e8000
    const v3, 0x436c0000
    const v4, 0x4412c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    return-void
    :silver
    const v6, 0xff384354
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44284000
    const v3, 0x436d0000
    const v4, 0x442cc000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff384354
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x4428c000
    const v3, 0x436d0000
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff384354
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44290000
    const v3, 0x436d0000
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9eb6c9
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c4000
    const v2, 0x4428c000
    const v3, 0x4363c000
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9eb6c9
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c4000
    const v2, 0x44290000
    const v3, 0x4363c000
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xfff8feff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43358000
    const v2, 0x4428c000
    const v3, 0x435a8000
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xfff8feff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43358000
    const v2, 0x44290000
    const v3, 0x435a8000
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff667b96
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433ec000
    const v2, 0x4428c000
    const v3, 0x43514000
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff667b96
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433ec000
    const v2, 0x44290000
    const v3, 0x43514000
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9bb6d0
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44264000
    const v3, 0x436d0000
    const v4, 0x442b0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff394963
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433b0000
    const v2, 0x44264000
    const v3, 0x43550000
    const v4, 0x442ac000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff394963
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433b0000
    const v2, 0x44118000
    const v3, 0x43550000
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff394963
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433b0000
    const v2, 0x44270000
    const v3, 0x43550000
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9bb6d0
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433d2aab
    const v2, 0x44118000
    const v3, 0x4352d555
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9bb6d0
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433d2aab
    const v2, 0x44270000
    const v3, 0x4352d555
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe9faff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433f5555
    const v2, 0x44118000
    const v3, 0x4350aaab
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe9faff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433f5555
    const v2, 0x44270000
    const v3, 0x4350aaab
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff94b3ca
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43418000
    const v2, 0x44118000
    const v3, 0x434e8000
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff94b3ca
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43418000
    const v2, 0x44270000
    const v3, 0x434e8000
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff516e8b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x4343aaab
    const v2, 0x44118000
    const v3, 0x434c5555
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff516e8b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x4343aaab
    const v2, 0x44270000
    const v3, 0x434c5555
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff7096b2
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x4345d555
    const v2, 0x44118000
    const v3, 0x434a2aab
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff7096b2
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x4345d555
    const v2, 0x44270000
    const v3, 0x434a2aab
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff394963
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x44100000
    const v3, 0x43750000
    const v4, 0x44148000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff394963
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x4410c000
    const v3, 0x43750000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff394963
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x4410c000
    const v3, 0x43750000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9bb6d0
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43228000
    const v2, 0x4410c000
    const v3, 0x436d8000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9bb6d0
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43228000
    const v2, 0x4410c000
    const v3, 0x436d8000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe9faff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432a0000
    const v2, 0x4410c000
    const v3, 0x43660000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe9faff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432a0000
    const v2, 0x4410c000
    const v3, 0x43660000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff94b3ca
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43318000
    const v2, 0x4410c000
    const v3, 0x435e8000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff94b3ca
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43318000
    const v2, 0x4410c000
    const v3, 0x435e8000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff516e8b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43390000
    const v2, 0x4410c000
    const v3, 0x43570000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff516e8b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43390000
    const v2, 0x4410c000
    const v3, 0x43570000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff7096b2
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43408000
    const v2, 0x4410c000
    const v3, 0x434f8000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff7096b2
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43408000
    const v2, 0x4410c000
    const v3, 0x434f8000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9eb6c9
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431a0000
    const v2, 0x440dc000
    const v3, 0x43760000
    const v4, 0x44144000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe9faff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x440d8000
    const v3, 0x43750000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff9bb6d0
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431e0000
    const v2, 0x440e0000
    const v3, 0x43720000
    const v4, 0x44138000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x99120913
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x440e8000
    const v3, 0x436c0000
    const v4, 0x4412c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    return-void
    :dark
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44284000
    const v3, 0x436d0000
    const v4, 0x442cc000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x4428c000
    const v3, 0x436d0000
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44290000
    const v3, 0x436d0000
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432f5555
    const v2, 0x4428c000
    const v3, 0x4360aaab
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432f5555
    const v2, 0x44290000
    const v3, 0x4360aaab
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe2bcff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433baaab
    const v2, 0x4428c000
    const v3, 0x43545555
    const v4, 0x442a8000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe2bcff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433baaab
    const v2, 0x44290000
    const v3, 0x43545555
    const v4, 0x442c0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff34314a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43230000
    const v2, 0x44264000
    const v3, 0x436d0000
    const v4, 0x442b0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff110f20
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44264000
    const v3, 0x43640000
    const v4, 0x442ac000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff110f20
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44118000
    const v3, 0x43640000
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff110f20
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44270000
    const v3, 0x43640000
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff34314a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x4331999a
    const v2, 0x44118000
    const v3, 0x435e6666
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff34314a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x4331999a
    const v2, 0x44270000
    const v3, 0x435e6666
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff454258
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43373333
    const v2, 0x44118000
    const v3, 0x4358cccd
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff454258
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43373333
    const v2, 0x44270000
    const v3, 0x4358cccd
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff24203b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433ccccd
    const v2, 0x44118000
    const v3, 0x43533333
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff24203b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433ccccd
    const v2, 0x44270000
    const v3, 0x43533333
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff161324
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43426666
    const v2, 0x44118000
    const v3, 0x434d999a
    const v4, 0x44288000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff161324
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43426666
    const v2, 0x44270000
    const v3, 0x434d999a
    const v4, 0x442a0000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44148000
    const v3, 0x43640000
    const v4, 0x44190000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44164000
    const v3, 0x43640000
    const v4, 0x4416c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44154000
    const v3, 0x43640000
    const v4, 0x44184000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43355555
    const v2, 0x44164000
    const v3, 0x435aaaab
    const v4, 0x4416c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43355555
    const v2, 0x44154000
    const v3, 0x435aaaab
    const v4, 0x44184000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe2bcff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433eaaab
    const v2, 0x44164000
    const v3, 0x43515555
    const v4, 0x4416c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe2bcff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433eaaab
    const v2, 0x44154000
    const v3, 0x43515555
    const v4, 0x44184000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x4423c000
    const v3, 0x43640000
    const v4, 0x44284000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44258000
    const v3, 0x43640000
    const v4, 0x44260000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff5926a1
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432c0000
    const v2, 0x44248000
    const v3, 0x43640000
    const v4, 0x44278000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43355555
    const v2, 0x44258000
    const v3, 0x435aaaab
    const v4, 0x44260000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43355555
    const v2, 0x44248000
    const v3, 0x435aaaab
    const v4, 0x44278000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe2bcff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433eaaab
    const v2, 0x44258000
    const v3, 0x43515555
    const v4, 0x44260000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffe2bcff
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433eaaab
    const v2, 0x44248000
    const v3, 0x43515555
    const v4, 0x44278000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff110f20
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x44100000
    const v3, 0x43750000
    const v4, 0x44148000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff110f20
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x4410c000
    const v3, 0x43750000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff110f20
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x4410c000
    const v3, 0x43750000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff34314a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x4410c000
    const v3, 0x436c0000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff34314a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x4410c000
    const v3, 0x436c0000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff454258
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d0000
    const v2, 0x4410c000
    const v3, 0x43630000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff454258
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x432d0000
    const v2, 0x4410c000
    const v3, 0x43630000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff24203b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43360000
    const v2, 0x4410c000
    const v3, 0x435a0000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff24203b
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43360000
    const v2, 0x4410c000
    const v3, 0x435a0000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff161324
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433f0000
    const v2, 0x4410c000
    const v3, 0x43510000
    const v4, 0x44124000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff161324
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x433f0000
    const v2, 0x4410c000
    const v3, 0x43510000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xffa36dfa
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431a0000
    const v2, 0x440dc000
    const v3, 0x43760000
    const v4, 0x44144000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff454258
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431b0000
    const v2, 0x440d8000
    const v3, 0x43750000
    const v4, 0x4413c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0xff34314a
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x431e0000
    const v2, 0x440e0000
    const v3, 0x43720000
    const v4, 0x44138000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    const v6, 0x99120913
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V
    const v1, 0x43240000
    const v2, 0x440e8000
    const v3, 0x436c0000
    const v4, 0x4412c000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawOval(FFFFLandroid/graphics/Paint;)V
    return-void
.end method
