package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s88 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31797i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ c98 f31798j;

    public /* synthetic */ s88(c98 c98Var, byte b) {
        this.f31797i = b;
        this.f31798j = c98Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f31797i;
        dc9 dc9Var = dc9.f5870a;
        c98 c98Var = this.f31798j;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                C0723tg c0723tg = c98Var.f3937e;
                float fM4324h = c0723tg.f33908f.m4324h();
                float fM4812e = c0723tg.m10299c().m4812e();
                float f = fM4324h < fM4812e ? fM4812e - fM4324h : 0.0f;
                ar7Var.m573r(f > 0.0f ? (Float.intBitsToFloat((int) (ar7Var.f1570z & 4294967295L)) + f) / Float.intBitsToFloat((int) (ar7Var.f1570z & 4294967295L)) : 1.0f);
                ar7Var.m577z(yy4.m12756i(0.5f, 0.0f));
                return dc9Var;
            case 1:
                ar7 ar7Var2 = (ar7) obj;
                C0723tg c0723tg2 = c98Var.f3937e;
                float fM4324h2 = c0723tg2.f33908f.m4324h();
                float fM4812e2 = c0723tg2.m10299c().m4812e();
                float f2 = fM4324h2 < fM4812e2 ? fM4812e2 - fM4324h2 : 0.0f;
                ar7Var2.m573r(f2 > 0.0f ? 1.0f / ((Float.intBitsToFloat((int) (ar7Var2.f1570z & 4294967295L)) + f2) / Float.intBitsToFloat((int) (ar7Var2.f1570z & 4294967295L))) : 1.0f);
                ar7Var2.m577z(yy4.m12756i(0.5f, 0.0f));
                return dc9Var;
            default:
                ((Float) obj).getClass();
                return Float.valueOf(((Number) c98Var.f3934b.mo240b()).floatValue());
        }
    }
}
