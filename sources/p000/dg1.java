package p000;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dg1 implements lw7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f6092a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6093b;

    public /* synthetic */ dg1(Object obj, byte b) {
        this.f6092a = b;
        this.f6093b = obj;
    }

    @Override // p000.lw7
    /* JADX INFO: renamed from: a */
    public final Bundle mo2385a() {
        ox5[] ox5VarArr;
        byte b = this.f6092a;
        Object obj = this.f6093b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                ig1 ig1Var = ((kg1) obj).f17809q;
                ig1Var.getClass();
                LinkedHashMap linkedHashMap = ig1Var.f14512b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ig1Var.f14514d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(ig1Var.f14517g));
                return bundle;
            case 1:
                Map mapMo207d = ((mv7) obj).mo207d();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapMo207d.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
            case 2:
                SignInHubActivity signInHubActivity = (SignInHubActivity) obj;
                while (SignInHubActivity.m1931j(((l23) signInHubActivity.f4772C.f1944i).f18992y)) {
                }
                signInHubActivity.f4773D.m8803d(dn4.ON_STOP);
                return new Bundle();
            case 3:
                return ((w23) obj).m11281V();
            default:
                dc1 dc1Var = (dc1) obj;
                for (Map.Entry entry2 : s05.m9497L((LinkedHashMap) dc1Var.f5826l).entrySet()) {
                    dc1Var.m2301D(((mg8) entry2.getValue()).getValue(), (String) entry2.getKey());
                }
                for (Map.Entry entry3 : s05.m9497L((LinkedHashMap) dc1Var.f5824j).entrySet()) {
                    dc1Var.m2301D(((lw7) entry3.getValue()).mo2385a(), (String) entry3.getKey());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) dc1Var.f5823i;
                if (linkedHashMap2.isEmpty()) {
                    ox5VarArr = new ox5[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        arrayList.add(new ox5((String) entry4.getKey(), entry4.getValue()));
                    }
                    ox5VarArr = (ox5[]) arrayList.toArray(new ox5[0]);
                }
                return ds7.m2493l((ox5[]) Arrays.copyOf(ox5VarArr, ox5VarArr.length));
        }
    }
}
