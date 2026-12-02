package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v01 {

    /* JADX INFO: renamed from: i */
    public static final v01 f36342i;

    /* JADX INFO: renamed from: j */
    public static final v01 f36343j;

    /* JADX INFO: renamed from: k */
    public static final v01 f36344k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ v01[] f36345l;

    static {
        v01 v01Var = new v01("SUSPEND", 0);
        f36342i = v01Var;
        v01 v01Var2 = new v01("DROP_OLDEST", 1);
        f36343j = v01Var2;
        v01 v01Var3 = new v01("DROP_LATEST", 2);
        f36344k = v01Var3;
        f36345l = new v01[]{v01Var, v01Var2, v01Var3};
    }

    public static v01 valueOf(String str) {
        return (v01) Enum.valueOf(v01.class, str);
    }

    public static v01[] values() {
        return (v01[]) f36345l.clone();
    }
}
