.class public final synthetic Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic f$0:Lapp/portal/home/Home$Room;

.field public final synthetic f$1:I


# direct methods
.method public synthetic constructor <init>(Lapp/portal/home/Home$Room;I)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;->f$0:Lapp/portal/home/Home$Room;

    iput p2, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;->f$1:I

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 0
    iget-object v0, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;->f$0:Lapp/portal/home/Home$Room;

    iget v1, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda2;->f$1:I

    invoke-virtual {v0, v1, p1}, Lapp/portal/home/Home$Room;->lambda$teleport$0$app-portal-home-Home$Room(ILandroid/animation/ValueAnimator;)V

    return-void
.end method
