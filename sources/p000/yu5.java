package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yu5 {

    /* JADX INFO: renamed from: a */
    public final Context f42367a;

    /* JADX INFO: renamed from: b */
    public final hb8 f42368b;

    /* JADX INFO: renamed from: c */
    public final dx7 f42369c;

    /* JADX INFO: renamed from: d */
    public final tu6 f42370d;

    /* JADX INFO: renamed from: e */
    public final String f42371e;

    /* JADX INFO: renamed from: f */
    public final ku2 f42372f;

    /* JADX INFO: renamed from: g */
    public final w41 f42373g;

    /* JADX INFO: renamed from: h */
    public final w41 f42374h;

    /* JADX INFO: renamed from: i */
    public final w41 f42375i;

    /* JADX INFO: renamed from: j */
    public final ws2 f42376j;

    public yu5(Context context, hb8 hb8Var, dx7 dx7Var, tu6 tu6Var, String str, ku2 ku2Var, w41 w41Var, w41 w41Var2, w41 w41Var3, ws2 ws2Var) {
        this.f42367a = context;
        this.f42368b = hb8Var;
        this.f42369c = dx7Var;
        this.f42370d = tu6Var;
        this.f42371e = str;
        this.f42372f = ku2Var;
        this.f42373g = w41Var;
        this.f42374h = w41Var2;
        this.f42375i = w41Var3;
        this.f42376j = ws2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu5)) {
            return false;
        }
        yu5 yu5Var = (yu5) obj;
        return z14.m12812k(this.f42367a, yu5Var.f42367a) && z14.m12812k(this.f42368b, yu5Var.f42368b) && this.f42369c == yu5Var.f42369c && this.f42370d == yu5Var.f42370d && z14.m12812k(this.f42371e, yu5Var.f42371e) && z14.m12812k(this.f42372f, yu5Var.f42372f) && this.f42373g == yu5Var.f42373g && this.f42374h == yu5Var.f42374h && this.f42375i == yu5Var.f42375i && this.f42376j.equals(yu5Var.f42376j);
    }

    public final int hashCode() {
        int iHashCode = (this.f42370d.hashCode() + ((this.f42369c.hashCode() + ((this.f42368b.hashCode() + (this.f42367a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.f42371e;
        return this.f42376j.f39193a.hashCode() + ((this.f42375i.hashCode() + ((this.f42374h.hashCode() + ((this.f42373g.hashCode() + ((this.f42372f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.f42367a + ", size=" + this.f42368b + ", scale=" + this.f42369c + ", precision=" + this.f42370d + ", diskCacheKey=" + this.f42371e + ", fileSystem=" + this.f42372f + ", memoryCachePolicy=" + this.f42373g + ", diskCachePolicy=" + this.f42374h + ", networkCachePolicy=" + this.f42375i + ", extras=" + this.f42376j + ")";
    }
}
