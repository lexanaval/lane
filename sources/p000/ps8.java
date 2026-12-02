package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ps8 {

    /* JADX INFO: renamed from: i */
    public static final ps8 f27790i;

    /* JADX INFO: renamed from: j */
    public static final ps8 f27791j;

    /* JADX INFO: renamed from: k */
    public static final ps8 f27792k;

    /* JADX INFO: renamed from: l */
    public static final ps8 f27793l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ ps8[] f27794m;

    static {
        ps8 ps8Var = new ps8("Start", 0);
        f27790i = ps8Var;
        ps8 ps8Var2 = new ps8("End", 1);
        f27791j = ps8Var2;
        ps8 ps8Var3 = new ps8("Inner", 2);
        f27792k = ps8Var3;
        ps8 ps8Var4 = new ps8("NotByUser", 3);
        f27793l = ps8Var4;
        f27794m = new ps8[]{ps8Var, ps8Var2, ps8Var3, ps8Var4};
    }

    public static ps8 valueOf(String str) {
        return (ps8) Enum.valueOf(ps8.class, str);
    }

    public static ps8[] values() {
        return (ps8[]) f27794m.clone();
    }
}
