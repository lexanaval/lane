package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vz8 {

    /* JADX INFO: renamed from: i */
    public static final vz8 f37858i;

    /* JADX INFO: renamed from: j */
    public static final vz8 f37859j;

    /* JADX INFO: renamed from: k */
    public static final vz8 f37860k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ vz8[] f37861l;

    static {
        vz8 vz8Var = new vz8("On", 0);
        f37858i = vz8Var;
        vz8 vz8Var2 = new vz8("Off", 1);
        f37859j = vz8Var2;
        vz8 vz8Var3 = new vz8("Indeterminate", 2);
        f37860k = vz8Var3;
        f37861l = new vz8[]{vz8Var, vz8Var2, vz8Var3};
    }

    public static vz8 valueOf(String str) {
        return (vz8) Enum.valueOf(vz8.class, str);
    }

    public static vz8[] values() {
        return (vz8[]) f37861l.clone();
    }
}
