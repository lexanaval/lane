package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aa3 implements qg8 {

    /* JADX INFO: renamed from: a */
    public final gh9 f417a;

    /* JADX INFO: renamed from: b */
    public final vq8 f418b;

    public aa3(gh9 gh9Var, vq8 vq8Var) {
        this.f417a = gh9Var;
        this.f418b = vq8Var;
    }

    @Override // p000.qg8
    /* JADX INFO: renamed from: a */
    public final boolean mo209a(Exception exc) {
        this.f418b.m11095c(exc);
        return true;
    }

    @Override // p000.qg8
    /* JADX INFO: renamed from: b */
    public final boolean mo210b(zf0 zf0Var) {
        if (zf0Var.f43270b == 4 && !this.f417a.m4099a(zf0Var)) {
            String str = zf0Var.f43271c;
            if (str != null) {
                this.f418b.m11094b(new qf0(zf0Var.f43273e, str, zf0Var.f43274f));
                return true;
            }
            fr2.m3614m("Null token");
        }
        return false;
    }
}
