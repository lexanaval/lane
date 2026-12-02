package p000;

import android.content.Context;
import java.util.Set;

/* JADX INFO: renamed from: ln */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0433ln {

    /* JADX INFO: renamed from: m */
    public static final Set f20068m = r00.m9108q0(new Integer[]{8, 7, 26, 27, 30, 23});

    /* JADX INFO: renamed from: a */
    public final Context f20069a;

    /* JADX INFO: renamed from: b */
    public final c82 f20070b;

    /* JADX INFO: renamed from: c */
    public final bt5 f20071c;

    /* JADX INFO: renamed from: d */
    public final mg8 f20072d = a25.m51e(null);

    /* JADX INFO: renamed from: e */
    public C0396kn f20073e;

    /* JADX INFO: renamed from: f */
    public boolean f20074f;

    /* JADX INFO: renamed from: g */
    public Integer f20075g;

    /* JADX INFO: renamed from: h */
    public Integer f20076h;

    /* JADX INFO: renamed from: i */
    public long f20077i;

    /* JADX INFO: renamed from: j */
    public long f20078j;

    /* JADX INFO: renamed from: k */
    public long f20079k;

    /* JADX INFO: renamed from: l */
    public long f20080l;

    public C0433ln(Context context, c82 c82Var, bt5 bt5Var) {
        this.f20069a = context;
        this.f20070b = c82Var;
        this.f20071c = bt5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m6921a(C0396kn c0396kn, int i, Long l, int i2) {
        Long lValueOf;
        String str = c0396kn.f18286a;
        String str2 = c0396kn.f18287b;
        Integer numValueOf = Integer.valueOf(i);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 86400000) {
                jLongValue = 86400000;
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = null;
        }
        this.f20070b.m1614n(new s62(0L, 1, 24, i2, str, (String) null, str2, (String) null, (Integer) null, (Integer) null, (Integer) null, numValueOf, lValueOf, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2084675), c0396kn.f18288c);
    }
}
