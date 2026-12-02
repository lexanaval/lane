package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qg0 {
    public static final pg0 Companion;
    public static final qg0 INSTANCE;

    /* JADX INFO: renamed from: i */
    public static final kf4 f28727i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ qg0[] f28728j;

    static {
        qg0 qg0Var = new qg0("INSTANCE", 0);
        INSTANCE = qg0Var;
        f28728j = new qg0[]{qg0Var};
        Companion = new pg0();
        f28727i = o99.m7840K(hj4.f12910j, new u50((byte) 12));
    }

    public static qg0 valueOf(String str) {
        return (qg0) Enum.valueOf(qg0.class, str);
    }

    public static qg0[] values() {
        return (qg0[]) f28728j.clone();
    }
}
