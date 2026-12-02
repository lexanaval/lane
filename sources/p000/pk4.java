package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pk4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27404i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y79 f27405j;

    public /* synthetic */ pk4(y79 y79Var, byte b) {
        this.f27404i = b;
        this.f27405j = y79Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f27404i;
        dc9 dc9Var = dc9.f5870a;
        y79 y79Var = this.f27405j;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7146Y(md2Var, bc1.f2448b, 0L, 0L, ((Number) y79Var.f41490r.getValue()).floatValue(), null, null, 118);
                break;
            case 1:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(((Number) y79Var.f41490r.getValue()).floatValue());
                break;
            case 2:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(((Number) y79Var.f41490r.getValue()).floatValue());
                break;
            case 3:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m562c(nv4.m7751j(((Number) y79Var.f41490r.getValue()).floatValue(), 0.0f, 1.0f));
                break;
            default:
                ar7 ar7Var4 = (ar7) obj;
                ar7Var4.getClass();
                ar7Var4.m562c(nv4.m7751j(((Number) y79Var.f41490r.getValue()).floatValue(), 0.0f, 1.0f));
                break;
        }
        return dc9Var;
    }
}
