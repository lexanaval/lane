package p000;

/* JADX INFO: renamed from: fc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0201fc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9177i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kz2 f9178j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f9179k;

    public /* synthetic */ C0201fc(kz2 kz2Var, ef5 ef5Var, byte b) {
        this.f9177i = b;
        this.f9178j = kz2Var;
        this.f9179k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f9177i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f9179k;
        kz2 kz2Var = this.f9178j;
        switch (b) {
            case 0:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.valueOf(!((Boolean) ef5Var.getValue()).booleanValue()));
                break;
            case 1:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.TRUE);
                break;
            case 2:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.TRUE);
                break;
            case 3:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.TRUE);
                break;
            case 4:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.TRUE);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.valueOf(!((Boolean) ef5Var.getValue()).booleanValue()));
                break;
            default:
                kz2.m6429a(kz2Var);
                ef5Var.setValue(Boolean.TRUE);
                break;
        }
        return dc9Var;
    }
}
