package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ot7 {

    /* JADX INFO: renamed from: a */
    public static final mt7 f26218a = m8135a(50);

    /* JADX INFO: renamed from: a */
    public static final mt7 m8135a(int i) {
        k16 k16Var = new k16(i);
        return new mt7(k16Var, k16Var, k16Var, k16Var);
    }

    /* JADX INFO: renamed from: b */
    public static final mt7 m8136b(float f) {
        hb2 hb2Var = new hb2(f);
        return new mt7(hb2Var, hb2Var, hb2Var, hb2Var);
    }

    /* JADX INFO: renamed from: c */
    public static mt7 m8137c(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new mt7(new hb2(f), new hb2(f2), new hb2((i & 4) != 0 ? 0.0f : 28.0f), new hb2((i & 8) == 0 ? 28.0f : 0.0f));
    }
}
