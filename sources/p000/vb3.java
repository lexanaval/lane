package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vb3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36828i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f36829j;

    public /* synthetic */ vb3(y73 y73Var, byte b) {
        this.f36828i = b;
        this.f36829j = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        long j;
        switch (this.f36828i) {
            case 0:
                rd8 rd8Var = (rd8) obj;
                synchronized (sd8.f32154c) {
                    j = sd8.f32156e;
                    sd8.f32156e = 1 + j;
                }
                return new re7(j, rd8Var, this.f36829j);
            default:
                return this.f36829j.mo37c(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }
}
