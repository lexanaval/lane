package p000;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class br3 {

    /* JADX INFO: renamed from: a */
    public final Context f3157a;

    /* JADX INFO: renamed from: b */
    public final Object f3158b;

    /* JADX INFO: renamed from: c */
    public final d65 f3159c;

    /* JADX INFO: renamed from: d */
    public final Map f3160d;

    /* JADX INFO: renamed from: e */
    public final String f3161e;

    /* JADX INFO: renamed from: f */
    public final ku2 f3162f;

    /* JADX INFO: renamed from: g */
    public final vx0 f3163g;

    /* JADX INFO: renamed from: h */
    public final qo1 f3164h;

    /* JADX INFO: renamed from: i */
    public final qo1 f3165i;

    /* JADX INFO: renamed from: j */
    public final qo1 f3166j;

    /* JADX INFO: renamed from: k */
    public final w41 f3167k;

    /* JADX INFO: renamed from: l */
    public final w41 f3168l;

    /* JADX INFO: renamed from: m */
    public final w41 f3169m;

    /* JADX INFO: renamed from: n */
    public final qb8 f3170n;

    /* JADX INFO: renamed from: o */
    public final dx7 f3171o;

    /* JADX INFO: renamed from: p */
    public final tu6 f3172p;

    /* JADX INFO: renamed from: q */
    public final ws2 f3173q;

    /* JADX INFO: renamed from: r */
    public final ar3 f3174r;

    /* JADX INFO: renamed from: s */
    public final zq3 f3175s;

    public br3(Context context, Object obj, d65 d65Var, Map map, String str, ku2 ku2Var, vx0 vx0Var, qo1 qo1Var, qo1 qo1Var2, qo1 qo1Var3, w41 w41Var, w41 w41Var2, w41 w41Var3, qb8 qb8Var, dx7 dx7Var, tu6 tu6Var, ws2 ws2Var, ar3 ar3Var, zq3 zq3Var) {
        this.f3157a = context;
        this.f3158b = obj;
        this.f3159c = d65Var;
        this.f3160d = map;
        this.f3161e = str;
        this.f3162f = ku2Var;
        this.f3163g = vx0Var;
        this.f3164h = qo1Var;
        this.f3165i = qo1Var2;
        this.f3166j = qo1Var3;
        this.f3167k = w41Var;
        this.f3168l = w41Var2;
        this.f3169m = w41Var3;
        this.f3170n = qb8Var;
        this.f3171o = dx7Var;
        this.f3172p = tu6Var;
        this.f3173q = ws2Var;
        this.f3174r = ar3Var;
        this.f3175s = zq3Var;
    }

    /* JADX INFO: renamed from: a */
    public static yq3 m1310a(br3 br3Var) {
        Context context = br3Var.f3157a;
        br3Var.getClass();
        return new yq3(br3Var, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br3)) {
            return false;
        }
        br3 br3Var = (br3) obj;
        return z14.m12812k(this.f3157a, br3Var.f3157a) && z14.m12812k(this.f3158b, br3Var.f3158b) && z14.m12812k(this.f3159c, br3Var.f3159c) && this.f3160d.equals(br3Var.f3160d) && z14.m12812k(this.f3161e, br3Var.f3161e) && z14.m12812k(this.f3162f, br3Var.f3162f) && z14.m12812k(this.f3163g, br3Var.f3163g) && z14.m12812k(this.f3164h, br3Var.f3164h) && z14.m12812k(this.f3165i, br3Var.f3165i) && z14.m12812k(this.f3166j, br3Var.f3166j) && this.f3167k == br3Var.f3167k && this.f3168l == br3Var.f3168l && this.f3169m == br3Var.f3169m && z14.m12812k(this.f3170n, br3Var.f3170n) && this.f3171o == br3Var.f3171o && this.f3172p == br3Var.f3172p && z14.m12812k(this.f3173q, br3Var.f3173q) && this.f3174r.equals(br3Var.f3174r) && z14.m12812k(this.f3175s, br3Var.f3175s);
    }

    public final int hashCode() {
        int iHashCode = (this.f3158b.hashCode() + (this.f3157a.hashCode() * 31)) * 31;
        d65 d65Var = this.f3159c;
        int iM10162e = tc5.m10162e(this.f3160d, (iHashCode + (d65Var == null ? 0 : d65Var.hashCode())) * 29791, 31);
        String str = this.f3161e;
        int iHashCode2 = (this.f3162f.hashCode() + ((iM10162e + (str == null ? 0 : str.hashCode())) * 31)) * 961;
        vx0 vx0Var = this.f3163g;
        int iHashCode3 = (this.f3169m.hashCode() + ((this.f3168l.hashCode() + ((this.f3167k.hashCode() + ((this.f3166j.hashCode() + ((this.f3165i.hashCode() + ((this.f3164h.hashCode() + ((iHashCode2 + (vx0Var != null ? vx0Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961;
        C0767un c0767un = C0767un.f35905t;
        return this.f3175s.hashCode() + ((this.f3174r.hashCode() + tc5.m10162e(this.f3173q.f39193a, (this.f3172p.hashCode() + ((this.f3171o.hashCode() + ((this.f3170n.hashCode() + ((c0767un.hashCode() + ((c0767un.hashCode() + ((c0767un.hashCode() + iHashCode3) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        C0767un c0767un = C0767un.f35905t;
        return "ImageRequest(context=" + this.f3157a + ", data=" + this.f3158b + ", target=" + this.f3159c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.f3160d + ", diskCacheKey=" + this.f3161e + ", fileSystem=" + this.f3162f + ", fetcherFactory=null, decoderFactory=" + this.f3163g + ", interceptorCoroutineContext=" + this.f3164h + ", fetcherCoroutineContext=" + this.f3165i + ", decoderCoroutineContext=" + this.f3166j + ", memoryCachePolicy=" + this.f3167k + ", diskCachePolicy=" + this.f3168l + ", networkCachePolicy=" + this.f3169m + ", placeholderMemoryCacheKey=null, placeholderFactory=" + c0767un + ", errorFactory=" + c0767un + ", fallbackFactory=" + c0767un + ", sizeResolver=" + this.f3170n + ", scale=" + this.f3171o + ", precision=" + this.f3172p + ", extras=" + this.f3173q + ", defined=" + this.f3174r + ", defaults=" + this.f3175s + ")";
    }
}
