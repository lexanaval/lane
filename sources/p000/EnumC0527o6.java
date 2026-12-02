package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class EnumC0527o6 {
    public static final C0490n6 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f24865i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0527o6 f24866j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0527o6 f24867k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0527o6 f24868l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0527o6 f24869m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC0527o6[] f24870n;

    static {
        EnumC0527o6 enumC0527o6 = new EnumC0527o6("TRACK", 0);
        f24866j = enumC0527o6;
        EnumC0527o6 enumC0527o7 = new EnumC0527o6("ARTIST", 1);
        f24867k = enumC0527o7;
        EnumC0527o6 enumC0527o8 = new EnumC0527o6("ALBUM", 2);
        f24868l = enumC0527o8;
        EnumC0527o6 enumC0527o9 = new EnumC0527o6("PLAYLIST", 3);
        f24869m = enumC0527o9;
        f24870n = new EnumC0527o6[]{enumC0527o6, enumC0527o7, enumC0527o8, enumC0527o9};
        Companion = new C0490n6();
        f24865i = o99.m7840K(hj4.f12910j, new C0450m3((byte) 9));
    }

    public static EnumC0527o6 valueOf(String str) {
        return (EnumC0527o6) Enum.valueOf(EnumC0527o6.class, str);
    }

    public static EnumC0527o6[] values() {
        return (EnumC0527o6[]) f24870n.clone();
    }
}
