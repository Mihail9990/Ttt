.class public final synthetic Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lapp/portal/home/Stands$Face;


# instance fields
.field public final synthetic f$0:Lapp/portal/home/Home$Room;

.field public final synthetic f$1:I

.field public final synthetic f$2:F


# direct methods
.method public synthetic constructor <init>(Lapp/portal/home/Home$Room;IF)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;->f$0:Lapp/portal/home/Home$Room;

    iput p2, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;->f$1:I

    iput p3, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;->f$2:F

    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;IFFFF)V
    .locals 9

    .line 0
    iget-object v0, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;->f$0:Lapp/portal/home/Home$Room;

    iget v1, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;->f$1:I

    iget v2, p0, Lapp/portal/home/Home$Room$$ExternalSyntheticLambda0;->f$2:F

    move-object v3, p1

    move v4, p2

    move v5, p3

    move v6, p4

    move v7, p5

    move v8, p6

    invoke-virtual/range {v0 .. v8}, Lapp/portal/home/Home$Room;->lambda$carousel$1$app-portal-home-Home$Room(IFLandroid/graphics/Canvas;IFFFF)V

    return-void
.end method
