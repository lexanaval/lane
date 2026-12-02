package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p52 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public static final p52 f26826p = new p52(1, C0823w5.class, "countryDisplayName", "countryDisplayName(Ljava/lang/String;)Ljava/lang/String;", 1);

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String str = (String) obj;
        str.getClass();
        String string = nl8.m7639L0(str).toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() != 2 || upperCase.equals("XX")) {
            return null;
        }
        String[] iSOCountries = Locale.getISOCountries();
        iSOCountries.getClass();
        if (!r00.m9097l(iSOCountries, upperCase)) {
            return null;
        }
        String displayCountry = new Locale("", upperCase).getDisplayCountry(Locale.getDefault());
        displayCountry.getClass();
        if (nl8.m7654p0(displayCountry) || displayCountry.equals(upperCase)) {
            return null;
        }
        return displayCountry;
    }
}
