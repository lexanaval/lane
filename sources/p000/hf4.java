package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hf4 {

    /* JADX INFO: renamed from: i */
    public static final hf4 f12702i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ hf4[] f12703j;

    static {
        hf4 hf4Var = new hf4("Horizontal", 0);
        f12702i = hf4Var;
        f12703j = new hf4[]{hf4Var, new hf4("Vertical", 1)};
    }

    public static hf4 valueOf(String str) {
        return (hf4) Enum.valueOf(hf4.class, str);
    }

    public static hf4[] values() {
        return (hf4[]) f12703j.clone();
    }
}
