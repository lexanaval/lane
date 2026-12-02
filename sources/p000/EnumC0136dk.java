package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: dk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0136dk {

    /* JADX INFO: renamed from: i */
    public static final EnumC0136dk f6265i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0136dk f6266j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC0136dk[] f6267k;

    static {
        EnumC0136dk enumC0136dk = new EnumC0136dk("SHOW_ORIGINAL", 0);
        f6265i = enumC0136dk;
        EnumC0136dk enumC0136dk2 = new EnumC0136dk("SHOW_TRANSLATED", 1);
        f6266j = enumC0136dk2;
        f6267k = new EnumC0136dk[]{enumC0136dk, enumC0136dk2};
    }

    public static EnumC0136dk valueOf(String str) {
        return (EnumC0136dk) Enum.valueOf(EnumC0136dk.class, str);
    }

    public static EnumC0136dk[] values() {
        return (EnumC0136dk[]) f6267k.clone();
    }
}
