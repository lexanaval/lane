package p000;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl3 extends p80 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ wl3 f37244n;

    public vl3(wl3 wl3Var) {
        this.f37244n = wl3Var;
    }

    @Override // p000.p80
    /* JADX INFO: renamed from: j */
    public final void mo6784j() {
        this.f37244n.m11581g(zq2.f43751p);
        pl3 pl3Var = this.f37244n.f38921j;
        synchronized (pl3Var) {
            long j = pl3Var.f27446v;
            long j2 = pl3Var.f27445u;
            if (j < j2) {
                return;
            }
            pl3Var.f27445u = j2 + 1;
            pl3Var.f27447w = System.nanoTime() + 1000000000;
            yq8.m12711c(pl3Var.f27440p, ov6.m8187o(new StringBuilder(), pl3Var.f27435k, " ping"), 0L, new xh2(pl3Var, (byte) 9), 6);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11067k() throws SocketTimeoutException {
        if (m8335i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
