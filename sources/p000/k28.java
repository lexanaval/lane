package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k28 {

    /* JADX INFO: renamed from: i */
    public static final k28 f17193i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ k28[] f17194j;

    static {
        k28 k28Var = new k28("EditableText", 0);
        f17193i = k28Var;
        f17194j = new k28[]{k28Var, new k28("StaticText", 1)};
    }

    public static k28 valueOf(String str) {
        return (k28) Enum.valueOf(k28.class, str);
    }

    public static k28[] values() {
        return (k28[]) f17194j.clone();
    }
}
