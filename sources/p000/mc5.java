package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mc5 {

    /* JADX INFO: renamed from: i */
    public static final mc5 f21995i;

    /* JADX INFO: renamed from: j */
    public static final mc5 f21996j;

    /* JADX INFO: renamed from: k */
    public static final mc5 f21997k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ mc5[] f21998l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cq2 f21999m;

    static {
        mc5 mc5Var = new mc5("AUTO", 0);
        f21995i = mc5Var;
        mc5 mc5Var2 = new mc5("WIFI_ONLY", 1);
        f21996j = mc5Var2;
        mc5 mc5Var3 = new mc5("OFF", 2);
        f21997k = mc5Var3;
        mc5[] mc5VarArr = {mc5Var, mc5Var2, mc5Var3};
        f21998l = mc5VarArr;
        f21999m = new cq2(mc5VarArr);
    }

    public static mc5 valueOf(String str) {
        return (mc5) Enum.valueOf(mc5.class, str);
    }

    public static mc5[] values() {
        return (mc5[]) f21998l.clone();
    }
}
