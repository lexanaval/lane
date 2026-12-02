package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ag */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0017ag {

    /* JADX INFO: renamed from: i */
    public static final EnumC0017ag f722i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC0017ag[] f723j;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0017ag EF0;

    static {
        EnumC0017ag enumC0017ag = new EnumC0017ag("AM", 0);
        EnumC0017ag enumC0017ag2 = new EnumC0017ag("PM", 1);
        f722i = enumC0017ag2;
        f723j = new EnumC0017ag[]{enumC0017ag, enumC0017ag2};
    }

    public static EnumC0017ag valueOf(String str) {
        return (EnumC0017ag) Enum.valueOf(EnumC0017ag.class, str);
    }

    public static EnumC0017ag[] values() {
        return (EnumC0017ag[]) f723j.clone();
    }
}
