package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class co5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4695i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ nq7 f4696j;

    public /* synthetic */ co5(nq7 nq7Var, byte b) {
        this.f4695i = b;
        this.f4696j = nq7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f4695i;
        nq7 nq7Var = this.f4696j;
        switch (b) {
            case 0:
                return ok6.m8064a((ok6) obj, false, (uk5) nq7Var.f24238a, false, 51);
            case 1:
                return ok6.m8064a((ok6) obj, false, (uk5) nq7Var.f24238a, false, 55);
            case 2:
                return w67.m11397a((w67) obj, false, false, (uk5) nq7Var.f24238a, 127);
            default:
                u39 u39Var = (u39) obj;
                return u39.m10602a(u39Var, false, false, false, false, lq4.m6956q((uk5) nq7Var.f24238a, u39Var.f35064a), 13);
        }
    }
}
