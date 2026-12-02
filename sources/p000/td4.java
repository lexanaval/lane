package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class td4 {

    /* JADX INFO: renamed from: a */
    public static final td4 f33749a;

    static {
        td4 td4Var = new td4();
        if (gb2.m3990b(0.0f, 0.0f) < 0 || gb2.m3990b(0.0f, 0.0f) < 0 || gb2.m3990b(0.0f, 0.0f) < 0 || gb2.m3990b(0.0f, 0.0f) < 0) {
            ry3.m9449a("Layer outsets must be non-negative");
        }
        f33749a = td4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof td4) && gb2.m3991c(0.0f, 0.0f) && gb2.m3991c(0.0f, 0.0f) && gb2.m3991c(0.0f, 0.0f) && gb2.m3991c(0.0f, 0.0f);
        }
        return true;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        String strM3992d = gb2.m3992d(0.0f);
        String strM3992d2 = gb2.m3992d(0.0f);
        return ml1.m7225m(ml1.m7228p("LayerOutsets(left=", strM3992d, ", top=", strM3992d2, ", right="), gb2.m3992d(0.0f), ", bottom=", gb2.m3992d(0.0f), ")");
    }
}
