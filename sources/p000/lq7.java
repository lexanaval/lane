package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lq7 extends ev0 {
    public lq7(nn1 nn1Var) {
        super(nn1Var);
        if (nn1Var == null || nn1Var.mo914q() == tn2.f34412i) {
            return;
        }
        fr2.m3618q("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return tn2.f34412i;
    }
}
