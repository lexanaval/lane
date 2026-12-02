package p000;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rl3 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final ue7 f30693i;

    /* JADX INFO: renamed from: j */
    public int f30694j;

    /* JADX INFO: renamed from: k */
    public int f30695k;

    /* JADX INFO: renamed from: l */
    public int f30696l;

    /* JADX INFO: renamed from: m */
    public int f30697m;

    /* JADX INFO: renamed from: n */
    public int f30698n;

    public rl3(ue7 ue7Var) {
        this.f30693i = ue7Var;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        int i;
        int iM10703i;
        s01Var.getClass();
        do {
            int i2 = this.f30697m;
            ue7 ue7Var = this.f30693i;
            if (i2 == 0) {
                ue7Var.m10711y(this.f30698n);
                this.f30698n = 0;
                if ((this.f30695k & 4) == 0) {
                    i = this.f30696l;
                    int iM10830m = ux9.m10830m(ue7Var);
                    this.f30697m = iM10830m;
                    this.f30694j = iM10830m;
                    int i3 = ue7Var.readByte() & 255;
                    this.f30695k = ue7Var.readByte() & 255;
                    Logger logger = sl3.f32509l;
                    if (logger.isLoggable(Level.FINE)) {
                        k41 k41Var = il3.f14731a;
                        logger.fine(il3.m5139b(true, this.f30696l, this.f30694j, i3, this.f30695k));
                    }
                    iM10703i = ue7Var.m10703i() & Integer.MAX_VALUE;
                    this.f30696l = iM10703i;
                    if (i3 != 9) {
                        throw new IOException(i3 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jMo1811L = ue7Var.mo1811L(Math.min(j, i2), s01Var);
                if (jMo1811L != -1) {
                    this.f30697m -= (int) jMo1811L;
                    return jMo1811L;
                }
            }
            return -1L;
        } while (iM10703i == i);
        bf2.m1141l("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f30693i.f35566i.mo1812c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
