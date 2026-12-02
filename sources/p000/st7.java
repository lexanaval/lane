package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st7 {

    /* JADX INFO: renamed from: i */
    public static final st7 f32855i;

    /* JADX INFO: renamed from: j */
    public static final st7 f32856j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ st7[] f32857k;

    static {
        st7 st7Var = new st7("PATH", 0);
        f32855i = st7Var;
        st7 st7Var2 = new st7("QUERY", 1);
        f32856j = st7Var2;
        f32857k = new st7[]{st7Var, st7Var2};
    }

    public static st7 valueOf(String str) {
        return (st7) Enum.valueOf(st7.class, str);
    }

    public static st7[] values() {
        return (st7[]) f32857k.clone();
    }
}
