package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a76 {

    /* JADX INFO: renamed from: a */
    public static final l54 f312a = yb4.m12578h(new xs5(22));

    /* JADX INFO: renamed from: a */
    public static final z66 m196a(uk5 uk5Var) {
        if (uk5Var instanceof pk5) {
            pk5 pk5Var = (pk5) uk5Var;
            Long l = pk5Var.f27408k;
            int i = pk5Var.f27406i;
            String str = pk5Var.f27409l;
            if (i == 429) {
                return new y66(l);
            }
            if (!z14.m12812k(str, "PLAYBACK_EVIDENCE_UNAVAILABLE") && !z14.m12812k(str, "PLAYBACK_EVIDENCE_TRACK_UNSUPPORTED")) {
                if (z14.m12812k(str, "PLAYBACK_EVIDENCE_SEQUENCE_CONFLICT") || z14.m12812k(str, "INVALID_PLAYBACK_TOKEN")) {
                    return x66.f39830a;
                }
                if (i == 408 || (500 <= i && i < 600)) {
                    return new y66(l);
                }
            }
        } else {
            if (uk5Var.equals(qk5.f28926i) || (uk5Var instanceof tk5)) {
                return new y66(null);
            }
            if (!uk5Var.equals(sk5.f32500i) && !(uk5Var instanceof rk5)) {
                fr2.m3615n();
                return null;
            }
        }
        return w66.f38295a;
    }
}
