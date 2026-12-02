package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class eh0 {
    public static final dh0 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f7668i;

    /* JADX INFO: renamed from: j */
    public static final eh0 f7669j;

    /* JADX INFO: renamed from: k */
    public static final eh0 f7670k;

    /* JADX INFO: renamed from: l */
    public static final eh0 f7671l;

    /* JADX INFO: renamed from: m */
    public static final eh0 f7672m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ eh0[] f7673n;

    static {
        eh0 eh0Var = new eh0("NONE", 0);
        f7669j = eh0Var;
        eh0 eh0Var2 = new eh0("DYNAMIC", 1);
        f7670k = eh0Var2;
        eh0 eh0Var3 = new eh0("SOLID", 2);
        f7671l = eh0Var3;
        eh0 eh0Var4 = new eh0("GRADIENT", 3);
        f7672m = eh0Var4;
        f7673n = new eh0[]{eh0Var, eh0Var2, eh0Var3, eh0Var4};
        Companion = new dh0();
        f7668i = o99.m7840K(hj4.f12910j, new u50((byte) 17));
    }

    public static eh0 valueOf(String str) {
        return (eh0) Enum.valueOf(eh0.class, str);
    }

    public static eh0[] values() {
        return (eh0[]) f7673n.clone();
    }
}
