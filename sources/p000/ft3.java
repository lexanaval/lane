package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ft3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9976i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f9977j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f9978k;

    public /* synthetic */ ft3(jg8 jg8Var, long j, byte b) {
        this.f9976i = b;
        this.f9977j = jg8Var;
        this.f9978k = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f9976i;
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f9977j;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7142N0(md2Var, ((bc1) jg8Var.getValue()).f2457a, 0L, 0L, this.f9978k, null, 246);
                break;
            default:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                po9 po9Var = (po9) jg8Var.getValue();
                long j = this.f9978k;
                ar7Var.m559B((((int) (j >> 32)) * po9Var.f27612a) - (Float.intBitsToFloat((int) (ar7Var.f1570z >> 32)) / 2.0f));
                ar7Var.m560D((((int) (j & 4294967295L)) * po9Var.f27613b) - (Float.intBitsToFloat((int) (ar7Var.f1570z & 4294967295L)) / 2.0f));
                ar7Var.m562c(po9Var.f27614c);
                ar7Var.m571n(po9Var.f27615d);
                break;
        }
        return dc9Var;
    }
}
