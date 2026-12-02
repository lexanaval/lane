package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qu8 implements uy7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ uy7 f29373a;

    /* JADX INFO: renamed from: b */
    public final q42 f29374b;

    /* JADX INFO: renamed from: c */
    public final q42 f29375c;

    public qu8(uy7 uy7Var, final ru8 ru8Var) {
        this.f29373a = uy7Var;
        final byte b = 0;
        this.f29374b = ae8.m271b(new w73() { // from class: pu8
            /* JADX WARN: Code duplicated, block: B:9:0x0025  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                boolean z = false;
                ru8 ru8Var2 = ru8Var;
                switch (b2) {
                    case 0:
                        if (ru8Var2.f31163a.m4324h() < ru8Var2.f31164b.m4324h()) {
                            z = true;
                        }
                        break;
                    default:
                        if (ru8Var2.f31163a.m4324h() > 0.0f) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        final byte b2 = 1;
        this.f29375c = ae8.m271b(new w73() { // from class: pu8
            /* JADX WARN: Code duplicated, block: B:9:0x0025  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                boolean z = false;
                ru8 ru8Var2 = ru8Var;
                switch (b3) {
                    case 0:
                        if (ru8Var2.f31163a.m4324h() < ru8Var2.f31164b.m4324h()) {
                            z = true;
                        }
                        break;
                    default:
                        if (ru8Var2.f31163a.m4324h() > 0.0f) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: a */
    public final boolean mo2590a() {
        return this.f29373a.mo2590a();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: b */
    public final Object mo2591b(nf5 nf5Var, m83 m83Var, nn1 nn1Var) {
        return this.f29373a.mo2591b(nf5Var, m83Var, nn1Var);
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: c */
    public final boolean mo2592c() {
        return ((Boolean) this.f29375c.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: d */
    public final boolean mo2593d() {
        return ((Boolean) this.f29374b.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: e */
    public final float mo2594e(float f) {
        return this.f29373a.mo2594e(f);
    }
}
