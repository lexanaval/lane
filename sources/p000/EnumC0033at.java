package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: at */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0033at {

    /* JADX INFO: renamed from: i */
    public static final EnumC0033at f1615i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0033at f1616j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC0033at[] f1617k;

    static {
        EnumC0033at enumC0033at = new EnumC0033at("BoundReached", 0);
        f1615i = enumC0033at;
        EnumC0033at enumC0033at2 = new EnumC0033at("Finished", 1);
        f1616j = enumC0033at2;
        f1617k = new EnumC0033at[]{enumC0033at, enumC0033at2};
    }

    public static EnumC0033at valueOf(String str) {
        return (EnumC0033at) Enum.valueOf(EnumC0033at.class, str);
    }

    public static EnumC0033at[] values() {
        return (EnumC0033at[]) f1617k.clone();
    }
}
