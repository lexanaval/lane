package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dw5 {

    /* JADX INFO: renamed from: i */
    public static final dw5 f6782i;

    /* JADX INFO: renamed from: j */
    public static final dw5 f6783j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ dw5[] f6784k;

    /* JADX INFO: Fake field, exist only in values array */
    dw5 EF0;

    static {
        dw5 dw5Var = new dw5("NONE", 0);
        dw5 dw5Var2 = new dw5("ZERO", 1);
        f6782i = dw5Var2;
        dw5 dw5Var3 = new dw5("SPACE", 2);
        f6783j = dw5Var3;
        f6784k = new dw5[]{dw5Var, dw5Var2, dw5Var3};
    }

    public static dw5 valueOf(String str) {
        return (dw5) Enum.valueOf(dw5.class, str);
    }

    public static dw5[] values() {
        return (dw5[]) f6784k.clone();
    }
}
