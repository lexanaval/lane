package p000;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: renamed from: dh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0133dh {

    /* JADX INFO: renamed from: a */
    public final oa1 f6151a;

    /* JADX INFO: renamed from: b */
    public final mg8 f6152b;

    /* JADX INFO: renamed from: c */
    public final se7 f6153c;

    /* JADX INFO: renamed from: d */
    public final ConnectivityManager f6154d;

    public C0133dh(Context context) {
        oa1 oa1Var = new oa1((byte) 8);
        this.f6151a = oa1Var;
        this.f6152b = a25.m51e(new z51(0L, 3));
        this.f6153c = (se7) oa1Var.f25078l;
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        systemService.getClass();
        this.f6154d = (ConnectivityManager) systemService;
    }
}
