package p000;

import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ah9 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final ah9 f815a = new ah9();

    /* JADX INFO: renamed from: b */
    public static final r37 f816b = sd5.m9742o("kotlinx.datetime.UtcOffset");

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        qg9 qg9Var = rg9.Companion;
        String strMo2674t = rz1Var.mo2674t();
        rp8 rp8Var = vg9.f37066a;
        tg9 tg9Var = (tg9) rp8Var.getValue();
        qg9Var.getClass();
        strMo2674t.getClass();
        tg9Var.getClass();
        if (tg9Var == ((tg9) rp8Var.getValue())) {
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) xg9.f40286a.getValue();
            dateTimeFormatter.getClass();
            return xg9.m12141a(strMo2674t, dateTimeFormatter);
        }
        if (tg9Var == ((tg9) vg9.f37067b.getValue())) {
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) xg9.f40287b.getValue();
            dateTimeFormatter2.getClass();
            return xg9.m12141a(strMo2674t, dateTimeFormatter2);
        }
        if (tg9Var != ((tg9) vg9.f37068c.getValue())) {
            return (rg9) tg9Var.m3218c(strMo2674t);
        }
        DateTimeFormatter dateTimeFormatter3 = (DateTimeFormatter) xg9.f40288c.getValue();
        dateTimeFormatter3.getClass();
        return xg9.m12141a(strMo2674t, dateTimeFormatter3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        rg9 rg9Var = (rg9) obj;
        rg9Var.getClass();
        eo2Var.mo138F(rg9Var.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f816b;
    }
}
