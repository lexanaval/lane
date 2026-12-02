package p000;

import android.os.Bundle;
import android.os.CancellationSignal;
import com.skiy.lane.R;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ol */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0542ol implements lr1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0616ql f25820a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicBoolean f25821b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ t61 f25822c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ vl7 f25823d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Executor f25824e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ CancellationSignal f25825f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ kc3 f25826g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ck7 f25827h;

    public C0542ol(C0616ql c0616ql, t61 t61Var, kc3 kc3Var, ck7 ck7Var, vl7 vl7Var, CancellationSignal cancellationSignal, Executor executor, AtomicBoolean atomicBoolean) {
        this.f25820a = c0616ql;
        this.f25821b = atomicBoolean;
        this.f25822c = t61Var;
        this.f25823d = vl7Var;
        this.f25824e = executor;
        this.f25825f = cancellationSignal;
        this.f25826g = kc3Var;
        this.f25827h = ck7Var;
    }

    @Override // p000.lr1
    /* JADX INFO: renamed from: a */
    public final void mo6981a(Object obj) {
        fa3 fa3Var = (fa3) obj;
        fa3Var.getClass();
        boolean z = fa3Var instanceof ba3;
        C0616ql c0616ql = this.f25820a;
        C0616ql.m8743a(this.f25821b, this.f25822c, this.f25823d, this.f25824e, this.f25825f, this.f25826g, c0616ql, this.f25827h, z ? sc3.f32106a : new tc3(e72.m2826t(c0616ql.f28929a, R.string.google_sign_in_failed)));
    }

    @Override // p000.lr1
    public final void onResult(Object obj) {
        ha3 ha3Var = (ha3) obj;
        ha3Var.getClass();
        AbstractC0375k2 abstractC0375k2 = ha3Var.f12444a;
        boolean z = abstractC0375k2 instanceof ju1;
        ck7 ck7Var = this.f25827h;
        kc3 kc3Var = this.f25826g;
        CancellationSignal cancellationSignal = this.f25825f;
        Executor executor = this.f25824e;
        vl7 vl7Var = this.f25823d;
        t61 t61Var = this.f25822c;
        AtomicBoolean atomicBoolean = this.f25821b;
        C0616ql c0616ql = this.f25820a;
        if (!z || !((String) abstractC0375k2.f17149j).equals("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
            C0616ql.m8743a(atomicBoolean, t61Var, vl7Var, executor, cancellationSignal, kc3Var, c0616ql, ck7Var, new tc3(e72.m2826t(c0616ql.f28929a, R.string.google_sign_in_missing_credential)));
            return;
        }
        try {
            String str = kf2.m6233m((Bundle) abstractC0375k2.f17150k).f19530l;
            C0616ql.m8743a(atomicBoolean, t61Var, vl7Var, executor, cancellationSignal, kc3Var, this.f25820a, ck7Var, nl8.m7654p0(str) ? new tc3(e72.m2826t(c0616ql.f28929a, R.string.google_sign_in_empty_token)) : new uc3(str));
        } catch (mc3 unused) {
            C0616ql.m8743a(atomicBoolean, t61Var, vl7Var, executor, cancellationSignal, kc3Var, c0616ql, ck7Var, new tc3(e72.m2826t(c0616ql.f28929a, R.string.google_sign_in_invalid_credential)));
        }
    }
}
