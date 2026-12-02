package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class an7 {

    /* JADX INFO: renamed from: i */
    public static final an7 f1112i;

    /* JADX INFO: renamed from: j */
    public static final an7 f1113j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ an7[] f1114k;

    static {
        an7 an7Var = new an7("Restart", 0);
        f1112i = an7Var;
        an7 an7Var2 = new an7("Reverse", 1);
        f1113j = an7Var2;
        f1114k = new an7[]{an7Var, an7Var2};
    }

    public static an7 valueOf(String str) {
        return (an7) Enum.valueOf(an7.class, str);
    }

    public static an7[] values() {
        return (an7[]) f1114k.clone();
    }
}
