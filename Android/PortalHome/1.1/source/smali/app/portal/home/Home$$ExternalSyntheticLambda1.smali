.class public final synthetic Lapp/portal/home/Home$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# instance fields
.field public final synthetic f$0:Lapp/portal/home/Home;

.field public final synthetic f$1:I


# direct methods
.method public synthetic constructor <init>(Lapp/portal/home/Home;I)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda1;->f$0:Lapp/portal/home/Home;

    iput p2, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda1;->f$1:I

    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 7

    .line 0
    iget-object v0, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda1;->f$0:Lapp/portal/home/Home;

    iget v1, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda1;->f$1:I

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-wide v5, p4

    invoke-virtual/range {v0 .. v6}, Lapp/portal/home/Home;->lambda$drawer$2$app-portal-home-Home(ILandroid/widget/AdapterView;Landroid/view/View;IJ)Z

    move-result p1

    return p1
.end method
