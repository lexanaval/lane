package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qk1 implements z83 {

    /* JADX INFO: renamed from: i */
    public boolean f28916i = true;

    /* JADX INFO: renamed from: j */
    public boolean f28917j;

    /* JADX INFO: renamed from: k */
    public Object f28918k;

    /* JADX INFO: renamed from: l */
    public Object f28919l;

    /* JADX INFO: renamed from: a */
    public final rk1 m8740a() {
        return new rk1(this.f28916i, this.f28917j, (String[]) this.f28918k, (String[]) this.f28919l);
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        final p55 p55Var = (p55) obj;
        n65 n65Var = ((h75) this.f28919l).f12310i;
        final o55 o55Var = (o55) this.f28918k;
        final boolean z = this.f28916i;
        final boolean z2 = this.f28917j;
        Runnable runnable = new Runnable() { // from class: c75
            @Override // java.lang.Runnable
            public final void run() {
                n65 n65Var2 = ((h75) this.f3810i.f28919l).f12310i;
                n65Var2.m7445x();
                kh6 kh6Var = n65Var2.f23357t;
                j15.m5438F(kh6Var, p55Var);
                int iMo1056a0 = kh6Var.mo1056a0();
                if (z) {
                    if (iMo1056a0 == 1) {
                        if (kh6Var.mo1079m0(2)) {
                            kh6Var.mo1092t();
                        }
                    } else if (iMo1056a0 == 4 && kh6Var.mo1079m0(4)) {
                        kh6Var.mo1098w();
                    }
                }
                boolean z3 = z2;
                if (z3 && kh6Var.mo1079m0(1)) {
                    kh6Var.mo1072i0();
                }
                wb6 wb6Var = new wb6();
                xa1 xa1Var = wb6Var.f38472a;
                xa1Var.m11995c(31, 2);
                if (z3) {
                    xa1Var.m11993a(1);
                }
                wb6Var.m11452b();
                n65Var2.m7439r(o55Var);
            }
        };
        n65Var.getClass();
        runnable.run();
    }

    /* JADX INFO: renamed from: c */
    public final void m8741c(m91... m91VarArr) {
        if (!this.f28916i) {
            fr2.m3618q("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(m91VarArr.length);
        for (m91 m91Var : m91VarArr) {
            arrayList.add(m91Var.f21060a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.f28916i) {
            fr2.m3618q("no cipher suites for cleartext connections");
        } else if (strArr2.length != 0) {
            this.f28918k = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            fr2.m3618q("At least one cipher suite is required");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8742d(sz8... sz8VarArr) {
        if (!this.f28916i) {
            fr2.m3618q("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(sz8VarArr.length);
        for (sz8 sz8Var : sz8VarArr) {
            arrayList.add(sz8Var.f33143i);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.f28916i) {
            fr2.m3618q("no TLS versions for cleartext connections");
        } else if (strArr2.length != 0) {
            this.f28919l = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            fr2.m3618q("At least one TLS version is required");
        }
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
    }
}
