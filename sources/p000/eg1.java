package p000;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eg1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f7635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ kg1 f7636b;

    public /* synthetic */ eg1(kg1 kg1Var, byte b) {
        this.f7635a = b;
        this.f7636b = kg1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m2892a(kg1 kg1Var) {
        byte b = this.f7635a;
        kg1 kg1Var2 = this.f7636b;
        switch (b) {
            case 0:
                kg1Var.getClass();
                Bundle bundleM3130w = ((ep3) kg1Var2.f17804l.f6938k).m3130w("android:support:activity-result");
                if (bundleM3130w != null) {
                    ig1 ig1Var = kg1Var2.f17809q;
                    LinkedHashMap linkedHashMap = ig1Var.f14512b;
                    LinkedHashMap linkedHashMap2 = ig1Var.f14511a;
                    Bundle bundle = ig1Var.f14517g;
                    ArrayList<Integer> integerArrayList = bundleM3130w.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleM3130w.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleM3130w.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            ig1Var.f14514d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleM3130w.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i = 0; i < size; i++) {
                            String str = stringArrayList.get(i);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    o99.m7876v(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            ig1Var.f14512b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                l23 l23Var = (l23) ((SignInHubActivity) kg1Var2).f4772C.f1944i;
                l23Var.f18992y.m11288b(l23Var, l23Var, null);
                break;
        }
    }
}
