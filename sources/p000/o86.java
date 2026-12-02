package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class o86 {
    public static final n86 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f24991i;

    /* JADX INFO: renamed from: j */
    public static final o86 f24992j;

    /* JADX INFO: renamed from: k */
    public static final o86 f24993k;

    /* JADX INFO: renamed from: l */
    public static final o86 f24994l;

    /* JADX INFO: renamed from: m */
    public static final o86 f24995m;

    /* JADX INFO: renamed from: n */
    public static final o86 f24996n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ o86[] f24997o;

    static {
        o86 o86Var = new o86("COMPLETED", 0);
        f24992j = o86Var;
        o86 o86Var2 = new o86("USER_SKIP", 1);
        f24993k = o86Var2;
        o86 o86Var3 = new o86("USER_STOP", 2);
        f24994l = o86Var3;
        o86 o86Var4 = new o86("PLAYBACK_ERROR", 3);
        f24995m = o86Var4;
        o86 o86Var5 = new o86("INTERRUPTED", 4);
        f24996n = o86Var5;
        f24997o = new o86[]{o86Var, o86Var2, o86Var3, o86Var4, o86Var5};
        Companion = new n86();
        f24991i = o99.m7840K(hj4.f12910j, new ci5((byte) 25));
    }

    public static o86 valueOf(String str) {
        return (o86) Enum.valueOf(o86.class, str);
    }

    public static o86[] values() {
        return (o86[]) f24997o.clone();
    }
}
