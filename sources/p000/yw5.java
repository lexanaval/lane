package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yw5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42454i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ dx5 f42455j;

    public /* synthetic */ yw5(dx5 dx5Var, byte b) {
        this.f42454i = b;
        this.f42455j = dx5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f42454i;
        dx5 dx5Var = this.f42455j;
        switch (b) {
            case 0:
                return Integer.valueOf(dx5Var.f6847k.mo2590a() ? dx5Var.f6854r.m4727h() : dx5Var.m2599k());
            default:
                return Integer.valueOf(dx5Var.mo2602n());
        }
    }
}
