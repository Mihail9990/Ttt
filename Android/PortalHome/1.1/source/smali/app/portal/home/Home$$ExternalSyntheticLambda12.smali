.class public final synthetic Lapp/portal/home/Home$$ExternalSyntheticLambda12;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic f$0:Lapp/portal/home/Home;

.field public final synthetic f$1:I


# direct methods
.method public synthetic constructor <init>(Lapp/portal/home/Home;I)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda12;->f$0:Lapp/portal/home/Home;

    iput p2, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda12;->f$1:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    .line 0
    iget-object v0, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda12;->f$0:Lapp/portal/home/Home;

    iget v1, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda12;->f$1:I

    invoke-virtual {v0, v1, p1, p2}, Lapp/portal/home/Home;->lambda$menu$12$app-portal-home-Home(ILandroid/content/DialogInterface;I)V

    return-void
.end method
