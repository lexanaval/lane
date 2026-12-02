package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wy */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0852wy implements InterfaceC0518ny {

    /* JADX INFO: renamed from: i */
    public static final EnumC0852wy f39438i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0852wy f39439j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC0852wy[] f39440k;

    static {
        EnumC0852wy enumC0852wy = new EnumC0852wy("ReadFailed", 0);
        f39438i = enumC0852wy;
        EnumC0852wy enumC0852wy2 = new EnumC0852wy("WriteFailed", 1);
        f39439j = enumC0852wy2;
        f39440k = new EnumC0852wy[]{enumC0852wy, enumC0852wy2};
    }

    public static EnumC0852wy valueOf(String str) {
        return (EnumC0852wy) Enum.valueOf(EnumC0852wy.class, str);
    }

    public static EnumC0852wy[] values() {
        return (EnumC0852wy[]) f39440k.clone();
    }
}
