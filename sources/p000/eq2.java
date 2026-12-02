package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eq2 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ eq2[] f8195i = {new eq2("DEV", 0), new eq2("PROD", 1), new eq2("LOCAL", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    eq2 EF5;

    public static eq2 valueOf(String str) {
        return (eq2) Enum.valueOf(eq2.class, str);
    }

    public static eq2[] values() {
        return (eq2[]) f8195i.clone();
    }
}
