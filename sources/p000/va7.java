package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class va7 {

    /* JADX INFO: renamed from: i */
    public static final va7 f36809i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ va7[] f36810j;

    static {
        va7 va7Var = new va7("DEFAULT", 0);
        f36809i = va7Var;
        f36810j = new va7[]{va7Var, new va7("SIGNED", 1), new va7("FIXED", 2)};
    }

    public static va7 valueOf(String str) {
        return (va7) Enum.valueOf(va7.class, str);
    }

    public static va7[] values() {
        return (va7[]) f36810j.clone();
    }
}
