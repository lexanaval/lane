package p000;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jl3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16388i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pl3 f16389j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f16390k;

    public /* synthetic */ jl3(pl3 pl3Var, int i, List list, boolean z) {
        this.f16388i = (byte) 0;
        this.f16389j = pl3Var;
        this.f16390k = i;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f16388i) {
            case 0:
                pl3 pl3Var = this.f16389j;
                int i = this.f16390k;
                pl3Var.f27443s.getClass();
                try {
                    pl3Var.f27430E.m12230t(i, zq2.f43751p);
                    synchronized (pl3Var) {
                        pl3Var.f27432G.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return dc9.f5870a;
            case 1:
                pl3 pl3Var2 = this.f16389j;
                int i2 = this.f16390k;
                pl3Var2.f27443s.getClass();
                try {
                    pl3Var2.f27430E.m12230t(i2, zq2.f43751p);
                    synchronized (pl3Var2) {
                        pl3Var2.f27432G.remove(Integer.valueOf(i2));
                    }
                } catch (IOException unused2) {
                }
                return dc9.f5870a;
            default:
                pl3 pl3Var3 = this.f16389j;
                int i3 = this.f16390k;
                pl3Var3.f27443s.getClass();
                synchronized (pl3Var3) {
                    pl3Var3.f27432G.remove(Integer.valueOf(i3));
                }
                return dc9.f5870a;
        }
    }

    public /* synthetic */ jl3(pl3 pl3Var, int i, Object obj, byte b) {
        this.f16388i = b;
        this.f16389j = pl3Var;
        this.f16390k = i;
    }
}
