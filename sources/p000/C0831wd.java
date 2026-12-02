package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: wd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0831wd extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f38563m;

    /* JADX INFO: renamed from: n */
    public boolean f38564n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ v78 f38565o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f38566p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ y73 f38567q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f38568r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f38569s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0831wd(v78 v78Var, String str, y73 y73Var, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f38563m = b;
        this.f38565o = v78Var;
        this.f38566p = str;
        this.f38567q = y73Var;
        this.f38568r = ef5Var;
        this.f38569s = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f38563m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0831wd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f38563m) {
            case 0:
                return new C0831wd(this.f38565o, this.f38566p, this.f38567q, this.f38568r, this.f38569s, nn1Var, (byte) 0);
            default:
                return new C0831wd(this.f38565o, this.f38566p, this.f38567q, this.f38568r, this.f38569s, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f38563m;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f38567q;
        String str = this.f38566p;
        v78 v78Var = this.f38565o;
        ap1 ap1Var = ap1.f1423i;
        ef5 ef5Var = this.f38568r;
        ef5 ef5Var2 = this.f38569s;
        switch (b) {
            case 0:
                boolean z = this.f38564n;
                try {
                    try {
                        if (!z) {
                            yy4.m12769w(obj);
                            int i = AbstractC0498ne.f23709c;
                            ef5Var.setValue(Boolean.TRUE);
                            ef5Var2.setValue(null);
                            this.f38564n = true;
                            obj = v78Var.m10973a("album", str, this);
                            if (obj == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            if (!z) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                        }
                        qq7 qq7Var = (qq7) obj;
                        if (qq7Var instanceof pq7) {
                            y73Var.mo37c(((pq7) qq7Var).f27693a);
                        } else {
                            if (!(qq7Var instanceof nq7)) {
                                throw new sf1();
                            }
                            String strM5641b = jd4.m5641b(mc4.f21400N1, new Object[0]);
                            int i2 = AbstractC0498ne.f23709c;
                            ef5Var2.setValue(strM5641b);
                        }
                        int i3 = AbstractC0498ne.f23709c;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception unused) {
                        String strM5641b2 = jd4.m5641b(mc4.f21656e3, new Object[0]);
                        int i4 = AbstractC0498ne.f23709c;
                        ef5Var2.setValue(strM5641b2);
                    }
                    ef5Var.setValue(Boolean.FALSE);
                    return dc9Var;
                } catch (Throwable th) {
                    int i5 = AbstractC0498ne.f23709c;
                    ef5Var.setValue(Boolean.FALSE);
                    throw th;
                }
            default:
                boolean z2 = this.f38564n;
                try {
                    try {
                        if (!z2) {
                            yy4.m12769w(obj);
                            float f = hq6.f13223c;
                            ef5Var.setValue(Boolean.TRUE);
                            ef5Var2.setValue(null);
                            this.f38564n = true;
                            obj = v78Var.m10973a("playlist", str, this);
                            if (obj == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            if (!z2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                        }
                        qq7 qq7Var2 = (qq7) obj;
                        if (qq7Var2 instanceof pq7) {
                            y73Var.mo37c(((pq7) qq7Var2).f27693a);
                        } else {
                            if (!(qq7Var2 instanceof nq7)) {
                                throw new sf1();
                            }
                            String strM5641b3 = jd4.m5641b(mc4.f21385M1, new Object[0]);
                            float f2 = hq6.f13223c;
                            ef5Var2.setValue(strM5641b3);
                        }
                        float f3 = hq6.f13223c;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        String strM5641b4 = jd4.m5641b(mc4.f21656e3, new Object[0]);
                        float f4 = hq6.f13223c;
                        ef5Var2.setValue(strM5641b4);
                    }
                    ef5Var.setValue(Boolean.FALSE);
                    return dc9Var;
                } catch (Throwable th2) {
                    float f5 = hq6.f13223c;
                    ef5Var.setValue(Boolean.FALSE);
                    throw th2;
                }
        }
    }
}
