.class Lapp/portal/home/Home$1;
.super Landroid/widget/BaseAdapter;
.source "Home.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lapp/portal/home/Home;->drawer(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lapp/portal/home/Home;


# direct methods
.method constructor <init>(Lapp/portal/home/Home;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 97
    iput-object p1, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 98
    iget-object v0, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 99
    iget-object v0, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    iget-object v0, v0, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 100
    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 102
    iget-object p2, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    iget-object p2, p2, Lapp/portal/home/Home;->apps:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    .line 103
    new-instance p2, Landroid/widget/TextView;

    iget-object p3, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    invoke-direct {p2, p3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iget-object p3, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    iget-object p3, p3, Lapp/portal/home/Home;->labels:Ljava/util/HashMap;

    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/CharSequence;

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p3, 0x2

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 104
    const/16 p3, 0x11

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setGravity(I)V

    const/high16 p3, 0x41400000    # 12.0f

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextSize(F)V

    const/4 p3, -0x1

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 105
    iget-object p3, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    const/16 v0, 0x60

    invoke-virtual {p3, v0}, Lapp/portal/home/Home;->dp(I)I

    move-result p3

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setHeight(I)V

    .line 106
    new-instance p3, Landroid/graphics/drawable/BitmapDrawable;

    iget-object v0, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v0}, Lapp/portal/home/Home;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v1, p1}, Lapp/portal/home/Home;->icon(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-direct {p3, v0, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 107
    iget-object p1, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    const/16 v0, 0x30

    invoke-virtual {p1, v0}, Lapp/portal/home/Home;->dp(I)I

    move-result p1

    iget-object v1, p0, Lapp/portal/home/Home$1;->this$0:Lapp/portal/home/Home;

    invoke-virtual {v1, v0}, Lapp/portal/home/Home;->dp(I)I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p3, v1, v1, p1, v0}, Landroid/graphics/drawable/BitmapDrawable;->setBounds(IIII)V

    const/4 p1, 0x0

    invoke-virtual {p2, p1, p3, p1, p1}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 108
    return-object p2
.end method
