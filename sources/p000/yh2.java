package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41877i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l86 f41878j;

    public /* synthetic */ yh2(l86 l86Var, byte b) {
        this.f41877i = b;
        this.f41878j = l86Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f41877i;
        l86 l86Var = this.f41878j;
        switch (b) {
            case 0:
                sa6 sa6Var = (sa6) l86Var.f19399y.f32186i.getValue();
                return (String) xb1.m12061l0(sa6Var.f32008b, sa6Var.f32020n);
            case 1:
                return Boolean.valueOf(((sa6) l86Var.f19399y.f32186i.getValue()).f32011e);
            case 2:
                return (sa6) l86Var.f19399y.f32186i.getValue();
            case 3:
                return Boolean.valueOf(!((Boolean) l86Var.f19379o.getValue()).booleanValue());
            case 4:
                return Long.valueOf(l86Var.f19325M0);
            default:
                r86 r86Var = r86.f30130d;
                r86Var.getClass();
                l86Var.m6658s0(r86Var.f30133b, r86Var);
                return dc9.f5870a;
        }
    }
}
