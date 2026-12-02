package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jq9 implements tn4, v83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ cj1 f16696i;

    public jq9(cj1 cj1Var) {
        this.f16696i = cj1Var;
    }

    @Override // p000.v83
    /* JADX INFO: renamed from: a */
    public final i83 mo2293a() {
        return new x83(1, this.f16696i, cj1.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof tn4) && (obj instanceof v83)) {
            return mo2293a().equals(((v83) obj).mo2293a());
        }
        return false;
    }

    public final int hashCode() {
        return mo2293a().hashCode();
    }
}
