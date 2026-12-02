package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d23 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final ze8 f5383i;

    public d23(ze8 ze8Var) {
        ze8Var.getClass();
        this.f5383i = ze8Var;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public long mo1811L(long j, s01 s01Var) {
        s01Var.getClass();
        return this.f5383i.mo1811L(j, s01Var);
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f5383i.mo1812c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5383i.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f5383i + ')';
    }
}
