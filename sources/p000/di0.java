package p000;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class di0 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final String f6177b = "SaveableStateHolder_BackStackEntryKey";

    /* JADX INFO: renamed from: c */
    public final String f6178c;

    /* JADX INFO: renamed from: d */
    public ct7 f6179d;

    public di0(ew7 ew7Var) {
        Object value;
        Object obj;
        ew7Var.getClass();
        dc1 dc1Var = ew7Var.f8504b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) dc1Var.f5823i;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) dc1Var.f5826l;
        try {
            mg8 mg8Var = (mg8) linkedHashMap2.get("SaveableStateHolder_BackStackEntryKey");
            if (mg8Var == null || (value = mg8Var.getValue()) == null) {
                value = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
            }
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            ((LinkedHashMap) dc1Var.f5825k).remove("SaveableStateHolder_BackStackEntryKey");
            linkedHashMap2.remove("SaveableStateHolder_BackStackEntryKey");
            value = null;
        }
        String string = (String) value;
        if (string == null) {
            string = UUID.randomUUID().toString();
            String str = this.f6177b;
            str.getClass();
            if (string != null) {
                ArrayList arrayList = gw7.f11885a;
                if (arrayList == null || !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    do {
                        if (i < size) {
                            obj = arrayList.get(i);
                            i++;
                        }
                    } while (!((Class) obj).isInstance(string));
                }
                b85.m950t(string.getClass(), " into saved state", "Can't put value with type ");
                throw null;
            }
            ArrayList arrayList2 = gw7.f11885a;
            Object obj2 = ew7Var.f8503a.get(str);
            fe5 fe5Var = obj2 instanceof fe5 ? (fe5) obj2 : null;
            if (fe5Var != null) {
                fe5Var.m3478h(string);
            }
            dc1Var.m2301D(string, str);
        }
        this.f6178c = string;
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        ct7 ct7Var = this.f6179d;
        if (ct7Var == null) {
            z14.m12800N("saveableStateHolderRef");
            throw null;
        }
        hv7 hv7Var = (hv7) ((WeakReference) ct7Var.f5083j).get();
        if (hv7Var != null) {
            hv7Var.mo1771f(this.f6178c);
        }
        ct7 ct7Var2 = this.f6179d;
        if (ct7Var2 != null) {
            ((WeakReference) ct7Var2.f5083j).clear();
        } else {
            z14.m12800N("saveableStateHolderRef");
            throw null;
        }
    }
}
