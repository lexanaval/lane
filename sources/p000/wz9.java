package p000;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz9 extends AbstractC0102a {

    /* JADX INFO: renamed from: z */
    public final GoogleSignInOptions f39485z;

    public wz9(Context context, Looper looper, dc1 dc1Var, GoogleSignInOptions googleSignInOptions, fy9 fy9Var, fy9 fy9Var2) {
        qc3 qc3Var;
        super(context, looper, 91, dc1Var, fy9Var, fy9Var2);
        Set<Scope> set = (Set) dc1Var.f5824j;
        if (googleSignInOptions != null) {
            qc3Var = new qc3();
            qc3Var.f28598a = new HashSet();
            qc3Var.f28605h = new HashMap();
            qc3Var.f28598a = new HashSet(googleSignInOptions.f4757j);
            qc3Var.f28599b = googleSignInOptions.f4760m;
            qc3Var.f28600c = googleSignInOptions.f4761n;
            qc3Var.f28601d = googleSignInOptions.f4759l;
            qc3Var.f28602e = googleSignInOptions.f4762o;
            qc3Var.f28603f = googleSignInOptions.f4758k;
            qc3Var.f28604g = googleSignInOptions.f4763p;
            qc3Var.f28605h = GoogleSignInOptions.m1930c(googleSignInOptions.f4764q);
            qc3Var.f28606i = googleSignInOptions.f4765r;
        } else {
            qc3Var = new qc3();
            qc3Var.f28598a = new HashSet();
            qc3Var.f28605h = new HashMap();
        }
        qc3Var.f28606i = qz9.m9043a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = qc3Var.f28598a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = qc3Var.f28598a;
        if (hashSet2.contains(GoogleSignInOptions.f4754v)) {
            Scope scope2 = GoogleSignInOptions.f4753u;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (qc3Var.f28601d && (qc3Var.f28603f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.f4752t);
        }
        this.f39485z = new GoogleSignInOptions(3, new ArrayList(hashSet2), qc3Var.f28603f, qc3Var.f28601d, qc3Var.f28599b, qc3Var.f28600c, qc3Var.f28602e, qc3Var.f28604g, qc3Var.f28605h, qc3Var.f28606i);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: a */
    public final IInterface mo1375a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof c0a ? (c0a) iInterfaceQueryLocalInterface : new c0a(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 1);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: f */
    public final int mo1377f() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: i */
    public final String mo1378i() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: j */
    public final String mo1379j() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
