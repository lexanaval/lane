package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vc9 extends AbstractC0263h0 {

    /* JADX INFO: renamed from: a */
    public final pa7 f36866a;

    /* JADX INFO: renamed from: b */
    public final String f36867b;

    /* JADX INFO: renamed from: c */
    public final Integer f36868c;

    /* JADX INFO: renamed from: d */
    public final sq5 f36869d;

    /* JADX INFO: renamed from: e */
    public final byte f36870e;

    public vc9(pa7 pa7Var, int i, sq5 sq5Var, int i2) {
        byte b;
        String str = pa7Var.f27014b;
        Integer num = (i2 & 16) != 0 ? null : 0;
        sq5Var = (i2 & 32) != 0 ? null : sq5Var;
        str.getClass();
        this.f36866a = pa7Var;
        this.f36867b = str;
        this.f36868c = num;
        this.f36869d = sq5Var;
        if (i < 10) {
            b = 1;
        } else if (i < 100) {
            b = 2;
        } else {
            if (i >= 1000) {
                fr2.m3618q(tc5.m10168k(i, "Max value ", " is too large"));
                throw null;
            }
            b = 3;
        }
        this.f36870e = b;
    }

    @Override // p000.AbstractC0263h0
    /* JADX INFO: renamed from: a */
    public final pa7 mo4337a() {
        return this.f36866a;
    }

    @Override // p000.AbstractC0263h0
    /* JADX INFO: renamed from: b */
    public final Object mo4338b() {
        return this.f36868c;
    }

    @Override // p000.AbstractC0263h0
    /* JADX INFO: renamed from: c */
    public final String mo4339c() {
        return this.f36867b;
    }

    @Override // p000.AbstractC0263h0
    /* JADX INFO: renamed from: d */
    public final sq5 mo4340d() {
        return this.f36869d;
    }
}
