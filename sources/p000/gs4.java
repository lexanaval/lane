package p000;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gs4 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final gs4 f11750a = new gs4();

    /* JADX INFO: renamed from: b */
    public static final r37 f11751b = sd5.m9742o("kotlinx.datetime.LocalDate");

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        zr4 zr4Var = bs4.Companion;
        String strMo2674t = rz1Var.mo2674t();
        int i = as4.f1592a;
        rp8 rp8Var = es4.f8331a;
        AbstractC0189f0 abstractC0189f0 = (AbstractC0189f0) rp8Var.getValue();
        zr4Var.getClass();
        strMo2674t.getClass();
        abstractC0189f0.getClass();
        if (abstractC0189f0 != ((AbstractC0189f0) rp8Var.getValue())) {
            return (bs4) abstractC0189f0.m3218c(strMo2674t);
        }
        try {
            String string = strMo2674t.toString();
            string.getClass();
            return new bs4(LocalDate.parse(yy4.m12767u(6, string.toString())));
        } catch (DateTimeParseException e) {
            throw new jy1(e);
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        bs4 bs4Var = (bs4) obj;
        bs4Var.getClass();
        eo2Var.mo138F(bs4Var.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f11751b;
    }
}
