package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ti7 {
    public static final si7 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f34002i;

    /* JADX INFO: renamed from: j */
    public static final ti7 f34003j;

    /* JADX INFO: renamed from: k */
    public static final ti7 f34004k;

    /* JADX INFO: renamed from: l */
    public static final ti7 f34005l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ ti7[] f34006m;

    static {
        ti7 ti7Var = new ti7("FAMILIAR", 0);
        f34003j = ti7Var;
        ti7 ti7Var2 = new ti7("BALANCED", 1);
        f34004k = ti7Var2;
        ti7 ti7Var3 = new ti7("DISCOVERY", 2);
        f34005l = ti7Var3;
        f34006m = new ti7[]{ti7Var, ti7Var2, ti7Var3};
        Companion = new si7();
        f34002i = o99.m7840K(hj4.f12910j, new gf7((byte) 18));
    }

    public static ti7 valueOf(String str) {
        return (ti7) Enum.valueOf(ti7.class, str);
    }

    public static ti7[] values() {
        return (ti7[]) f34006m.clone();
    }
}
