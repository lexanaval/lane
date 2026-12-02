package p000;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ns4 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final ns4 f24300a = new ns4();

    /* JADX INFO: renamed from: b */
    public static final r37 f24301b = sd5.m9742o("kotlinx.datetime.LocalDateTime");

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        hs4 hs4Var = js4.Companion;
        String strMo2674t = rz1Var.mo2674t();
        ls4 ls4Var = is4.f15111a;
        hs4Var.getClass();
        strMo2674t.getClass();
        ls4Var.getClass();
        try {
            String string = strMo2674t.toString();
            string.getClass();
            return new js4(LocalDateTime.parse(yy4.m12767u(12, string.toString())));
        } catch (DateTimeParseException e) {
            throw new jy1(e);
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        js4 js4Var = (js4) obj;
        js4Var.getClass();
        eo2Var.mo138F(js4Var.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f24301b;
    }
}
