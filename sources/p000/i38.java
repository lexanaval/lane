package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i38 {

    /* JADX INFO: renamed from: a */
    public final c38 f13697a;

    /* JADX INFO: renamed from: b */
    public final de5 f13698b;

    public i38(h38 h38Var, n04 n04Var) {
        this.f13697a = h38Var.f12124d;
        List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
        this.f13698b = new de5(listM4371i.size());
        int size = listM4371i.size();
        for (int i = 0; i < size; i++) {
            h38 h38Var2 = (h38) listM4371i.get(i);
            if (n04Var.m7395a(h38Var2.f12126f)) {
                this.f13698b.m2345a(h38Var2.f12126f);
            }
        }
    }
}
