package p000;

import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tv5 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final FileOutputStream f34743i;

    /* JADX INFO: renamed from: j */
    public final mz8 f34744j;

    public tv5(FileOutputStream fileOutputStream, mz8 mz8Var) {
        this.f34743i = fileOutputStream;
        this.f34744j = mz8Var;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) throws IOException {
        ni0.m7575w(s01Var.f31374j, 0L, j);
        while (j > 0) {
            this.f34744j.mo2741f();
            x18 x18Var = s01Var.f31373i;
            x18Var.getClass();
            int iMin = (int) Math.min(j, x18Var.f39590c - x18Var.f39589b);
            this.f34743i.write(x18Var.f39588a, x18Var.f39589b, iMin);
            int i = x18Var.f39589b + iMin;
            x18Var.f39589b = i;
            long j2 = iMin;
            j -= j2;
            s01Var.f31374j -= j2;
            if (i == x18Var.f39590c) {
                s01Var.f31373i = x18Var.m11803a();
                a28.m73a(x18Var);
            }
        }
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return this.f34744j;
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f34743i.close();
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() throws IOException {
        this.f34743i.flush();
    }

    public final String toString() {
        return "sink(" + this.f34743i + ')';
    }
}
