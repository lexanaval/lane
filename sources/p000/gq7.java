package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gq7 implements Closeable {

    /* JADX INFO: renamed from: i */
    public static final fq7 f11654i;

    static {
        k41 k41Var = k41.f17258l;
        k41Var.getClass();
        s01 s01Var = new s01();
        s01Var.m9464S(k41Var);
        f11654i = new fq7(k41Var.f17259i.length, s01Var);
    }

    /* JADX INFO: renamed from: T */
    public abstract j11 mo3605T();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ux9.m10819b(mo3605T());
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo3606f();

    /* JADX INFO: renamed from: g */
    public t85 mo4258g() {
        return null;
    }
}
