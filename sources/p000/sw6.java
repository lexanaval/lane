package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sw6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32978i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y79 f32979j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y79 f32980k;

    public /* synthetic */ sw6(y79 y79Var, y79 y79Var2, byte b) {
        this.f32978i = b;
        this.f32979j = y79Var;
        this.f32980k = y79Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32978i;
        dc9 dc9Var = dc9.f5870a;
        y79 y79Var = this.f32980k;
        y79 y79Var2 = this.f32979j;
        ar7 ar7Var = (ar7) obj;
        switch (b) {
            case 0:
                ar7Var.getClass();
                ar7Var.m562c(((Number) y79Var2.f41490r.getValue()).floatValue());
                ar7Var.m560D(((Number) y79Var.f41490r.getValue()).floatValue() * (Float.intBitsToFloat((int) (ar7Var.f1570z & 4294967295L)) / 24.0f));
                break;
            default:
                ar7Var.m572q(((Number) y79Var2.f41490r.getValue()).floatValue());
                ar7Var.m573r(((Number) y79Var2.f41490r.getValue()).floatValue());
                ar7Var.m562c(((Number) y79Var.f41490r.getValue()).floatValue());
                break;
        }
        return dc9Var;
    }
}
