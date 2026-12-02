package p000;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ev1 implements tx0 {

    /* JADX INFO: renamed from: l */
    public static final do8 f8436l = xo4.m12287v(new fr2(20));

    /* JADX INFO: renamed from: i */
    public final dc5 f8437i;

    /* JADX INFO: renamed from: j */
    public final dz3 f8438j;

    /* JADX INFO: renamed from: k */
    public final int f8439k;

    public ev1(tf1 tf1Var) {
        this.f8438j = new dz3((Context) tf1Var.f33881k, (byte) 9);
        dc5 dc5Var = (dc5) f8436l.get();
        dc5Var.getClass();
        this.f8437i = dc5Var;
        this.f8439k = tf1Var.f33880j;
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: i */
    public final up4 mo3120i(Uri uri) {
        return this.f8437i.m2331f(new CallableC0508no(this, uri, (byte) 2));
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: o */
    public final up4 mo3125o(byte[] bArr) {
        return this.f8437i.m2331f(new CallableC0508no(this, bArr, (byte) 1));
    }
}
