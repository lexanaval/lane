package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ig1 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f14511a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f14512b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f14513c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f14514d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient LinkedHashMap f14515e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f14516f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f14517g = new Bundle();

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ kg1 f14518h;

    public ig1(kg1 kg1Var) {
        this.f14518h = kg1Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5056a(int i, int i2, Intent intent) {
        String str = (String) this.f14511a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C0010a9 c0010a9 = (C0010a9) this.f14515e.get(str);
        if ((c0010a9 != null ? c0010a9.f375a : null) != null) {
            ArrayList arrayList = this.f14514d;
            if (arrayList.contains(str)) {
                c0010a9.f375a.mo2117g(c0010a9.f376b.m11980R(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f14516f.remove(str);
        this.f14517g.putParcelable(str, new C0752u8(intent, i2));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final void m5057b(int i, C0863x8 c0863x8, Object obj) {
        C0826w8 c0826w8;
        Intent type;
        int i2;
        Bundle bundleExtra;
        byte b = c0863x8.f39947a;
        Bundle bundleExtra2 = null;
        byte b2 = 0;
        kg1 kg1Var = this.f14518h;
        switch (b) {
            case 0:
                ((String) obj).getClass();
                c0826w8 = null;
                break;
            case 1:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    c0826w8 = new C0826w8(xn2.f40641i);
                } else {
                    int length = strArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            int iM9521t = s05.m9521t(strArr.length);
                            if (iM9521t < 16) {
                                iM9521t = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
                            for (String str : strArr) {
                                linkedHashMap.put(str, Boolean.TRUE);
                            }
                            c0826w8 = new C0826w8(linkedHashMap);
                        } else if (r00.m9091i(kg1Var, strArr[i3]) != 0) {
                            c0826w8 = null;
                        } else {
                            i3++;
                        }
                    }
                }
                break;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                if (r00.m9091i(kg1Var, str2) == 0) {
                    c0826w8 = new C0826w8(Boolean.TRUE);
                } else {
                    c0826w8 = null;
                }
                break;
            default:
                c0826w8 = null;
                break;
        }
        if (c0826w8 != null) {
            new Handler(Looper.getMainLooper()).post(new hg1(this, i, c0826w8, b2 == true ? 1 : 0));
            return;
        }
        switch (c0863x8.f39947a) {
            case 0:
                String str3 = (String) obj;
                str3.getClass();
                type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str3);
                type.getClass();
                break;
            case 1:
                String[] strArr2 = (String[]) obj;
                strArr2.getClass();
                type = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr2);
                type.getClass();
                break;
            case 2:
                String str4 = (String) obj;
                str4.getClass();
                type = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str4});
                type.getClass();
                break;
            case 3:
                type = (Intent) obj;
                type.getClass();
                break;
            default:
                z04 z04Var = (z04) obj;
                type = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent = z04Var.f42567j;
                if (intent != null && (bundleExtra = intent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    type.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        z04Var = new z04(z04Var.f42566i, null, z04Var.f42568k, z04Var.f42569l);
                    }
                }
                type.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", z04Var);
                if (w23.m11260J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + type);
                }
                break;
        }
        if (type.getExtras() != null) {
            Bundle extras = type.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                type.setExtrasClassLoader(kg1Var.getClassLoader());
            }
        }
        if (type.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra2 = type.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            type.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        }
        Bundle bundle = bundleExtra2;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(type.getAction())) {
            String[] stringArrayExtra = type.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < stringArrayExtra.length; i4++) {
                if (TextUtils.isEmpty(stringArrayExtra[i4])) {
                    fr2.m3618q(ov6.m8187o(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                    return;
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i4], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i4));
                }
            }
            int size = hashSet.size();
            String[] strArr3 = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i5 = 0;
                for (int i6 = 0; i6 < stringArrayExtra.length; i6++) {
                    if (!hashSet.contains(Integer.valueOf(i6))) {
                        strArr3[i5] = stringArrayExtra[i6];
                        i5++;
                    }
                }
            }
            kg1Var.requestPermissions(stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(type.getAction())) {
            kg1Var.startActivityForResult(type, i, bundle);
            return;
        }
        z04 z04Var2 = (z04) type.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            z04Var2.getClass();
            i2 = i;
            try {
                kg1Var.startIntentSenderForResult(z04Var2.f42566i, i2, z04Var2.f42567j, z04Var2.f42568k, z04Var2.f42569l, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new hg1(this, i2, e, (byte) 1));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0086c9 m5058c(String str, C0863x8 c0863x8, InterfaceC0789v8 interfaceC0789v8) {
        str.getClass();
        m5059d(str);
        this.f14515e.put(str, new C0010a9(interfaceC0789v8, c0863x8));
        LinkedHashMap linkedHashMap = this.f14516f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC0789v8.mo2117g(obj);
        }
        Bundle bundle = this.f14517g;
        C0752u8 c0752u8 = (C0752u8) jo7.m5818y(bundle, str, C0752u8.class);
        if (c0752u8 != null) {
            bundle.remove(str);
            interfaceC0789v8.mo2117g(c0863x8.m11980R(c0752u8.f35265j, c0752u8.f35264i));
        }
        return new C0086c9(this, str, c0863x8, (byte) 1);
    }

    /* JADX INFO: renamed from: d */
    public final void m5059d(String str) {
        LinkedHashMap linkedHashMap = this.f14512b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        C0450m3 c0450m3 = new C0450m3((byte) 17);
        for (Number number : new ll1(new c42(c0450m3, new j17(c0450m3, (byte) 20)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f14511a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        px7.m8571h("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: e */
    public final void m5060e(String str) {
        Integer num;
        str.getClass();
        if (!this.f14514d.contains(str) && (num = (Integer) this.f14512b.remove(str)) != null) {
            this.f14511a.remove(num);
        }
        this.f14515e.remove(str);
        LinkedHashMap linkedHashMap = this.f14516f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbM8188p = ov6.m8188p("Dropping pending result for request ", str, ": ");
            sbM8188p.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbM8188p.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f14517g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0752u8) jo7.m5818y(bundle, str, C0752u8.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f14513c;
        C0050b9 c0050b9 = (C0050b9) linkedHashMap2.get(str);
        if (c0050b9 != null) {
            ArrayList arrayList = c0050b9.f2288b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c0050b9.f2287a.m8805f((jn4) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
