package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0222fx implements InterfaceC0518ny {

    /* JADX INFO: renamed from: i */
    public static final EnumC0222fx f10169i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0222fx f10170j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0222fx f10171k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC0222fx[] f10172l;

    static {
        EnumC0222fx enumC0222fx = new EnumC0222fx("ReadFailed", 0);
        f10169i = enumC0222fx;
        EnumC0222fx enumC0222fx2 = new EnumC0222fx("WriteFailed", 1);
        f10170j = enumC0222fx2;
        EnumC0222fx enumC0222fx3 = new EnumC0222fx("InvalidOrigin", 2);
        f10171k = enumC0222fx3;
        f10172l = new EnumC0222fx[]{enumC0222fx, enumC0222fx2, enumC0222fx3};
    }

    public static EnumC0222fx valueOf(String str) {
        return (EnumC0222fx) Enum.valueOf(EnumC0222fx.class, str);
    }

    public static EnumC0222fx[] values() {
        return (EnumC0222fx[]) f10172l.clone();
    }
}
