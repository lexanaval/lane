package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vg6 implements yj5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ mm7 f37061i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f37062j;

    public vg6(mm7 mm7Var, ef5 ef5Var) {
        this.f37061i = mm7Var;
        this.f37062j = ef5Var;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: W */
    public final long mo4004W(int i, long j) {
        if (i != 1 || Float.intBitsToFloat((int) (j & 4294967295L)) >= 0.0f) {
            return 0L;
        }
        mm7 mm7Var = this.f37061i;
        if (mm7Var.f22482g.m5402g() != null || mm7Var.f22482g.m5413s().isEmpty()) {
            return 0L;
        }
        ((w73) this.f37062j.getValue()).mo240b();
        return 0L;
    }
}
