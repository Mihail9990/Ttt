.class public final synthetic Lapp/portal/home/Home$$ExternalSyntheticLambda3;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic f$0:Lapp/portal/home/Home;


# direct methods
.method public synthetic constructor <init>(Lapp/portal/home/Home;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda3;->f$0:Lapp/portal/home/Home;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .line 0
    iget-object v0, p0, Lapp/portal/home/Home$$ExternalSyntheticLambda3;->f$0:Lapp/portal/home/Home;

    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v0, p1, p2}, Lapp/portal/home/Home;->lambda$onResume$0$app-portal-home-Home(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method
