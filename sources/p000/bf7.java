package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bf7 implements AutoCloseable {

    /* JADX INFO: renamed from: i */
    public final f92 f2589i;

    public bf7(f92 f92Var) {
        this.f2589i = f92Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f2589i.close();
    }

    /* JADX INFO: renamed from: f */
    public final hz5 m1155f() {
        f92 f92Var = this.f2589i;
        if (!f92Var.f9000j) {
            return (hz5) f92Var.f8999i.f7349c.get(1);
        }
        fr2.m3619r("snapshot is closed");
        return null;
    }
}
