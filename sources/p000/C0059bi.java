package p000;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: bi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0059bi implements y73 {

    /* JADX INFO: renamed from: i */
    public final Context f2673i;

    /* JADX INFO: renamed from: j */
    public final qn4 f2674j;

    public C0059bi(Context context, qn4 qn4Var) {
        qn4Var.getClass();
        this.f2673i = context;
        this.f2674j = qn4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        zo1 zo1Var = (zo1) obj;
        zo1Var.getClass();
        File file = new File(this.f2673i.getCacheDir(), "badge-models");
        f22 f22Var = p92.f26968a;
        return new C0798vh(new dz3(file, b12.f1947k), this.f2674j, zo1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0059bi)) {
            return false;
        }
        C0059bi c0059bi = (C0059bi) obj;
        return this.f2673i.equals(c0059bi.f2673i) && z14.m12812k(this.f2674j, c0059bi.f2674j);
    }

    public final int hashCode() {
        return this.f2674j.hashCode() + (this.f2673i.hashCode() * 31);
    }

    public final String toString() {
        return "AndroidBadgePreparationFactory(context=" + this.f2673i + ", lifecycle=" + this.f2674j + ")";
    }
}
