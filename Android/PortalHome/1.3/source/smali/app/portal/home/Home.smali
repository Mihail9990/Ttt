.class public Lapp/portal/home/Home;
.super Landroid/app/Activity;
.source "Home.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lapp/portal/home/Home$Room;
    }
.end annotation


# instance fields
.field final apps:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final buttons:[Landroid/graphics/Bitmap;

.field final colors:[I

.field dialog:Landroid/app/Dialog;

.field final icons:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field final labels:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final names:[Ljava/lang/String;

.field final order:[I

.field final places:[Ljava/lang/String;

.field prefs:Landroid/content/SharedPreferences;

.field room:Lapp/portal/home/Home$Room;

.field final slots:[Ljava/lang/String;

.field style:I


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 18
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 21
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    .line 22
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    .line 23
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lapp/portal/home/Home;->icons:Ljava/util/HashMap;

    .line 24
    const/16 v0, 0x2a

    new-array v1, v0, [Ljava/lang/String;

    iput-object v1, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    .line 25
    const/4 v1, 0x4

    new-array v1, v1, [Landroid/graphics/Bitmap;

    iput-object v1, p0, Lapp/portal/home/Home;->buttons:[Landroid/graphics/Bitmap;

    .line 26
    const-string v1, "\u0427\u0451\u0440\u043d\u0430\u044f \u0434\u044b\u0440\u0430"

    const-string v2, "\u0414\u0438\u0430\u0444\u0440\u0430\u0433\u043c\u0430"

    const-string v3, "\u0413\u0430\u043b\u0430\u043a\u0442\u0438\u043a\u0430"

    const-string v4, "\u041f\u043b\u0430\u043d\u0435\u0442\u0430 \u0417\u0435\u043c\u043b\u044f"

    filled-new-array {v3, v4, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lapp/portal/home/Home;->names:[Ljava/lang/String;

    .line 27
    const-string v1, "\u0417\u0438\u043c\u043d\u0438\u0439 \u043b\u0435\u0441 \u2022 \u043b\u0438\u0441\u0430"

    const-string v2, "\u0422\u0440\u043e\u043f\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u043e\u0441\u0442\u0440\u043e\u0432"

    const-string v3, "\u0413\u043e\u0440\u043e\u0434 \u043d\u0430 \u0437\u0430\u043a\u0430\u0442\u0435"

    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lapp/portal/home/Home;->places:[Ljava/lang/String;

    .line 28
    const/16 v1, -0x7fcd

    const v2, -0xa66b

    const v3, -0x4b9901

    const v4, -0xcd5001

    filled-new-array {v3, v4, v1, v2}, [I

    move-result-object v1

    iput-object v1, p0, Lapp/portal/home/Home;->colors:[I

    .line 71
    new-array v0, v0, [I

    fill-array-data v0, :array_0

    iput-object v0, p0, Lapp/portal/home/Home;->order:[I

    return-void

    :array_0
    .array-data 4
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0x1b
        0x1c
        0x11
        0x12
        0x20
        0x21
        0x16
        0x17
        0x25
        0x26
        0xe
        0xf
        0x10
        0x13
        0x14
        0x15
        0x18
        0x19
        0x1a
        0x1d
        0x1e
        0x1f
        0x22
        0x23
        0x24
        0x27
        0x28
        0x29
    .end array-data
.end method

.method static synthetic lambda$gallery$6([IILjava/lang/Runnable;Landroid/view/View;)V
    .locals 1

    .line 182
    add-int/lit8 p1, p1, 0x1

    const/4 v0, 0x0

    aput p1, p0, v0

    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    const p0, 0x3f70a3d7    # 0.94f

    invoke-virtual {p3, p0}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {p3, p0}, Landroid/view/View;->setScaleY(F)V

    .line 183
    invoke-virtual {p3}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const-wide/16 p1, 0xaa

    invoke-virtual {p0, p1, p2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 184
    return-void
.end method

.method static synthetic lambda$gallery$7(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 189
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method


# virtual methods
.method asset(Ljava/lang/String;I)Landroid/graphics/Bitmap;
    .locals 1

    .line 33
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    iput p2, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 34
    :try_start_0
    invoke-virtual {p0}, Lapp/portal/home/Home;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p2, 0x0

    :try_start_1
    invoke-static {p1, p2, v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p1, :cond_0

    :try_start_2
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :cond_0
    return-object p2

    :catchall_0
    move-exception p2

    if-eqz p1, :cond_1

    :try_start_3
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    :try_start_4
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    throw p2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 35
    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method close()V
    .locals 1

    .line 92
    iget-object v0, p0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    :cond_0
    return-void
.end method

.method dp(I)I
    .locals 1

    .line 31
    int-to-float p1, p1

    invoke-virtual {p0}, Lapp/portal/home/Home;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1
.end method

.method drawer(I)V
    .locals 3

    .line 96
    new-instance v0, Landroid/widget/GridView;

    invoke-direct {v0, p0}, Landroid/widget/GridView;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    const/16 v1, 0x8

    const/16 v2, 0x10

    invoke-virtual {v0, v1, v2, v1, v2}, Landroid/widget/GridView;->setPadding(IIII)V

    .line 97
    new-instance v1, Lapp/portal/home/Home$1;

    invoke-direct {v1, p0}, Lapp/portal/home/Home$1;-><init>(Lapp/portal/home/Home;)V

    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 111
    new-instance v1, Lapp/portal/home/Home$$ExternalSyntheticLambda0;

    invoke-direct {v1, p0, p1}, Lapp/portal/home/Home$$ExternalSyntheticLambda0;-><init>(Lapp/portal/home/Home;I)V

    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 114
    new-instance v1, Lapp/portal/home/Home$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0, p1}, Lapp/portal/home/Home$$ExternalSyntheticLambda1;-><init>(Lapp/portal/home/Home;I)V

    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 122
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    if-gez p1, :cond_0

    const-string v2, "\u0412\u0441\u0435 \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u044f"

    goto :goto_0

    :cond_0
    const-string v2, "\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u0435"

    :goto_0
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "\u0417\u0430\u043a\u0440\u044b\u0442\u044c"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 123
    if-gez p1, :cond_1

    new-instance p1, Lapp/portal/home/Home$$ExternalSyntheticLambda2;

    invoke-direct {p1, p0}, Lapp/portal/home/Home$$ExternalSyntheticLambda2;-><init>(Lapp/portal/home/Home;)V

    const-string v1, "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438"

    invoke-virtual {v0, v1, p1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 124
    :cond_1
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object p1

    iput-object p1, p0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    .line 125
    return-void
.end method

.method gallery()V
    .locals 20

    .line 136
    move-object/from16 v0, p0

    invoke-virtual/range {p0 .. p0}, Lapp/portal/home/Home;->close()V

    .line 137
    new-instance v1, Landroid/app/Dialog;

    const v2, 0x103022e

    invoke-direct {v1, v0, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 138
    iput-object v1, v0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    .line 139
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 140
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    sget-object v5, Landroid/graphics/drawable/GradientDrawable$Orientation;->TL_BR:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const v6, -0xece9d9

    const v7, -0xf6f1e5

    const v8, -0xcfdbc8

    filled-new-array {v8, v6, v7}, [I

    move-result-object v6

    invoke-direct {v4, v5, v6}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 142
    const/16 v4, 0xa

    invoke-virtual {v0, v4}, Lapp/portal/home/Home;->dp(I)I

    move-result v5

    const/16 v6, 0xc

    invoke-virtual {v0, v6}, Lapp/portal/home/Home;->dp(I)I

    move-result v6

    invoke-virtual {v0, v4}, Lapp/portal/home/Home;->dp(I)I

    move-result v7

    invoke-virtual {v0, v4}, Lapp/portal/home/Home;->dp(I)I

    move-result v8

    invoke-virtual {v2, v5, v6, v7, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 143
    const/16 v5, 0x19

    const/16 v6, -0xd21

    const-string v7, "\u041f\u043e\u0434\u0441\u0442\u0430\u0432\u043a\u0438"

    invoke-virtual {v0, v7, v5, v6}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v5

    .line 144
    sget-object v6, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 145
    const/16 v5, 0xe

    const v6, -0x383e2e

    const-string v7, "\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0434\u0438\u0437\u0430\u0439\u043d \u0434\u043b\u044f \u043e\u0431\u0435\u0438\u0445 \u0441\u0442\u043e\u0440\u043e\u043d"

    invoke-virtual {v0, v7, v5, v6}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v5

    .line 146
    const/4 v6, 0x3

    invoke-virtual {v0, v6}, Lapp/portal/home/Home;->dp(I)I

    move-result v7

    invoke-virtual {v0, v4}, Lapp/portal/home/Home;->dp(I)I

    move-result v4

    const/4 v8, 0x0

    invoke-virtual {v5, v8, v7, v8, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 147
    new-instance v4, Landroid/widget/ScrollView;

    invoke-direct {v4, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, v3}, Landroid/widget/ScrollView;->setFillViewport(Z)V

    .line 148
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v5, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    invoke-virtual {v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 149
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v9, -0x1

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-direct {v7, v9, v8, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 150
    iget-object v4, v0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    iget-object v4, v4, Lapp/portal/home/Home$Room;->stand:Lapp/portal/home/Stands;

    iget v4, v4, Lapp/portal/home/Stands;->model:I

    filled-new-array {v4}, [I

    move-result-object v4

    .line 151
    const/16 v7, 0x9

    new-array v11, v7, [Landroid/widget/LinearLayout;

    .line 152
    new-array v7, v7, [Landroid/widget/TextView;

    .line 153
    new-instance v12, Lapp/portal/home/Home$$ExternalSyntheticLambda4;

    invoke-direct {v12, v0, v4, v11, v7}, Lapp/portal/home/Home$$ExternalSyntheticLambda4;-><init>(Lapp/portal/home/Home;[I[Landroid/widget/LinearLayout;[Landroid/widget/TextView;)V

    .line 163
    move v13, v8

    :goto_0
    if-ge v13, v6, :cond_1

    .line 164
    new-instance v14, Landroid/widget/LinearLayout;

    invoke-direct {v14, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/16 v15, 0x9a

    invoke-virtual {v0, v15}, Lapp/portal/home/Home;->dp(I)I

    move-result v15

    invoke-virtual {v14, v15}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 165
    new-instance v15, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, -0x2

    invoke-direct {v15, v9, v8, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v14, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 166
    const/4 v8, 0x0

    :goto_1
    if-ge v8, v6, :cond_0

    .line 167
    mul-int/lit8 v15, v13, 0x3

    add-int/2addr v15, v8

    .line 168
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    aput-object v6, v11, v15

    invoke-virtual {v6, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 169
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    move-object/from16 v16, v5

    const/4 v5, 0x0

    invoke-direct {v3, v5, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 v5, 0x4

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v9

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v10

    move-object/from16 v17, v11

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v11

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v5

    invoke-virtual {v3, v9, v10, v11, v5}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    invoke-virtual {v14, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 170
    new-instance v3, Landroid/widget/ImageView;

    invoke-direct {v3, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    sget-object v5, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 171
    const/16 v5, 0x260

    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v10, 0x120

    invoke-static {v10, v5, v9}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v5

    .line 172
    new-instance v9, Landroid/graphics/Canvas;

    invoke-direct {v9, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/high16 v10, 0x40000000    # 2.0f

    invoke-virtual {v9, v10, v10}, Landroid/graphics/Canvas;->scale(FF)V

    const/high16 v10, 0x42900000    # 72.0f

    const/high16 v11, 0x42a00000    # 80.0f

    invoke-virtual {v9, v10, v11}, Landroid/graphics/Canvas;->translate(FF)V

    .line 173
    new-instance v10, Lapp/portal/home/Stands;

    add-int/lit8 v11, v15, 0x1

    move-object/from16 v18, v14

    const/4 v14, 0x2

    invoke-direct {v10, v11, v14}, Lapp/portal/home/Stands;-><init>(II)V

    const/4 v11, 0x3

    new-array v14, v11, [F

    new-instance v11, Lapp/portal/home/Home$$ExternalSyntheticLambda5;

    invoke-direct {v11, v0}, Lapp/portal/home/Home$$ExternalSyntheticLambda5;-><init>(Lapp/portal/home/Home;)V

    move-object/from16 v19, v1

    const/4 v1, 0x0

    invoke-virtual {v10, v9, v14, v1, v11}, Lapp/portal/home/Stands;->draw(Landroid/graphics/Canvas;[FILapp/portal/home/Stands$Face;)V

    .line 178
    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    const/4 v5, 0x5

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v5

    invoke-virtual {v3, v1, v5, v1, v1}, Landroid/widget/ImageView;->setPadding(IIII)V

    .line 179
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v9, -0x1

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-direct {v5, v9, v1, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v6, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 180
    const-string v3, ""

    const/16 v5, 0xd

    invoke-virtual {v0, v3, v5, v9}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v3

    aput-object v3, v7, v15

    aget-object v3, v7, v15

    const/16 v5, 0x8

    invoke-virtual {v0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v10

    invoke-virtual {v3, v1, v1, v1, v10}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 181
    aget-object v1, v7, v15

    invoke-virtual {v6, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    new-instance v1, Lapp/portal/home/Home$$ExternalSyntheticLambda6;

    invoke-direct {v1, v4, v15, v12}, Lapp/portal/home/Home$$ExternalSyntheticLambda6;-><init>([IILjava/lang/Runnable;)V

    invoke-virtual {v6, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 166
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v5, v16

    move-object/from16 v11, v17

    move-object/from16 v14, v18

    move-object/from16 v1, v19

    const/4 v3, 0x1

    const/4 v6, 0x3

    const/high16 v10, 0x3f800000    # 1.0f

    goto/16 :goto_1

    .line 163
    :cond_0
    move-object/from16 v19, v1

    move-object/from16 v16, v5

    move-object/from16 v17, v11

    add-int/lit8 v13, v13, 0x1

    const/4 v3, 0x1

    const/4 v6, 0x3

    const/4 v8, 0x0

    const/high16 v10, 0x3f800000    # 1.0f

    goto/16 :goto_0

    .line 187
    :cond_1
    move-object/from16 v19, v1

    invoke-interface {v12}, Ljava/lang/Runnable;->run()V

    .line 188
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, Lapp/portal/home/Home;->dp(I)I

    move-result v3

    const/4 v5, 0x0

    invoke-virtual {v1, v5, v3, v5, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 189
    const-string v3, "\u041e\u0442\u043c\u0435\u043d\u0430"

    const v5, -0x21271c

    const/16 v6, 0x10

    invoke-virtual {v0, v3, v6, v5}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v3

    new-instance v5, Lapp/portal/home/Home$$ExternalSyntheticLambda7;

    move-object/from16 v7, v19

    invoke-direct {v5, v7}, Lapp/portal/home/Home$$ExternalSyntheticLambda7;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 190
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v8, 0x32

    invoke-virtual {v0, v8}, Lapp/portal/home/Home;->dp(I)I

    move-result v9

    const/4 v10, 0x0

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v5, v10, v9, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 191
    const-string v3, "\u041f\u0440\u0438\u043c\u0435\u043d\u0438\u0442\u044c"

    const v5, -0xcfe6dc

    invoke-virtual {v0, v3, v6, v5}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v3

    sget-object v5, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 192
    const v5, -0x124689

    const/16 v6, -0x2058

    const/16 v9, -0x2259

    invoke-virtual {v0, v9, v5, v6}, Lapp/portal/home/Home;->panel(III)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 193
    new-instance v5, Lapp/portal/home/Home$$ExternalSyntheticLambda8;

    invoke-direct {v5, v0, v4, v7}, Lapp/portal/home/Home$$ExternalSyntheticLambda8;-><init>(Lapp/portal/home/Home;[ILandroid/app/Dialog;)V

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-virtual {v0, v8}, Lapp/portal/home/Home;->dp(I)I

    move-result v5

    const/high16 v6, 0x40000000    # 2.0f

    const/4 v8, 0x0

    invoke-direct {v4, v8, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 198
    invoke-virtual {v7, v2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    invoke-virtual {v7}, Landroid/app/Dialog;->show()V

    .line 199
    return-void
.end method

.method icon(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 5

    .line 78
    iget-object v0, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 79
    :cond_0
    iget-object v0, p0, Lapp/portal/home/Home;->icons:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 81
    :try_start_0
    invoke-virtual {p0}, Lapp/portal/home/Home;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/content/pm/PackageManager;->getActivityIcon(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 82
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v3, 0x80

    invoke-static {v3, v3, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    .line 83
    const/4 v4, 0x0

    invoke-virtual {v0, v4, v4, v3, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, Lapp/portal/home/Home;->icons:Ljava/util/HashMap;

    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    goto :goto_0

    :catch_0
    move-exception p1

    return-object v1

    .line 86
    :cond_1
    :goto_0
    iget-object v0, p0, Lapp/portal/home/Home;->icons:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Bitmap;

    return-object p1
.end method

.method label(Ljava/lang/String;II)Landroid/widget/TextView;
    .locals 1

    .line 132
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float p1, p2

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 133
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 p1, 0x11

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setGravity(I)V

    return-object v0
.end method

.method synthetic lambda$drawer$1$app-portal-home-Home(ILandroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 112
    invoke-virtual {p0}, Lapp/portal/home/Home;->close()V

    if-gez p1, :cond_0

    iget-object p1, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->launch(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget-object p3, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    aput-object p3, p2, p1

    invoke-virtual {p0}, Lapp/portal/home/Home;->save()V

    .line 113
    :goto_0
    return-void
.end method

.method synthetic lambda$drawer$2$app-portal-home-Home(ILandroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 3

    .line 115
    const/4 p2, 0x0

    if-ltz p1, :cond_0

    return p2

    .line 116
    :cond_0
    iget-object p1, p0, Lapp/portal/home/Home;->order:[I

    array-length p3, p1

    move p5, p2

    :goto_0
    const/4 p6, 0x1

    if-ge p5, p3, :cond_2

    aget v0, p1, p5

    iget-object v1, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    iget-object v2, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aget-object v2, v2, v0

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 117
    iget-object p1, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget-object p3, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    aput-object p3, p1, v0

    invoke-virtual {p0}, Lapp/portal/home/Home;->save()V

    invoke-virtual {p0}, Lapp/portal/home/Home;->close()V

    iget-object p1, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {p1, v0}, Lapp/portal/home/Home$Room;->reveal(I)V

    .line 118
    const-string p1, "\u0414\u043e\u0431\u0430\u0432\u043b\u0435\u043d\u043e \u0432 \u043a\u043e\u043c\u043d\u0430\u0442\u0443"

    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return p6

    .line 116
    :cond_1
    add-int/lit8 p5, p5, 0x1

    goto :goto_0

    .line 120
    :cond_2
    const-string p1, "\u0412\u0441\u0435 \u043c\u0435\u0441\u0442\u0430 \u0437\u0430\u043d\u044f\u0442\u044b. \u0423\u0434\u0435\u0440\u0436\u0438\u0432\u0430\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u043e\u043a \u0434\u043b\u044f \u0437\u0430\u043c\u0435\u043d\u044b"

    invoke-static {p0, p1, p6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return p6
.end method

.method synthetic lambda$drawer$3$app-portal-home-Home(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 123
    invoke-virtual {p0}, Lapp/portal/home/Home;->settings()V

    return-void
.end method

.method synthetic lambda$gallery$4$app-portal-home-Home([I[Landroid/widget/LinearLayout;[Landroid/widget/TextView;)V
    .locals 8

    .line 154
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    const/16 v2, 0x9

    if-ge v1, v2, :cond_4

    .line 155
    aget v2, p1, v0

    add-int/lit8 v3, v1, 0x1

    if-ne v2, v3, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    move v2, v0

    .line 156
    :goto_1
    aget-object v4, p2, v1

    invoke-virtual {v4, v2}, Landroid/widget/LinearLayout;->setSelected(Z)V

    .line 157
    aget-object v4, p2, v1

    if-eqz v2, :cond_1

    const v5, -0xcfdec9

    const/16 v6, -0x337b

    const v7, -0xabc3cb

    invoke-virtual {p0, v7, v5, v6}, Lapp/portal/home/Home;->panel(III)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    goto :goto_2

    .line 158
    :cond_1
    const v5, -0xe8e5d4

    const v6, -0xbebba6

    const v7, -0xd6d4bf

    invoke-virtual {p0, v7, v5, v6}, Lapp/portal/home/Home;->panel(III)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    .line 157
    :goto_2
    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 159
    aget-object v4, p3, v1

    if-eqz v2, :cond_2

    const/16 v5, -0x2967

    goto :goto_3

    :cond_2
    const v5, -0x14160b

    :goto_3
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 160
    aget-object v4, p3, v1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz v2, :cond_3

    const-string v2, "\u2713  "

    goto :goto_4

    :cond_3
    const-string v2, ""

    :goto_4
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v5, "  "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    sget-object v5, Lapp/portal/home/Stands;->names:[Ljava/lang/String;

    aget-object v1, v5, v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    move v1, v3

    goto :goto_0

    .line 162
    :cond_4
    return-void
.end method

.method synthetic lambda$gallery$5$app-portal-home-Home(Landroid/graphics/Canvas;IFFFF)V
    .locals 3

    .line 174
    iget-object v0, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 175
    :cond_0
    iget-object v0, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    div-int/lit8 v1, p2, 0x5

    mul-int/lit8 v1, v1, 0x2

    rem-int/lit8 p2, p2, 0x5

    add-int/2addr v1, p2

    iget-object p2, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    rem-int/2addr v1, p2

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p0, p2}, Lapp/portal/home/Home;->icon(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p2

    .line 176
    if-eqz p2, :cond_1

    new-instance v0, Landroid/graphics/RectF;

    mul-float/2addr p6, p5

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr p6, v1

    sub-float v2, p3, p6

    div-float/2addr p5, v1

    sub-float v1, p4, p5

    add-float/2addr p3, p6

    add-float/2addr p4, p5

    invoke-direct {v0, v2, v1, p3, p4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object p3, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    iget-object p3, p3, Lapp/portal/home/Home$Room;->p:Landroid/graphics/Paint;

    const/4 p4, 0x0

    invoke-virtual {p1, p2, p4, v0, p3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 177
    :cond_1
    return-void
.end method

.method synthetic lambda$gallery$8$app-portal-home-Home([ILandroid/app/Dialog;Landroid/view/View;)V
    .locals 4

    .line 194
    iget-object p3, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    new-instance v0, Lapp/portal/home/Stands;

    const/4 v1, 0x0

    aget v2, p1, v1

    const/4 v3, 0x3

    invoke-direct {v0, v2, v3}, Lapp/portal/home/Stands;-><init>(II)V

    iput-object v0, p3, Lapp/portal/home/Home$Room;->stand:Lapp/portal/home/Stands;

    .line 195
    iget-object p3, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {p3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p3

    const-string v0, "stand"

    aget p1, p1, v1

    invoke-interface {p3, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object p1, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {p1}, Lapp/portal/home/Home$Room;->invalidate()V

    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 196
    return-void
.end method

.method synthetic lambda$menu$12$app-portal-home-Home(ILandroid/content/DialogInterface;I)V
    .locals 2

    .line 229
    if-nez p3, :cond_0

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->drawer(I)V

    .line 230
    :cond_0
    const/4 p2, 0x1

    if-ne p3, p2, :cond_1

    iget-object p2, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    const-string v0, ""

    aput-object v0, p2, p1

    invoke-virtual {p0}, Lapp/portal/home/Home;->save()V

    .line 231
    :cond_1
    const/4 p2, 0x2

    if-ne p3, p2, :cond_2

    new-instance p2, Landroid/content/Intent;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "package:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aget-object p1, v1, p1

    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-direct {p2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, p2}, Lapp/portal/home/Home;->startActivity(Landroid/content/Intent;)V

    .line 232
    :cond_2
    const/4 p1, 0x3

    if-ne p3, p1, :cond_3

    invoke-virtual {p0}, Lapp/portal/home/Home;->settings()V

    .line 233
    :cond_3
    return-void
.end method

.method synthetic lambda$onResume$0$app-portal-home-Home(Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .line 60
    iget-object v0, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method synthetic lambda$settings$10$app-portal-home-Home(ILandroid/view/View;)V
    .locals 1

    .line 214
    iput p1, p0, Lapp/portal/home/Home;->style:I

    iget-object p2, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "style"

    invoke-interface {p2, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object p1, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {p1}, Lapp/portal/home/Home$Room;->invalidate()V

    invoke-virtual {p0}, Lapp/portal/home/Home;->close()V

    return-void
.end method

.method synthetic lambda$settings$11$app-portal-home-Home(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 223
    :try_start_0
    new-instance p1, Landroid/content/Intent;

    const-string p2, "android.settings.HOME_SETTINGS"

    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance p1, Landroid/content/Intent;

    const-string p2, "android.settings.SETTINGS"

    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->startActivity(Landroid/content/Intent;)V

    .line 224
    :goto_0
    return-void
.end method

.method synthetic lambda$settings$9$app-portal-home-Home(Landroid/view/View;)V
    .locals 0

    .line 205
    invoke-virtual {p0}, Lapp/portal/home/Home;->gallery()V

    return-void
.end method

.method launch(Ljava/lang/String;)V
    .locals 1

    .line 89
    :try_start_0
    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    move-result-object p1

    invoke-static {p1}, Landroid/content/Intent;->makeMainActivity(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    goto :goto_0

    :catch_0
    move-exception p1

    const-string p1, "\u041f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u043e"

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 91
    :goto_0
    return-void
.end method

.method menu(I)V
    .locals 5

    .line 227
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    iget-object v2, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aget-object v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "\u041e \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u0438"

    const-string v2, "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u043a\u043e\u043c\u043d\u0430\u0442\u044b"

    const-string v3, "\u0417\u0430\u043c\u0435\u043d\u0438\u0442\u044c"

    const-string v4, "\u0423\u0431\u0440\u0430\u0442\u044c \u0438\u0437 \u043a\u043e\u043c\u043d\u0430\u0442\u044b"

    filled-new-array {v3, v4, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lapp/portal/home/Home$$ExternalSyntheticLambda12;

    invoke-direct {v2, p0, p1}, Lapp/portal/home/Home$$ExternalSyntheticLambda12;-><init>(Lapp/portal/home/Home;I)V

    .line 228
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 233
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object p1

    iput-object p1, p0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    .line 234
    return-void
.end method

.method public onBackPressed()V
    .locals 2

    .line 94
    iget-object v0, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    iget v0, v0, Lapp/portal/home/Home$Room;->drag:I

    if-ltz v0, :cond_0

    iget-object v0, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    const/4 v1, -0x1

    iput v1, v0, Lapp/portal/home/Home$Room;->drag:I

    iget-object v0, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {v0}, Lapp/portal/home/Home$Room;->invalidate()V

    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 38
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 39
    invoke-virtual {p0}, Lapp/portal/home/Home;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x700

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 40
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1d

    const/4 v1, 0x0

    if-lt p1, v0, :cond_0

    invoke-virtual {p0}, Lapp/portal/home/Home;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/Window;->setNavigationBarContrastEnforced(Z)V

    .line 41
    :cond_0
    const-string p1, "portal"

    invoke-virtual {p0, p1, v1}, Lapp/portal/home/Home;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    iput-object p1, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    .line 42
    iget-object p1, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    const-string v0, "style"

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    iput p1, p0, Lapp/portal/home/Home;->style:I

    .line 43
    const-string p1, "buttons.png"

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Lapp/portal/home/Home;->asset(Ljava/lang/String;I)Landroid/graphics/Bitmap;

    move-result-object p1

    .line 44
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    div-int/2addr v2, v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    div-int/2addr v3, v0

    .line 45
    move v0, v1

    :goto_0
    const/4 v4, 0x4

    if-ge v0, v4, :cond_1

    iget-object v4, p0, Lapp/portal/home/Home;->buttons:[Landroid/graphics/Bitmap;

    rem-int/lit8 v5, v0, 0x2

    mul-int/2addr v5, v2

    div-int/lit8 v6, v0, 0x2

    mul-int/2addr v6, v3

    invoke-static {p1, v5, v6, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v5

    aput-object v5, v4, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 46
    :cond_1
    nop

    :goto_1
    const/16 p1, 0x2a

    if-ge v1, p1, :cond_2

    iget-object p1, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    iget-object v0, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "s"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p1, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 47
    :cond_2
    new-instance p1, Lapp/portal/home/Home$Room;

    invoke-direct {p1, p0}, Lapp/portal/home/Home$Room;-><init>(Lapp/portal/home/Home;)V

    iput-object p1, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    iget-object p1, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->setContentView(Landroid/view/View;)V

    .line 48
    return-void
.end method

.method protected onNewIntent(Landroid/content/Intent;)V
    .locals 0

    .line 93
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    invoke-virtual {p0}, Lapp/portal/home/Home;->close()V

    return-void
.end method

.method public onResume()V
    .locals 15

    .line 50
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 51
    iget-object v0, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 52
    invoke-virtual {p0}, Lapp/portal/home/Home;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 53
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.MAIN"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v2, "android.intent.category.LAUNCHER"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 54
    iget-object v4, v3, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 55
    iget-object v5, v4, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    invoke-virtual {p0}, Lapp/portal/home/Home;->getPackageName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    .line 56
    :cond_0
    new-instance v5, Landroid/content/ComponentName;

    iget-object v6, v4, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget-object v4, v4, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    invoke-direct {v5, v6, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    move-result-object v4

    .line 57
    iget-object v5, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {v5, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_0

    .line 58
    :cond_1
    iget-object v5, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v5, p0, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {v3, v0}, Landroid/content/pm/ResolveInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    iget-object v0, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    new-instance v1, Lapp/portal/home/Home$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0}, Lapp/portal/home/Home$$ExternalSyntheticLambda3;-><init>(Lapp/portal/home/Home;)V

    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 61
    iget-object v0, p0, Lapp/portal/home/Home;->icons:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    iget-object v1, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-interface {v0, v1}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 62
    iget-object v0, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    const-string v1, "s0"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_8

    .line 63
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 64
    const-string v13, "vending"

    const-string v14, "spotify"

    const-string v3, "dialer"

    const-string v4, "messaging"

    const-string v5, "chrome"

    const-string v6, "camera"

    const-string v7, "whatsapp"

    const-string v8, "telegram"

    const-string v9, "vkontakte"

    const-string v10, "gmail"

    const-string v11, "maps"

    const-string v12, "youtube"

    filled-new-array/range {v3 .. v14}, [Ljava/lang/String;

    move-result-object v1

    .line 65
    move v3, v2

    :goto_1
    const/16 v4, 0xc

    if-ge v3, v4, :cond_5

    iget-object v4, p0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    aget-object v7, v1, v3

    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    iget-object v4, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aput-object v5, v4, v3

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .line 66
    :cond_5
    iget-object v1, p0, Lapp/portal/home/Home;->order:[I

    array-length v3, v1

    move v4, v2

    :goto_2
    if-ge v4, v3, :cond_7

    aget v5, v1, v4

    iget-object v6, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aget-object v6, v6, v5

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_6

    iget-object v6, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    aput-object v7, v6, v5

    :cond_6
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 67
    :cond_7
    invoke-virtual {p0}, Lapp/portal/home/Home;->save()V

    .line 69
    :cond_8
    iget-object v0, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {v0}, Lapp/portal/home/Home$Room;->invalidate()V

    .line 70
    return-void
.end method

.method panel(III)Landroid/graphics/drawable/GradientDrawable;
    .locals 2

    .line 127
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    filled-new-array {p1, p2}, [I

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 129
    const/16 p1, 0x11

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->dp(I)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lapp/portal/home/Home;->dp(I)I

    move-result p1

    invoke-virtual {v0, p1, p3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    return-object v0
.end method

.method save()V
    .locals 4

    .line 73
    iget-object v0, p0, Lapp/portal/home/Home;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 74
    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x2a

    if-ge v1, v2, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "s"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lapp/portal/home/Home;->slots:[Ljava/lang/String;

    aget-object v3, v3, v1

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 75
    :cond_0
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object v0, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    invoke-virtual {v0}, Lapp/portal/home/Home$Room;->invalidate()V

    .line 76
    return-void
.end method

.method settings()V
    .locals 12

    .line 202
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 203
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u041f\u043e\u0434\u0441\u0442\u0430\u0432\u043a\u0438   \u00b7   "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    sget-object v3, Lapp/portal/home/Stands;->names:[Ljava/lang/String;

    iget-object v4, p0, Lapp/portal/home/Home;->room:Lapp/portal/home/Home$Room;

    iget-object v4, v4, Lapp/portal/home/Home$Room;->stand:Lapp/portal/home/Stands;

    iget v4, v4, Lapp/portal/home/Stands;->model:I

    sub-int/2addr v4, v1

    aget-object v1, v3, v4

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "    \u203a"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x11

    const/16 v3, -0x2454

    invoke-virtual {p0, v1, v2, v3}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v1

    .line 204
    const v2, -0xdbdcc9

    const v3, -0x6790af

    const v4, -0xbbcabc

    invoke-virtual {p0, v4, v2, v3}, Lapp/portal/home/Home;->panel(III)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 205
    new-instance v2, Lapp/portal/home/Home$$ExternalSyntheticLambda9;

    invoke-direct {v2, p0}, Lapp/portal/home/Home$$ExternalSyntheticLambda9;-><init>(Lapp/portal/home/Home;)V

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/16 v2, 0x3a

    invoke-virtual {p0, v2}, Lapp/portal/home/Home;->dp(I)I

    move-result v3

    const/4 v4, -0x1

    invoke-virtual {v0, v1, v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;II)V

    .line 206
    const v1, -0x323322

    const-string v3, "\u041a\u043d\u043e\u043f\u043a\u0430 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430"

    const/16 v5, 0x10

    invoke-virtual {p0, v3, v5, v1}, Lapp/portal/home/Home;->label(Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v1

    const/16 v3, 0x2e

    invoke-virtual {p0, v3}, Lapp/portal/home/Home;->dp(I)I

    move-result v3

    invoke-virtual {v0, v1, v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;II)V

    .line 207
    const/4 v1, 0x0

    move v3, v1

    :goto_0
    const/4 v6, 0x4

    const/4 v7, 0x0

    if-ge v3, v6, :cond_2

    .line 208
    nop

    .line 209
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget v9, p0, Lapp/portal/home/Home;->style:I

    if-ne v9, v3, :cond_0

    const-string v9, "\u2713  "

    goto :goto_1

    :cond_0
    const-string v9, ""

    :goto_1
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, p0, Lapp/portal/home/Home;->names:[Ljava/lang/String;

    aget-object v9, v9, v3

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v8, 0x41880000    # 17.0f

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextSize(F)V

    .line 210
    iget v8, p0, Lapp/portal/home/Home;->style:I

    if-ne v3, v8, :cond_1

    const v8, -0x7b1001

    goto :goto_2

    :cond_1
    move v8, v4

    :goto_2
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 211
    const/16 v8, 0x12

    invoke-virtual {p0, v8}, Lapp/portal/home/Home;->dp(I)I

    move-result v8

    const/4 v9, 0x6

    invoke-virtual {p0, v9}, Lapp/portal/home/Home;->dp(I)I

    move-result v10

    const/16 v11, 0xc

    invoke-virtual {p0, v11}, Lapp/portal/home/Home;->dp(I)I

    move-result v11

    invoke-virtual {p0, v9}, Lapp/portal/home/Home;->dp(I)I

    move-result v9

    invoke-virtual {v6, v8, v10, v11, v9}, Landroid/widget/TextView;->setPadding(IIII)V

    invoke-virtual {p0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v8

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 212
    new-instance v8, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p0}, Lapp/portal/home/Home;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    iget-object v10, p0, Lapp/portal/home/Home;->buttons:[Landroid/graphics/Bitmap;

    aget-object v10, v10, v3

    invoke-direct {v8, v9, v10}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 213
    invoke-virtual {p0, v2}, Lapp/portal/home/Home;->dp(I)I

    move-result v9

    invoke-virtual {p0, v2}, Lapp/portal/home/Home;->dp(I)I

    move-result v10

    invoke-virtual {v8, v1, v1, v9, v10}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v6, v8, v7, v7, v7}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 214
    new-instance v7, Lapp/portal/home/Home$$ExternalSyntheticLambda10;

    invoke-direct {v7, p0, v3}, Lapp/portal/home/Home$$ExternalSyntheticLambda10;-><init>(Lapp/portal/home/Home;I)V

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 215
    invoke-virtual {v0, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 207
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    .line 217
    :cond_2
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 218
    const/16 v2, 0x14

    invoke-virtual {p0, v2}, Lapp/portal/home/Home;->dp(I)I

    move-result v2

    const/16 v3, 0xa

    invoke-virtual {p0, v3}, Lapp/portal/home/Home;->dp(I)I

    move-result v4

    invoke-virtual {p0, v5}, Lapp/portal/home/Home;->dp(I)I

    move-result v5

    invoke-virtual {p0, v3}, Lapp/portal/home/Home;->dp(I)I

    move-result v3

    invoke-virtual {v1, v2, v4, v5, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 219
    const-string v2, "\u041a\u0430\u0441\u0430\u043d\u0438\u0435 \u043a\u043d\u043e\u043f\u043a\u0438 \u043c\u0435\u043d\u044f\u0435\u0442 \u043f\u0435\u0439\u0437\u0430\u0436. \u0423\u0434\u0435\u0440\u0436\u0430\u043d\u0438\u0435 \u043e\u0442\u043a\u0440\u044b\u0432\u0430\u0435\u0442 \u0432\u044b\u0431\u043e\u0440 \u043c\u0435\u0441\u0442\u0430.\n\n\u0421\u0432\u0430\u0439\u043f \u043f\u043e \u043f\u043e\u0434\u0441\u0442\u0430\u0432\u043a\u0435 \u0432\u0440\u0430\u0449\u0430\u0435\u0442 \u044f\u0440\u0443\u0441. \u0421\u0432\u0430\u0439\u043f \u0432\u0432\u0435\u0440\u0445 \u043e\u0442 \u043f\u043e\u043b\u0430 \u043e\u0442\u043a\u0440\u044b\u0432\u0430\u0435\u0442 \u043f\u0440\u0438\u043b\u043e\u0436\u0435\u043d\u0438\u044f. \u0423\u0434\u0435\u0440\u0436\u0438\u0432\u0430\u0439\u0442\u0435 \u0441\u0432\u043e\u0431\u043e\u0434\u043d\u043e\u0435 \u043c\u0435\u0441\u0442\u043e \u0434\u043b\u044f \u043d\u0430\u0441\u0442\u0440\u043e\u0435\u043a."

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 220
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v0}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 221
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v2, "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u043a\u043e\u043c\u043d\u0430\u0442\u044b"

    invoke-virtual {v0, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 222
    const-string v1, "\u0417\u0430\u043a\u0440\u044b\u0442\u044c"

    invoke-virtual {v0, v1, v7}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, Lapp/portal/home/Home$$ExternalSyntheticLambda11;

    invoke-direct {v1, p0}, Lapp/portal/home/Home$$ExternalSyntheticLambda11;-><init>(Lapp/portal/home/Home;)V

    const-string v2, "\u0413\u043b\u0430\u0432\u043d\u044b\u0439 \u044d\u043a\u0440\u0430\u043d"

    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 224
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lapp/portal/home/Home;->dialog:Landroid/app/Dialog;

    .line 225
    return-void
.end method
