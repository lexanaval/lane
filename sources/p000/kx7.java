package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kx7 {

    /* JADX INFO: renamed from: i */
    public static final kx7 f18797i;

    /* JADX INFO: renamed from: j */
    public static final kx7 f18798j;

    /* JADX INFO: renamed from: k */
    public static final kx7 f18799k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ kx7[] f18800l;

    static {
        kx7 kx7Var = new kx7("NETWORK_UNMETERED", 0);
        f18797i = kx7Var;
        kx7 kx7Var2 = new kx7("DEVICE_IDLE", 1);
        f18798j = kx7Var2;
        kx7 kx7Var3 = new kx7("DEVICE_CHARGING", 2);
        f18799k = kx7Var3;
        f18800l = new kx7[]{kx7Var, kx7Var2, kx7Var3};
    }

    public static kx7 valueOf(String str) {
        return (kx7) Enum.valueOf(kx7.class, str);
    }

    public static kx7[] values() {
        return (kx7[]) f18800l.clone();
    }
}
