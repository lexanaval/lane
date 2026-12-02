package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class db1 implements AutoCloseable, zo1 {

    /* JADX INFO: renamed from: i */
    public final qo1 f5792i;

    public db1(qo1 qo1Var) {
        qo1Var.getClass();
        this.f5792i = qo1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        b04.m773k(this.f5792i, null);
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f5792i;
    }
}
