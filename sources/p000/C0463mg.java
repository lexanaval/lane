package p000;

/* JADX INFO: renamed from: mg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0463mg implements iy7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f22173a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22174b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22175c;

    public /* synthetic */ C0463mg(Object obj, Object obj2, byte b) {
        this.f22173a = b;
        this.f22174b = obj;
        this.f22175c = obj2;
    }

    @Override // p000.iy7
    /* JADX INFO: renamed from: a */
    public final float mo4360a(float f) {
        byte b = this.f22173a;
        Object obj = this.f22175c;
        Object obj2 = this.f22174b;
        switch (b) {
            case 0:
                C0537og c0537og = (C0537og) obj2;
                float fM10300d = c0537og.f25329R.m10300d(f);
                float fM4324h = fM10300d - c0537og.f25329R.f33908f.m4324h();
                ((C0686sg) obj).m9784a(fM10300d, 0.0f);
                return fM4324h;
            case 1:
                zy7 zy7Var = (zy7) obj2;
                if (Math.abs(f) == 0.0f || ((Boolean) zy7Var.f44113h.mo240b()).booleanValue()) {
                    return zy7Var.m13170e(zy7Var.m13173h(((xy7) obj).m12350a(2, zy7Var.m13171f(zy7Var.m13174i(f)))));
                }
                throw new sw2("The fling animation was cancelled", (byte) 0);
            default:
                C0723tg c0723tg = ((c98) obj2).f3937e;
                float fM7751j = nv4.m7751j((Float.isNaN(c0723tg.f33908f.m4324h()) ? 0.0f : c0723tg.f33908f.m4324h()) + f, c0723tg.m10299c().m4812e(), c0723tg.m10299c().m4811d());
                float fM4324h2 = fM7751j - c0723tg.f33908f.m4324h();
                ((C0686sg) obj).m9784a(fM7751j, 0.0f);
                return fM4324h2;
        }
    }
}
