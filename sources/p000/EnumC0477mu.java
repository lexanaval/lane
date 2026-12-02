package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0477mu {

    /* JADX INFO: renamed from: i */
    public static final EnumC0477mu f22767i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0477mu f22768j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0477mu f22769k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0477mu f22770l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0477mu f22771m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC0477mu[] f22772n;

    static {
        EnumC0477mu enumC0477mu = new EnumC0477mu("Unknown", 0);
        f22767i = enumC0477mu;
        EnumC0477mu enumC0477mu2 = new EnumC0477mu("Checking", 1);
        f22768j = enumC0477mu2;
        EnumC0477mu enumC0477mu3 = new EnumC0477mu("Usable", 2);
        f22769k = enumC0477mu3;
        EnumC0477mu enumC0477mu4 = new EnumC0477mu("Unusable", 3);
        f22770l = enumC0477mu4;
        EnumC0477mu enumC0477mu5 = new EnumC0477mu("Recovering", 4);
        f22771m = enumC0477mu5;
        f22772n = new EnumC0477mu[]{enumC0477mu, enumC0477mu2, enumC0477mu3, enumC0477mu4, enumC0477mu5};
    }

    public static EnumC0477mu valueOf(String str) {
        return (EnumC0477mu) Enum.valueOf(EnumC0477mu.class, str);
    }

    public static EnumC0477mu[] values() {
        return (EnumC0477mu[]) f22772n.clone();
    }
}
