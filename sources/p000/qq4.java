package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qq4 implements nn4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f29223a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29224b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gk9 f29225c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f29226d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f29227e;

    public /* synthetic */ qq4(sn4 sn4Var, Object obj, gk9 gk9Var, Object obj2, Object obj3, byte b) {
        this.f29223a = b;
        this.f29224b = obj;
        this.f29225c = gk9Var;
        this.f29226d = obj2;
        this.f29227e = obj3;
    }

    @Override // p000.nn4
    /* JADX INFO: renamed from: a */
    public final void mo1584a() {
        byte b = this.f29223a;
        Object obj = this.f29227e;
        Object obj2 = this.f29226d;
        gk9 gk9Var = this.f29225c;
        Object obj3 = this.f29224b;
        switch (b) {
            case 0:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((ef5) obj).setValue(null);
                ((r49) obj3).m9203b(null);
                ((ir4) gk9Var).m5246u(false);
                break;
            default:
                qw3 qw3Var = ((vw3) obj3).f37702b;
                if (!qw3Var.f29443d) {
                    qw3Var.m8992u();
                    if (qw3Var.f29442c) {
                        qw3Var.f29442c = false;
                        qw3Var.m8977f();
                    }
                }
                ((it7) gk9Var).m5275t(false);
                ((ad7) obj2).m253e(false);
                t62 t62Var = (t62) obj;
                xf8 xf8Var = t62Var.f33428d;
                if (xf8Var == null || !xf8Var.mo892g()) {
                    t62Var.f33428d = e65.m2776G(t62Var.f33425a, null, null, new uc0(t62Var, null, (byte) 3), 3);
                }
                break;
        }
    }
}
