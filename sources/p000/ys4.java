package p000;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ys4 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final ys4 f42302a = new ys4();

    /* JADX INFO: renamed from: b */
    public static final r37 f42303b = sd5.m9742o("kotlinx.datetime.LocalTime");

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        ts4 ts4Var = us4.Companion;
        String strMo2674t = rz1Var.mo2674t();
        rp8 rp8Var = xs4.f40836a;
        ws4 ws4Var = (ws4) rp8Var.getValue();
        ts4Var.getClass();
        strMo2674t.getClass();
        ws4Var.getClass();
        if (ws4Var != ((ws4) rp8Var.getValue())) {
            return (us4) ws4Var.m3218c(strMo2674t);
        }
        try {
            return new us4(LocalTime.parse(strMo2674t));
        } catch (DateTimeParseException e) {
            throw new jy1(e);
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        us4 us4Var = (us4) obj;
        us4Var.getClass();
        eo2Var.mo138F(us4Var.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f42303b;
    }
}
